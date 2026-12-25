import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        long n = Long.parseLong(br.readLine());
        
        long count = 0;
        for (long i = 1; i <= n - 1; i++) {
            count += i;
        }
        
        System.out.println(count);
        System.out.println(2);
    }
}