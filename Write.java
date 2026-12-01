
import java.io.FileWriter;
import java.io.IOException;

public class Write {
    public static void main(String[] args) {

        String path = "C:\\Users\\Asus\\.vscode\\HCL_Tech\\message.txt";

        try {
            // Write content into the file
            FileWriter fw = new FileWriter(path);

            fw.write("Welcome to File Handling");

            // Append additional content
            fw.append(" Stored in another folder");

            // Close the writer
            fw.close();

            System.out.println("Data written successfully!");

        } catch (IOException e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
    }
}

