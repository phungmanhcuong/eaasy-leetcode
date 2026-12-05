class Solution {
    private final int[] parent = new int[26];

    public String smallestEquivalentString(String s1, String s2, String baseStr) {
        for (int i = 0; i < 26; i++) {
            parent[i] = i;
        }
        for (int i = 0; i < s1.length(); i++) {
            int a = find(s1.charAt(i) - 'a');
            int b = find(s2.charAt(i) - 'a');
            if (a < b) {
                parent[b] = a; // the smaller letter stays the representative of the class
            } else {
                parent[a] = b;
            }
        }
        StringBuilder sb = new StringBuilder();
        for (char c : baseStr.toCharArray()) {
            sb.append((char) ('a' + find(c - 'a')));
        }
        return sb.toString();
    }

    private int find(int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }
}
