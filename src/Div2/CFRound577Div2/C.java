package Div2.CFRound577Div2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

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
        String[] nq =  br.readLine().split(" ");
        int n = Integer.parseInt(nq[0]), q = Integer.parseInt(nq[1]);
        String[] ns = br.readLine().split(" ");
        int[] nums =  new int[n];
        for (int i = 0; i < n; i++) {
            nums[i] = Integer.parseInt(ns[i]);
        }

        Arrays.sort(nums);
        int left = nums[n / 2], right = left + q;
        int ans = left;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (canReach(nums, mid, q)) {
                ans = mid;
                left = mid + 1;
            } else  {
                right = mid - 1;
            }
        }
        System.out.println(ans);
    }

    private static boolean canReach(int[] nums, int mid, int q) {
        int n =  nums.length, cur = n / 2;
        long cost = 0;
        while (cur < n) {
            if (nums[cur] < mid) {
                cost += 1l * mid - nums[cur];
            }
            if (cost > q) {
                return false;
            }
            cur++;
        }
        return true;
    }
}
