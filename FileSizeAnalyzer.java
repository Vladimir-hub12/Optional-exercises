import java.util.List;
import java.util.OptionalDouble;
import java.util.OptionalLong;

public class FileSizeAnalyzer {
    public static void main(String[] args) {
        List<Long> sizes = List.of(120L, 450L, 80L, 900L, 250L,205L,225L,640L);
        long limit=200;

        OptionalLong largeLimit=findLargestAboveLimit(sizes,limit);
        OptionalDouble calcAve=calculateAverageAboveLimit(sizes,limit);

        if(largeLimit.isPresent()){
            System.out.println("Nejvetsi soubor nad uvedeny limit ma velikost: "+largeLimit.getAsLong());
        }else{
            System.out.println("Zadny soubor neni vetsi nez zadany limit.");
        }

        if(calcAve.isPresent()){
            System.out.println("Prumerna velikost souboru je: "+calcAve.getAsDouble());
        }else{
            System.out.println("Zadny soubor neni vetsi nez zadany limit.");
        }

    }
    public static OptionalLong findLargestAboveLimit(List<Long> sizes, long limit){
        return sizes.stream()
                .filter(n->n>limit)
                .mapToLong(Long::longValue)
                .max();
    }

    public static OptionalDouble calculateAverageAboveLimit(List<Long> sizes,long limit){
        return sizes.stream()
                .filter(n->n>limit)
                .mapToLong(n->n)
                .average();

    }
}
