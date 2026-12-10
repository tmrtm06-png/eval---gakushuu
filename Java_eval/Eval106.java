import java.util.Scanner;

public class Eval106 {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int n;  // 0. 입력값 변수 선언

        // 1. do - while문으로 1..10 범위 값이 들어올 때까지 숫자를 입력받음
        do {
            n = sc.nextInt();
        } while (n < 1 || n > 10);
        
        // 2. for 문으로 유효값 n을 1씩 감소시키며 카운트다운
        for (int i = n; i >= 1; i--) {
            System.out.print(i);
            if (i > 1) {
                System.out.print(" ");  // i가 1보다 큰 경우 공백으로 구분
            }
        }

        // 3. 카운트다운 완료 메시지 출력
        System.out.println();  // 줄바꿈
        System.out.println("발사");
        }   
    }
}