class Solution {
    public int countSeniors(String[] details) {
        int count = 0;
        for (String d : details) {
            int age = Integer.parseInt(d.substring(11, 13)); // after 10 phone digits and 1 gender letter
            if (age > 60) {
                count++;
            }
        }
        return count;
    }
}
