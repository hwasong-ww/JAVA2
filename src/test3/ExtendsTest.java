package test3;

public class ExtendsTest {
    public static void main(String[] args) {
        second ob1= new second();
        ob1.output();
       third ob2= new third();
       ob2.output();
       First ob3= new second(); //참조변수가 First인 second타입
        //둘이 상속 관계이므로 가능 하다.
       ob3.output ();
       second ob4= (second)  ob3;


        //(객체의 참조/instanceof: 왼쪽이 오른쪽 타입의 객체냐 물어보는것)
        System.out.println(ob1 instanceof second);
        //System.out.println(ob2 instanceof second);//에러가 남, 상속관계 전혀 아님, 변수 부터 아님
        System.out.println(ob3 instanceof second);
        System.out.println(ob3 instanceof third);//에러가 아님
        System.out.println(ob1 instanceof First);//First가 부모라 가능
    }
}
