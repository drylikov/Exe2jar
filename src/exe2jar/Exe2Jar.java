package exe2jar;

import core.paterns.HideVersion;
import core.paterns.EncryptedVersion;
import core.paterns.VanillaVersion;
import core.paterns.x64;
import core.paterns.x32;
import core.extractor.*;
import core.pefile.*;
import core.stream.Writer;
import core.signature.*;
import java.util.ArrayList;

public class Exe2Jar {

    static PE executable;
    static LicenceInfo info;
    static Unpacker unpack;

    // Checkers
    static CommunCheck jar2exePaterns;
    static CommunCheck jar2exeVariants;

    // List of patterns
    static ArrayList<CommunPatern> paternList;
    // List of variants
    static ArrayList<CommunPatern> variantList;

    /**
     * Program entry point
     *
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        System.out.println("Exe2Jar 0.1 by r0da\r\n");

        interpretCommands(args);
    }

    /**
     * Initialize signatures
     */
    public static void initSignatures() {

        paternList = new ArrayList<>();
        variantList = new ArrayList<>();

        paternList.add(new x32());
        paternList.add(new x64());

        variantList.add(new EncryptedVersion());
        variantList.add(new HideVersion());
        variantList.add(new VanillaVersion());

        jar2exePaterns = new CommunCheck(paternList, "Result           : jar2exe ");
        jar2exeVariants = new CommunCheck(variantList, "Type             : ");
    }

    /**
     * Verify signatures
     */
    public static void checkingSignatures() {

        initSignatures();

        if (!jar2exePaterns.invoke(executable)) {
            System.out.println("This is not a jar2exe executable");
            executable.reader.Dispose();
            System.exit(1);
        }

        if (!jar2exeVariants.invoke(executable)) {
            System.out.println("Unknown variant");
            executable.reader.Dispose();
            System.exit(1);
        }
    }

    /**
     * Extract the JAR file from the executable
     *
     * @param file input executable path
     * @param output output JAR path
     */
    public static void getJarFile(String file, String output) {

        executable = new PE(file);

        checkingSignatures();

        info = new LicenceInfo(executable);

        unpack = new Unpacker(executable, info);

        System.out.println("Supported        : " + unpack.supported());

        if (!unpack.supported()) {
            System.out.println("\r\nThis variant is not supported");
            executable.reader.Dispose();
            System.exit(1);
        }

        byte[] jarFile = unpack.getJarFileFromResource();

        Writer writer = new Writer(output);

        // Write the extracted JAR file
        writer.writeBytes(jarFile);

        double size = jarFile.length;
        String unit = "bytes";

        if (size >= 1_000_000) {
            size /= 1_000_000;
            unit = "MB";
            System.out.printf("\r\nFile successfully extracted (about %.2f %s)%n", size, unit);
        } else if (size >= 1_000) {
            size /= 1_000;
            unit = "KB";
            System.out.printf("\r\nFile successfully extracted (about %.2f %s)%n", size, unit);
        } else {
            System.out.printf("\r\nFile successfully extracted (%d %s)%n", jarFile.length, unit);
        }

        writer.Dispose();

        executable.reader.Dispose();
    }

    /**
     * Display information about the executable
     *
     * @param path input executable path
     */
    public static void getInfo(String path) {

        executable = new PE(path);

        checkingSignatures();

        info = new LicenceInfo(executable);

        unpack = new Unpacker(executable, info);

        System.out.println("Supported        : " + unpack.supported());
        System.out.println("Machine ID       : " + info.getMachineId());
        System.out.println("Creation Date    : " + info.getCreationDate());
        System.out.println("Expiration Date  : " + info.getExpirationDate());
        System.out.println("Main Class       : " + info.getMainClass());
        System.out.println("JRE Version      : " + info.getJreVersion());
        System.out.println("Checked MD5      : " + info.getMD5Check());

        executable.reader.Dispose();
    }

    /**
     * Parse and execute command-line arguments
     *
     * @param args command-line arguments
     */
    public static void interpretCommands(String[] args) {

        if (args.length < 1) {
            printInfo();
            System.exit(0);
        }

        if (args[0].toLowerCase().equals("-h")) {
            printInfo();
        } else if (args.length == 2 && args[0].toLowerCase().equals("-i")) {
            getInfo(args[1]);
        } else if (args.length == 3 && args[0].toLowerCase().equals("-u")) {
            getJarFile(args[2], args[1]);
        } else {
            System.out.println("Invalid arguments");
            System.exit(1);
        }

        System.exit(0);
    }

    /**
     * Print usage instructions
     */
    public static void printInfo() {
        System.out.println("Usage : java -jar Exe2Jar.jar <option> <file>");
        System.out.println("        -h                     : Show usage");
        System.out.println("        -i <file>              : Show information about the executable");
        System.out.println("        -u <outputFile> <file> : Unpack the jar file from the executable");
    }
}
