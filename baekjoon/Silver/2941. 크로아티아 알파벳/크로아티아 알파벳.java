import java.io.*;

public class Main{
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String s = br.readLine().trim();
        
        String[] croatia = {"dz=", "c=", "c-", "d-", "lj", "nj", "s=", "z="};
        
        for (String p : croatia) {
            s = s.replace(p, "*");
        }
        System.out.println(s.length());
    }
}