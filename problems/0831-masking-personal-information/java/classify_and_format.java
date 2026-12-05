class Solution {
    public String maskPII(String s) {
        int at = s.indexOf('@');
        if (at >= 0) {
            String lower = s.toLowerCase();
            // first letter, five stars whatever the real length, last letter of the name, then the domain
            return lower.charAt(0) + "*****" + lower.charAt(at - 1) + lower.substring(at);
        }
        StringBuilder digits = new StringBuilder();
        for (char c : s.toCharArray()) {
            if (Character.isDigit(c)) {
                digits.append(c);
            }
        }
        String local = "***-***-" + digits.substring(digits.length() - 4);
        int country = digits.length() - 10; // digits of the country code
        if (country == 0) {
            return local;
        }
        return "+" + "*".repeat(country) + "-" + local;
    }
}
