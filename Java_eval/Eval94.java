import java.util.Scanner;

public class Eval94 {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
           int value = sc.nextInt();
           int base = sc.nextInt(); // n진수 변환 시 사용

           // 0. 입력값이 0인 경우 "0"을 출력
           if (value == 0) {
            System.out.println("0");

            // 1. 0이 아닌 경우 n진수로 변환
           } else {

            // 2. 변환한 n진수 출력을 위해 변수 초기화
            String result = "";
            
            // 3. while문으로 value가 0보다 클 때까지만 순회
            while (value > 0) {

                // 4. 결과 변수에 변화한 값을 추가
                result = (value % base) + result;
                value /= base; // 다음 자리로 이동
            }

            // 결과 출력
           System.out.println(result);
           }
        }
    }
}

// 피드백
// 0 입력 시 "0"을 출력 후 조기 종료
// return을 사용하여 코드의 가독성을 높일 수 있음