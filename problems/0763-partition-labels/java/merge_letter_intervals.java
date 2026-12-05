class Solution {
    public List<Integer> partitionLabels(String s) {
        int[] first = new int[26];
        int[] last = new int[26];
        Arrays.fill(first, -1);
        for (int i = 0; i < s.length(); i++) {
            int c = s.charAt(i) - 'a';
            if (first[c] < 0) {
                first[c] = i;
            }
            last[c] = i;
        }
        List<int[]> intervals = new ArrayList<>();
        for (int c = 0; c < 26; c++) {
            if (first[c] >= 0) {
                intervals.add(new int[] {first[c], last[c]});
            }
        }
        intervals.sort((a, b) -> Integer.compare(a[0], b[0]));
        List<Integer> res = new ArrayList<>();
        int start = intervals.get(0)[0];
        int end = intervals.get(0)[1];
        for (int[] in : intervals) {
            if (in[0] > end) { // no overlap with the part being built: close it
                res.add(end - start + 1);
                start = in[0];
                end = in[1];
            } else {
                end = Math.max(end, in[1]);
            }
        }
        res.add(end - start + 1);
        return res;
    }
}
