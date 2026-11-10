package test3;

import java.awt.*;

public class MyWindow extends Frame {
    //생성하지마자 자동실행->생성자안에 넣어 놓으면 됨
    public MyWindow() {//기본 생성자
        setTitle("창 열기 연습");
        setBounds(200,200,400,300);
        //이 구성요소를 이동하고 크기를 조정합니다.
        // 왼쪽 상단 모서리의 새 위치는 x및 로 지정되고 y, 새 크기는 width및 로 지정됩니다 height
        setVisible(true);//true가 창이 보여지는 것

    }
}
