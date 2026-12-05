class Solution {
    private int[] tree;
    private int size;

    public int countGoodSubseq(int[] nums, int p, int[][] queries) {
        int n = nums.length;
        size = 1;
        while (size < n) {
            size *= 2;
        }
        tree = new int[2 * size]; // gcd of the multiples of p (others count as 0)
        int multiples = 0;
        for (int i = 0; i < n; i++) {
            if (nums[i] % p == 0) {
                tree[size + i] = nums[i];
                multiples++;
            }
        }
        for (int i = size - 1; i >= 1; i--) {
            tree[i] = gcd(tree[2 * i], tree[2 * i + 1]);
        }
        int answer = 0;
        for (int[] q : queries) {
            int i = q[0];
            if (nums[i] % p == 0) {
                multiples--;
            }
            nums[i] = q[1];
            if (nums[i] % p == 0) {
                multiples++;
            }
            set(i, nums[i] % p == 0 ? nums[i] : 0);
            if (multiples == 0 || tree[1] != p) {
                continue; // every usable subset has a gcd that is a larger multiple of p
            }
            if (multiples < n || n >= 8 || leaveOneOut(nums, p)) {
                answer++;
            }
        }
        return answer;
    }

    /** All numbers are multiples of p and their gcd is p: can n - 1 of them still reach p? */
    private boolean leaveOneOut(int[] nums, int p) {
        for (int skip = 0; skip < nums.length; skip++) {
            int g = 0;
            for (int j = 0; j < nums.length; j++) {
                if (j != skip) {
                    g = gcd(g, nums[j]);
                }
            }
            if (g == p) {
                return true;
            }
        }
        return false;
    }

    private void set(int i, int v) {
        i += size;
        tree[i] = v;
        for (i /= 2; i >= 1; i /= 2) {
            tree[i] = gcd(tree[2 * i], tree[2 * i + 1]);
        }
    }

    private int gcd(int a, int b) {
        while (b != 0) {
            int t = a % b;
            a = b;
            b = t;
        }
        return a;
    }
}
