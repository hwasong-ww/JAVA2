package java_261119.lambda;

/**
 람다식(Lambda Expression)은 메서드를 하나의 식으로 간단하게 표현한 것.
 동작 자체를 값처럼 변수에 담거나 메서드 인자로 전달할 수 있게 해 준다.

 1. 기본 개념
 핵심 문법 :  (매개변수) -> { 실행문 }

 -------------------------------------------------------------------------------
 형태	            예시	설명
 매개변수 없음	    () -> System.out.println("Hi")	        괄호 생략 불가
 매개변수 1개	    x -> x * 2	                            괄호 생략 가능
 매개변수 2개 이상	(a, b) -> a + b	                        괄호 필수
 실행문 여러 줄	    (a, b) -> { int s = a + b; return s; }	중괄호와 return 필요
 실행문 한 줄	    (a, b) -> a + b	                        중괄호와 return 생략 가능
 -------------------------------------------------------------------------------
 람다식은 추상 메서드가 딱 하나인 인터페이스(함수형 인터페이스)의 구현체로만 쓸 수 있다.
 람다식은 "그 하나뿐인 추상 메서드의 몸체"

 */

public class LambdaTest1 {
    public static void main(String[] args) {
        // 익명 클래스 방식 (Java 7 이전)
        // Rannable은 run() 메소드 하나만 가진 인터페이스. 쓰레드 구현 시 사용
        Runnable r1 = new Runnable() {
            @Override
            public void run() {
                System.out.println("익명 클래스 실행");
            }
        };

        // 람다식 방식
        Runnable r2 = () -> System.out.println("람다식 실행");

        r1.run();   // 익명 클래스 실행
        r2.run();   // 람다식 실행
    }

}
