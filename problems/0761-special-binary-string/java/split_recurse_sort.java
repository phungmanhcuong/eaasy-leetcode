class Solution {
    public String makeLargestSpecial(String s) {
        List<String> blocks = new ArrayList<>();
        int balance = 0;
        int start = 0;
        for (int i = 0; i < s.length(); i++) {
            balance += s.charAt(i) == '1' ? 1 : -1;
            if (balance == 0) { // a top-level special block ends here: 1 + inside + 0
                blocks.add("1" + makeLargestSpecial(s.substring(start + 1, i)) + "0");
                start = i + 1;
            }
        }
        blocks.sort(Collections.reverseOrder()); // adjacent blocks may be swapped freely: largest first
        return String.join("", blocks);
    }
}
