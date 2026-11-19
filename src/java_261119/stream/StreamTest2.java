package java_261119.stream;

import java.util.*;
import java.util.stream.*;

//중간 연산 (걸러내기, 변환, 정렬)
public class StreamTest2 {
    public static void main(String[] args) {
        List<String> fruits = List.of("banana", "apple", "cherry", "apple", "date", "fig", "grape");

        // filter: 조건에 맞는 것만 (Predicate)
        System.out.println(fruits.stream().filter(f -> f.length() > 4).toList());
        // [banana, apple, cherry, apple, grape]

        // distinct: 중복 제거
        System.out.println(fruits.stream().distinct().toList());
        // [banana, apple, cherry, date, fig, grape]

        // sorted: 정렬 (기본 오름차순)
        System.out.println(fruits.stream().distinct().sorted().toList());
        // [apple, banana, cherry, date, fig, grape]

        // sorted(Comparator): 길이순 정렬
        System.out.println(fruits.stream().distinct()
                .sorted(Comparator.comparing(String::length)).toList());
        // [fig, date, apple, grape, banana, cherry]

        // map: 변환 (Function)
        System.out.println(fruits.stream().map(String::toUpperCase).toList());
        // [BANANA, APPLE, CHERRY, APPLE, DATE, FIG, GRAPE]

        // limit / skip: 개수 자르기
        System.out.println(fruits.stream().skip(2).limit(3).toList());
        // [cherry, apple, date]

        // 연결해서 사용
        List<String> result = fruits.stream()
                .filter(f -> f.length() > 4)   // banana, apple, cherry, apple, grape
                .distinct()                    // banana, apple, cherry, grape
                .sorted()                      // apple, banana, cherry, grape
                .map(String::toUpperCase)      // APPLE, BANANA, CHERRY, GRAPE
                .limit(3)                      // APPLE, BANANA, CHERRY
                .toList();
        System.out.println(result);            // [APPLE, BANANA, CHERRY]
    }
}