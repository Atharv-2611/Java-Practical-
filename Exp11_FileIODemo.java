import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Exp11_FileIODemo {
    public static void main(String[] args) {
        File sourceFile = new File("sample.txt");
        File copyFile = new File("sample_copy.txt");

        try {
            // 1. Create File
            if (sourceFile.createNewFile()) {
                System.out.println("1. File created successfully: " + sourceFile.getName());
            } else {
                System.out.println("1. File already exists: " + sourceFile.getName());
            }

            // 2. Write to File
            try (FileWriter fw = new FileWriter(sourceFile)) {
                fw.write("Hello, Java File Handling!\n");
                fw.write("This is Experiment 11 demonstrating File I/O operations.");
            }
            System.out.println("2. Data written successfully.");

            // 3. Append to File
            try (FileWriter aw = new FileWriter(sourceFile, true)) {
                aw.write("\nData appended successfully.");
            }
            System.out.println("3. Data appended successfully.");

            // 4. Read from File using BufferedReader
            System.out.println("\n4. Reading contents of " + sourceFile.getName() + ":");
            try (BufferedReader br = new BufferedReader(new FileReader(sourceFile))) {
                String line;
                while ((line = br.readLine()) != null) {
                    System.out.println("   " + line);
                }
            }

            // 5. File Metadata
            System.out.println("\n5. File Metadata:");
            System.out.println("   Name: " + sourceFile.getName());
            System.out.println("   Path: " + sourceFile.getAbsolutePath());
            System.out.println("   Readable: " + sourceFile.canRead());
            System.out.println("   Writable: " + sourceFile.canWrite());
            System.out.println("   Size: " + sourceFile.length() + " bytes");

            // 6. Byte-stream Copy (FileInputStream & FileOutputStream)
            try (FileInputStream fis = new FileInputStream(sourceFile);
                 FileOutputStream fos = new FileOutputStream(copyFile)) {
                byte[] buffer = new byte[1024];
                int bytesRead;
                while ((bytesRead = fis.read(buffer)) != -1) {
                    fos.write(buffer, 0, bytesRead);
                }
            }
            System.out.println("\n6. File copied to " + copyFile.getName()
                    + " (" + copyFile.length() + " bytes).");

            // 7. Delete copied file
            if (copyFile.delete()) {
                System.out.println("7. Temporary copy file deleted: " + copyFile.getName());
            }

        } catch (IOException e) {
            System.out.println("File I/O Error: " + e.getMessage());
        }
    }
}
