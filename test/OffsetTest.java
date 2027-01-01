import core.pefile.PE;
import core.pefile.Security;
import core.pefile.Symbols;

import org.junit.Test;
import static org.junit.Assert.*;

public class OffsetTest {
    
    @Test
    public void mainTest() {
    
        char separator = '\\';

        // Credit : https://www.mkyong.com/java/how-to-detect-os-in-java-systemgetpropertyosname/
        
        String OS = System.getProperty("os.name").toLowerCase();
        
        if (OS.indexOf("nix") >= 0 || OS.indexOf("nux") >= 0 || OS.indexOf("aix") > 0) {
            separator = '/';
	}
        
        String dir = "sample" + separator;
        
        PE executable = new PE(dir + "gui32.bin");

        assertEquals(executable.header.isValidDosHeader(), true);
        
        assertEquals(executable.header.isValidPeHeader(), true);
        
        assertEquals(executable.header.peHeaderOffset, 248);
        
        assertEquals(executable.header.peRelativeEntryPointOffset, 70704);
    
        assertEquals(executable.header.is32bit, true);
    
        assertEquals(executable.header.peSubSystem, 2);
    
        assertEquals(executable.header.peHeaderImageBase, 0x400000);
        
        assertEquals(executable.header.peArchitecture, Symbols.ARCH_INTEL386);
    
        assertEquals(executable.security, Security.Null);
    
        assertEquals(executable.resource.entryStartOffset, 0x2a010);
        
        assertEquals(executable.resource.numberOfEntries, 4);
        
        assertEquals(executable.resource.resourceOffset, 0x2a000);
    }
}
