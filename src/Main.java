import java.io.*;
import java.util.*;

public class Main {

    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

    public static void main(String[] args) throws IOException {
//        int t = Integer.parseInt(br.readLine());
        int t = 1;
        while (t-- > 0) {
            solve();
        }
    }

    private static void solve() throws IOException {
        int n = nextInt(), m = nextInt(), p = nextInt();

        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = nextInt();
        }

        HashMap<Integer, Integer> idMap = new HashMap<>();
        int[] need = new int[m];
        int kinds = 0;

        for (int i = 0; i < m; i++) {
            int x = nextInt();

            if (!idMap.containsKey(x)) {
                idMap.put(x, kinds++);
            }

            need[idMap.get(x)]++;
        }

        need = Arrays.copyOf(need, kinds);

        long count = (long) n - (long) (m - 1) * p;
        int groups = (int) Math.min((long) p, Math.max(0L, count));

        ArrayList<Integer> ans = new ArrayList<>();

        for (int start = 0; start < groups; start++) {
            int[] diff = need.clone();
            int missing = m;

            int left = start;
            int right = start + (m - 1) * p;

            for (int i = 0; i < m; i++) {
                int x = a[start + i * p];
                Integer id = idMap.get(x);

                if (id != null) {
                    if (diff[id] > 0) {
                        missing--;
                    }
                    diff[id]--;
                }
            }

            while (right < n) {
                if (missing == 0) {
                    ans.add(left + 1);
                }

                int removed = a[left];
                left += p;
                right += p;

                if (right >= n) {
                    break;
                }

                Integer id = idMap.get(removed);
                if (id != null) {
                    if (diff[id] >= 0) {
                        missing++;
                    }
                    diff[id]++;
                }

                int added = a[right];
                id = idMap.get(added);

                if (id != null) {
                    if (diff[id] > 0) {
                        missing--;
                    }
                    diff[id]--;
                }
            }
        }

        Collections.sort(ans);

        StringBuilder sb = new StringBuilder();
        sb.append(ans.size()).append("\n");

        for (int x : ans) {
            sb.append(x).append(" ");
        }

        System.out.println(sb);
    }

    private static int nextInt() throws IOException {
        int c;

        do {
            c = br.read();
        } while (c <= ' ');

        int num = 0;
        while (c > ' ') {
            num = num * 10 + c - '0';
            c = br.read();
        }

        return num;
    }


    class Solution {
        public int[] twoSum(int[] nums, int target) {
            Map<Integer, Integer> map = new HashMap<>();
            for (int i = 0; i < nums.length; i++) {
                if (map.containsKey(target - nums[i])) {
                    return new int[]{map.get(target - nums[i]), i};
                }
                map.put(nums[i], i);
            }
            return new int[]{-1, -1};
        }
    }
}