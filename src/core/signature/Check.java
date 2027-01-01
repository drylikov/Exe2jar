package core.signature;

import core.pefile.PE;

/**
 * Interface d'un check
 * 
 * @author r0da
 */
public interface Check {
    
    //Check si un patern de la classe est present
    public boolean invoke(PE executable);
}
