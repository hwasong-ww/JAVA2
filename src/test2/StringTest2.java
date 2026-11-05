package test2;

import java.time.LocalDate;
import java.util.Scanner;

//990101-1234567형식으로 입력 받기
//'-'의 위치, 성별(1,2,3,4), 월 (1~12)
//숫자로 만 되어 있는지
//출력문 99년 1월 1일 생 남자 27세
public class StringTest2 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String s =null;
        System.out.println("주민번호(990101-1234567형식): ");
        s=scan.nextLine();


        if(s.length() !=14){
            System.out.println("14글자가 아닙니다.");
            return;
        }
        if(s.charAt(6)!='-'){
            System.out.println("-위치가 다릅니다.");
            return;
        }

        for (int i=0;i<s.length();i++){
            if (i==6)
                continue;
            if (s.charAt(i)<'0'||s.charAt(i)>'9'){
                System.out.println("숫자로 적어주세요.");
                break;
            }
        }

        String parts[]=s.split("-");
        int front[]=new int[6];
        for(int i=0;i<front.length;i++){
            front[i]=parts[0].charAt(i)-'0';
        }

        int back[]=new int[7];
        for(int i = 0; i< back.length; i++){
            back[i]=parts[1].charAt(i)-'0';
        }
        //생년월일 저장
        String Y=parts[0].substring(0,2);
        String M=parts[0].substring(2,4);
        String D=parts[0].substring(4,6);

        //성별 저장
        String gender;
        if (back[0]==1||back[0]==3)
            gender="남성";
        if (back[0]==2||back[0]==4)
            gender="여성";

        //나이 저장
        int year = Integer.parseInt(parts[0].substring(0,2));
        if (back[0]==1||back[0]==2)
            year += 1900 ;
        if (back[0]==3||back[0]==4)
            year += 2000 ;
        System.out.println(year);

        int age= LocalDate.now().getYear() -year;

        System.out.println(Y+"년 "+M+"월"+D+"일생  "+(age+1)+"세");

    }//main 끝

}
