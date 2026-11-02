package test2;

//회원 정보(회원번호, 이름, 전화번호, 주소, 혈액형)
public class Person {

    //속성 구성= 입력받을 것들 1.
    private int num;
    private String name;
    private String phone;
    private String address;
    private String bloodType;

    //아무것도 없을때
    public Person() {
        name=phone=address=bloodType=null;
        num=0;
    }
    //부분만 받았을때
    public Person(int num, String name) {
        this(num, name, null, null, null);
    }

    public Person(int num, String name, String phone, String address, String bloodType) {
        this.num = num;
        this.name = name;
        this.phone = phone;
        this.address = address;
        this.bloodType = bloodType;
    }

    //자동생성으로 만듬
    public String getBloodType() {
        return bloodType;
    }

    public void setBloodType(String bloodType) {
        this.bloodType = bloodType;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public int getNum() {
        return num;
    }

    public void setNum(int num) {
        this.num = num;
    }

    @Override
    public String toString() {
        return "Person{" +
                "num=" + num +
                ", name='" + name + '\'' +
                ", phone='" + phone + '\'' +
                ", address='" + address + '\'' +
                ", bloodType='" + bloodType + '\'' +
                '}';
    }
}
