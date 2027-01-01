package core.signature;

import core.pefile.PE;

/**
 * Interface d'un patern
 * 
 * @author r0da
 */
interface Patern {
    public String getName();
    public boolean isPaternFound(PE executable);
    public boolean isPaternFound(PE executable, int startOffset);
}
