import java.io.FileWriter;
import java.io.IOException;
public class test {
    public static void main(String[] args) {
        try (FileWriter writer = new FileWriter("Coba1.txt")){
            writer.write("245314003");
            writer.write("\nMichael Angelo");
        } catch (Exception e) {
            e.printStackTrace();
            // TODO: handle exception
        }
    }
}
