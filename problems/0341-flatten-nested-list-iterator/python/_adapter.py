def run(args):
    """args: [nested list]. Returns the integers in the order the iterator produces them."""

    def build(o):
        if isinstance(o, list):
            ni = NestedInteger()
            for e in o:
                ni.add(build(e))
            return ni
        return NestedInteger(o)

    it = NestedIterator([build(o) for o in args[0]])
    out = []
    # hasNext is called twice on purpose: it must not skip elements when called repeatedly
    while it.hasNext() and it.hasNext():
        out.append(it.next())
        if len(out) > 100000:
            return "the iterator does not end"
    return out
