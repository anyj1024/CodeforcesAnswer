package Div3.CFRound1096Div3;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.Set;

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
        int n = Integer.parseInt(br.readLine());
        int[] nums = new int[2 * n];
        String[] ins = br.readLine().split(" ");
        for (int i = 0; i < 2 * n; i++) {
            nums[i] = Integer.parseInt(ins[i]);
        }
        int p1 = -1, p2 = -1;
        for (int i = 0; i < 2 * n; i++) {
            if (nums[i] == 0 && p1 == -1) {
                p1 = i;
            } else if (nums[i] == 0 && p2 == -1) {
                p2 = i;
            }
        }
        int mex1 = getMexByOnePoint(nums, p1), mex2 = getMexByOnePoint(nums, p2);
        int mex3 = getMexByTwoPoint(nums, p1, p2);

        System.out.println(Math.max(Math.max(mex1, mex2), mex3));
    }

    private static int getMexByOnePoint(int[] nums, int p) {
        int ans = 1;
        int left = p - 1, right = p + 1;
        Set<Integer> set = new HashSet<>();
        while (left >= 0 && right < nums.length) {
            int val1 = nums[left];
            int val2 = nums[right];
            if (val1 != val2) {
                return ans;
            }
            set.add(val1);
            while (set.contains(ans)) {
                ans++;
            }
            left--;
            right++;
        }
        return ans;
    }

    private static int getMexByTwoPoint(int[] nums, int p1, int p2) {
        int ans = 1;
        Set<Integer> set = new HashSet<>();
        int l1 = p1 + 1, r1 = p2 - 1;
        if (((r1 - l1 + 1) & 1) != 0) {
            set.add(nums[l1 + (r1 - l1) / 2]);
        }
        while (l1 < r1) {
            int val1 = nums[l1];
            int val2 = nums[r1];
            if (val1 != val2) {
                return ans;
            }
            set.add(val1);
            l1++;
            r1--;
        }
        while (set.contains(ans)) {
            ans++;
        }
        int l2 = p1 - 1, r2 = p2 + 1;
        while (l2 >= 0 && r2 < nums.length) {
            int val1 = nums[l2];
            int val2 = nums[r2];
            if (val1 != val2) {
                return ans;
            }
            set.add(val1);
            while (set.contains(ans)) {
                ans++;
            }
            l2--;
            r2++;
        }
        return ans;
    }


}