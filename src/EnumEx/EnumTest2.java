package EnumEx;

//정수 값을 대입하는 Enum
enum Priority {
    LOW(1),//1에 low라는 이름을 붙인거고 1대입한 상태로 객체가 만들어지는 과정
    MEDIUM(5),
    HIGH(10),
    CRITICAL(99);   // 필드/생성자가 있으면 마지막 상수 뒤에 세미콜론 필수

    private final int level;

    // enum 생성자는 항상 private (생략해도 private)
    Priority(int level) {
        this.level = level;
    }

    public int getLevel() {
        return level;
    }
}

public class EnumTest2 {
    public static void main(String[] args) {
        Priority p = Priority.HIGH;

        System.out.println(p);                  // HIGH
        System.out.println(p.getLevel());       // 10
        System.out.println(p.ordinal());        // 2 (level과는 별개)
    }
}