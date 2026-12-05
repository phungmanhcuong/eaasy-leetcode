class Solution {
    public boolean reportSpam(String[] message, String[] bannedWords) {
        Set<String> banned = new HashSet<>(Arrays.asList(bannedWords));
        int count = 0;
        for (String w : message) {
            if (banned.contains(w) && ++count == 2) { // repeated words count each time
                return true;
            }
        }
        return false;
    }
}
