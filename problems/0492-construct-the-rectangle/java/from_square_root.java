class Solution {
    public int[] constructRectangle(int area) {
        int width = (int) Math.sqrt(area); // the largest possible width: W <= L means W * W <= area
        while ((long) width * width > area) {
            width--; // guard against a rounded-up square root
        }
        while (area % width != 0) {
            width--; // the first divisor below the square root gives the closest pair
        }
        return new int[] {area / width, width};
    }
}
