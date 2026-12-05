class Solution {
    public int largestInteger(int num) {
        char[] d = String.valueOf(num).toCharArray();
        List<Character> odd = new ArrayList<>();
        List<Character> even = new ArrayList<>();
        for (char c : d) {
            if ((c - '0') % 2 == 1) {
                odd.add(c);
            } else {
                even.add(c);
            }
        }
        odd.sort(Collections.reverseOrder()); // the largest digits first
        even.sort(Collections.reverseOrder());
        int oi = 0;
        int ei = 0;
        for (int i = 0; i < d.length; i++) {
            d[i] = (d[i] - '0') % 2 == 1 ? odd.get(oi++) : even.get(ei++); // each place keeps its parity
        }
        return Integer.parseInt(new String(d));
    }
}
