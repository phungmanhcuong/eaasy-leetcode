class Solution {
    private int[] parent;

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }
        for (List<Integer> p : pairs) {
            parent[find(p.get(0))] = find(p.get(1));
        }
        Map<Integer, List<Integer>> groups = new HashMap<>(); // root -> its positions, in increasing order
        for (int i = 0; i < n; i++) {
            groups.computeIfAbsent(find(i), k -> new ArrayList<>()).add(i);
        }
        char[] res = new char[n];
        for (List<Integer> positions : groups.values()) {
            char[] letters = new char[positions.size()];
            for (int k = 0; k < letters.length; k++) {
                letters[k] = s.charAt(positions.get(k));
            }
            Arrays.sort(letters);
            for (int k = 0; k < letters.length; k++) {
                res[positions.get(k)] = letters[k]; // the smallest letters go to the earliest positions
            }
        }
        return new String(res);
    }

    private int find(int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }
}
