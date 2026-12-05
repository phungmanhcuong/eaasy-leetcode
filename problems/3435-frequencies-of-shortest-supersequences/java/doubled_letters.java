class Solution {
    public List<List<Integer>> supersequences(String[] words) {
        int[] id = new int[26]; // letter -> small index
        Arrays.fill(id, -1);
        int[] letter = new int[26];
        int count = 0;
        for (String w : words) {
            for (char ch : w.toCharArray()) {
                if (id[ch - 'a'] == -1) {
                    letter[count] = ch - 'a';
                    id[ch - 'a'] = count++;
                }
            }
        }
        int[] before = new int[count]; // before[v]: letters that must come before v
        for (String w : words) {
            before[id[w.charAt(1) - 'a']] |= 1 << id[w.charAt(0) - 'a'];
        }
        List<List<Integer>> res = new ArrayList<>();
        int bestSize = Integer.MAX_VALUE;
        for (int twice = 0; twice < (1 << count); twice++) { // letters used twice
            int size = Integer.bitCount(twice);
            if (size > bestSize || !noCycle(before, ((1 << count) - 1) & ~twice)) {
                continue;
            }
            if (size < bestSize) {
                bestSize = size;
                res.clear();
            }
            Integer[] freq = new Integer[26];
            Arrays.fill(freq, 0);
            for (int i = 0; i < count; i++) {
                freq[letter[i]] = (twice >> i & 1) == 1 ? 2 : 1;
            }
            res.add(Arrays.asList(freq));
        }
        return res;
    }

    /** Can the letters in once be ordered so every rule between them holds? (Remove letters with nothing left before them.) */
    private boolean noCycle(int[] before, int once) {
        int left = once;
        boolean moved = true;
        while (left != 0 && moved) {
            moved = false;
            for (int v = 0; v < before.length; v++) {
                if ((left >> v & 1) == 1 && (before[v] & left) == 0) {
                    left &= ~(1 << v);
                    moved = true;
                }
            }
        }
        return left == 0;
    }
}
