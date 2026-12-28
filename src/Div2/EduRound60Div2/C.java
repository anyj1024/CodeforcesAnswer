package Div2.EduRound60Div2;

import javax.swing.*;
import java.io.*;
import java.util.*;

public class C {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

    public static void main(String[] args) throws IOException {
//        int t = Integer.parseInt(br.readLine());
        int t = 1;
        while (t-- > 0) {
            solve();
        }
    }

    private static void solve() throws IOException {
        String[] xy1 =  br.readLine().split(" "), xy2 =  br.readLine().split(" ");
        int x1 = Integer.parseInt(xy1[0]), y1 = Integer.parseInt(xy1[1]);
        int x2 = Integer.parseInt(xy2[0]), y2 = Integer.parseInt(xy2[1]);
        int n = Integer.parseInt(br.readLine());
        char[] cs = br.readLine().toCharArray();

        int[] dx = new int[n + 1],  dy = new int[n + 1];
        for (int i = 0; i < n; i++) {
            char ch = cs[i];
            dy[i + 1] += dy[i];
            dx[i + 1] += dx[i];
            switch (ch) {
                case 'U': dy[i + 1]++; break;
                case 'D': dy[i + 1]--; break;
                case 'L': dx[i + 1]--; break;
                case 'R': dx[i + 1]++; break;
            }
        }

        long left = 0, right = (long) (3 * 1e5 * 1e9);
        long ans = Long.MAX_VALUE;
        while (left <= right) {
            long mid = left + (right - left) / 2;
            if (check(dx, dy, x1, y1, x2, y2, mid)) {
                ans = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }

        System.out.println(ans == Long.MAX_VALUE ? -1 : ans);
    }

    private static boolean check(int[] dx, int[] dy, int x1, int y1, int x2, int y2, long k) {
        int n = dy.length - 1;
        long cnt = k / n, rem = k % n;
        long x = x1 + cnt * dx[n] + dx[(int) rem], y = y1 + cnt * dy[n] + dy[(int) rem];

        return Math.abs(x - x2) + Math.abs(y - y2) <= k;
    }
}
