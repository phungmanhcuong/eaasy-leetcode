class Solution {
    public int minSwapsCouples(int[] row) {
        int[] seats = row.clone();
        int n = seats.length;
        int[] at = new int[n]; // at[person]: the seat where the person currently sits
        for (int i = 0; i < n; i++) {
            at[seats[i]] = i;
        }
        int swaps = 0;
        for (int i = 0; i < n; i += 2) {
            int partner = seats[i] ^ 1; // couples are (0,1), (2,3), ...: flip the lowest bit
            if (seats[i + 1] == partner) {
                continue;
            }
            int j = at[partner]; // bring the partner next to seats[i]
            int moved = seats[i + 1];
            seats[j] = moved;
            at[moved] = j;
            seats[i + 1] = partner;
            at[partner] = i + 1;
            swaps++;
        }
        return swaps;
    }
}
