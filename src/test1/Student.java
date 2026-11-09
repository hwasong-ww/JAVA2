package test1;
//학생 1명에 대한 정보
public class Student {
    //속성
    //접근제어자 : public > protected > (default) > private
    private String name;
    private int kor;
    private int eng;
    private int mat;

    //생성자 - 객체가 메모리에 생성될 때 제일 먼저 실행되는 메소드
    //접근제어자는 일반적으로 public
    //리턴타입을 명시하지 않는다.
    //매개변수를 다르게 해서 여러개 정의할수 있다.
    //이름은 클래스 이름과 같다.
    //생성자를 하나도 정의하지 않으면 기본생성자 자동으로 만들어진다.

    //기본 생성자 (매개 변수가 없는 생성자)
    public Student() {
    }

    //매개변수가 있는 생성자. Overloading
    public Student(String n, int k, int e, int m) {
        name = n;
        kor = k;
        eng = e;
        mat = m;
    }

    public Student(String n) {
        name = n;
    }

    public Student(int k, int e, int m) {
        name = "";
        kor = k;
        eng = e;
        mat = m;
    }

    //기능
    public void output() {
        System.out.println("이름:" + this.name
                + " 국어:" + kor + " 영어:" + eng + "수학:" + mat);
    }

    //총점 구하기
    //접근제어  리턴타입  메소드이름 (매개변수-parameter목록)
    public int getTotal() {
        int t = this.kor + eng + mat;
        return t;
    }

    //평균 구하기
    public double getAverage() {
        double a = this.getTotal() / 3.0;
        return a;
    }

    //등급 구하기
    public char getGrade() {
        double a = getAverage();
        char c = 'F';
        if (a >= 90)
            c = 'A';
        else if (a >= 80)
            c = 'B';
        else if (a >= 70)
            c = 'C';
        else if (a >= 60)
            c = 'D';
        return c;
    } //getGrade()

    public String getName() {
        return this.name;
    }

    public void setName(String n) {
        name = n;
    }
    //멤버변수의 값을 읽어서 리턴해주는 메소드
    public int getKor() {
        return this.kor;
    }

    //멤버변수의 값을 수정해주는 메소드
    public void setKor(int k) {
        if (k < 0 || k > 100)
            this.kor = 0;
        else
            this.kor = k;
    }

    //오버라이딩- 오른쪽 클릭->생성에서 자동생성
    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", kor=" + kor +
                ", eng=" + eng +
                ", mat=" + mat +
                '}';
    }
} //class
