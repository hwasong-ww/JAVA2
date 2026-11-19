package java_261119.optional;

import java.util.Optional;

/**
 * Optional<T> : 값이 있을 수도 있고 없을 수도 있는 상황을 표현하는 컨테이너 클래스
 * "값이 없을 수도 있다"는 것을 타입으로 표현
 * NullPointerExceptin을 방지하기 위해.
 */
public class OptionalTest1 {
    public static void main(String[] args) {
        Optional<String> opt1 = Optional.of("Hello");
        Optional<String> opt2 = Optional.empty();

        System.out.println(opt1.isPresent());   // true
        System.out.println(opt2.isPresent());   // false
        System.out.println(opt2.isEmpty());     // true

        System.out.println(opt1.get());         // Hello
        // System.out.println(opt2.get());      // ❌ NoSuchElementException

        // orElse: 기본값 지정
        System.out.println(opt2.orElse("이름 없음"));   // 이름 없음
        System.out.println(opt1.orElse("이름 없음"));    // Hello

        // orElseGet: 기본값을 람다(Supplier)로 생성
        System.out.println(opt2.orElseGet(() -> "기본-" + System.currentTimeMillis()));

        // orElseThrow: 값이 없으면 예외
        String name = opt1.orElseThrow(() -> new IllegalArgumentException("사용자 없음"));
        System.out.println(name);                        // 홍길동
        opt2.orElseThrow(() -> new IllegalArgumentException("사용자 없음"));  // 예외 발생
    }
}
