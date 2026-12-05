class Solution {
    public List<String> fizzBuzz(int n) {
        int[] divisors = {3, 5};
        String[] words = {"Fizz", "Buzz"}; // a new rule is one more entry in each array
        List<String> res = new ArrayList<>(n);
        for (int i = 1; i <= n; i++) {
            StringBuilder sb = new StringBuilder();
            for (int r = 0; r < divisors.length; r++) {
                if (i % divisors[r] == 0) {
                    sb.append(words[r]);
                }
            }
            res.add(sb.length() == 0 ? Integer.toString(i) : sb.toString());
        }
        return res;
    }
}
