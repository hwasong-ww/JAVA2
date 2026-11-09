package test3;

import java.util.HashMap;

public class HashMapTest {
    public static void main(String[] args) {
        HashMap<Integer,String> map = new HashMap<>();
        map.put(1,"김철수");// 맵핑,
        map.put(3,"이영수");
        map.put(5,"이영수");
        map.put(1,"홍길동 ");
        System.out.println(map);
        System.out.println(map.get(1));//김철수 넣어 놓은것이 홍길동으로 교체
        System.out.println(map.get(9));


    }
}
