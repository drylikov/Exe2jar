package core.stream;

import core.exceptions.*;
import java.io.*;

/**
 * Classe du Writer (controleur du stream)
 * 
 * NOTE : je ne fait pas de sous exception pour les IOExceptions
 * car ce serait stupide d'imbriquer deux try pour gerer une FailToWriteException
 * qui reviendrait au meme que la premiere 
 * 
 * @author r0da
 */
public class Writer {
    
    // Handle du fichier
    private File handle;
    
    // Stream du fichier
    private RandomAccessFile stream;

    /**
     * Contructeur de la classe Reader
     *
     * @param String path : le path du fichier
     */
    public Writer(String path) {

        try {
            handle = new File(path);
            
            if(handle.exists())
                throw new FileAllReadyExistException();
            
            stream = new RandomAccessFile(handle, "rw");
        } 
        catch (FileAllReadyExistException e) {
            System.out.println("\r\nError : Output file allready exist");
            System.exit(1);
        } catch (IOException e) {
            System.out.println("\r\nError : Unknow exception about the file access\r\n");
            System.exit(1);
        }
    }
    
    /**
     * Ecrit un tableau de byte dans le stream
     * 
     * @param byte[] buffer : le buffer a ecrire
     */
    public void writeBytes(byte[] buffer) {

        try {
            stream.write(buffer);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    /**
     * Ferme le stream
     */
    public void Dispose() {
        
        try {
            stream.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
