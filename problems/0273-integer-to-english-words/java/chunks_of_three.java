class Solution {
    private static final String[] BELOW_20 = {"", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight",
        "Nine", "Ten", "Eleven", "Twelve", "Thirteen", "Fourteen", "Fifteen", "Sixteen", "Seventeen", "Eighteen",
        "Nineteen"};
    private static final String[] TENS = {"", "", "Twenty", "Thirty", "Forty", "Fifty", "Sixty", "Seventy", "Eighty",
        "Ninety"};
    private static final String[] UNITS = {"", "Thousand", "Million", "Billion"};

    public String numberToWords(int num) {
        if (num == 0) {
            return "Zero";
        }
        List<String> groups = new ArrayList<>(); // highest group first
        for (int unit = 0; num > 0; unit++, num /= 1000) {
            int chunk = num % 1000;
            if (chunk != 0) { // an empty group ("000") contributes nothing, not even its unit word
                String text = threeDigits(chunk);
                groups.add(0, UNITS[unit].isEmpty() ? text : text + " " + UNITS[unit]);
            }
        }
        return String.join(" ", groups);
    }

    /** Words for 1..999. */
    private String threeDigits(int n) {
        List<String> words = new ArrayList<>();
        if (n >= 100) {
            words.add(BELOW_20[n / 100]);
            words.add("Hundred");
            n %= 100;
        }
        if (n >= 20) {
            words.add(TENS[n / 10]);
            n %= 10;
        }
        if (n > 0) {
            words.add(BELOW_20[n]); // 1..19 in one word
        }
        return String.join(" ", words);
    }
}
