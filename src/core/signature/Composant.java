package core.signature;

/**
 * Classe qui definit un element d'un patern
 *
 * @author r0da
 */
public class Composant {
    
    // Type de donnée
    public ComposantType type;
    // Valeur
    public int value;
    
    public Composant(int value, ComposantType type){
        this.type = type;
        this.value = value;
    }
    
    public boolean equals(Composant c){
        
        if(!c.type.equals(c.type))
            return false;
        
        if(c.value != c.value)
            return false;
        
        return true;
    }
}
