class Solution {
    public int numSpecialEquivGroups(String[] words) {
        Set<String> groups = new HashSet<>();
        for (String w : words) {
            StringBuilder even = new StringBuilder();
            StringBuilder odd = new StringBuilder();
            for (int i = 0; i < w.length(); i++) {
                (i % 2 == 0 ? even : odd).append(w.charAt(i));
            }
            char[] e = even.toString().toCharArray();
            char[] o = odd.toString().toCharArray();
            Arrays.sort(e);
            Arrays.sort(o);
            groups.add(new String(e) + "|" + new String(o)); // the same for every word of one group
        }
        return groups.size();
    }
}
