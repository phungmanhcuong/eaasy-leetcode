class Solution {
    public int minimumOperationsToMakeKPeriodic(String word, int k) {
        Map<String, Integer> count = new HashMap<>();
        int most = 0;
        for (int i = 0; i < word.length(); i += k) {
            most = Math.max(most, count.merge(word.substring(i, i + k), 1, Integer::sum));
        }
        return word.length() / k - most; // replace every block that is not the most common one
    }
}
