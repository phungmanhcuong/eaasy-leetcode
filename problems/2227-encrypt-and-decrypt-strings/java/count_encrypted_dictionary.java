class Encrypter {
    private final Map<Character, String> code = new HashMap<>();
    private final Map<String, Integer> encryptedWords = new HashMap<>(); // encryption -> dictionary words giving it

    public Encrypter(char[] keys, String[] values, String[] dictionary) {
        for (int i = 0; i < keys.length; i++) {
            code.put(keys[i], values[i]);
        }
        for (String w : dictionary) {
            String e = encrypt(w);
            if (!e.isEmpty()) {
                encryptedWords.merge(e, 1, Integer::sum);
            }
        }
    }

    public String encrypt(String word1) {
        StringBuilder sb = new StringBuilder();
        for (char c : word1.toCharArray()) {
            String v = code.get(c);
            if (v == null) {
                return ""; // a letter with no code cannot be encrypted
            }
            sb.append(v);
        }
        return sb.toString();
    }

    public int decrypt(String word2) {
        return encryptedWords.getOrDefault(word2, 0); // only dictionary words count
    }
}
