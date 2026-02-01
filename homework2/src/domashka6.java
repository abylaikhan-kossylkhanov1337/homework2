import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
//Добавление ненужных настроек или конфигураций
public class Main {

    public static void main(String[] args) throws IOException {
        FileReader fileReader = new FileReader();
        String content = fileReader.readFile("test.txt");
        System.out.println(content);
    }
}
class FileReader {

    public String readFile(String filePath) throws IOException {
        return Files.readString(Path.of(filePath));
    }
}
