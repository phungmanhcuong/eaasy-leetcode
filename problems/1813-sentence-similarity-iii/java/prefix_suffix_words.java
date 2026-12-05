class Solution {
    public boolean areSentencesSimilar(String sentence1, String sentence2) {
        String[] a = sentence1.split(" ");
        String[] b = sentence2.split(" ");
        if (a.length > b.length) { // let a be the shorter one
            String[] t = a;
            a = b;
            b = t;
        }
        int front = 0;
        while (front < a.length && a[front].equals(b[front])) {
            front++; // words matching at the start
        }
        int back = 0;
        while (back < a.length - front && a[a.length - 1 - back].equals(b[b.length - 1 - back])) {
            back++; // words matching at the end (not reusing the front matches)
        }
        return front + back == a.length; // the rest of b is the inserted part
    }
}
