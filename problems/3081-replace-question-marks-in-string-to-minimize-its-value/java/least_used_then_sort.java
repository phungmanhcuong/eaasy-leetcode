class Solution {
    public String minimizeStringValue(String s) {
        int[] count = new int[26];
        for (char c : s.toCharArray()) {
            if (c != '?') {
                count[c - 'a']++;
            }
        }
        PriorityQueue<int[]> heap = new PriorityQueue<>((a, b) -> a[0] != b[0] ? a[0] - b[0] : a[1] - b[1]);
        for (int c = 0; c < 26; c++) {
            heap.add(new int[] {count[c], c}); // (times used, letter)
        }
        List<Character> chosen = new ArrayList<>();
        for (char c : s.toCharArray()) {
            if (c == '?') {
                int[] top = heap.poll(); // the least used letter
                chosen.add((char) ('a' + top[1]));
                top[0]++;
                heap.add(top);
            }
        }
        Collections.sort(chosen); // same letters, smallest string
        StringBuilder sb = new StringBuilder();
        int k = 0;
        for (char c : s.toCharArray()) {
            sb.append(c == '?' ? chosen.get(k++) : c);
        }
        return sb.toString();
    }
}
