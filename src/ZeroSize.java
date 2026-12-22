import java.util.List;
import java.util.Optional;
import java.util.OptionalLong;

public class ZeroSize {
    static void main() {
        List<Long> sizes = List.of(120L, 450L, 0L, 900L, 250L);

        Optional<Long> result=findFirstZeroSize(sizes);

        if(result.isPresent()){
            System.out.println("Nalezen soubor s velikosti nula");
        }else{
            System.out.println("Zadny soubor nema velikost nula");
        }
    }
    public static Optional<Long> findFirstZeroSize(List<Long> sizes){
         OptionalLong result=sizes.stream()
                 .mapToLong(Long::longValue)
                 .filter(s->s==0)
                 .findFirst();

         if(result.isPresent()){
             return Optional.of(result.getAsLong());
         }else{
             return Optional.empty();
         }
    }
}
