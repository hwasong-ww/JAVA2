package EnumEx;

//상수만 선언하는 Enum (0부터 시작)
enum Season { //enum음 자료형 seanson이라는 이름으로 객체 4개를 만들어놓은것
    SPRING, SUMMER, AUTUMN, WINTER
}

public class EnumTest1 {
    public static void main(String[] args) {
        Season s = Season.SUMMER;
        //변수 선언을 할 수 있음,Season.SUMMER 객체 없이 변수에 접근할수 있는것


        // 기본 출력: 상수 이름이 그대로 출력됨. toString() 정의하지 않은 경우.
        System.out.println(s);              // SUMMER
        System.out.println(s.name());       // SUMMER
        System.out.println(s.ordinal());    // 1 (선언 순서, 0부터) 실제 순서

        // 조건 문에서 사용
        //if (s == 1) {}    //다른 자료형과 비교 불가
        if (s == Season.SUMMER) {
            System.out.println("여름입니다.");
        }

        // 전체 순회
        for (Season season : Season.values()) {
            System.out.println(season.ordinal() + " : " + season);
        }

        // 4) 문자열 → enum 변환
        Season w = Season.valueOf("WINTER");
        System.out.println(w == Season.WINTER);   // true (== 비교 가능)
    }
}