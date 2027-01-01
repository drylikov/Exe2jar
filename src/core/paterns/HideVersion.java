package core.paterns;

import core.extractor.*;
import core.pefile.*;
import core.signature.CommunPatern;

/**
 * Implementation du patern de la version cacher
 * 
 * @author r0da
 */
public class HideVersion extends CommunPatern {

    public HideVersion() {

        super();
    }

    // Nom de la variante
    public String getName() {
        return "hide variant";
    }

    @Override
    public boolean isFound(PE executable) {

        if(!executable.resource.existsResourceType("RCDATA"))
            return false;
        
        byte[] header = Unpacker.decryptHide(executable.resource.getResourceDataByName("RCDATA"));
        
        return header[0] == 0x50 && header[1] == 0x4B;
    }
    
    // On applique les effets du patern apres l'avoir trouvé
    @Override
    public void applyAspects(PE executable){ 
        
        executable.security = Security.Hidden;
    }
}
