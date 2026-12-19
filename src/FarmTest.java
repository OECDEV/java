public class FarmTest {
    public static void main(String args[]) {
        Farm f = new Farm();   //참조
        f.apple = 120;
        f.dog = 6;  //연결
        f.orange = 103;
        f.farmer = 2;

        // 변수 앞에 'f.'을 붙여서 객체의 값에 접근
        System.out.println("농장의 사과는 " + f.apple + "개 이고 "
                + "강아지는 " + f.dog + "마리, "
                + "orange는 " + f.orange + "개, "
                + "농부는 " + f.farmer + "명");
    }
}

