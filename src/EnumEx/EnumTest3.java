package EnumEx;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

//문자열 값을 대입하는 Enum
enum OrderStatus {
    PENDING("P", "결제 대기"),//(코드값, 출력용 설명)
    PAID("D", "결제 완료"),
    SHIPPED("S", "배송 중"),
    CANCELLED("C", "주문 취소");

    private final String code;
    private final String label;

    OrderStatus(String code, String label) {
        this.code = code;
        this.label = label;
    }

    public String getCode()  { return code; }
    public String getLabel() { return label; }

    @Override
    public String toString() {
        return label;   // 출력 시 한글 라벨이 나오도록 재정의
    }
}

public class EnumTest3 {
    public static void main(String[] args) {
        OrderStatus st = OrderStatus.SHIPPED;

        System.out.println(st);              // 배송 중  (toString 재정의)
        System.out.println(st.name());       // SHIPPED  (name()은 재정의 불가, 항상 상수명)
        System.out.println(st.getCode());    // S
        System.out.println(st.getLabel());    // S

        // valueOf는 '상수 이름' 기준
        System.out.println(OrderStatus.valueOf("PAID"));  // 결제 완료
    }
}