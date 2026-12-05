class Solution {
    private String s;
    private int pos;

    public List<String> braceExpansionII(String expression) {
        s = expression;
        pos = 0;
        return new ArrayList<>(new TreeSet<>(parseUnion())); // sorted, without duplicates
    }

    /** union := term (',' term)* */
    private Set<String> parseUnion() {
        Set<String> result = new HashSet<>(parseTerm());
        while (pos < s.length() && s.charAt(pos) == ',') {
            pos++;
            result.addAll(parseTerm());
        }
        return result;
    }

    /** term := factor+ ; factor := letter | '{' union '}' */
    private Set<String> parseTerm() {
        Set<String> result = new HashSet<>();
        result.add("");
        while (pos < s.length() && s.charAt(pos) != ',' && s.charAt(pos) != '}') {
            Set<String> factor;
            if (s.charAt(pos) == '{') {
                pos++; // '{'
                factor = parseUnion();
                pos++; // '}'
            } else {
                factor = Set.of(String.valueOf(s.charAt(pos++)));
            }
            Set<String> product = new HashSet<>();
            for (String a : result) {
                for (String b : factor) {
                    product.add(a + b); // concatenation of every pair
                }
            }
            result = product;
        }
        return result;
    }
}
