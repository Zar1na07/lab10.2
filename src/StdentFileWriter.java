import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class StdentFileWriter {
    public static void main(String[] args) {

        File file = new File("students.txt");
        try (FileWriter note = new FileWriter(file)) {
            note.write("Ali Karimov 3.85 ComputerScience\n");
            note.write("Zarina 3.70 Business\n");
            note.write("Muslima 3.90 Engineering\n");
            note.write("Sitora 3.60 Medicine\n");
            note.write("Xusnora 3.75 IT\n");

        } catch (IOException e) {
            System.out.println("Error writing file.");
        }
    }
}
