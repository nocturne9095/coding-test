import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        
        int count = 0;
        int number = 665;    // 첫 종말의 수 666 바로 앞
        while (count < n) {
            number++;
        
            if(String.valueOf(number).contains("666")) {
                count++;
            }
        }
        System.out.println(number);
    }
}