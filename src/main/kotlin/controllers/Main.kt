package org.example.controllers

import utilities.altaClient
import utilities.consultaClientPosicio
import utilities.crearClient
import utilities.dadesClient
import utilities.demanarEnter
import utilities.gestionarConsultaCodi
import utilities.gestionarEsborrarClient
import utilities.gestionarModificarCliente
import utilities.imprimirLlistatClients
import utilities.imprimirPerCodi
import utilities.scan
import utilities.tancarScanner
import java.io.File


enum class longituds(val longitud: Int) {
    menu(7),
    nom(20),
    cognoms(30),
    adrecaPostal(40),
    email(30)
}


fun main() {
    procedimentEx2()
    tancarScanner()
}


/**Procediment General que gestiona el menu i les eleccions.
 *
 * @author Ezequiel Carracedo
 * @author Hamza Ammi
 * @see gestionarEleccio
 * @see menuFitxer
 */
fun procedimentEx2() {
    //Obrim el file
    var fileCliente: File = File("clients.dat")
    var index: File = File("index.dat")
    if (!fileCliente.exists()) {
        fileCliente.createNewFile()
    }
    if (!index.exists()) {
        index.createNewFile()
    }
    //Fem el bucle del menu
    do {
        menuFitxer()
        var eleccio: Int = demanarEnter("", 0, longituds.menu.longitud)
        scan.nextLine()
        gestionarEleccio(eleccio, fileCliente, index)
    } while (eleccio != 0)
    println("FI DEL PROGRAMA.")
}


/**
 * Imprimeix un menú amb totes les accions escollibles del programa.
 *
 * @author Ezequiel Carracedo
 * @author Hamza Ammi
 */
fun menuFitxer() {
    println()
    println(
        """
        ****************************************************************
        1)	Alta d’un client 
        2)	Consulta d’un client per posició
        3)	Consulta d’un client per codi
        4)	Modificar un client
        5)	Esborrar un client
        6)  Llistat de tots els clients
        7)  Llistat de clients ordenats per codi
        0)  Sortir
       
    """.trimIndent()
    )
}


/**
 * Gestiona i crida les accions que s'executaran depenent de l'opció escollida.
 *
 * @param eleccio Accio del programa escollida per l'usuari
 * @param fileCliente Fitxer original amb el llistat de clients.
 * @author Ezequiel Carracedo
 * @author Hamza Ammi
 * @see dadesClient
 * @see altaClient
 * @see gestionarConsultaPosicio
 * @see gestionarConsultaCodi
 * @see gestionarModificarCliente
 * @see demanarEnter
 * @see gestionarEsborrarClient
 * @see imprimirLlistatClients
 */
fun gestionarEleccio(eleccio: Int, fileCliente: File, index: File) {
    //Creem el client temporal tipo data class
    var clientTemporal = crearClient()
    when (eleccio) {
        1 -> {
            dadesClient(clientTemporal, fileCliente, true, 0)
            altaClient(clientTemporal, fileCliente, index, escriureCodi = true)
        }

        2 -> {
            var posicio: Int =
                demanarEnter("Introudeix la posicio que vols consultar: ", Integer.MIN_VALUE, Integer.MAX_VALUE)
            consultaClientPosicio(fileCliente, posicio, index)
        }

        3 -> gestionarConsultaCodi(fileCliente, index)
        4 -> gestionarModificarCliente(fileCliente, index)
        5 -> gestionarEsborrarClient(fileCliente, index)
        6 -> imprimirLlistatClients(fileCliente, index)
        7 -> imprimirPerCodi(index, fileCliente)
    }
}


