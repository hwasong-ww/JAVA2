package test2;

import java.util.Locale;

public class ApiTest2 {
    public static void main(String[] args) {
    String a;
    String b=null;
    String c="";
    String d="abc";
    String e="abc";
    String f=new String("abc");
    String g=new String("abc");
    //String f=new String(d.equals(e));
    //String g=new String(f.equals(g));

    System.out.println(d);
    System.out.println(d==e);//true
    System.out.println(f==g);

    a="javaprogram";
    System.out.println(a.length());
    System.out.println(a.equals("Javaprogram"));
        System.out.println(a.equalsIgnoreCase("javaprogram"));
        System.out.println(a.startsWith("java"));
        System.out.println(a.endsWith("java"));
        System.out.println(a.contains("java"));
        System.out.println(a.toLowerCase().contains("java".toLowerCase()));
        System.out.println(a.toLowerCase());//소문자로 변환
        System.out.println(a.toUpperCase());//대문자로 변환

        System.out.println(a.indexOf('a'));//a가 몇번째 인지
        System.out.println(a.charAt(3));//3번글자
        System.out.println(a.substring(4));//4번부터 끝까지
        System.out.println(a.substring(4,6));//4번 부터 6번 전까지
        System.out.println(a.replace('a', 'A'));
        a.concat("abc");
        System.out.println();

        a="010-9999-8888";
        String ar[]=a.split("-");
        //배열은 다보고싶으면 for문 나와야함
        for (int i=0;i<ar.length;i++){
            System.out.println(ar[i]);
        }
        a="홍길동.자기소개서.52525.docx";
        b=a.substring(a.lastIndexOf('.')+1);



        }
}
