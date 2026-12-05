class Solution {
    private static class Node {
        Node[] next = new Node[26];
        int count; // how many words have this prefix
    }

    public int[] sumPrefixScores(String[] words) {
        Node root = new Node();
        for (String w : words) {
            Node v = root;
            for (char c : w.toCharArray()) {
                if (v.next[c - 'a'] == null) {
                    v.next[c - 'a'] = new Node();
                }
                v = v.next[c - 'a'];
                v.count++;
            }
        }
        int[] res = new int[words.length];
        for (int i = 0; i < words.length; i++) {
            Node v = root;
            for (char c : words[i].toCharArray()) {
                v = v.next[c - 'a'];
                res[i] += v.count; // every word sharing this prefix adds 1
            }
        }
        return res;
    }
}
