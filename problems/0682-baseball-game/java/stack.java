class Solution {
    public int calPoints(String[] operations) {
        Deque<Integer> scores = new ArrayDeque<>();
        for (String op : operations) {
            switch (op) {
                case "C":
                    scores.pop(); // cancel the last valid score
                    break;
                case "D":
                    scores.push(2 * scores.peek());
                    break;
                case "+": {
                    int last = scores.pop(); // look one below the top, then restore it
                    int sum = last + scores.peek();
                    scores.push(last);
                    scores.push(sum);
                    break;
                }
                default:
                    scores.push(Integer.parseInt(op));
            }
        }
        int total = 0;
        for (int s : scores) {
            total += s;
        }
        return total;
    }
}
