class Solution {
    public String shortestCompletingWord(String licensePlate, String[] words) {
        int[] need = new int[26];
        for (char c : licensePlate.toLowerCase().toCharArray()) {
            if (c >= 'a' && c <= 'z') {
                need[c - 'a']++;
            }
        }
        String[] sorted = words.clone();
        Arrays.sort(sorted, (a, b) -> Integer.compare(a.length(), b.length())); // stable: ties keep input order
        for (String w : sorted) {
            int[] left = need.clone();
            for (char c : w.toCharArray()) {
                left[c - 'a']--;
            }
            boolean covers = true;
            for (int x : left) {
                if (x > 0) {
                    covers = false;
                    break;
                }
            }
            if (covers) {
                return w;
            }
        }
        return "";
    }
}
