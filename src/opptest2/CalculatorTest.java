package opptest2;

import ooptest.Calculator; //계산식의 메소드를 불러와서 사용

public class CalculatorTest {
    public static void main(String[] args) {
        //Calculator c =new Calculator();
        int res = Calculator.sum(100,200);
        System.out.println("더하기= "+res);

        //사각현의 면적 구하기
        res = Calculator.toRectArea(10,5);
        System.out.println("사각형 면적= "+res);

        //원의 면적 구하기 (반지름 전달하여 면적 구하기)
        double d= Calculator.getCircleArea(5);
        System.out.println("원의 면적=  "+d);
    }

}
