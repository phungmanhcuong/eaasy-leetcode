class Solution {
    private int[] parent;

    public int[] groupStrings(String[] words) {
        int n = words.length;
        parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }
        int[] mask = new int[n];
        Map<Integer, Integer> owner = new HashMap<>(); // mask -> a word with that mask
        for (int i = 0; i < n; i++) {
            for (char c : words[i].toCharArray()) {
                mask[i] |= 1 << (c - 'a');
            }
            Integer j = owner.putIfAbsent(mask[i], i);
            if (j != null) {
                union(i, j); // the same letters: replace a letter by itself
            }
        }
        Map<Integer, Integer> wildcard = new HashMap<>(); // mask with one letter removed -> a word
        for (int i = 0; i < n; i++) {
            for (int b = 0; b < 26; b++) {
                if ((mask[i] >> b & 1) == 0) {
                    continue;
                }
                int smaller = mask[i] ^ (1 << b);
                Integer j = owner.get(smaller);
                if (j != null) {
                    union(i, j); // remove one letter (and, the other way round, add one)
                }
                Integer w = wildcard.putIfAbsent(smaller, i);
                if (w != null) {
                    union(i, w); // both become `smaller` after removing a letter: replace one letter
                }
            }
        }
        Map<Integer, Integer> size = new HashMap<>();
        int largest = 0;
        for (int i = 0; i < n; i++) {
            largest = Math.max(largest, size.merge(find(i), 1, Integer::sum));
        }
        return new int[] {size.size(), largest};
    }

    private int find(int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }

    private void union(int a, int b) {
        parent[find(a)] = find(b);
    }
}
