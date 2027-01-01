package core.paterns;

import core.pefile.*;
import core.signature.CommunPatern;
import core.signature.Composant;
import core.signature.ComposantType;

/**
 * Implementation du patern de la version vanilla
 * 
 * @author r0da
 */
public class VanillaVersion extends CommunPatern {

    public VanillaVersion() {
        super();

        // Il y a bien evidement des methods moins longues a mettre en place pour representer un patern
        // Mais c'est pour utiliser la programmation object que j'ai fais ca :)
        // C'est en accord avec le sujet
        
        // Header du conteneur jar2exe
        paternCollection.add(new Composant(0xEF, ComposantType.STATIC));
        paternCollection.add(new Composant(0xBB, ComposantType.STATIC));
        paternCollection.add(new Composant(0xBF, ComposantType.STATIC));
        paternCollection.add(new Composant(0x73, ComposantType.STATIC));
        paternCollection.add(new Composant(0x65, ComposantType.STATIC));
        paternCollection.add(new Composant(0x72, ComposantType.STATIC));
        paternCollection.add(new Composant(0x69, ComposantType.STATIC));
        paternCollection.add(new Composant(0x61, ComposantType.STATIC));
        paternCollection.add(new Composant(0x6C, ComposantType.STATIC));
    }

    // Nom de la variante
    public String getName() {
        return "not protected variant";
    }

    @Override
    public boolean isFound(PE executable) {

        if(executable.resource.existsResourceType("RCDATA"))
            return false;
        
        SectionEntry resourceSection = executable.sections.getSectionByName(Symbols.RESOURCE_SECTION_NAME);
        
        int EOF = resourceSection.pointerToRawData + resourceSection.sizeOfRawData; 
        
        return super.isPaternFound(executable, EOF);
    }
    
    // On applique les effets du patern apres l'avoir trouvé        
    @Override
    public void applyAspects(PE executable){ 
        
        executable.security = Security.Null;
    }
}
