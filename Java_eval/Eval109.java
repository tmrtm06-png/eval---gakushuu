import java.util.Scanner;

public class Eval109 {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int n = sc.nextInt();

            // 0. 조화 수열의 합 변수 초기화
            double sum = 0;

            // 1. 입력받은 값만큼 반복하며 조화 수열을 구하고, 그 값을 sum에 더한다
            for (int i = 1; i <= n; i++) {
                sum += 1.0 / i;  // 정수 나눗셈으로 값이 0이 되지 않게 1.0으로
            }
            
            // 2. 결과 출력
            System.out.printf("합: %.4f%n", sum);
        }
    }
}