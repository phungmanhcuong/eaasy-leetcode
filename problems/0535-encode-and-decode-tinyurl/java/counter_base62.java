class Codec {
    private static final String ALPHABET = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String PREFIX = "http://tinyurl.com/";
    private final Map<String, String> longOf = new HashMap<>(); // key -> long URL
    private final Map<String, String> keyOf = new HashMap<>(); // long URL -> key (the same URL keeps its key)
    private long counter = 0;

    public String encode(String longUrl) {
        String key = keyOf.get(longUrl);
        if (key == null) {
            key = toBase62(counter++);
            keyOf.put(longUrl, key);
            longOf.put(key, longUrl);
        }
        return PREFIX + key;
    }

    public String decode(String shortUrl) {
        return longOf.get(shortUrl.substring(PREFIX.length()));
    }

    private String toBase62(long id) {
        StringBuilder sb = new StringBuilder();
        do {
            sb.append(ALPHABET.charAt((int) (id % 62)));
            id /= 62;
        } while (id > 0);
        return sb.reverse().toString();
    }
}
