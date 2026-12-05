class Solution {
    public int numUniqueEmails(String[] emails) {
        Set<String> seen = new HashSet<>();
        for (String email : emails) {
            int at = email.indexOf('@');
            StringBuilder local = new StringBuilder();
            for (int i = 0; i < at; i++) {
                char c = email.charAt(i);
                if (c == '+') {
                    break; // everything after the first plus is ignored
                }
                if (c != '.') {
                    local.append(c); // dots in the local name are ignored
                }
            }
            seen.add(local + email.substring(at)); // the domain is kept as it is
        }
        return seen.size();
    }
}
