package test2;

public class ApiTest1 {
    public static void main(String[] args) {
        String s =new String();// 문자열을 만드는 클래스
        //Math m =new Math(); //굳이 객체가 필요없음

        //Math클래스에 대한 결과 값 활용
        System.out.println(Math.abs(-1)); //절대값
        System.out.println(Math.pow(2,6));// 제곱
        System.out.println(Math.round(1.5));//반올림
        System.out.println(Math.ceil(-1.5));//올림
        System.out.println(Math.floor(1.5));//내림
        System.out.println(Math.random());//
        System.out.println(Math.sqrt(9));//제곱근
    }
}
