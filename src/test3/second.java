package test3;

public class second extends  First{
    double b;
    public second(){
        b=1.2;
        //super()가 들어있음
        System.out.println("second 생성");
    }
    //상속받은 메소드의 오버라이딩
    //상속받은 기능을 현재 클래스에 맞게 재정의
    //접근제어, 리턴타입, 이름, 매개변수까지 동일
    //접근 제어자는 더 개방적으로 변경가능
    @Override
    public  void output(){//오버라이딩을 하고 있다고 표시하는 법 @사용
        super.output(); //이거 하면 fIRST에서 상속받아 사용가능함
        //그래서 출력문에  a= 하고 나옴
        System.out.println("a(s)= "+a);
        System.out.println("b(s)= "+b);
    }

}
