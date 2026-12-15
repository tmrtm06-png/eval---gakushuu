import java.util.Scanner;

public class Eval115 {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int n = sc.nextInt();

            // 0. 총합을 구하는 변수 작성 - 타입은 double로
            double sum = 0;  

            // 1. 입력받은 값 범위 내 숫자를 순회
            for (int i = 1; i <= n; i++) {

                // 2. 숫자 1에 (i * i)의 값을 나눠 sum에 더함
                sum += 1.0 / ((long) i * i); // - 오버플로우 방지
            }
            
            // 3. 결과 출력
            System.out.printf("합: %.6f%n", sum);

        }
    }
}