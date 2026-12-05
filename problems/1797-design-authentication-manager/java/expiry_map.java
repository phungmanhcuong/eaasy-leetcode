class AuthenticationManager {
    private final int ttl;
    private final Map<String, Integer> expires = new HashMap<>(); // token -> time it expires

    public AuthenticationManager(int timeToLive) {
        ttl = timeToLive;
    }

    public void generate(String tokenId, int currentTime) {
        expires.put(tokenId, currentTime + ttl);
    }

    public void renew(String tokenId, int currentTime) {
        Integer e = expires.get(tokenId);
        if (e != null && e > currentTime) { // only a token that is still alive can be renewed
            expires.put(tokenId, currentTime + ttl);
        }
    }

    public int countUnexpiredTokens(int currentTime) {
        int count = 0;
        for (int e : expires.values()) {
            if (e > currentTime) { // a token expiring at exactly currentTime is already gone
                count++;
            }
        }
        return count;
    }
}
