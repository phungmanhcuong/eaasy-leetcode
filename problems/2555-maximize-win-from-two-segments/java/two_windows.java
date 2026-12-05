class Solution {
    public int maximizeWin(int[] prizePositions, int k) {
        int n = prizePositions.length;
        int[] best = new int[n + 1]; // best[i]: most prizes in one segment using only prizes before i
        int answer = 0;
        int left = 0;
        for (int right = 0; right < n; right++) {
            while (prizePositions[right] - prizePositions[left] > k) {
                left++; // the segment ending at right covers prizes left..right
            }
            int here = right - left + 1;
            answer = Math.max(answer, here + best[left]); // plus the best segment entirely before it
            best[right + 1] = Math.max(best[right], here);
        }
        return answer;
    }
}
