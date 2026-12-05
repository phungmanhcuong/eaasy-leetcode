class Solution:
    def isRectangleCover(self, rectangles: List[List[int]]) -> bool:
        area = 0
        odd = set()  # corner points seen an odd number of times
        for x1, y1, x2, y2 in rectangles:
            area += (x2 - x1) * (y2 - y1)
            # symmetric difference toggles each corner: in after an odd number of sightings, out after an even one
            odd ^= {(x1, y1), (x1, y2), (x2, y1), (x2, y2)}
        min_x = min(r[0] for r in rectangles)
        min_y = min(r[1] for r in rectangles)
        max_x = max(r[2] for r in rectangles)
        max_y = max(r[3] for r in rectangles)
        if area != (max_x - min_x) * (max_y - min_y):
            return False
        # exactly the four corners of the bounding box may be left over
        return odd == {(min_x, min_y), (min_x, max_y), (max_x, min_y), (max_x, max_y)}
