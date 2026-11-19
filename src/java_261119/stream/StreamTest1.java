package java_261119.stream;

import java.util.*;
import java.util.stream.*;

/**
 * Stream : 컬렉션이나 배열 같은 데이터의 흐름을 받아서 람다식으로 연속 처리(필터링·변환·집계)하는 API
 * java.util.stream 패키지에 있으며, 파일 입출력용 InputStream/OutputStream과는 전혀 다른 개념.
 */

public class StreamTest1 {
    public static void main(String[] args) {
        // 컬렉션에서
        List<String> list = List.of("a", "b", "c");
        Stream<String> s1 = list.stream();

        // 값을 직접 나열
        Stream<String> s2 = Stream.of("가", "나", "다");

        // 숫자 범위 (기본형 스트림)
        IntStream s3 = IntStream.range(1, 5);        // 1, 2, 3, 4
        s3.forEach(n -> System.out.print(n + " "));  // 1 2 3 4 5

        //사용 예
        List<Integer> nums = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        // 짝수만 골라서(filter) → 제곱하고(map) → 리스트로 모으기(collect)
        List<Integer> result = nums.stream()
                .filter(n -> n % 2 == 0)       // Predicate
                .map(n -> n * n)               // Function
                .collect(Collectors.toList());
        System.out.println(result);            // [4, 16, 36, 64, 100]

        // 합계
        int sum = nums.stream()
                .filter(n -> n > 5)
                .mapToInt(n -> n)
                .sum();
        System.out.println(sum);               // 40  (6+7+8+9+10)


    }
}