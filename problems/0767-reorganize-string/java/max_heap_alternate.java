class Solution {
    public String reorganizeString(String s) {
        int[] count = new int[26];
        for (char c : s.toCharArray()) {
            count[c - 'a']++;
        }
        PriorityQueue<Integer> heap = new PriorityQueue<>((a, b) -> count[b] - count[a]); // most copies left on top
        for (int i = 0; i < 26; i++) {
            if (count[i] > 0) {
                heap.add(i);
            }
        }
        StringBuilder sb = new StringBuilder();
        int held = -1; // the letter placed last: kept out of the heap for one round
        while (!heap.isEmpty()) {
            int letter = heap.poll();
            sb.append((char) ('a' + letter));
            count[letter]--;
            if (held >= 0 && count[held] > 0) {
                heap.add(held); // it may be used again now
            }
            held = letter;
        }
        return sb.length() == s.length() ? sb.toString() : ""; // letters left over: impossible
    }
}
