package test3;

import test1.Student;

import java.util.ArrayList;
import java.util.Scanner;

public class ArrayListTest3 {
    public static void main(String[] args) {
        ArrayList<Student> list =new ArrayList<>();//자료형을 주의 할 것

        list.add(new Student("김",11,22,33));
        list.add(new Student("이",33,44,55));
        list.add(new Student("박",55,44,22));

        //상속을 이용해야 함, 거기서 준 메서드를 수정해서 만들어 놔야함
        //통으로 list를 가져오려면 Student에 있는 toString을 이용해야함
        System.out.println(list);
        System.out.println(list.get(0));
        //toString이 없으면test1.Student@76fb509a이렇게 나옴->
        // Student에 새로 toString을 만들어 놓으면 내용이 나옴
        System.out.println(list.get(0).getName());
    }
}