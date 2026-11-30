import java.io.FileWriter;
import java.io.File;
import java.io.IOException;
public class filehandling {
    public static void main(String[] args) throws IOException {
        FileWriter myFile = new FileWriter("abc.txt");
        myFile.write("My name is Fatima.");
        myFile.close();
    }
}
