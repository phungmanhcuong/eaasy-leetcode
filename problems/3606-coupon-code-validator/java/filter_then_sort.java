class Solution {
    public List<String> validateCoupons(String[] code, String[] businessLine, boolean[] isActive) {
        List<String> order = List.of("electronics", "grocery", "pharmacy", "restaurant");
        List<String[]> keep = new ArrayList<>(); // {rank, code}
        for (int i = 0; i < code.length; i++) {
            int rank = order.indexOf(businessLine[i]);
            if (isActive[i] && rank >= 0 && validCode(code[i])) {
                keep.add(new String[] {String.valueOf(rank), code[i]});
            }
        }
        keep.sort((a, b) -> !a[0].equals(b[0]) ? a[0].compareTo(b[0]) : a[1].compareTo(b[1]));
        List<String> res = new ArrayList<>();
        for (String[] k : keep) {
            res.add(k[1]);
        }
        return res;
    }

    private boolean validCode(String s) {
        if (s.isEmpty()) {
            return false;
        }
        for (char c : s.toCharArray()) {
            if (!(Character.isLetterOrDigit(c) || c == '_')) {
                return false;
            }
        }
        return true;
    }
}
