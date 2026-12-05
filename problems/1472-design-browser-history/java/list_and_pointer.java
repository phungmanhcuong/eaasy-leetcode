class BrowserHistory {
    private final List<String> pages = new ArrayList<>();
    private int current = 0; // index of the page shown now
    private int last = 0; // index of the last page you can go forward to

    public BrowserHistory(String homepage) {
        pages.add(homepage);
    }

    public void visit(String url) {
        current++;
        if (current < pages.size()) {
            pages.set(current, url); // overwrite: the old forward pages are gone
        } else {
            pages.add(url);
        }
        last = current;
    }

    public String back(int steps) {
        current = Math.max(0, current - steps);
        return pages.get(current);
    }

    public String forward(int steps) {
        current = Math.min(last, current + steps);
        return pages.get(current);
    }
}
