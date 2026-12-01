import java.util.OptionalLong;

public class OptLong {
    public static void main(String[] args) {
        OptionalLong biggestFile = OptionalLong.empty();

        long result= biggestFile.orElse(-1);

        System.out.println(result);
    }
}
