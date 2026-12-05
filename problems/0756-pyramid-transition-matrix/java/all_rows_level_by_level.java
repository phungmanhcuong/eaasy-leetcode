class Solution {
    public boolean pyramidTransition(String bottom, List<String> allowed) {
        Map<String, List<Character>> tops = new HashMap<>();
        for (String a : allowed) {
            tops.computeIfAbsent(a.substring(0, 2), key -> new ArrayList<>()).add(a.charAt(2));
        }
        Set<String> level = new HashSet<>();
        level.add(bottom);
        for (int length = bottom.length(); length > 1; length--) {
            Set<String> above = new HashSet<>(); // every row that can stand on some row of this level
            for (String row : level) {
                List<String> partial = new ArrayList<>();
                partial.add("");
                for (int i = 0; i + 1 < row.length() && !partial.isEmpty(); i++) {
                    List<String> extended = new ArrayList<>();
                    for (char c : tops.getOrDefault(row.substring(i, i + 2), Collections.emptyList())) {
                        for (String p : partial) {
                            extended.add(p + c);
                        }
                    }
                    partial = extended;
                }
                above.addAll(partial);
            }
            if (above.isEmpty()) {
                return false;
            }
            level = above;
        }
        return true;
    }
}
