class Solution {
    public String solveEquation(String equation) {
        String[] sides = equation.split("=");
        int[] left = collect(sides[0]);
        int[] right = collect(sides[1]);
        int a = left[0] - right[0]; // a * x = b
        int b = right[1] - left[1];
        if (a == 0) {
            return b == 0 ? "Infinite solutions" : "No solution";
        }
        return "x=" + b / a; // the statement guarantees an integer solution
    }

    /** Returns {coefficient of x, constant} of one side. */
    private int[] collect(String side) {
        int coef = 0;
        int constant = 0;
        int i = 0;
        int n = side.length();
        while (i < n) {
            int sign = 1;
            if (side.charAt(i) == '+' || side.charAt(i) == '-') {
                sign = side.charAt(i) == '-' ? -1 : 1;
                i++;
            }
            int start = i;
            int num = 0;
            while (i < n && Character.isDigit(side.charAt(i))) {
                num = num * 10 + (side.charAt(i++) - '0');
            }
            if (i < n && side.charAt(i) == 'x') {
                coef += sign * (i == start ? 1 : num); // a bare "x" means 1x; "0x" keeps its 0
                i++;
            } else {
                constant += sign * num;
            }
        }
        return new int[] {coef, constant};
    }
}
