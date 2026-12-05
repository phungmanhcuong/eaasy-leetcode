class Solution:
    def interchangeableRectangles(self, rectangles: List[List[int]]) -> int:
        seen = Counter()  # reduced ratio -> rectangles so far with it
        pairs = 0
        for w, h in rectangles:
            g = gcd(w, h)
            key = (w // g, h // g)  # exact: no floating point
            pairs += seen[key]  # pairs with every earlier rectangle of the same shape
            seen[key] += 1
        return pairs
