import java.util.Scanner;

public class ques1{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine();
        
        while (t-- > 0) {
            int n = sc.nextInt();
            sc.nextLine();
            String s = sc.nextLine();
            
            int balance = 0;
            int minBalance = 0;
            
            for (char c : s.toCharArray()) {
                if (c == '(') {
                    balance++;
                } else {
                    balance--;
                }
                if (balance < minBalance) {
                    minBalance = balance;
                }
            }
            
            System.out.println(-minBalance);
        }
        sc.close();
    }
}
