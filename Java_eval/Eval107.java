import java.util.Scanner;

public class Eval107 {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int a = sc.nextInt();
            int d = sc.nextInt();
            int n = sc.nextInt();
            
            // 0. 첫 항과 총합 변수 초기화
            int term = a;
            int sum = 0;

            // 1. for문으로 n범위만큼 반복하며 등차수열의 합을 출력
            for (int i = 0; i < n; i++) {
                sum += term;
                term += d;
            }
            
            // 2. 결과 출력
            System.out.println("합: " + sum);
        }
    }
}