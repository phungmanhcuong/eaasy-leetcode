class Solution {
    public String convertDateToBinary(String date) {
        String[] parts = date.split("-");
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < parts.length; i++) {
            if (i > 0) {
                sb.append('-');
            }
            sb.append(Integer.toBinaryString(Integer.parseInt(parts[i]))); // no leading zeros
        }
        return sb.toString();
    }
}
