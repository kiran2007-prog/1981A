import java.util.*;

public class tapa{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            long l = sc.nextLong();
            long r = sc.nextLong();
            int ans = 0;
            while ((1L << (ans + 1)) <= r) {
                ans++;
            }
            System.out.println(ans);
        }
    }
}