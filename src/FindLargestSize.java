import java.util.List;
import java.util.OptionalLong;

public class FindLargestSize {
    public static void main(String[] args) {
        List<Long> sizes = List.of(120L, 450L, 80L, 900L, 250L);

        OptionalLong result=findLaregestSize(sizes);

        if(result.isPresent()){
            long size=result.getAsLong();
            System.out.println(size);
        }else{
            System.out.println("Zadny soubor nenalezen");
        }
    }
    public static OptionalLong findLaregestSize(List<Long> sizes){

        return sizes.stream()
                .mapToLong(n->n)
                .max();
    }
}
