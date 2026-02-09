import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class ReadFile1 {
    public static void main(String[] args) {
        try (BufferedReader reader = new BufferedReader(new FileReader("Coba1.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);  // tampilkan isi baris di console
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
