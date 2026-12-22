import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        while (true) {
            int n = Integer.parseInt(br.readLine().trim());

            if (n == -1) {
                break;
            }

            List<Integer> divisors = new ArrayList<>();
            int sum = 0;

            for (int i = 1; i < n; i++) {   // n 자신은 제외하므로 i < n
                if (n % i == 0) {
                    divisors.add(i);
                    sum += i;
                }
            }

            if (sum == n) {
                sb.append(n).append(" = ").append(divisors.get(0));
                for (int j = 1; j < divisors.size(); j++) {
                    sb.append(" + ").append(divisors.get(j));
                }
                sb.append("\n");
            } else {
                sb.append(n).append(" is NOT perfect.\n");
            }
        }

        System.out.print(sb);
    }
}