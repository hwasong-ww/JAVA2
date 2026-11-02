package test1;
//학생 1명 에 대한 정보
public class Student {
    //속성
    String name;
    int kor;
    int eng;
    int mat;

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
        double A = (this.kor+eng+mat)/3;
        return A;
    }
    //평균 점수에 따라 등급 출력
    public char getGrade(int A){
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

    }
}
