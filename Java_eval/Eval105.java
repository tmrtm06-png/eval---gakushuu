import java.util.Scanner;

public class Eval105 {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int n = sc.nextInt();
            int sum = 0, count = 0;  // 0. 양수의 총합 변수, count 변수 초기화

            // 1. count가 입력받은 n과 같거나 커지는 경우 while문 종료
            // - 반복문 내에서 숫자를 입력받음
            while (count < n) {
                int currentNum = sc.nextInt();
                
                // 2. 현재 숫자가 0이 아닌 경우 총합 변수에 현재 숫자 가산,
                // count 변수에 + 1가산
                if (currentNum != 0) {
                    sum += currentNum;
                    count++;
                }
            }
            
            // 3. 결과 출력 - 총합 
            System.out.println("합계: " + sum);
        }
    }
}

// 피드백
// long sum = 0; // 합이 int 범위를 넘을 수 있어 long 사용