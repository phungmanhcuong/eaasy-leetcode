class MyStack {
    private Queue<Integer> main = new LinkedList<>(); // elements in arrival order: the newest is at the back
    private Queue<Integer> spare = new LinkedList<>();

    public MyStack() {
    }

    public void push(int x) {
        main.add(x);
    }

    public int pop() {
        while (main.size() > 1) {
            spare.add(main.remove()); // park everything except the newest element
        }
        int newest = main.remove();
        Queue<Integer> tmp = main; // the spare queue now holds the stack; swap the roles
        main = spare;
        spare = tmp;
        return newest;
    }

    public int top() {
        int newest = pop();
        main.add(newest); // put it back; it is again the newest
        return newest;
    }

    public boolean empty() {
        return main.isEmpty();
    }
}
