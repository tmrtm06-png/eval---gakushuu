import java.util.Scanner;

public class Eval108 {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int firstTerm = sc.nextInt();
            int ratio = sc.nextInt();
            int termCount = sc.nextInt();
            
            // 0. 첫 항과 등비수열의 합 변수 초기화
            long term = firstTerm;
            long sum = 0;

            // 1. n번씩 반복하며 등비수열을 구하고, sum에 그 값을 더한다
            for (int i = 0; i < termCount; i++) {
                sum += term;
                term *= ratio;
            }

            // 2. 결과 출력
            System.out.println("합: " + sum); 
        }
    }
}