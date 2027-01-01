package core.pefile;

/**
 * Class / Struct d'une entrée de resource
 * 
 * @author r0da
 */
public class ResourceEntry {
    
    public int type;
    
    public int dataEntryOffset;
    
    public int entryCount;
    
    public int dataOffset;
    
    public int size;
            
    public ResourceEntry(int type, int dataEntryOffset, int entryCount, int dataOffset, int size){
        this.type = type;
        this.dataEntryOffset = dataEntryOffset;
        this.entryCount = entryCount;
        this.dataOffset = dataOffset;
        this.size = size;
    }     
}
