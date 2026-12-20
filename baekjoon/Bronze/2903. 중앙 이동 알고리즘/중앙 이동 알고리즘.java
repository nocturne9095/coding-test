import java.io.*;

public class Main{
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        
        int side = 2;    // 초기 상태
        
        for (int i = 0; i < n; i++) {
            side = side * 2 - 1;
        }
        System.out.println(side * side);
        
    }
}