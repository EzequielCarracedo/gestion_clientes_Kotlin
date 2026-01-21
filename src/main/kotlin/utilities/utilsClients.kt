package utilities

import org.example.controllers.longituds
import java.io.DataInputStream
import java.io.File
import java.io.RandomAccessFile


//Fem el data class on guardarem temporalment el client
data class Cliente(
    var codi: Int,
    var nom: String,
    var cognoms: String,
    var diaNaixement: Int,
    var mesNaixement: Int,
    var anyNaixement: Int,
    var adrecaPostal: String,
    var email: String,
    var esVip: Boolean
)

//Crea al client temporal (data class)
fun crearClient(): Cliente {

    return Cliente(0, "", "", 0, 0, 0, "", "", false)
}


/**
 * Demana les dades del client i verifica que el codi no estigui repetit.
 *
 *
 * @param fileCliente Fitxer original amb el llistat de clients
 * @param clientTemporal - Data Class on guardarem un client
 * @param Boolean - True si vols demanar el codi, false si no el vols demanar.
 * @param codi - El codi del client.
 * @return Retorna un Dataclass amb les dades demanades del client.
 * @author Ezequiel Carracedo
 * @author Hamza Ammi
 * @see demanarDadesClient
 * @see consultaClientCodi
 */
fun dadesClient(
    clientTemporal: Cliente,
    index: File,
    cambiarCodi: Boolean = false,
    codi: Int
): Cliente {
    //Demanem les dades del client
    var codiCorrecte = false
    var valor = 0

    if (cambiarCodi) {   //Si cambiarCodi es true, el demana, si es false, el guarda directament al data class
        do {
            valor = demanarEnter("Introdueix el codi del client(4 digits): ", Integer.MIN_VALUE, Integer.MAX_VALUE)
            scan.nextLine()
            var client = consultaClientCodi(index, valor)
            //Mirem si un altre client te el mateix codi
            if (client.toInt() == 0) {
                clientTemporal.codi = valor
                codiCorrecte = true
            } else println("El codi ja existeix, torna a provar.") //Si el codi ja existeix, torna a demanar el codi.
        } while (!codiCorrecte)
    } else clientTemporal.codi = codi
    //Demanem la resta de dades.
    demanarDadesClient(clientTemporal)

    return clientTemporal
}


/**
 * Demana les dades del client que volem donar d'alta
 *
 * @param clientTemporal
 * @author Ezequiel Carracedo
 * @author Hamza Ammi
 * @see demanarString
 */
fun demanarDadesClient(clientTemporal: Cliente) {
    clientTemporal.nom =
        demanarString("Introdueix el nom del client(maxim 20 Caracters): ", longituds.nom.longitud).trim()
    clientTemporal.cognoms =
        demanarString("Introdueix els cognoms del client(maxim 30 Caracters): ", longituds.cognoms.longitud).trim()
    clientTemporal.diaNaixement = demanarEnter("Introdueix la data de naixement del client, DIA(DD): ", 0, 31)
    clientTemporal.mesNaixement = demanarEnter("MES(MM): ", 0, 12)
    clientTemporal.anyNaixement = demanarEnter("ANY(YYYY): ", 1900, 3000)
    scan.nextLine()
    clientTemporal.adrecaPostal =
        demanarString("Introdueix l'adreça postal del client(maxim 40 Caracters): ", longituds.adrecaPostal.longitud)
    clientTemporal.email =
        demanarString("Introdueix el email del client(maxim 30 Caracters): ", longituds.email.longitud)
    clientTemporal.esVip = demanarString("Es vip?: true/false", 5).lowercase().toBoolean()
}


/**
 * Afafeix un client al fitxer
 *
 * @param clientTemporal - objecte data class
 * @param fileCliente Fitxer original amb el llistat de clients.
 * @author Ezequiel Carracedo
 */
fun altaClient(clientTemporal: Cliente, fileCliente: File, index: File) {
    //Obrim els escriptors del fitxer.
    val escriptor = obrirAccesDirecteEscriptor(fileCliente)
    val index = obrirEscriptors(index)

    //Escrivim dins del fitxer
    var posicioPunter = fileCliente.length()
    escriureFitxerDirecte(escriptor, clientTemporal.codi)
    println(posicioPunter)
    escriureFitxer(index, clientTemporal.codi)//ESCRIVIM EL CODI AL INDEX
    escriureFitxer(index, posicioPunter)//Escribim la posicio al index
    escriureFitxerDirecte(escriptor, clientTemporal.nom)
    escriureFitxerDirecte(escriptor, clientTemporal.cognoms)
    escriureFitxerDirecte(escriptor, clientTemporal.diaNaixement)
    escriureFitxerDirecte(escriptor, clientTemporal.mesNaixement)
    escriureFitxerDirecte(escriptor, clientTemporal.anyNaixement)
    escriureFitxerDirecte(escriptor, clientTemporal.adrecaPostal)
    escriureFitxerDirecte(escriptor, clientTemporal.email)
    escriureFitxerDirecte(escriptor, clientTemporal.esVip)

    //Tanquem el escriptor
    escriptor.close()
    index.close()
    println("Client pujat amb exit!")
}


/**
 * Demana el codi i, gestiona i crida les accions que s'executaran per consultar el client per codi.
 *
 * @param fileCliente Fitxer original amb el llistat de clients.
 * @author Ezequiel Carracedo
 * @author Hamza Ammi
 * @see consultaClientCodi
 * @see demanarString
 * @see imprimirClient
 */
fun gestionarConsultaCodi(fileCliente: File) {
    var codi: Int = demanarEnter("Introdueix el codi del client(4 digits): ", Integer.MIN_VALUE, Integer.MAX_VALUE)
    var lector = obrirLectors(fileCliente)
    var client: Long = consultaClientCodi(fileCliente, codi)
    if (client.toInt() != 0) imprimirClient(fileCliente, client)
    else println("Final del fitxer, no s'ha trobat cap client amb el codi: " + codi)
}

/**
 * Consulta les dades d'un client partir del seu codi. Si el codi no existeix retorna la linia buida.
 *
 * @param File - Fitxer amb el llistat de clients
 * @param String - Codi del client que volem consultar
 * @param lector - Si no es pasa res com a parametre es creara un internatment.
 * @author Ezequiel Carracedo
 * @return Retorna el codi del client en un int. En cas de no trobarlo, retorna 0.
 */
fun consultaClientCodi(fileCliente: File, codi: Int): Long {
    var esCorrecte: Boolean = false
    var resultat : Long = 0L
    var lector = obrirLectors(fileCliente)
    do {
        var codiClient = llegirFitxer(lector, codi)
        if (codiClient == "") {   //Si el valor es buit finalitzem el bucle per evitar errors
            esCorrecte = true
        } else {
            if (codiClient == codi) {
                esCorrecte = true
                resultat = (llegirFitxer(lector, 0) as Number).toLong()
            } else iterarValorsFitxer(lector) //iterem els valors del client per llegir el seguent codi.
        }
    } while (!esCorrecte)
    lector.close()

    return resultat
}

/**
 * Consulta i ensenya al client buscat a partir de la seva posició al fitxer
 *
 * @param fileCliente Fitxer original amb el llistat de clients
 * @param posicio Posició del client que volem consultar
 * @author Ezequiel Carracedo
 * @return Retorna un client que estigui a la posició determinada.
 * @see iterarValorsFitxer
 * @see imprimirClient
 */
fun consultaClientPosicio(fileCliente: File, posicio: Int, index: File) {
    var esCorrecte: Boolean = false
    var contador: Int = 1
    val lectorIndex = obrirLectors(index)
    val lectorFitxer = obrirAccesDirecteLector(fileCliente)
    do {
        var dada = llegirFitxer(lectorIndex, 0)
        if (dada == "") {   //Si el valor es buit finalitzem el bucle per evitar errors.
            println("Final del fitxer, no s'ha trobat cap client en aquesta posicio")
            esCorrecte = true
        } else {    //Si el valor no esta buit, seguim iterant el fitxer.
            if (posicio == contador) {
                esCorrecte = true
                imprimirClientDirecte(lectorFitxer, dada as Long)
            } else contador++
            iterarValorsFitxer(lectorIndex)
        }
    } while (!esCorrecte)
    lectorIndex.close() //Tanquem el lector.
}

fun imprimirClientDirecte(lectorDirecte: RandomAccessFile, posicio: Long) {

}


/**
 * Imprimeix la llista de tots els clients existents al fitxer.
 *
 * @param File Fitxer original amb el llistat de clients
 * @author Ezequiel Carracedo
 * @see imprimirClient
 */
fun imprimirLlistatClients(fileCliente: File, index: File) {
    var esCorrecte: Boolean = false
    var lectorDirecte = obrirAccesDirecteLector(index)
    do {
        var dada = llegirFitxerDirecte(lectorDirecte, 0)
        if (dada == "") {
            esCorrecte = true
        } else {
            dada = llegirFitxerDirecte(lectorDirecte, 1L)
            if (dada== "")
            else{
                var posicio = (dada as Number).toLong()
                imprimirClient(fileCliente, dada as Long)
            }
        }
    } while (!esCorrecte)
    lectorDirecte.close()
}

/**
 * Llegeix i imprimeix totes les dades del client.
 *
 * @param codi - el codi del client per imprimir.
 * @param lector - El lector que estem utilitzant.
 * @author Ezequiel Carracedo
 * @see llegirFitxer
 */
fun imprimirClient(fileCliente: File, posicio: Long) {
    var lector = obrirAccesDirecteLector(fileCliente)
    lector.seek(posicio)
    var dada = llegirFitxerDirecte(lector, 0)
    print("Codi: $dada, ")
    dada = llegirFitxerDirecte(lector, "")
    print("Nom: $dada, ")
    dada = llegirFitxerDirecte(lector, "")
    print("Cognom: $dada, ")
    dada = llegirFitxerDirecte(lector, 0)
    print("Data naixement: $dada/")
    dada = llegirFitxerDirecte(lector, 0)
    print("$dada/")
    dada = llegirFitxerDirecte(lector, 0)
    print("$dada, ")
    dada = llegirFitxerDirecte(lector, "")
    print("Adreça postal: $dada, ")
    dada = llegirFitxerDirecte(lector, "")
    print("Email: $dada, ")
    dada = llegirFitxerDirecte(lector, true)
    print("Es vip?: $dada.")
    println()
    lector.close()
}


/**
 * Demana el codi i, gestiona i crida les accions que s'executaran per modificar el client dins del fitxer.
 *
 * @param fileCliente Fitxer original amb el llistat de clients.
 * @author Ezequiel Carracedo
 * @author Hamza Ammi
 * @see consultaClientCodi
 * @see demanarEnter
 * @see imprimirClient
 * @see modificarClient
 */
fun gestionarModificarCliente(fileCliente: File, index: File) {
    val lector = obrirLectors(fileCliente)
    var codi: Int = demanarEnter("Introdueix el codi del client(4 digits): ", Integer.MIN_VALUE, Integer.MAX_VALUE)
    scan.nextLine()
    var client = consultaClientCodi(fileCliente, codi)
    print("El client que modificarás es: ")
    imprimirClient(fileCliente, client)
    modificarClient(codi, fileCliente, index)
    lector.close()
}

/**
 * Modifica totes les dades d'un client amb un codi determinat.
 *
 * @param File Fitxer original amb el llistat de clients
 * @param Int Codi del client que volem modificar
 * @author Ezequiel Carracedo
 * @see altaClient
 * @see dadesClient
 */
fun modificarClient(
    codi: Int, fileCliente: File, index: File
) {
    var esCorrecte: Boolean = false
    var copiaFile = File("copiaFile.txt")
    fileCliente.copyTo(copiaFile, true) //Fem una copia del fitxer de clients.
    var escriptorFileOriginal =
        obrirEscriptors(fileCliente) //Obrim els escriptor del file original i els lectors de la copia
    var lectorCopia = obrirLectors(copiaFile)
    fileCliente.writeText("") //Deixem el original en blanc(Tenim la copia amb el contingut)
    do {
        var dada = llegirFitxer(lectorCopia, codi)
        if (dada == "") esCorrecte = true //Si es null, aturem el programa.
        else {
            if (dada == codi) {  //Verifiquem si hem trobat el client que volem modificar
                var clientTemporal = crearClient()
                clientTemporal = dadesClient(clientTemporal, fileCliente, false, codi)
                altaClient(clientTemporal, fileCliente, index)
                iterarValorsFitxer(lectorCopia) // Iterem els valors del lector un cop que hem grabat el client modificat per seguir llegint i copiant.
            } else { //mentre no el trobi, copia linia a linia el fitxer copia al original.
                escriureFitxer(escriptorFileOriginal, dada)
                escriureClientFitxer(escriptorFileOriginal, lectorCopia)
            }
        }
    } while (!esCorrecte)
    lectorCopia.close() //Tanquem lectors i escriptors.
    escriptorFileOriginal.close()
    copiaFile.delete() //Al finalitzar, eliminem la copia.
}


/**
 * Gestiona les crides a funcions per esborrar el client.
 *
 * @param File Fitxer original amb el llistat de clients
 * @author Ezequiel Carracedo
 * @author Hamza Ammi
 * @see esborrarClient
 */
fun gestionarEsborrarClient(fileCliente: File) {
    val lector = obrirLectors(fileCliente)
    var codi: Int =
        demanarEnter("Introdueix el codi del client que vols esborrar: ", Integer.MIN_VALUE, Integer.MAX_VALUE)
    var resultat = consultaClientCodi(fileCliente, codi)
    if (resultat.toInt() == 0) println("No s'ha trobat cap client amb el codi: " + codi)
    else esborrarClient(fileCliente, codi)
    tancarLectors(lector)
}


/**
 * Esborra del fitxer un client amb un codi determinat.
 *
 * @param File Fitxer original amb el llistat de clients
 * @param Int Codi del client que volem esborrar
 * @author Ezequiel Carracedo
 * @author Hamza Ammi
 */
fun esborrarClient(fileCliente: File, codi: Int) {
    var esCorrecte: Boolean = false
    var copiaFile = File("copiaFile.txt")
    fileCliente.copyTo(copiaFile, true)
    var escriptor = obrirEscriptors(fileCliente)
    var lectorCopia = obrirLectors(copiaFile)
    fileCliente.writeText("")
    do {
        var dada = llegirFitxer(lectorCopia, codi)
        if (dada == "") esCorrecte = true
        else {
            if (dada != codi) {  //si es diferent al codi, el copiem,
                escriureFitxer(escriptor, dada)
                escriureClientFitxer(escriptor, lectorCopia)
            } else iterarValorsFitxer(lectorCopia)
        }
    } while (!esCorrecte)
    println("Client esborrat amb exit!")
    tancarLectors(lectorCopia)
    tancarEscriptors(escriptor)
    copiaFile.delete()
}