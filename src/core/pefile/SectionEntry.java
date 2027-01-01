package core.pefile;

/**
 * Class / Struct d'une section
 * 
 * @author r0da
 */
public class SectionEntry {
   
    // Je ne prends que ce d'ont j'ai besoin
    public final int sectionId;
    public final String name;
    public final int virtualAddress;
    public final int sizeOfRawData;
    public final int pointerToRawData;
    
    private static int id = 0;
    
    public SectionEntry(String name, int virtualAddress, int sizeOfRawData, int pointerToRawData){
        this.sectionId = id++;
        this.name = name;
        this.virtualAddress = virtualAddress;
        this.sizeOfRawData = sizeOfRawData;
        this.pointerToRawData = pointerToRawData;
    }
}
