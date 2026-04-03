import java.io.PrintWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Date;

public class FileLogger {
    public static void writeLog(String filename, String message) {
        PrintWriter writer = null;
        try {
            writer = new PrintWriter(new FileWriter(filename, true)); // true = append mode
            writer.println(new Date() + " - " + message);
            throw new RuntimeException("Simulated write error");

        } catch (IOException e) {
            System.out.println("IO Error: " + e.getMessage());

        } finally {
            if (writer!= null) {
                writer.close();
            }
            System.out.println("Logger closed");
        }

       //finally is important because it will run no matter what
    }

    public static void main(String[] args) {
        try {
            writeLog("log.txt", "This is a test log message");
        } catch (RuntimeException e) {
            System.out.println("Caught error: " + e.getMessage());
        }
    }
}
