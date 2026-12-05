class Solution {
    private int[][] child; // trie: child[node][letter], 0 = none
    private int[] mark; // word index at the node, or -1
    private int[] pos; // pos[word] = its place in target
    private long total;

    public int minInversions(String[] words, int[] target) {
        int n = words.length;
        pos = new int[n];
        for (int i = 0; i < n; i++) {
            pos[target[i]] = i;
        }
        int cap = 1;
        for (String w : words) {
            cap += w.length();
        }
        child = new int[cap][10];
        mark = new int[cap];
        Arrays.fill(mark, -1);
        int size = 1;
        for (int i = 0; i < n; i++) {
            int node = 0;
            for (char c : words[i].toCharArray()) {
                if (child[node][c - 'a'] == 0) {
                    child[node][c - 'a'] = size++;
                }
                node = child[node][c - 'a'];
            }
            mark[node] = i;
        }
        total = 0;
        solve(0);
        return (int) total;
    }

    /** Adds the best inversions inside this subtree; returns its word positions, sorted. */
    private int[] solve(int node) {
        List<int[]> kids = new ArrayList<>();
        for (int c = 0; c < 10; c++) {
            if (child[node][c] != 0) {
                kids.add(solve(child[node][c]));
            }
        }
        int k = kids.size();
        long[][] cost = new long[k][k]; // cost[a][b] = inversions if subtree a comes before subtree b
        for (int a = 0; a < k; a++) {
            for (int b = 0; b < k; b++) {
                if (a != b) {
                    cost[a][b] = greaterPairs(kids.get(a), kids.get(b));
                }
            }
        }
        if (k > 1) {
            long[] best = new long[1 << k];
            Arrays.fill(best, Long.MAX_VALUE);
            best[0] = 0;
            long[][] add = new long[1 << k][k]; // add[mask][x] = cost of putting x after every subtree in mask
            for (int mask = 1; mask < 1 << k; mask++) {
                int low = Integer.numberOfTrailingZeros(mask);
                for (int x = 0; x < k; x++) {
                    add[mask][x] = add[mask & (mask - 1)][x] + cost[low][x];
                }
            }
            for (int mask = 0; mask < 1 << k; mask++) {
                if (best[mask] == Long.MAX_VALUE) {
                    continue;
                }
                for (int x = 0; x < k; x++) {
                    if ((mask >> x & 1) == 0) {
                        int next = mask | 1 << x;
                        best[next] = Math.min(best[next], best[mask] + add[mask][x]);
                    }
                }
            }
            total += best[(1 << k) - 1];
        }
        int[] merged = mergeAll(kids);
        if (mark[node] >= 0) {
            int p = pos[mark[node]];
            total += lowerCount(merged, p); // this word comes first, before every word below it
            merged = insert(merged, p);
        }
        return merged;
    }

    private long greaterPairs(int[] a, int[] b) { // pairs (x in a, y in b) with x > y; both sorted
        long count = 0;
        int j = 0;
        for (int x : a) {
            while (j < b.length && b[j] < x) {
                j++;
            }
            count += j;
        }
        return count;
    }

    private int lowerCount(int[] a, int v) {
        int lo = 0;
        int hi = a.length;
        while (lo < hi) {
            int mid = (lo + hi) / 2;
            if (a[mid] < v) {
                lo = mid + 1;
            } else {
                hi = mid;
            }
        }
        return lo;
    }

    private int[] insert(int[] a, int v) {
        int at = lowerCount(a, v);
        int[] r = new int[a.length + 1];
        System.arraycopy(a, 0, r, 0, at);
        r[at] = v;
        System.arraycopy(a, at, r, at + 1, a.length - at);
        return r;
    }

    private int[] mergeAll(List<int[]> lists) {
        int len = 0;
        for (int[] l : lists) {
            len += l.length;
        }
        int[] r = new int[len];
        int at = 0;
        for (int[] l : lists) {
            System.arraycopy(l, 0, r, at, l.length);
            at += l.length;
        }
        Arrays.sort(r);
        return r;
    }
}
