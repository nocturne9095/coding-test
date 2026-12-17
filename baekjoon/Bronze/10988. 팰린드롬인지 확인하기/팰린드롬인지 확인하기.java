import java.io.*;

public class Main{
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String s = br.readLine().trim();
        int len = s.length();
        int answer = 1;
        
        for (int i = 0; i < len / 2; i++) {
            if(s.charAt(i) != s.charAt(len - i - 1)) {
                answer = 0;
                break;
            }
        }
        
        System.out.println(answer);
    }
}