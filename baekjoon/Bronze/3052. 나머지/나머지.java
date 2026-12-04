import java.util.*;
import java.io.*;

public class Main{
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        Set<Integer> remainders = new HashSet<>();
        
        for (int i = 0; i < 10; i++) {
            int n = Integer.parseInt(br.readLine().trim());
            remainders.add(n % 42);
        }
        System.out.println(remainders.size());
    }
} 