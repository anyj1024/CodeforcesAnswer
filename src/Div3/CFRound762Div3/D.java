package Div3.CFRound762Div3;

import javax.swing.*;
import java.io.*;
import java.util.*;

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
        String line = br.readLine();
        String[] nm  = br.readLine().split(" ");
        int n = Integer.parseInt(nm[0]), m = Integer.parseInt(nm[1]);
        int[][] grid =  new int[n][m];
        for (int i = 0; i < n; i++) {
            String[] ns = br.readLine().split(" ");
            for (int j = 0; j < m; j++) {
                grid[i][j] = Integer.parseInt(ns[j]);
            }
        }

        long left = 0, right = (long) 1e9;
        long ans = 0;
        while (left <= right) {
            long mid = left + (right - left) / 2;
            if (check(grid, n, m, mid)) {
                ans = mid;
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        System.out.println(ans);
    }

    private static boolean check(int[][] grid, int n, int m, long k) {
        int hasPlusKCnt = 0, moreThanTwo = 0;
        int[] visited = new int[n];
        for (int j = 0; j < m; j++) {
            boolean hasPlusK = false;
            for (int i = 0; i < n; i++) {
                if (grid[i][j] >= k) {
                    hasPlusK = true;
                    visited[i]++;
                    if (visited[i] >= 2) moreThanTwo++;
                }
            }
            if (hasPlusK) hasPlusKCnt ++;
        }

        return hasPlusKCnt >= m && moreThanTwo >= 1;
    }
}
