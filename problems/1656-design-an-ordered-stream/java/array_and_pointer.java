class OrderedStream {
    private final String[] values;
    private int next = 1; // the next id that has not been output yet

    public OrderedStream(int n) {
        values = new String[n + 2];
    }

    public List<String> insert(int idKey, String value) {
        values[idKey] = value;
        List<String> chunk = new ArrayList<>();
        while (values[next] != null) { // output everything that is now ready, in order
            chunk.add(values[next]);
            next++;
        }
        return chunk;
    }
}
