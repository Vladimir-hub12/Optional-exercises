import java.util.List;
import java.util.OptionalLong;

public class LargerThan {
    public static void main(String[] args) {
        List<Long> sizes = List.of(120L, 450L, 80L, 900L, 250L);

        OptionalLong result=findfirstLargeFile(sizes);
        if(result.isPresent()){
            long size= result.getAsLong();
            System.out.println(size);
        }else{
            System.out.println("Zadny soubor neni vetsi nez 300.");
        }

    }
    public static OptionalLong findfirstLargeFile(List<Long> sizes){
         return sizes.stream()
                 .mapToLong(n->n)
                 .filter(n->n>300)
                 .findFirst();
    }
}
