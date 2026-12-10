import java.util.Scanner;

public class Eval95 {
    public static void main(String[] args) {
       try (Scanner sc = new Scanner(System.in)) {
            int score = sc.nextInt();

            // 0. 등급과 학점을 출력하기 위한 변수 초기화
            String grade = "";
            double gpa = 0.0;

            // 1. 입력받은 점수의 범위에 해당하는 학점 판별 후 출력
            if (score >= 90 && score <= 100) {
                grade = "A";
                gpa = 4.0;
            } else if (score >= 80) {
                grade = "B";
                gpa = 3.0;
            } else if (score >= 70) {
                grade = "C";
                gpa = 2.0;
            } else if (score >= 60) {
                grade = "D";
                gpa = 1.0;
            } else {
                grade = "F";
                gpa = 0.0;
            }

            // 2. 결과 출력
            System.out.printf("%s (%.1f)%n", grade, gpa);
        }
    }
}

// 피드백
// 0. 등급과 학점을 출력하기 위한 변수 초기화 (기본값: F/0.0)
//            String grade = "F";  // 기본값을 F로 설정해 else 절 불필요
//            double gpa = 0.0;

//score <= 100 조건은 생략 가능
