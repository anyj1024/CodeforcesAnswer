package Div3.CFRound627Div3;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

public class D {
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
        String[] l1 =  br.readLine().split(" "), l2 =  br.readLine().split(" ");
        Long[] nums =  new Long[n];
        for (int i = 0; i < n; i++) {
            nums[i] = Long.parseLong(l1[i]) - Long.parseLong(l2[i]);
        }

        Arrays.sort(nums);
        long ans = 0;
        int right = n - 1, left = 0;
        while (right > left) {
            while (right > left && nums[left] + nums[right] <= 0) {
                left++;
            }
            if (right > left) {
                ans += right - left;
            }
            right--;
        }
        System.out.println(ans);
    }
}
