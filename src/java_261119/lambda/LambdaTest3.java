package java_261119.lambda;

import java.util.*;
import java.util.stream.*;

public class LambdaTest3 {
    public static void main(String[] args) {
        List<Integer> nums = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        System.out.println(nums.getClass().getName());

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