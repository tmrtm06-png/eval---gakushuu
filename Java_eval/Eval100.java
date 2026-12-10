import java.util.Scanner;

public class Eval100 {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int sum = 0, count = 0, inputNum;

            // 0. 0이상 조건을 플래그 변수로 처리
            boolean isNotNegative;

            // 1. do-while문으로 정수를 입력받는다 - 음수 입력 시 종료
            do {
                inputNum = sc.nextInt();
                
                // 1-1. 플래그 변수를 갱신
                isNotNegative = inputNum >= 0;
                
                // 2. 입력받은 정수가 양수(0 포함)인 경우 sum에 정수, count에 1 가산
                if (isNotNegative) {
                    sum += inputNum;
                    count++;
                }
            } while (isNotNegative);
            
            // 3. count가 값을 가질 경우 평균(둘째 자리까지) 출력
            // - 가지지 않을 경우 "입력 없음" 출력
            if (count > 0) {
                double average = (double) sum / count;
                System.out.printf("평균: %.2f%n", average);
            } else {
                System.out.println("입력 없음");
            }
        }
    }
}