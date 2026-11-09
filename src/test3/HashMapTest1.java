package test3;

import java.time.LocalDate;
import java.util.HashMap;
//이름, 나이(20), 키(155.5), 혈액형, 생년월일 (1999-01-01)
public class HashMapTest1 {
    public static void main(String[] args) {
        HashMap<String,Object> map = new HashMap<>();
        map.put("이름","홍길동");
        map.put("나이",26);
        map.put("키",168.9);
        map.put("혈액형","O형");
        map.put("생년월일", LocalDate.of(1999,01,01));
        //날짜를 다룰떄는 LocalDate를 사용해보자
        System.out.println(map);
        System.out.println(map.get("나이"));//키값으로 호출한다.


    }
}
