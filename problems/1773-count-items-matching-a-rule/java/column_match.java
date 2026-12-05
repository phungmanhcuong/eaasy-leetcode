class Solution {
    public int countMatches(List<List<String>> items, String ruleKey, String ruleValue) {
        int col = ruleKey.equals("type") ? 0 : ruleKey.equals("color") ? 1 : 2;
        int count = 0;
        for (List<String> item : items) {
            if (item.get(col).equals(ruleValue)) {
                count++;
            }
        }
        return count;
    }
}
