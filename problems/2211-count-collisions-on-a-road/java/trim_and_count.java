class Solution {
    public int countCollisions(String directions) {
        int i = 0;
        int j = directions.length() - 1;
        while (i <= j && directions.charAt(i) == 'L') {
            i++; // drives off to the left, never hits anything
        }
        while (j >= i && directions.charAt(j) == 'R') {
            j--; // drives off to the right
        }
        int count = 0;
        for (int k = i; k <= j; k++) {
            if (directions.charAt(k) != 'S') {
                count++; // every moving car in between crashes and stops: 1 point each
            }
        }
        return count;
    }
}
