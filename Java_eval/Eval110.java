import java.util.Scanner;

public class Eval110 {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int n = sc.nextInt();

            // 0. 교대 조화급수를 구하기 위한 변수 초기화
            double sum = 0.0;  // 교대 조화급수의 누적 합

            // 1. n만큼 반복하며 교대 조화급수를 구한다
            for (int i = 1; i <= n; i++) {
                
                // 1-1. 홀수인 경우 sum += 1.0 / i
                if (i % 2 != 0) {
                    sum += 1.0 / i;
                } else  {
                    sum -= 1.0 / i;
                }
            }

            // 2. 결과 출력
            System.out.printf("합: %.4f%n", sum);
        }
    }
}