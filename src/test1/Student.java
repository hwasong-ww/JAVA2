package test1;
//학생 1명 에 대한 정보
public class Student {
    //속성
    private String name;
    private int kor;
    private int eng;
    private int mat;

    //기본 생성자_()안에 아무것도 없음
    public Student(){
        name =null;
        kor= eng=mat=0;

    }
    // 아래 생성자를 쓰려면 이 생성자가 필요해 왜냐면
    //java는 생성자를 하나도 작성하지 않았을때만 기본 생성자를 자동으로 만들어줌
    // 이코드에 new Student가 있기 때문이야



    // 매개변수가 있는 생성자_ 오버로딩
    public  Student(String n,int k,int e,int m){
        name=n;
        kor=k;
        eng=e;
        mat=m;

    }

    //이름만 받는 생성자 s5
    public Student (String n){
        this(n,0,0,0);
    }

    //점수만 받는 생성자
    public Student(int k,int e,int m){
        this("이름 없음",k,e,m); //같은 클래스 안에 다른 생성자를 호출
    }


    //무언가를 내어 놓을 것은()안에 있은것
    //기능
    public void output(){
        System.out.println("name"+name+"\n"
        +"국어"+kor+"\t"+"영어"+eng+"\t"+"수학"+mat);
    }

    //총점구하기
    //접근제어 리턴타입 메소드이름(매개변수 -parameter목록)
    public int getTotal(){
        int t =this.kor+eng+mat;
        return t; //t는 사라지지만 값은 저장됨
    }

    //평균 구하는 함수
    public  double getAverage(){
        double A = getTotal()/3.0;
        return A;
    }
    //평균 점수에 따라 등급 출력
    public char getGrade(){
        double A = getAverage();
        char c='F';
        if (A>=90)
            c='A';
        else if (A>=80)
            c='B';
        else if (A>=70)
            c='C';
        else if (A>=60)
            c='D';
        return c;

    }//getGrade close
    public  String getName(){
        return this. name;
    }
    //이름을 수정하는 메소드
    public  void  setName(String n){
        name=n;
    }

   /* public void int getKor(int k){
        //잘못된 값음 디팬스 해주는 느낌
        if (k<0||k>100)
            this.kor=0;
        else
            this.kor=k;
    }

    */





}//claas close
