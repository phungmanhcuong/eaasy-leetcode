class Solution {
    public int maxBalancedShipments(int[] weight) {
        int count = 0;
        int top = 0; // largest weight since the last shipment
        for (int w : weight) {
            if (w < top) {
                count++; // the last parcel is lighter than the largest: balanced
                top = 0; // start a new shipment
            } else {
                top = w;
            }
        }
        return count;
    }
}
