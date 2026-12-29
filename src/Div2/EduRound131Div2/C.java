package Div2.EduRound131Div2;

import javax.swing.*;
import java.io.*;
import java.util.*;

public class C {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

    public static void main(String[] args) throws IOException {
        int t = Integer.parseInt(br.readLine());
//        int t = 1;
        while (t-- > 0) {
            solve();
        }
    }

    private static void solve() throws IOException {
        String[] nm = br.readLine().split(" ");
        int n = Integer.parseInt(nm[0]), m = Integer.parseInt(nm[1]);
        String[] ms = br.readLine().split(" ");
        int[] nums = new int[m];
        for (int i = 0; i < m; i++) {
            nums[i] = Integer.parseInt(ms[i]);
        }

        int left = 1, right = 2 * m;
        int ans = 2 * m;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (check(n, nums, mid)) {
                ans = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        System.out.println(ans);
    }

    private static boolean check(int n, int[] nums, int k) {
        int[] cnt = new int[n];
        Arrays.fill(cnt, k);
        long need = 0;
        for (int i = 0; i < nums.length; i++) {
            if (cnt[nums[i] - 1] > 0) cnt[nums[i] - 1]--;
            else need += 2;
        }
        for (int i = 0; i < n; i++) {
            need -= cnt[i] / 2 * 2;
        }
        return need <= 0;
    }
}
