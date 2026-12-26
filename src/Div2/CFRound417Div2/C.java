package Div2.CFRound417Div2;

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
        String[] ns =  br.readLine().split(" ");
        int n = Integer.parseInt(ns[0]), s = Integer.parseInt(ns[1]);
        ns = br.readLine().split(" ");
        Integer[] nums = new Integer[n];
        for (int i = 0; i < n; i++) {
            nums[i] = Integer.parseInt(ns[i]);
        }

        int left = 0, right = n;
        long count = 0, sum = 0;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            // check start
            boolean flag = true;
            long cur = 0, cnts = mid;
            PriorityQueue<Long> pq = new PriorityQueue<>();
            for (int i = 0; i < n; i++) pq.offer(1l * nums[i] + 1l * (i + 1) * mid);
            while (!pq.isEmpty() && cnts > 0) {
                cur += pq.poll();
                cnts--;
            }
            if (cur > s) flag = false;
            // check end
            if (flag) {
                if (count < mid || (count == mid && sum > cur)) {
                    count = mid;
                    sum = cur;
                }
                left = mid + 1;
            } else  {
                right = mid - 1;
            }
        }
        System.out.println(count + " " + sum);
    }
}
