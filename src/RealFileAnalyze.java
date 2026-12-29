import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.OptionalLong;

public class RealFileAnalyze {
    static void main() {
        Path path=Path.of("data/test.txt");
        OptionalLong result=getFileSize(path);
        if(result.isPresent()){
            System.out.println(result.getAsLong()+" B");
        }

    }
    public static OptionalLong getFileSize(Path path){
        if(Files.exists(path)&&Files.isRegularFile(path)){
            try{
                return OptionalLong.of(Files.size(path));

            } catch (IOException e) {
                return OptionalLong.empty();
            }
        }
        return OptionalLong.empty();
    }
}
