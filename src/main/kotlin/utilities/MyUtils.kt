package utilities

import java.util.Scanner


val scan: Scanner = Scanner(System.`in`)

/**Procediment que tanca l'escanner.
 *
 * @author Ezequiel Carracedo
 * @author Hamza Ammi
 *
 */
fun tancarScanner() {
    scan.close()
}


/** Funcio que demana un string
 *
 * @param String - Missatge que volem imprimir.
 * @return Retorna la String llegida.
 * @author Ezequiel Carracedo
 * @author Hamza Ammi
 */
fun demanarString(msg: String, llargada: Int): String {
    println(msg)
    var resultat: String = ""
    var esCorrecte: Boolean = false
    do {
        resultat = scan.nextLine()
        if (resultat.length <= llargada) {
            esCorrecte = true
            for (it in 0 .. llargada - resultat.length ) {
                resultat += " "
            }
        } else {
            println("Has posat mes caracters dels permesos, torna a provar: ")
        }

    } while (!esCorrecte)

    return resultat
}


/**Funció per demanar un enter
 *
 * @param String En aquest paràmetre has d'escriure un missatge a l'usuari.
 * @param Int - Demana el inici i el final del rang de numeros que pots introduir.
 * @return Int - Retorna el numero ingressat en cas de ser un enter.
 * @author Ezequiel Carracedo
 * @author Hamza Ammi
 */
fun demanarEnter(msg: String, inici: Int, Fi: Int): Int {
    println(msg)
    var esCorrecte: Boolean = false
    var resultat: Int = 0
    //Fem un bucle per només llegir si el número és un enter i si esta dins del rang indicat.
    while (!esCorrecte) {
        if (scan.hasNextInt()) {
            resultat = scan.nextInt()
            if (resultat in inici..Fi) {
                esCorrecte = true
            } else {
                println("La opcio introduida no es correcte.")
            }
        } else {
            scan.next()
            println("Això no es un enter")
        }
    }
    return resultat
}