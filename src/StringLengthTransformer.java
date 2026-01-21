import java.util.Objects;

public class StringLengthTransformer implements Transformer<String, Integer> {

    @Override
    public Integer transform(String input) {
        return Objects.requireNonNullElse(input,"").length();

    }


}
