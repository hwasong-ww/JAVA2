package test1;

public interface DataTest {
    public static void main(String[] args) {
        //객체 생성후 참조변수에 대입
        Data a= new Data();
        //a가 참조하는 객체의 멤버 변수 사용
        a.i=100;
        //a가 참조하는 객체의 메소드 호출실행
        a.output();

        Data b= new Data();
        b.i=200;
        b.output();
    }
}
