import java.util.Optional;

public class ConvertFileName {
    static void main() {
        String fileName=null;
        Optional<String> result=convertFilename(fileName);
        System.out.println(result);

    }
    public static Optional<String> convertFilename(String fileName){

        return Optional.ofNullable(fileName);
    }
}
