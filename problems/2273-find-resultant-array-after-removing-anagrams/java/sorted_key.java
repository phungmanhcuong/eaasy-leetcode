class Solution {
    public List<String> removeAnagrams(String[] words) {
        List<String> res = new ArrayList<>();
        String lastKey = "";
        for (String w : words) {
            char[] c = w.toCharArray();
            Arrays.sort(c);
            String key = new String(c); // anagrams have the same sorted letters
            if (!key.equals(lastKey)) {
                res.add(w);
                lastKey = key;
            }
        }
        return res;
    }
}
