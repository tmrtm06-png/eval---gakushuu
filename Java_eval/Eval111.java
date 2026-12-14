import java.util.Scanner;

public class Eval111 {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            // 0. 등차수열의 첫 항, 공차, 항 번호를 각각 입력받는다
            int a = sc.nextInt();
            int d = sc.nextInt();
            int n = sc.nextInt();
            
            // 1. 등차수열의 n번째 항을 구한다. 
            // 첫 항 - (공차 - 1) * 항 번호
            int term = a + (n-1) * d;

            // 2. 결과 출력
            System.out.println(n + "번째 항: " + term);

        }
    }
}