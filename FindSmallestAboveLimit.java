import java.util.List;
import java.util.OptionalLong;

public class FindSmallestAboveLimit {
    public static void main(String[] args) {
        List<Long> sizes = List.of(120L, 450L, 80L, 900L, 250L,205L,225L,640L);
        long line=200;

        OptionalLong result=findSmallestAboveLimit(sizes,line);
         if(result.isPresent()){
             System.out.println("Nejmensi velikost souboru ktera je vetsi nez dadana hranice je: "+result.getAsLong());
         }else{
             System.out.println("Zadny soubor neni vetsi nez zadana hranice.");
         }
    }
    public static OptionalLong findSmallestAboveLimit(List<Long> sizes,long line){
        return sizes.stream()
                .filter(n->n>line)
                .mapToLong(Long::longValue)
                .min();
    }
}
