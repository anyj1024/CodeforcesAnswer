package Div2.CFRound491Div2;

import java.io.*;
import java.util.*;

public class C {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static final int MOD = 1_000_000_007;

    public static void main(String[] args) throws IOException {
//        int t = Integer.parseInt(br.readLine());
        int t = 1;
        while (t-- > 0) {
            solve();
        }
    }

    private static void solve() throws IOException {
        long n = Long.parseLong(br.readLine());

        long ans = n, left = 1, right = n;
        while (left <= right) {
            long mid = left + (right - left) / 2;
            if (check(n, mid)) {
                ans = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        System.out.println(ans);
    }

    private static boolean check(long n, long k) {
        long sum1 = 0, sum2 = 0;
        while (n > 0) {
            long n1 = Math.min(k, n);
            n -= n1;
            sum1 += n1;

            long n2 = n / 10;
            n -= n2;
            sum2 += n2;
        }

        return sum1 >= sum2;
    }
}
