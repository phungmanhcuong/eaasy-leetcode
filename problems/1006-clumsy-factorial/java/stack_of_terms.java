class Solution {
    public int clumsy(int n) {
        Deque<Integer> terms = new ArrayDeque<>(); // the additive terms; their sum is the result
        terms.push(n);
        int op = 0; // 0: *, 1: /, 2: +, 3: -   in rotation
        for (int x = n - 1; x >= 1; x--, op = (op + 1) % 4) {
            if (op == 0) {
                terms.push(terms.pop() * x);
            } else if (op == 1) {
                terms.push(terms.pop() / x); // Java division truncates toward zero, as required
            } else if (op == 2) {
                terms.push(x);
            } else {
                terms.push(-x); // a new term with a minus sign; later * and / act on it
            }
        }
        int sum = 0;
        for (int t : terms) {
            sum += t;
        }
        return sum;
    }
}
