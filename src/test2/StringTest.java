package test2;
//String, StringBuffer, Integer()
public class StringTest {
    public static void main(String[] args) {
        //String객체는 변경되지 않고 계속 새로만들고 기존 객체 버려진다,
        String s=new String();
        s=s+"a";
        s=s+"b";
        //StringBuffer는 객체의 내용이 변경됩니다
        StringBuffer sb=new StringBuffer();
        sb.append("a");
        sb.append("b");
        //StringBuffer 를 String으로 변환
        String s2=new String(sb);
        //String을 int로 변환 가장중요
        String s3="123";
        System.out.println(Integer.parseInt(s3)+1);

        Integer i =1; //요즘은 자동으로 해줌
    }
}
