package test2;

import java.time.LocalDate;
import java.util.Calendar;

//날짜, 시간 관련 클래스(Calender, LocalDate,LocalDateTime)
public class DateTest {
    public static void main(String[] args) {
        Calendar c = Calendar.getInstance();//캘린더를 내놓는것
        //생성자를 외부에서 부르는 것이 아닌 만들어서 줌
        int Y = c.get(Calendar.YEAR);
        int M = c.get(Calendar.MONTH)+1;
        int D = c.get(Calendar.DAY_OF_MONTH);
        int dd = c.get(Calendar.DAY_OF_WEEK);
        String dname []={"일","월","화","수","목","금","토"} ;
        System.out.println(Y+"년 "+M+"월 "+D+"일 "+dd+"요일 ");
        System.out.println(Y+"년 "+M+"월 "+D+"일 "+dname[dd-1]+"요일 ");
        //배열의 인덱스가찍힘 그래서 +1

        int t=c.get(Calendar.HOUR_OF_DAY);
        int m=c.get(Calendar.MINUTE);
        System.out.println(t+"시"+m+"분");

        //LocalDate
        LocalDate today = LocalDate.now();
        System.out.println(today);
        System.out.println(today.getYear());
        System.out.println(today.getMonthValue());
        System.out.println(today.getDayOfMonth());
        System.out.println(today.plusDays(30));
        System.out.println(today.plusMonths(1));


        LocalDate date = LocalDate.of(2027,1,5); //특정 날짜로 생성
        LocalDate date1=LocalDate.parse("2026-11-11");
        System.out.println(date);
        System.out.println(date1);
    }

}
