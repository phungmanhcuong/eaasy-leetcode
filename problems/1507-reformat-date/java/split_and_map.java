class Solution {
    public String reformatDate(String date) {
        String[] parts = date.split(" ");
        String months = "JanFebMarAprMayJunJulAugSepOctNovDec";
        int month = months.indexOf(parts[1]) / 3 + 1; // each name takes 3 letters
        int day = Integer.parseInt(parts[0].substring(0, parts[0].length() - 2)); // drop "st", "nd", "rd", "th"
        return String.format("%s-%02d-%02d", parts[2], month, day);
    }
}
