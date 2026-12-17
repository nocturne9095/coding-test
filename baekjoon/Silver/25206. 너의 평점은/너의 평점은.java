import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        double sum = 0.0;
        double totalCredit = 0.0;
        
        for (int i = 0; i < 20; i++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            String name = st.nextToken();
            double credit = Double.parseDouble(st.nextToken());
            String grade = st.nextToken();
            
            if (grade.equals("P")) {
                continue;            // P등급 과목은 아예 계산에서 제외
            }
            
            sum += credit * getPoint(grade);
            totalCredit += credit;
        }
        System.out.printf("%.6f%n", sum / totalCredit);
    }
    
    static double getPoint(String grade) {
        switch (grade) {
            case "A+" : return 4.5;
            case "A0" : return 4.0;
            case "B+" : return 3.5;
            case "B0" : return 3.0;
            case "C+" : return 2.5;
            case "C0" : return 2.0;
            case "D+" : return 1.5;
            case "D0" : return 1.0;
            default   : return 0.0;    // F등급 (P등급은 위에서 이미 걸러짐)
                
        }
    }
}