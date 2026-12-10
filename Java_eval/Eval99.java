import java.util.Scanner;

public class Eval99 {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int inputNum;
            int wrongCount = 0;

            // 1. do-while 문으로 정수를 입력받음 - 짝수가 입력되면 종료
            do {
                inputNum = sc.nextInt();
                
                // 2. 입력받은 숫자가 짝수가 아닌 경우 wrongcount를 1씩 가산
                if (inputNum % 2 != 0) {
                    wrongCount++;
                }
            } while (inputNum % 2 != 0);
    
            // 3. 결과 출력
            System.out.println("잘못된 입력 횟수: " + wrongCount);
        }
    }
}

// 피드백
// 홀수 조건을 한 번만 계산하여 중복 제거
// boolean isOdd = inputNum % 2 != 0; 