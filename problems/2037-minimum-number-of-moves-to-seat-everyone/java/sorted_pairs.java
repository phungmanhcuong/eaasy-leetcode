class Solution {
    public int minMovesToSeat(int[] seats, int[] students) {
        int[] a = seats.clone();
        int[] b = students.clone();
        Arrays.sort(a);
        Arrays.sort(b);
        int moves = 0;
        for (int i = 0; i < a.length; i++) {
            moves += Math.abs(a[i] - b[i]); // the i-th smallest student takes the i-th smallest seat
        }
        return moves;
    }
}
