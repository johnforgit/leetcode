from collections import Counter
class Solution:
    def topKFrequent(self, nums: list[int], k: int) -> list[int]:
        count = Counter(nums)
        n = len(nums)

        buckets = [[] for _ in range(n+1)]
        for value, times in count.items():
            buckets[times].append(value)

        # find the top k elements
        top = []
        for times in range(n, 0 , -1):
            top += buckets[times]
            if len(top) >= k:
                return top[:k]
				
				
# runtime - 1ms
class Solution:
    def topKFrequent(self, nums: list[int], k: int) -> list[int]:
        a=Counter(nums)
        b=sorted(a,key=a.get,reverse=True)
        return b[:k]
		
		

# runtime - 2ms
class Solution:
    def topKFrequent(self, nums: list[int], k: int) -> list[int]:
        count = Counter(nums)
        numbers = sorted(count, key = lambda x : count[x], reverse= True)
        return numbers[:k]
		
		
		
# runtime - 3ms
from collections import Counter
import heapq

class Solution:
    # total time complexity: O(N + M * log k)
    # total space complexity: O(M)
    def topKFrequent(self, nums: list[int], k: int) -> list[int]:
        # get frequency count
        # time complexity: O(N) where N is length of nums
        # space complexity: O(M) where M is number if unique numbers in nums
        freq_c = Counter(nums)

        # initialize empty heapq
        heap = []

        # time complexity: O(M * log k) for k >= 2
        # space complexity: O(k)
        # how to efficiently turn Counter object into heapq?
        for num, count in freq_c.items():
            # check if length smaller than 3
            if len(heap) < k:
                # push a tuple of (count, num) into heap
                heapq.heappush(heap, (count, num))
            else:
                # compare against smallest so far
                if count > heap[0][0]:
                    # replace smallest with new one
                    heapq.heapreplace(heap, (count, num))
                else:
                    continue

        return [num for _, num in heap]
        
        
 
# runtime - 4ms
class Solution:
    def topKFrequent(self, nums: list[int], k: int) -> list[int]:
        from collections import Counter
        c = Counter(nums)
        return [k for k,v in c.most_common(k)]
       
       
       
# runtime - 5ms
from collections import defaultdict
import heapq as h

class Solution:
    def topKFrequent(self, nums: list[int], k: int) -> list[int]:
        counter = defaultdict(int)
        heap = []

        for num in nums:
            counter[num] += 1

        for ck, count in counter.items():
            if len(heap) == k:
                h.heappushpop(heap, (count, ck))
            else:
                h.heappush(heap, (count, ck))

        return [ck for _, ck in heap]
        
        
        
        
# runtime - 6ms
class Solution:
    def topKFrequent(self, nums: list[int], k: int) -> list[int]:
        freq_map = {}

        for i in nums:
            if i not in freq_map:
                freq_map[i] = 0
            freq_map[i] += 1
        
        res = []

        for key, v in freq_map.items():
            heapq.heappush(res, (v * -1, key))
        
        return [heapq.heappop(res)[1] for _ in range(k)]