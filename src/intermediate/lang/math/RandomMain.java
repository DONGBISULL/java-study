package intermediate.lang.math;

import java.util.Random;

public class RandomMain {

    public static void main(String[] args) {
        Random random = new Random();
//        Random random = new Random(10); // seed가 같으면 Random 의 결과 같다

        int randomInt = random.nextInt();
        System.out.println("randomInt : " + randomInt);

        double nextDouble = random.nextDouble(); // 0.0d ~ 1.0d
        System.out.println("nextDouble : " + nextDouble);

        boolean nextBoolean = random.nextBoolean();
        System.out.println("nextBoolean " + nextBoolean);

        int randomRange1 = random.nextInt(10);
        System.out.println("0 ~ 9 : " + randomRange1);

        int randomRange2 = random.nextInt(10) + 1;// 1 ~ 10 까지 출력
        System.out.println("1 ~ 10 : " + randomRange2);
    }
}
