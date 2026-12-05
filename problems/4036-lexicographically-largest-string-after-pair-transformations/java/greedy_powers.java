class Solution {
    public List<String> largestString(int[] nums) {
        List<String> res = new ArrayList<>();
        for (int x : nums) {
            StringBuilder sb = new StringBuilder();
            long left = x;
            for (int c = 25; c >= 0; c--) { // biggest letter first
                long size = 1L << c; // 'a' + c is made of 2^c original letters
                while (left >= size) {
                    sb.append((char) ('a' + c));
                    left -= size;
                    if (c < 25) {
                        break; // below z each letter is used at most once
                    }
                }
            }
            res.add(sb.toString());
        }
        return res;
    }
}
