class Solution {
    private String[] tokens;
    private int pos = 0;
    private final Deque<Map<String, Integer>> scopes = new ArrayDeque<>(); // innermost scope first

    public int evaluate(String expression) {
        tokens = expression.replace("(", " ( ").replace(")", " ) ").trim().split("\\s+");
        return parse();
    }

    private int lookup(String name) {
        for (Map<String, Integer> scope : scopes) { // from the innermost scope outwards
            Integer value = scope.get(name);
            if (value != null) {
                return value;
            }
        }
        throw new IllegalStateException("unbound variable " + name);
    }

    /** Evaluates the expression that starts at tokens[pos] and moves pos past it. */
    private int parse() {
        String tok = tokens[pos];
        if (!tok.equals("(")) {
            pos++;
            char c = tok.charAt(0);
            return c == '-' || Character.isDigit(c) ? Integer.parseInt(tok) : lookup(tok);
        }
        pos++; // "("
        String op = tokens[pos++];
        int value;
        if (op.equals("add") || op.equals("mult")) {
            int a = parse();
            int b = parse();
            value = op.equals("add") ? a + b : a * b;
        } else { // let
            scopes.push(new HashMap<>());
            while (true) {
                // the body is the last item: it starts with "(" or is directly followed by ")"
                if (tokens[pos].equals("(") || tokens[pos + 1].equals(")")) {
                    value = parse();
                    break;
                }
                String name = tokens[pos++];
                int bound = parse(); // evaluated with the bindings made so far
                scopes.peek().put(name, bound);
            }
            scopes.pop();
        }
        pos++; // ")"
        return value;
    }
}
