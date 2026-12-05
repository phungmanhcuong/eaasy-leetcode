class Solution {
    public String clearStars(String s) {
        int n = s.length();
        boolean[] gone = new boolean[n];
        // smallest letter first; among equal letters, the rightmost one (deleting it keeps the result smaller)
        PriorityQueue<Integer> heap = new PriorityQueue<>((a, b) ->
                s.charAt(a) != s.charAt(b) ? Character.compare(s.charAt(a), s.charAt(b)) : Integer.compare(b, a));
        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == '*') {
                gone[i] = true;
                gone[heap.poll()] = true; // delete the smallest letter to the left
            } else {
                heap.add(i);
            }
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            if (!gone[i]) {
                sb.append(s.charAt(i));
            }
        }
        return sb.toString();
    }
}
