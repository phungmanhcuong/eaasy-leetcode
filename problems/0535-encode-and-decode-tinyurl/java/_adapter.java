class Adapter {
    /**
     * args: [list of long URLs]. Encodes all of them with one Codec, then decodes; "ok" when every URL comes back
     * unchanged and different URLs received different short URLs.
     */
    static Object run(List<Object> args) {
        List<?> urls = (List<?>) args.get(0);
        Codec codec = new Codec();
        List<String> shorts = new ArrayList<>();
        Map<String, String> owner = new HashMap<>(); // short URL -> the long URL it was issued for
        for (Object u : urls) {
            String s = codec.encode((String) u);
            if (s == null) {
                return "encode returned null";
            }
            String before = owner.put(s, (String) u);
            if (before != null && !before.equals(u)) {
                return "two different URLs received the same short URL " + s;
            }
            shorts.add(s);
        }
        for (int i = 0; i < urls.size(); i++) {
            String back = codec.decode(shorts.get(i));
            if (!urls.get(i).equals(back)) {
                return "decode(" + shorts.get(i) + ") returned " + back + " instead of " + urls.get(i);
            }
        }
        return "ok";
    }
}
