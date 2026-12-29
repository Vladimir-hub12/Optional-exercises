import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class FindFirsByLimit {
    static void main() {
        List<Long> sizes = new ArrayList<>();
        sizes.add(120L);
        sizes.add(null);
        sizes.add(450L);
        sizes.add(900L);
        sizes.add(700L);

        long limit=500;
        Optional<Long> result=byLimit(sizes,limit);
        if(result.isPresent()){
            System.out.println(result.get());
        }
    }
    public static Optional<Long> byLimit(List<Long> sizes,long limit){
        return sizes.stream()
                .filter(s->s!=null)
                .filter(s->s>limit)
                .findFirst();
    }
}
