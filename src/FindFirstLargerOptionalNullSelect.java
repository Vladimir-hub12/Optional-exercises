import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class FindFirstLargerOptionalNullSelect {
    static void main() {
        List<Long> sizes = new ArrayList<>();
        sizes.add(120L);
        sizes.add(null);
        sizes.add(450L);
        sizes.add(900L);
        sizes.add(null);
        sizes.add(700L);

        Optional<Long> result=findFirstLarger(sizes);
        System.out.println(result.get());
    }
    public static Optional<Long> findFirstLarger(List<Long> sizes){
        return sizes.stream()
                .filter(s->s!=null)
                .filter(s->s>500)
                .findFirst();
    }
}
