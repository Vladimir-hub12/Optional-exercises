import java.util.Optional;
import java.util.List;

public class FindFirstPdf {
    static void main() {
        List<String> files = List.of("foto.jpg", "dokument.pdf", "video.mp4");

        Optional<String> result=findFirstPdf(files);

        if(result.isPresent()){
            System.out.println("Prvni nalezeny .pdf soubor je: "+result.get());
        }else{
            System.out.println("Nebyl nalezen zadny .pdf soubor.");
        }

    }
    public static Optional<String> findFirstPdf(List<String> files){
        return files.stream()
                .filter(f->f.toLowerCase().endsWith(".pdf"))
                .findFirst();
    }
}
