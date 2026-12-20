package Div4.CFRound1090Div4;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class D {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

    static List<Integer> primes = new ArrayList<>();
    static final int MAX = 200000;

    public static void main(String[] args) throws IOException {
        sieve();

        int t = Integer.parseInt(br.readLine());
//        int t = 1;
        while (t-- > 0) {
            solve();
        }
    }

    private static void sieve() {
        boolean[] isPrime = new boolean[MAX + 1];
        Arrays.fill(isPrime, true);
        isPrime[0] = isPrime[1] = false;

        for (int i = 2; i <= MAX; i++) {
            if (isPrime[i]) {
                primes.add(i);
                for (long j = (long) i * i; j <= MAX; j += i) {
                    isPrime[(int) j] = false;
                }
            }
        }
    }

    private static void solve() throws IOException {
        int n = Integer.parseInt(br.readLine());
        StringBuilder sb = new StringBuilder();

        long[] a = new long[n];

        // 👉 a1 = p1
        a[0] = primes.get(0);

        // 👉 ai = p[i-1] * p[i]
        for (int i = 1; i < n; i++) {
            a[i] = 1L * primes.get(i - 1) * primes.get(i);
        }

        for (long x : a) {
            sb.append(x).append(" ");
        }

        System.out.println(sb);
    }
}