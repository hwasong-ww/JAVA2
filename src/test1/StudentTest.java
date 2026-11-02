package test1;

public class StudentTest {
    public static void main(String[] args) {
        Student s1=new Student();
        Student s2=new Student();

        //Student 객체
        //s1.name ="홍길동";
        s1.setName("길동이");
        //s1.getkor=75;
        //s1.eng=80;
        //s1.mat=90;
       // s1.output();
        System.out.println("합계" +s1.getTotal());
        System.out.println("평균" +s1.getAverage());

        //Student 객체
       // s2.name="김철수";
       // s2.kor=99;
        //s2.eng=50;
        //s2.mat=40;
        //s2.output();
        System.out.println("합계"+ s2.getTotal());
        System.out.println("평균" +s2.getAverage()); //평균을 내고 소수점 뒷자리가
        System.out.println("\n");


        //Student 객체
        Student s3=s2;

        int total= s1.getTotal();
        double avg = s1. getAverage();
        int ch = s1.getGrade(); //평균 점수에 따라 등급 출력
        System.out.println(ch);

        Student s4=new Student("이영희", 80,75,66);
        s4.output();

        Student s5= new Student("최민수");
        s5.output();

        Student s6= new Student(100,90,50);
        s6.output();


    }
}
