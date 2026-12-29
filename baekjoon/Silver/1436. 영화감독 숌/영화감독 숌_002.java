import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        
        int count = 0;
        int number = 665;
        
        while(count < n) {
            number++;
            
            if (hasEnd(number)) {
                count++;
            }
        }
        
        System.out.println(number);
    }
    
    // number 안에 666이 연속으로 있으면 true
    static boolean hasEnd(int number) {
        int temp = number;
        
        while(temp >= 666) {
            if(temp % 1000 == 666) {       // 끝 세자리가 666인가
                return true;
            }
            temp /= 10;                    // 끝자리 버리기
        }
        return false;                      // 끝까지 봤는데 더 없음
    }
}