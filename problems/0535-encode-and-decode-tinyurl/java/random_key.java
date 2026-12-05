class Codec {
    private static final String ALPHABET = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String PREFIX = "http://tinyurl.com/";
    private final Map<String, String> longOf = new HashMap<>();
    private final Map<String, String> keyOf = new HashMap<>();
    private final Random random = new Random();

    public String encode(String longUrl) {
        String key = keyOf.get(longUrl);
        while (key == null) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < 6; i++) {
                sb.append(ALPHABET.charAt(random.nextInt(62)));
            }
            String candidate = sb.toString();
            if (!longOf.containsKey(candidate)) { // 62^6 keys: a collision is rare, but must be handled
                key = candidate;
                longOf.put(key, longUrl);
                keyOf.put(longUrl, key);
            }
        }
        return PREFIX + key;
    }

    public String decode(String shortUrl) {
        return longOf.get(shortUrl.substring(PREFIX.length()));
    }
}
