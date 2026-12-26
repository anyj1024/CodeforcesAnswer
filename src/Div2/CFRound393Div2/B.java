package Div2.CFRound393Div2;

import java.io.*;
import java.util.*;

public class B {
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
        String[] nmk  = br.readLine().split(" ");
        int n = Integer.parseInt(nmk[0]), m = Integer.parseInt(nmk[1]), k = Integer.parseInt(nmk[2]);

        int left = 1, right = m;
        int ans = 1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (check(n, k, m, mid)) {
                ans = mid;
                left = mid + 1;
            } else  {
                right = mid - 1;
            }
        }
        System.out.println(ans);
    }

    private static boolean check(int n, int k, int m, int cur) {
        long sum = n + cur - 1;
        int leftCnt = k - 1, rightCnt = n - k;
        int left = 1, right = Math.max(cur - 2, 0); // v
        if (right - left + 1 >= leftCnt) {
            sum += 1l * (right + right - leftCnt + 1) * leftCnt / 2;
        } else {
            sum += 1l * (left + right) * (right - left + 1) / 2;
        }
        if (right - left + 1 >= rightCnt) {
            sum += 1l * (right + right - rightCnt + 1) * rightCnt / 2;
        } else {
            sum += 1l * (left + right) * (right - left + 1) / 2;
        }
        return sum <= m;
    }
}
