class Solution {
    public int[] numSmallerByFrequency(String[] queries, String[] words) {
        int[] values = new int[words.length];
        for (int i = 0; i < words.length; i++) {
            values[i] = f(words[i]);
        }
        Arrays.sort(values);
        int[] res = new int[queries.length];
        for (int i = 0; i < queries.length; i++) {
            int target = f(queries[i]);
            int lo = 0;
            int hi = values.length; // first index with values[index] > target
            while (lo < hi) {
                int mid = (lo + hi) >>> 1;
                if (values[mid] > target) {
                    hi = mid;
                } else {
                    lo = mid + 1;
                }
            }
            res[i] = values.length - lo;
        }
        return res;
    }

    private int f(String s) {
        char smallest = 'z' + 1;
        int count = 0;
        for (char c : s.toCharArray()) {
            if (c < smallest) {
                smallest = c;
                count = 1;
            } else if (c == smallest) {
                count++;
            }
        }
        return count;
    }
}
