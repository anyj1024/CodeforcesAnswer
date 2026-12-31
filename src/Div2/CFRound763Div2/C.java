package Div2.CFRound763Div2;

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
        int n = Integer.parseInt(br.readLine());
        String[] ns =  br.readLine().split(" ");
        long[] nums  = new long[ns.length];
        for (int i = 0; i < ns.length; i++) {
            nums[i] = Long.parseLong(ns[i]);
        }

        long left = 0, right = Arrays.stream(nums).max().getAsLong();
        long ans = 0;
        while (left <= right) {
            long mid = left + (right - left) / 2;
            if (check(nums, mid)) {
                ans = mid;
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        System.out.println(ans);
    }

    private static boolean check(long[] nums, long k) {
        int n = nums.length;
        long[] heights = Arrays.copyOf(nums, n);
        for (int i = n - 1; i >= 2; i--) {
            if (heights[i] < k) return false;
            long more = Math.min(nums[i], Math.max(heights[i] - k, 0)) / 3;
            heights[i - 1] += more;
            heights[i - 2] += 2 * more;
        }
        return heights[0] >= k && heights[1] >= k;
    }
}
