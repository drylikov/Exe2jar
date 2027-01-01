package core.signature;

import core.pefile.PE;
import java.util.*;

/**
 * Classe qui definit un patern
 *
 * @author r0da
 */
public abstract class CommunPatern implements Patern {


    // Liste de patern
    public ArrayList<Composant> paternCollection;

    public CommunPatern() {
        paternCollection = new ArrayList<Composant>();
    }

    /**
     * Check si un patern est present a l'entrypoint
     *
     * NOTE : fonction generique, si on doit mettre des conditions
     * supplementaire autres que le patern, on les definira dans isFound()
     * 
     * @param PE executable : executable sur le quel on test les paterns
     * @return vrai si un patern est trouvé
     */
    public boolean isPaternFound(PE executable) {

        int offset = 0;

        for (Composant c : paternCollection) {

            if (!executable.compareEntryPoint(c, offset)) {
                return false;
            }
            
            offset++;
        }

        return true;
    }
    
    /**
     * Check si un patern est present a un offset
     *
     * NOTE : fonction generique
     * 
     * @param PE executable : executable sur le quel on test les paterns
     * @param int startOffset : l'offset du fichier
     * @return vrai si un patern est trouvé
     */
    public boolean isPaternFound(PE executable, int startOffset) {

        int offset = startOffset;

        for (Composant c : paternCollection) {

            if (!executable.compareRawData(c, offset)) {
                return false;
            }
            
            offset++;
        }

        return true;
    }
    
    /**
     * Applique les effets d'un patern apres l'avoir trouvé 
     *
     * @param PE executable : executable sur le quel on test les paterns
     */
    public abstract void applyAspects(PE executable);

    /**
     * Check si un patern est present
     *
     * @param PE executable : executable sur le quel on test les paterns
     */
    public abstract boolean isFound(PE executable);
}
