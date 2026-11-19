package java_261119.lambda;

import java.util.ArrayList;
import java.util.List;

/**
표준 함수형 인터페이스 (java.util.function)
매번 인터페이스를 직접 만들 필요 없이 Java가 자주 쓰는 형태를 미리 제공.

인터페이스	        메서드	    입력 → 출력	용도
Runnable	        run()	    없음 → 없음	단순 실행
Supplier<T>	        get()	    없음 → T	    값 공급
Consumer<T>	        accept(T)	T → 없음	    값 소비 (출력 등)
Function<T, R>	    apply(T)	T → R	    값 변환
Predicate<T>	    test(T)	    T → boolean	조건 검사
BinaryOperator<T>	apply(T, T)	T, T → T	같은 타입 2개 연산
*/

public class LambdaTest4 {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>(List.of("홍길동", "이순신", "강감찬", "김유신", "을지문덕"));

        // 반복: forEach(Consumer)
        names.forEach(name -> System.out.println(name));

        // 정렬: sort(Comparator) — 이름 길이 오름차순
        names.sort((a, b) -> a.length() - b.length());
        System.out.println(names);   // [홍길동, 이순신, 강감찬, 김유신, 을지문덕]

        // 정렬: 가나다 역순
        names.sort((a, b) -> b.compareTo(a));
        System.out.println(names);   // [홍길동, 이순신, 을지문덕, 김유신, 강감찬]

        // 조건 삭제: removeIf(Predicate) — "김"으로 시작하는 이름 제거
        names.removeIf(name -> name.startsWith("김"));
        System.out.println(names);   // [홍길동, 이순신, 을지문덕, 강감찬]
    }
}
