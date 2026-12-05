class Solution {
    public long distinctNames(String[] ideas) {
        List<Set<String>> groups = new ArrayList<>(); // first letter -> the rest of each word
        for (int c = 0; c < 26; c++) {
            groups.add(new HashSet<>());
        }
        for (String w : ideas) {
            groups.get(w.charAt(0) - 'a').add(w.substring(1));
        }
        long total = 0;
        for (int a = 0; a < 26; a++) {
            for (int b = a + 1; b < 26; b++) {
                long common = 0; // suffixes in both groups: swapping would rebuild an existing word
                for (String s : groups.get(a)) {
                    if (groups.get(b).contains(s)) {
                        common++;
                    }
                }
                total += 2 * (groups.get(a).size() - common) * (groups.get(b).size() - common); // both orders
            }
        }
        return total;
    }
}
