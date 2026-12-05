class Solution {
    public String mapWordWeights(String[] words, int[] weights) {
        StringBuilder res = new StringBuilder();
        for (String w : words) {
            int sum = 0;
            for (char c : w.toCharArray()) {
                sum += weights[c - 'a'];
            }
            res.append((char) ('z' - sum % 26)); // 0 -> 'z', 25 -> 'a'
        }
        return res.toString();
    }
}
