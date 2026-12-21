import java.util.List;
import java.util.Optional;
import java.util.OptionalLong;

public class FindLargerThanNewTry {
    static void main() {
        List<Long> sizes = List.of(120L, 450L, 0L, 900L, 250L);
        long limit=500;

        OptionalLong result=findFirst(sizes,limit);

        if(result.isPresent()){
            System.out.println("Prvni nalezeny prvek vetsi nez "+limit+" je "+result.getAsLong());
        } else if (result.isEmpty()) {
            System.out.println("nebyl nalezen zadny prvek vetsi nez "+limit);
        }

    }
    public static OptionalLong findFirst(List<Long> sizes,long limit){
        OptionalLong result=sizes.stream()
                .mapToLong(Long::longValue)
                .filter(s->s>limit)
                .findFirst();

        return result;
    }
}
