package java_261119.lambda;

//직접 함수형 인터페이스 만들기
//같은 Calculator 타입에 서로 다른 동작을 담을 수 있다.
//매개변수 타입(int)을 쓰지 않아도 인터페이스 선언에서 타입을 추론
//@FunctionalInterface가 붙은 인터페이스에 추상 메서드를 하나 더 추가하면 컴파일 에러
@FunctionalInterface          // 추상 메서드가 1개인지 컴파일러가 검사
interface Calculator {
    int calc(int a, int b);
}

public class LambdaTest2 {
    public static void main(String[] args) {
        Calculator add = (a, b) -> a + b;
        Calculator sub = (a, b) -> a - b;
        Calculator mul = (a, b) -> a * b;
        Calculator max = (a, b) -> {
            if (a > b) return a;
            else return b;
        };

        System.out.println(add.calc(10, 3));  // 13
        System.out.println(sub.calc(10, 3));  // 7
        System.out.println(mul.calc(10, 3));  // 30
        System.out.println(max.calc(10, 3));  // 10
    }
}
