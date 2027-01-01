package Else.CFContest847;

import javax.swing.*;
import java.io.*;
import java.util.*;

public class E {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

    public static void main(String[] args) throws IOException {
//        int t = Integer.parseInt(br.readLine());
        int t = 1;
        while (t-- > 0) {
            solve();
        }
    }

    private static void solve() throws IOException {
        int n = Integer.parseInt(br.readLine());
        char[] cs = br.readLine().toCharArray();

        int left = 0, right = 2 * n;
        int ans = right;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (check(cs, n, mid)) {
                ans = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        System.out.println(ans);
    }

    private static boolean check(char[] cs, int n, int k) {
        int first = -1, reach = -1;

        for (int i = 0; i < cs.length; i++) {

            if (cs[i] == '*') {
                if (i > reach && first == -1) {
                    first = i;
                }
            } else if (cs[i] == 'P') {
                int L = first == -1 ? 0 : i - first;
                if (L > k) return false;

                int R = Math.max(k - 2 * L, (k - L) / 2);

                reach = i + R;

                first = -1;
            }
        }

        return first == -1;
    }
}
