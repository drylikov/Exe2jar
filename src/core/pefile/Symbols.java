package core.pefile;

public class Symbols {
    
    public static final byte[] MSDOS_HEADER = new byte[] { 0x4D, 0x5A };
    
    public static final byte[] PE_HEADER = new byte[] { 0x50, 0x45 };
    
    // Doc : https://docs.microsoft.com/en-us/windows/desktop/debug/pe-format#machine-types
    public static final int ARCH_AMD64 = 0x8664;
    public static final int ARCH_INTEL386 = 0x14C;
    
    public static final String CODE_SECTION_NAME = ".text";
    
    public static final String RESOURCE_SECTION_NAME = ".rsrc";
    
    public static final int SECTION_NAME_SIZE = 7;
    
    public static final int RESOURCE_ENTRY_DIR_SIZE = 8;
    
    public static final int SECTION_SIZE = 0x28;
    
    // Doc : https://docs.microsoft.com/en-us/windows/desktop/debug/pe-format#windows-subsystem
    public static final int SUBSYS_WINDOWS_GUI = 2;
    public static final int SUBSYS_CONSOLE = 3;
    
    // Doc : https://docs.microsoft.com/en-us/windows/desktop/menurc/resource-types
    public static final int RT_RCDATA = 0xA;
}
