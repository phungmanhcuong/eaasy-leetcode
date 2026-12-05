class Solution {
    public double calculateTax(int[][] brackets, int income) {
        double tax = 0;
        int prev = 0; // the upper bound of the previous bracket
        for (int[] b : brackets) {
            int taxed = Math.min(income, b[0]) - prev; // the part of the income inside this bracket
            if (taxed <= 0) {
                break;
            }
            tax += taxed * b[1] / 100.0;
            prev = b[0];
        }
        return tax;
    }
}
