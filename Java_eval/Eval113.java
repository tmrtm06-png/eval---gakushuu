import java.util.Scanner;

public class Eval113 {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int n = sc.nextInt();
            
            // 0. 1...n 범위 내 숫자들의 세제곱의 합 변수 초기화
            long sum = 0;

            // 1. 1...n범위 내 숫자들을 순회
            for (int i = 1; i <= n; i++) {

                // 2. 변수에 범위 내 값들의 세제곱을 더함
                sum += (long) i*i*i;
            }

            // 3. 결과를 출력
            System.out.println("세제곱합: " + sum);

        }
    }
}