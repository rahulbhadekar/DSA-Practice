from typing import List

class Solution:
    def findCenter(self, edges: List[List[int]]) -> int:
        # Compare the nodes in the first edge with the nodes in the second edge
        if edges[0][0] == edges[1][0] or edges[0][0] == edges[1][1]:
            return edges[0][0]
        return edges[0][1]
