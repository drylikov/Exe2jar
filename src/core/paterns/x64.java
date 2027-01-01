package core.paterns;

import core.pefile.PE;
import core.signature.CommunPatern;
import core.signature.Composant;
import core.signature.ComposantType;

/**
 * Implementation du patern de la version 64 bit
 * 
 * @author r0da
 */
public class x64 extends CommunPatern {

    public x64() {

        super();

        // Il y a bien evidement des methods moins longues a mettre en place pour representer un patern
        // Mais c'est pour utiliser la programmation object que j'ai fais ca :)
        // C'est en accord avec le sujet
        
        // Vouci le patern de l'entrypoint sous x64
        paternCollection.add(new Composant(0x48, ComposantType.STATIC));
        paternCollection.add(new Composant(0x83, ComposantType.STATIC));
        paternCollection.add(new Composant(0xec, ComposantType.STATIC));
        paternCollection.add(new Composant(0x00, ComposantType.UNKNOW));    // ..
        paternCollection.add(new Composant(0x48, ComposantType.STATIC));
        paternCollection.add(new Composant(0x89, ComposantType.STATIC));
        paternCollection.add(new Composant(0x5c, ComposantType.STATIC));
        paternCollection.add(new Composant(0x24, ComposantType.STATIC));
        paternCollection.add(new Composant(0x00, ComposantType.UNKNOW));    // ..
        paternCollection.add(new Composant(0x48, ComposantType.STATIC));
        paternCollection.add(new Composant(0x89, ComposantType.STATIC));
        paternCollection.add(new Composant(0x7c, ComposantType.STATIC));
        paternCollection.add(new Composant(0x24, ComposantType.STATIC));
        paternCollection.add(new Composant(0x00, ComposantType.UNKNOW));    // ..
        paternCollection.add(new Composant(0xff, ComposantType.STATIC));
        paternCollection.add(new Composant(0x15, ComposantType.STATIC));
        paternCollection.add(new Composant(0x00, ComposantType.UNKNOW));    // ..
        paternCollection.add(new Composant(0x00, ComposantType.UNKNOW));    // ..
        paternCollection.add(new Composant(0x00, ComposantType.UNKNOW));    // ..
        paternCollection.add(new Composant(0x00, ComposantType.UNKNOW));    // ..
        paternCollection.add(new Composant(0x48, ComposantType.STATIC));
        paternCollection.add(new Composant(0x8b, ComposantType.STATIC));
        paternCollection.add(new Composant(0xc8, ComposantType.STATIC));
        paternCollection.add(new Composant(0x33, ComposantType.STATIC));
        paternCollection.add(new Composant(0xd2, ComposantType.STATIC));
        paternCollection.add(new Composant(0x41, ComposantType.STATIC));
        paternCollection.add(new Composant(0xb8, ComposantType.STATIC));
        paternCollection.add(new Composant(0x00, ComposantType.UNKNOW));    // ..
        paternCollection.add(new Composant(0x00, ComposantType.UNKNOW));    // ..
        paternCollection.add(new Composant(0x00, ComposantType.UNKNOW));    // ..
        paternCollection.add(new Composant(0x00, ComposantType.UNKNOW));    // ..
        paternCollection.add(new Composant(0xff, ComposantType.STATIC));
        paternCollection.add(new Composant(0x15, ComposantType.STATIC));
        paternCollection.add(new Composant(0x00, ComposantType.UNKNOW));    // ..
        paternCollection.add(new Composant(0x00, ComposantType.UNKNOW));    // ..
        paternCollection.add(new Composant(0x00, ComposantType.UNKNOW));    // ..
        paternCollection.add(new Composant(0x00, ComposantType.UNKNOW));    // ..
        paternCollection.add(new Composant(0x48, ComposantType.STATIC));
        paternCollection.add(new Composant(0x8b, ComposantType.STATIC));
        paternCollection.add(new Composant(0xd8, ComposantType.STATIC));
        paternCollection.add(new Composant(0x48, ComposantType.STATIC));
        paternCollection.add(new Composant(0x85, ComposantType.STATIC));
        paternCollection.add(new Composant(0xc0, ComposantType.STATIC));
        paternCollection.add(new Composant(0x75, ComposantType.STATIC));
        paternCollection.add(new Composant(0x00, ComposantType.UNKNOW));    // ..
        paternCollection.add(new Composant(0xb8, ComposantType.STATIC));
        paternCollection.add(new Composant(0x00, ComposantType.UNKNOW));    // ..
        paternCollection.add(new Composant(0x00, ComposantType.UNKNOW));    // ..
        paternCollection.add(new Composant(0x00, ComposantType.UNKNOW));    // ..
        paternCollection.add(new Composant(0x00, ComposantType.UNKNOW));    // ..
        paternCollection.add(new Composant(0xe9, ComposantType.STATIC));
    }

    // Nom de la version
    public String getName() {
        return "version x64";
    }

    @Override
    public boolean isFound(PE executable) {
        
        return super.isPaternFound(executable);
    }

    @Override
    public void applyAspects(PE executable) {
        // rien a faire
    }
}
