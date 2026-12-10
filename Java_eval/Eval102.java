import java.util.Scanner;

public class Eval102 {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int sum = 0, x;  // 0. 총합 변수와 입력값 변수 초기화

            // 1. do - while문으로 반복하며 숫자를 입력받는다
            do {
                x = sc.nextInt();

                // 2. 입력값이 0인 경우 총합 변수 초기화
                if (x == 0) {
                    sum = 0;

                // 3. 입력값이 0, 혹은 -1이 아니면 총합 변수에 입력값을 더함
                } else if (x != 0 && x != -1) {
                    sum += x;
                }
            
            // 4. 종료 조건 (-1 입력될 시 즉시 종료)
            } while (x != -1);

            // 5. 결과 출력
            System.out.println("합계: " + sum);
        }
    }
}