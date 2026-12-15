import java.util.Scanner;

public class Eval114 {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int n = sc.nextInt();

            // 0. 팩토리얼 변수와 그 총합을 구하는 변수 초기화
            long fact = 1;
            long sum = 0;

            // 1. 반복문으로 입력받은 값 범위 내 숫자들을 순회
            for (int i = 1; i <= n; i++) {

                // 2. i의 팩토리얼을 구하고 fact 변수에 저장
                // - 이후 fact의 값을 sum에 더한다.
                fact *= i;
                sum += fact;
            }

            // 3. 결과 출력
            System.out.println("합: " + sum);
        }
    }
}