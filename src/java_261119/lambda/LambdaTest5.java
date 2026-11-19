package java_261119.lambda;

//메서드 참조 (::)
/**
 형태	                예시	                대응하는 람다식
 클래스::static메서드	    Integer::parseInt	s -> Integer.parseInt(s)
 클래스::인스턴스메서드	String::length	    s -> s.length()
 객체::인스턴스메서드	    System.out::println	x -> System.out.println(x)
 클래스::new	            ArrayList::new	    () -> new ArrayList<>()
 */

import java.util.*;
import java.util.function.*;

public class LambdaTest5 {
    public static void main(String[] args) {
        List<String> names = List.of("kim", "lee", "park");

        // 람다식       →  메서드 참조
        names.forEach(s -> System.out.println(s));
        names.forEach(System.out::println);

        Function<String, Integer> f1 = s -> s.length();
        Function<String, Integer> f2 = String::length;

        Function<String, Integer> p1 = s -> Integer.parseInt(s);
        Function<String, Integer> p2 = Integer::parseInt;

        Supplier<List<String>> l1 = () -> new ArrayList<>();
        Supplier<List<String>> l2 = ArrayList::new;      // 생성자 참조

        System.out.println(f2.apply("Lambda"));  // 6
        System.out.println(p2.apply("123") + 1); // 124
    }
}