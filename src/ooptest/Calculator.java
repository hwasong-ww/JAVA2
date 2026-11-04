package ooptest;

//
public class Calculator {
    //정수 2개를 전달 받아 합계를 구하는 메소드
    //접근제어자 리턴타입 변수명(파라미터)
    //public static final 자료형 변수면 = 값
    //초기화 이후 변경되지 않는 고정적인 값
    public static final double PI = 3.14;

    public static int sum(int a, int b){
        int c=a+b;
        return c;
    }

    public static int toRectArea(int a, int b){
        int c = a*b;
        return c;

    }

    public static double getCircleArea(double r){
        double c = r*r*PI;
        return c;
    }
}
