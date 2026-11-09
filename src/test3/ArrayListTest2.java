package test3;

import java.util.ArrayList;
import java.util.Scanner;

//키보드로 이름을 반복하여 입력받아 arraylist에 저장
//내용없이 엔터치면 반복 종료//while문 사용권장
/*출력형태
 1.홍길동
  2.
 */
public class ArrayListTest2 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        ArrayList<String> names =new ArrayList<>();
        String s;
        while (true) {
            System.out.println("이름을 입력하세요."); //while문 안에 있어야함
            s=scan.nextLine();
            if (s.isEmpty()) { //엔터치면 멈춤, 아무것도 없는 상태로 엔터
                break;
            }
            names.add(s);//입력받은걸 배열에 저장
        }

        System.out.println(names);
        System.out.println(names.contains("홍길동"));
        for (int i = 0; i < names.size(); i++) {
            System.out.println((i+1)+". "+names.get(i));
        }
        //삼항사용해서 s를 사용하지 않고 받은상태를 배열에 저장할 수 있다.
    }
}
