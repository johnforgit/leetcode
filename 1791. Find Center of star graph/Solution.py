class Solution:
    def findCenter(self, edges: list[list[int]]) -> int:

        '''
        # Solution using hashmap

        degree = {}
        for edge in edges:
            degree[edge[0]] = degree.get(edge[0], 0) + 1
            degree[edge[1]] = degree.get(edge[1], 0) + 1

        for node, count in degree.items():
            if count == len(edges):
                return node

        return -1
        '''

        # solution using greedy approach
		# runtime - 0ms

        first_edge, second_edge = edges[0], edges[1]
        return first_edge[0] if first_edge[0] in second_edge else first_edge[1]


        