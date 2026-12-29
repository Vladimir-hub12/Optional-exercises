import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class NullPositionCheck {
    static void main() {
        List<Long> sizes = new ArrayList<>();
        sizes.add(120L);
        sizes.add(null);
        sizes.add(450L);
        sizes.add(900L);
        sizes.add(null);
        sizes.add(700L);

        List<Optional<Long>> result=nullPositionCheck(sizes);
        System.out.println(result);
    }
    public static List<Optional<Long>> nullPositionCheck(List<Long> sizes){
        return sizes.stream()
                .map(s->Optional.ofNullable(s))
                .toList();
    }
}
