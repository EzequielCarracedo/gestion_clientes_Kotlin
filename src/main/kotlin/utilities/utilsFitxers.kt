package utilities

import java.io.DataInputStream
import java.io.DataOutputStream
import java.io.EOFException
import java.io.File
import java.io.FileInputStream
import java.io.FileOutputStream
import java.io.RandomAccessFile






/**
 * Procediment que escriu dins del fitxer en binari. Sense importar la dada que li arribi(any).
 *
 * @param Escriptor - escriptor que utilitzarem
 * @param dada - Dada de qualsevol tipus.
 * @author Ezequiel Carracedo
 */
fun escriureFitxerDirecte(escriptor: RandomAccessFile, dada: Any) {

    //Escribim al fitxer segons la dada que arribi.
    when (dada) {
        is Int -> escriptor.writeInt(dada)
        is Long -> escriptor.writeLong(dada)
        is String -> escriptor.writeUTF(dada)
        is Boolean -> escriptor.writeBoolean(dada)
    }

}

/**
 * Procediment que llegeix dins del fitxer en binari.
 *
 * @param dis - lector que utilitzarem
 * @param dada - Tipus de dada que vols llegir.
 * @author Ezequiel Carracedo
 */
fun llegirFitxerDirecte(lector: RandomAccessFile, dada: Any): Any {
    var resultat: Any

    try {
        when (dada) {
            is Int -> resultat = lector.readInt()
            is String -> resultat = lector.readUTF()
            is Double -> resultat = lector.readDouble()
            is Boolean -> resultat = lector.readBoolean()
            is Long -> resultat = lector.readLong()
            else -> resultat = ""
        }
    } catch (e: EOFException) { //Fem un "catch" per agafar el end of file i que no peti el programa.
        resultat = ""
    }

    return resultat
}



/**
 * Procediment que escriu dins del fitxer en binari. Sense importar la dada que li arribi(any).
 *
 * @param Escriptor - escriptor que utilitzarem
 * @param dada - Dada de qualsevol tipus.
 * @author Ezequiel Carracedo
 */
fun escriureFitxer(escriptor: DataOutputStream, dada: Any) {

    //Escribim al fitxer segons la dada que arribi.
    when (dada) {
        is Int -> escriptor.writeInt(dada)
        is String -> escriptor.writeUTF(dada)
        is Boolean -> escriptor.writeBoolean(dada)
    }
    escriptor.flush()
}



/**
 * Procediment que llegeix dins del fitxer en binari.
 *
 * @param dis - lector que utilitzarem
 * @param dada - Tipus de dada que vols llegir.
 * @author Ezequiel Carracedo
 */
fun llegirFitxer(dis: DataInputStream, dada: Any): Any {
    var resultat: Any
    try {
        when (dada) {
            is Int -> resultat = dis.readInt()
            is String -> resultat = dis.readUTF()
            is Double -> resultat = dis.readDouble()
            is Boolean -> resultat = dis.readBoolean()
            is Long -> resultat = dis.readLong()
            else -> resultat = ""
        }
    } catch (e: EOFException) { //Fem un "catch" per agafar el end of file i que no peti el programa.
        resultat = ""
    }

    return resultat
}



/**
 * Procediment que itera el lector per tots els valors de un client.
 * Serveix per fer una volta sencera i quedar al principi del seguent client.
 *
 * @param lector - Lector que utilitzarem
 * @author Ezequiel Carracedo
 */
fun iterarValorsFitxer(lector: DataInputStream) {
    var dada = llegirFitxer(lector, "")
    dada = llegirFitxer(lector, "")
    dada = llegirFitxer(lector, 0)
    dada = llegirFitxer(lector, 0)
    dada = llegirFitxer(lector, 0)
    dada = llegirFitxer(lector, "")
    dada = llegirFitxer(lector, "")
    dada = llegirFitxer(lector, true)

}


/**
 * Procediment que llegeix i escriu totes les dades del client dins del ftixer binari.
 *
 * @param escriptor - escriptor que utilitzarem
 * @param lector - lector que utilitzarem
 * @author Ezequiel Carracedo
 */
fun escriureClientFitxer(escriptor: DataOutputStream,lector: DataInputStream) {
    var dada = llegirFitxer(lector, "")
    escriureFitxer(escriptor, dada)
    dada = llegirFitxer(lector, "")
    escriureFitxer(escriptor, dada)
    dada = llegirFitxer(lector, 0)
    escriureFitxer(escriptor, dada)
    dada = llegirFitxer(lector, 0)
    escriureFitxer(escriptor, dada)
    dada = llegirFitxer(lector, 0)
    escriureFitxer(escriptor, dada)
    dada = llegirFitxer(lector, "")
    escriureFitxer(escriptor, dada)
    dada = llegirFitxer(lector, "")
    escriureFitxer(escriptor, dada)
    dada = llegirFitxer(lector, true)
    escriureFitxer(escriptor, dada)
    escriptor.flush()
}

/**
 * Procediment que obre els escritptors
 *
 * @param file - fitxer
 * @author Ezequiel Carracedo
 */
fun obrirEscriptors(fitxer: File): DataOutputStream {
    var fos: FileOutputStream = FileOutputStream(fitxer, true)
    return DataOutputStream(fos)
}
/**
 * Procediment que tanca els escritptors
 *
 * @param file - fitxer
 * @author Ezequiel Carracedo
 */
fun tancarEscriptors(dos: DataOutputStream) {
    dos.close()
}


/**
 * Procediment que obre els lectors
 * @param file - fitxer
 * @author Ezequiel Carracedo
 */
fun obrirLectors(fitxer: File): DataInputStream {
    var fis: FileInputStream = FileInputStream(fitxer)

    return DataInputStream(fis)
}



/**
 * Procediment que tanca els lectors
 *
 * @param file - fitxer
 * @author Ezequiel Carracedo
 */
fun tancarLectors(lector: DataInputStream) {
    lector.close()
}


fun obrirAccesDirecteLector(fitxer: File): RandomAccessFile {
    return RandomAccessFile(fitxer, "r")
}

fun obrirAccesDirecteEscriptor(fitxer: File): RandomAccessFile {
    return RandomAccessFile(fitxer, "rw")
}