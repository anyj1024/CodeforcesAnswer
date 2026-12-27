package Div2.EduRound174Div2;

import java.io.*;
import java.util.*;

public class D {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

    public static void main(String[] args) throws IOException {
        int t = Integer.parseInt(br.readLine());
//        int t = 1;
        while (t-- > 0) {
            solve();
        }
    }

    private static void solve() throws IOException {
        char[] cs = br.readLine().toCharArray();
        int left = 0, right = cs.length;
        int ans = cs.length;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (check(cs, mid)) {
                ans = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        System.out.println(ans);
    }

    private static boolean check(char[] cs, int k) {
        int l = 0, r = cs.length - 1;
        while (l <= r && cs[l] == cs[r]) {
            l++;
            r--;
        }

        int n = r - l + 1;

        if (k >= n) return true;

        for (int i = k; i < n / 2; i++) {
            if (cs[l + i] != cs[r - i]) {
                return false;
            }
        }

        int[] a = new int[26], b = new int[26];

        for (int i = 0; i < k; i++) {
            a[cs[l + i] - 'a']++;
            b[cs[r - i] - 'a']++;
        }

        int need = Math.min(k, n - k);

        boolean canLeft = true;
        boolean canRight = true;

        for (int i = 0; i < need; i++) {
            if (--a[cs[r - i] - 'a'] < 0) {
                canLeft = false;
            }

            if (--b[cs[l + i] - 'a'] < 0) {
                canRight = false;
            }
        }
        return canLeft || canRight;
    }
}
