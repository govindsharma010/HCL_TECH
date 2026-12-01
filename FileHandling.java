
import java.io.File;
import java.io.IOException;

public class FileHandling {
    public static void main(String[] args) {

        // Create a File object
        File file = new File("C:\\Users\\Asus\\.vscode\\HCL_Tech\\student.txt");

        try {
            // Check whether the file exists
            if (file.exists()) {
                System.out.println("File already exists.");
            } 
            else {
                // Create a new file
                if (file.createNewFile()) {
                    System.out.println("File created successfully.");
                } else {
                    System.out.println("File could not be created.");
                }
            }

        } catch (IOException e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
    }
}
