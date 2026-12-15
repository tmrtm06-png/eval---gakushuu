import java.util.Scanner;

public class Eval112 {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int a = sc.nextInt();
            int r = sc.nextInt();
            int n = sc.nextInt();
            
            // 1. 첫 항을 term 변수에 저장
            long term = a;

            // 2. 반복하며 등비수열의 n번째 항을 출력
            // 계산식 : term *= r
            for (int i = 1; i < n; i++) {
                term *= r;
            }

            // 3. 결과 출력
            System.out.println(n + "번째 항: " + term);

        }
    }
}