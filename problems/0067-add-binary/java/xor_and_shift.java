class Solution {
    public String addBinary(String a, String b) {
        java.math.BigInteger x = new java.math.BigInteger(a, 2);
        java.math.BigInteger y = new java.math.BigInteger(b, 2);
        while (y.signum() != 0) {
            java.math.BigInteger sum = x.xor(y); // add every column, ignoring carries
            java.math.BigInteger carry = x.and(y).shiftLeft(1); // the carries, moved to the column they belong to
            x = sum;
            y = carry;
        }
        return x.toString(2);
    }
}
