package Div2.CFRound143Div2;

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
        String[] nk = br.readLine().split(" ");
        int n = Integer.parseInt(nk[0]), k = Integer.parseInt(nk[1]);
        String[] ns = br.readLine().split(" ");
        Integer[] nums = new Integer[n];
        for (int i = 0; i < n; i++) {
            nums[i] = Integer.parseInt(ns[i]);
        }
        Arrays.sort(nums);

        long[] presum = new long[n + 1];
        for (int i = 1; i <= n; i++) presum[i] = presum[i - 1] + nums[i - 1];
        int freq = 1, value = nums[0];
        for (int i = 1; i < n; i++) {
            int curValue = nums[i], nxt = i;
            int left = 0, right = i - 1;
            while (left <= right) {
                int mid = left + (right - left) / 2;
                if (check(nums, presum, mid, k, i)) {
                    nxt = mid;
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }
            }

            if (freq < i - nxt + 1) {
                freq = i - nxt + 1;
                value = curValue;
            }
        }

        System.out.println(freq + " " + value);
    }

    private static boolean check(Integer[] nums, long[] presum, int mid, int k, int cur) {
        long delta = 1l * nums[cur] * (cur - mid + 1) - (presum[cur + 1] - presum[mid]);
        return delta <= k;
    }
}
