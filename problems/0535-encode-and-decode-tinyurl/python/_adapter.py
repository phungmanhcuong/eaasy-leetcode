def run(args):
    """args: [list of long URLs]. Encodes all of them with one Codec, then decodes; "ok" when every URL comes back
    unchanged and different URLs received different short URLs."""
    urls = args[0]
    codec = Codec()
    shorts = []
    owner = {}  # short URL -> the long URL it was issued for
    for u in urls:
        s = codec.encode(u)
        if not isinstance(s, str):
            return "encode must return a string"
        if owner.setdefault(s, u) != u:
            return f"two different URLs received the same short URL {s}"
        shorts.append(s)
    for u, s in zip(urls, shorts):
        back = codec.decode(s)
        if back != u:
            return f"decode({s}) returned {back} instead of {u}"
    return "ok"
