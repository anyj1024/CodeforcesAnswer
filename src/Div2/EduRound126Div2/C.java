package Div2.EduRound126Div2;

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
        String[] ns = br.readLine().split(" ");
        Long[] nums = new Long[ns.length];
        for (int i = 0; i < ns.length; i++) {
            nums[i] = Long.parseLong(ns[i]);
        }

        Arrays.sort(nums);
        long max1 = nums[n - 1], max2 = nums[n - 1] + 1;

        System.out.println(Math.min(binarySearch(nums, max1), binarySearch(nums, max2)));
    }

    private static long binarySearch(Long[] nums, long k) {
        long odd = 0, even = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == k) continue;
            if ((k - nums[i]) % 2 == 1) {
                long delta = k - nums[i];
                odd++;
                even += delta / 2;
            } else {
                even += (k - nums[i]) / 2;
            }
        }
//        System.out.println(k + "  " + odd + "  " + even);

        if (odd > even) {
            return 2 * odd - 1;
        } else if (odd == even) {
            return  2 * odd;
        } else {
            if (even - odd <= 1) {
                return 2 * even;
            } else {
                long i = ((even - odd) * 2 + 1) / 6;
                long ans1 =  Math.max((even - i) * 2, 4 * i + 2 * odd - 1);
                i++;
                long ans2 = Math.max((even - i) * 2, 4 * i + 2 * odd - 1);
                return Math.min(ans1, ans2);
            }
        }
    }
}
