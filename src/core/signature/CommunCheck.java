package core.signature;

import core.pefile.PE;
import java.util.ArrayList;

/**
 * Classe qui verifie une collection de patern
 *
 * @author r0da
 */
public class CommunCheck implements Check {

    // Message d'entete
    private String resultMessage;

    // Liste des paterns a chercher
    private ArrayList<CommunPatern> paterns;

    public CommunCheck(ArrayList<CommunPatern> paterns, String message) {
        this.resultMessage = message;
        this.paterns = paterns;
    }

    /**
     * Initialize le message
     *
     * @param String str : message
     */
    public void setMessage(String str) {
        this.resultMessage = str;
    }

    /**
     * Check si un patern de la classe est present
     *
     * @param PE executable : executable sur le quel on test les paterns
     * @return vrai si un patern est trouvé
     */
    public boolean invoke(PE executable) {

        for (CommunPatern p : paterns) {

            if (p.isFound(executable)) {
                p.applyAspects(executable);

                System.out.println(resultMessage + p.getName() + " found");

                return true;
            }
        }

        return false;
    }
}
