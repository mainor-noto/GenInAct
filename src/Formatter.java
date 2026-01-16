public interface Formatter <T>{
    String format(T Value);

    default void print(T value){
        System.out.println(format(value));

    }
}
