class Solution {
    private final List<Integer> seq = new ArrayList<>();
    private String num;

    public List<Integer> splitIntoFibonacci(String num) {
        this.num = num;
        return build(0) ? seq : new ArrayList<>();
    }

    private boolean build(int pos) {
        if (pos == num.length()) {
            return seq.size() >= 3;
        }
        long value = 0;
        for (int end = pos; end < num.length(); end++) {
            if (end > pos && num.charAt(pos) == '0') {
                break; // no leading zeros
            }
            value = value * 10 + (num.charAt(end) - '0');
            if (value > Integer.MAX_VALUE) {
                break;
            }
            int size = seq.size();
            if (size >= 2) {
                long need = (long) seq.get(size - 1) + seq.get(size - 2);
                if (value < need) {
                    continue; // too small yet: take more digits
                }
                if (value > need) {
                    break; // already too large: more digits only make it larger
                }
            }
            seq.add((int) value);
            if (build(end + 1)) {
                return true;
            }
            seq.remove(seq.size() - 1);
        }
        return false;
    }
}
