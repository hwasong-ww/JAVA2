package test3;

import java.util.ArrayList;

public class ArrayListTest1 {
    public static void main(String[] args) {
        int ar[]=new int[10];
        ArrayList<Integer> list=new ArrayList<>();
        //클래스<자료형> 이름 = 생성

        //값 저장
        ar[0]=10;
        list.add(10);
        //list.contains==();//메서드를 사용해보자_있는지 없는지 확인해줌
        //list.indexOf();//배열안에 글자 찾아줌
        //list.remove();//배열안에 있는 값을 지워줌

        //값읽기
        System.out.println(ar[0]);
        System.out.println(list.get(0));
        //전테 출력
        System.out.println(ar);
        System.out.println(list);//list 배열 출력

        list.add(20); //20 넣기, 순서대로
        System.out.println(list);
        list.set(0,99);//0번째 99 교체->지우고 수정
        System.out.println(list);
        list.add(0,999);//0번째에 999넣기->끼워 넣기
        System.out.println(list);
        list.remove(0);//0번째 지우기-> 앞으로 당기기
        System.out.println(list);


        System.out.println(list.contains(99)); //99가 있냐
        System.out.println(list.indexOf(20)); //99의 인덱스위치가 어디냐
        System.out.println(list.size());//크기-> 인덱스를 몇개 쓰고 있는지
        System.out.println(list);

    }
}
