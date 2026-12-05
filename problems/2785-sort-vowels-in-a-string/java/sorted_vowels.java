class Solution {
    public String sortVowels(String s) {
        String vowels = "aeiouAEIOU";
        List<Character> found = new ArrayList<>();
        for (char c : s.toCharArray()) {
            if (vowels.indexOf(c) >= 0) {
                found.add(c);
            }
        }
        Collections.sort(found); // by character code: uppercase before lowercase
        StringBuilder sb = new StringBuilder();
        int k = 0;
        for (char c : s.toCharArray()) {
            sb.append(vowels.indexOf(c) >= 0 ? found.get(k++) : c); // vowel slots get the sorted vowels
        }
        return sb.toString();
    }
}
