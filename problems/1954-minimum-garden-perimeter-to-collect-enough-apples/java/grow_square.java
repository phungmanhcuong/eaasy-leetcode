class Solution {
    public long minimumPerimeter(long neededApples) {
        long k = 1; // the square goes from -k to k
        while (2 * k * (k + 1) * (2 * k + 1) < neededApples) {
            k++;
        }
        return 8 * k;
    }
}
