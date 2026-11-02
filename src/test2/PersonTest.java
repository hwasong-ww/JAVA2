package test2;

import java.util.Scanner;

public class PersonTest {
    public static void main(String[] args) {
                /*
        Person a= new Person();
        Person b=new Person(1,"철수");;
        Person c= new Person(2,"길동","010-1111-1111",
                "동작구 상도동 ","A");
        */

        Scanner scanner = new Scanner(System.in);
        int num;
        String name,phone,address,bloodType;
        System.out.println("회원 번호 :");
        num = scanner.nextInt();
        scanner.nextLine();
        //해결방법:입력버퍼 비우기 반드시 버퍼에 무언가 있을때 사용
        //아니면 맨 밑줄로 내려서 다음 입력부분을 없애기=>지금 현상황은 고칠곳이 있으니 이정도로 넘어가자
        System.out.println("이름: ");
        name = scanner.nextLine() ;
        //next:공백문자 전까지, nextLine은 엔터전까지
        //이름을 입력받으면 넘어감, 버퍼에 엔터키가 남아있어서 그럼
        System.out.println("전화번호: ");
        phone = scanner.nextLine();
        System.out.println("주소:  ");
        address=scanner.nextLine();
        System.out.println("혈액형: ");
        bloodType = scanner.nextLine();

        Person p = new Person(num,name,phone,address,bloodType);
        System.out.println(p);//참조변수만 들어있음 그 객체의 toString을 호출


    }






}
