import java.util.Scanner;

public class Eval96 {
    
    // 0. 시간으로 변환 시 사용되는 값을 상수 선언
    private static final int MIN_TO_HOUR = 60;

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int m = sc.nextInt();

            // 1. 입력받은 분을 시간으로 변경, 남은 값은 분으로 처리
            int h = m / MIN_TO_HOUR;
            int remain = m % MIN_TO_HOUR;

            // 2. 결과를 시:분 형식으로 출력
            System.out.printf("%d:%02d%n", h, remain);
        }
    }
}