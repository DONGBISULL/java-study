package intermediate.lang.wrapper.test;

public class WrapperTest2 {

    public static void main(String[] args) {
        String[] arr = { "1.5", "2.5", "3.0"};
        double sum = 0;
        for (String str : arr) {
            sum += Double.parseDouble(str);
        }
        System.out.println("두 수의 합 : " + sum);
    }

}
