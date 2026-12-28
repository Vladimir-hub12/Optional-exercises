import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ConvertFileNameList {
    static void main() {
        List<String> files = new ArrayList<>();
        files.add("foto.jpg");
        files.add(null);
        files.add("dokument.pdf");
        files.add(null);
        files.add("video.mp4");

        List<Optional<String>> result=convertFilenameList(files);
        result.stream()
                .map(n-> {
                    if(n.isPresent()){
                       return n.get();
                    }
                    return n.orElse("Nazev souboru chybi.");
                })
                .forEach(System.out::println);
    }
    public  static List<Optional<String>> convertFilenameList(List<String> files){
        return files.stream()
                .map(f-> {
                    return Optional.ofNullable(f);
                })
                .toList();
    }
}
