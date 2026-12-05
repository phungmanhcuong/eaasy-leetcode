class Solution {
    public String discountPrices(String sentence, int discount) {
        String[] words = sentence.split(" ");
        for (int i = 0; i < words.length; i++) {
            String w = words[i];
            if (w.length() > 1 && w.charAt(0) == '$' && w.substring(1).chars().allMatch(Character::isDigit)) {
                long cents = Long.parseLong(w.substring(1)) * (100 - discount); // exact: no fractions
                words[i] = "$" + cents / 100 + "." + String.format("%02d", cents % 100);
            }
        }
        return String.join(" ", words);
    }
}
