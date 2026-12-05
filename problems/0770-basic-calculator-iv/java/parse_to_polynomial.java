class Solution {
    private final List<String> tokens = new ArrayList<>();
    private int pos = 0;
    private final Map<String, Integer> values = new HashMap<>();

    public List<String> basicCalculatorIV(String expression, String[] evalvars, int[] evalints) {
        for (int i = 0; i < evalvars.length; i++) {
            values.put(evalvars[i], evalints[i]);
        }
        // tokenise: numbers, names, and the single characters ( ) + - *
        for (int i = 0; i < expression.length(); ) {
            char c = expression.charAt(i);
            if (c == ' ') {
                i++;
            } else if (Character.isLetterOrDigit(c)) {
                int j = i;
                while (j < expression.length() && Character.isLetterOrDigit(expression.charAt(j))) {
                    j++;
                }
                tokens.add(expression.substring(i, j));
                i = j;
            } else {
                tokens.add(String.valueOf(c));
                i++;
            }
        }
        Map<List<String>, Integer> poly = expr();
        List<List<String>> terms = new ArrayList<>();
        for (Map.Entry<List<String>, Integer> e : poly.entrySet()) {
            if (e.getValue() != 0) {
                terms.add(e.getKey());
            }
        }
        terms.sort((a, b) -> {
            if (a.size() != b.size()) {
                return b.size() - a.size(); // higher degree first
            }
            for (int i = 0; i < a.size(); i++) {
                int cmp = a.get(i).compareTo(b.get(i));
                if (cmp != 0) {
                    return cmp; // then alphabetical by the variables
                }
            }
            return 0;
        });
        List<String> res = new ArrayList<>();
        for (List<String> term : terms) {
            StringBuilder sb = new StringBuilder().append(poly.get(term));
            for (String v : term) {
                sb.append('*').append(v);
            }
            res.add(sb.toString());
        }
        return res;
    }

    /** expr := term (("+" | "-") term)* */
    private Map<List<String>, Integer> expr() {
        Map<List<String>, Integer> p = term();
        while (pos < tokens.size() && (tokens.get(pos).equals("+") || tokens.get(pos).equals("-"))) {
            int sign = tokens.get(pos++).equals("+") ? 1 : -1;
            for (Map.Entry<List<String>, Integer> e : term().entrySet()) {
                p.merge(e.getKey(), sign * e.getValue(), Integer::sum);
            }
        }
        return p;
    }

    /** term := atom ("*" atom)* */
    private Map<List<String>, Integer> term() {
        Map<List<String>, Integer> p = atom();
        while (pos < tokens.size() && tokens.get(pos).equals("*")) {
            pos++;
            Map<List<String>, Integer> q = atom();
            Map<List<String>, Integer> product = new HashMap<>();
            for (Map.Entry<List<String>, Integer> a : p.entrySet()) {
                for (Map.Entry<List<String>, Integer> b : q.entrySet()) {
                    List<String> vars = new ArrayList<>(a.getKey());
                    vars.addAll(b.getKey());
                    Collections.sort(vars); // canonical form: a*b and b*a are the same term
                    product.merge(vars, a.getValue() * b.getValue(), Integer::sum);
                }
            }
            p = product;
        }
        return p;
    }

    /** atom := number | variable | "(" expr ")" */
    private Map<List<String>, Integer> atom() {
        String tok = tokens.get(pos++);
        Map<List<String>, Integer> p = new HashMap<>();
        if (tok.equals("(")) {
            p = expr();
            pos++; // ")"
        } else if (Character.isDigit(tok.charAt(0))) {
            p.put(new ArrayList<>(), Integer.parseInt(tok));
        } else if (values.containsKey(tok)) {
            p.put(new ArrayList<>(), values.get(tok));
        } else {
            p.put(new ArrayList<>(List.of(tok)), 1);
        }
        return p;
    }
}
