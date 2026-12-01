
import java.io.File;

public class Path {
    public static void main(String[] args) {

        // Create File object
        File file = new File("C:\\Users\\Asus\\.vscode\\HCL_Tech\\info.txt");

        // Display file details
        System.out.println("File Name: " + file.getName());

        System.out.println("File Path: " + file.getPath());

        System.out.println("Absolute Path: " + file.getAbsolutePath());
    }
}

