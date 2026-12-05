class Solution {
    public List<String> twoEditWords(String[] queries, String[] dictionary) {
        List<String> res = new ArrayList<>();
        for (String q : queries) {
            for (String w : dictionary) {
                int diff = 0;
                for (int i = 0; i < q.length() && diff <= 2; i++) {
                    if (q.charAt(i) != w.charAt(i)) {
                        diff++;
                    }
                }
                if (diff <= 2) {
                    res.add(q); // at most two letters need changing
                    break;
                }
            }
        }
        return res;
    }
}
