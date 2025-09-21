import java.util.List;
import java.util.stream.Stream;

public class stream {
    public static void main(String[] args) {
        List<String> strings = List.of("I", "am", "a", "list", "of", "Strings");
//获取stream流
        Stream<String> stream = strings.stream();
//调用中间方法
        Stream<String> limit = stream.limit(4);
//最后我们打印结果
        System.out.println("limit = " + limit);
    }
}
