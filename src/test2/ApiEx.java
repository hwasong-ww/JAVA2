package test2;
//int i=(int)(Math.random()*6+1);
public class ApiEx {
    public static void main(String[] args) {
        int lotto[]=new int[6];
       // int i=(int)(Math.random()*6+1); 사용하면 됨
        //랜덤한 1~45까지의 숫자생성(중복되지 않음 )
        for (int i = 1; i <lotto.length ; i++) {
            lotto[i]=(int)(Math.random()*45)+1;

            //중복 검사
            for (int j =i; j <i; j++) {
                if (lotto[i]==lotto[j])
                    i--;
                break;
            }
        }
        //자동으로 만들어진 로또 번호 출력
        for (int i =0; i <lotto.length ; i++) {
            System.out.print(lotto[i]+" ");
        }




    }//main끝
}
