class Solution {
    public List<String> letterCasePermutation(String s) {
        List<Integer> letters = new ArrayList<>(); // positions that hold a letter
        for (int i = 0; i < s.length(); i++) {
            if (Character.isLetter(s.charAt(i))) {
                letters.add(i);
            }
        }
        List<String> res = new ArrayList<>();
        for (int mask = 0; mask < (1 << letters.size()); mask++) {
            char[] chars = s.toLowerCase().toCharArray();
            for (int b = 0; b < letters.size(); b++) {
                if ((mask >> b & 1) == 1) {
                    int pos = letters.get(b);
                    chars[pos] = Character.toUpperCase(chars[pos]); // bit b set: letter b is upper case
                }
            }
            res.add(new String(chars));
        }
        return res;
    }
}
