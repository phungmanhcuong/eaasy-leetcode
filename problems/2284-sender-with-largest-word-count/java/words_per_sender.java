class Solution {
    public String largestWordCount(String[] messages, String[] senders) {
        Map<String, Integer> words = new HashMap<>();
        for (int i = 0; i < messages.length; i++) {
            int count = 1; // words = spaces + 1
            for (char c : messages[i].toCharArray()) {
                if (c == ' ') {
                    count++;
                }
            }
            words.merge(senders[i], count, Integer::sum);
        }
        String best = "";
        int most = -1;
        for (Map.Entry<String, Integer> e : words.entrySet()) {
            int c = e.getValue();
            if (c > most || (c == most && e.getKey().compareTo(best) > 0)) { // ties: the larger name
                most = c;
                best = e.getKey();
            }
        }
        return best;
    }
}
