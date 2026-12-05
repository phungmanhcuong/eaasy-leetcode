class Solution {
    public int minimumPushes(String word) {
        Integer[] freq = new Integer[26];
        Arrays.fill(freq, 0);
        for (char c : word.toCharArray()) {
            freq[c - 'a']++;
        }
        Arrays.sort(freq, Collections.reverseOrder()); // most used letters first
        int pushes = 0;
        for (int i = 0; i < 26; i++) {
            pushes += freq[i] * (i / 8 + 1); // 8 keys per round of presses
        }
        return pushes;
    }
}
