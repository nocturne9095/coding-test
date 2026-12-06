import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String s = br.readLine();
        StringBuilder sb = new StringBuilder();
        
        for (char c = 'a'; c <= 'z'; c++) {
            if (c > 'a') {
                sb.append(' ');
            }
            sb.append(s.indexOf(c));
        }
        System.out.println(sb);
    }
}