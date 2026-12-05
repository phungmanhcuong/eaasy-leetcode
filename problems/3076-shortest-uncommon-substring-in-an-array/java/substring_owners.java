class Solution {
    public String[] shortestSubstrings(String[] arr) {
        Map<String, Integer> owners = new HashMap<>(); // substring -> how many strings contain it
        for (String s : arr) {
            Set<String> mine = new HashSet<>();
            for (int i = 0; i < s.length(); i++) {
                for (int j = i + 1; j <= s.length(); j++) {
                    mine.add(s.substring(i, j));
                }
            }
            for (String t : mine) {
                owners.merge(t, 1, Integer::sum); // count each string once
            }
        }
        String[] res = new String[arr.length];
        for (int k = 0; k < arr.length; k++) {
            String s = arr[k];
            String best = "";
            for (int i = 0; i < s.length(); i++) {
                for (int j = i + 1; j <= s.length(); j++) {
                    String t = s.substring(i, j);
                    if (owners.get(t) == 1 && (best.isEmpty() || t.length() < best.length()
                            || (t.length() == best.length() && t.compareTo(best) < 0))) {
                        best = t; // only this string has it
                    }
                }
            }
            res[k] = best;
        }
        return res;
    }
}
