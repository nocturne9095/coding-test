import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int x = Integer.parseInt(br.readLine());
        
        int d = 1;        // 현재 대각선 번호 (= 그 대각선의 칸 개수)
        int sum = 1;      // d번째 대각선의 마지막 번호
        
        // 1단계 : x가 들어 있는 대각선 찾기
        while (x > sum) {
            d++;
            sum += d;
        }
        
        // 2단계 : 대각선 안에서 몇 번째 칸인지
        int k = x - (sum - d);
        
        // 3단계 : 홀짝에 따라 분자 결정
        int numerator;
        if (d % 2 == 0) {
            numerator = k;              // 짝수 : 분자가 1부터 증가
        } else {
            numerator = d - k + 1;      // 홀수 : 분자가 d부터 감소
        }
        
        int denominator = d + 1 - numerator;
        
        System.out.println(numerator + "/" + denominator);
    }
}