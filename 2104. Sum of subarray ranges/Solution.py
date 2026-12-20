class Solution:
    def subArrayRanges(self, nums: list[int]) -> int:
        '''
        range of a subarray -- difference between largest and smallest element
        in the subarray
        range of [3,2,5] -- 5-2=3 
        we've to give back the sum of all subarray ranges of nums

        1. initialize sum/res = 0
        2. iterate through the subarray of nums using two pointers
        3. find the range and add them to sum
        4. return sum
        

        n = len(nums)
        sumOfRange = 0

        for l in range(n):
            min_val, max_val = math.inf, -math.inf
            for r in range(l, n):
                max_val = max(max_val, nums[r])
                min_val = min(min_val, nums[r])
                sumOfRange += max_val - min_val
        
        return sumOfRange
        '''

        stack=[]
        n=len(nums)
        max_sum=0
        min_sum=0
        # we can also use a single variable answer instead of max_sum
        # and min_sum
        # answer = 0

        # find the sum of all maximum
        for i in range(n+1):
            while stack and (i==n or nums[stack[-1]] <= nums[i]):
                mid = stack.pop()
                left=stack[-1] if stack else -1
                # another way of initializing left is
                # left = -1 if not stack else stack[-1]
                max_sum += (i-mid)*(mid-left)*nums[mid]
                # answer += nums[mid]*(mid-left)*(right-mid)
            stack.append(i)

        
        stack.pop()
        
        # find the sum of all the minimum
        for i in range(n+1):
            while stack and (i==n or nums[stack[-1]] >= nums[i]):
                mid = stack.pop()
                left=stack[-1] if stack else -1
                # another way of initializing left is
                # left = -1 if not stack else stack[-1]
                min_sum += (i-mid)*(mid-left)*nums[mid]
                # answer -= nums[mid] * (mid-left) * (right-mid)
            stack.append(i)

        # return anwer
        return max_sum - min_sum

        


        

        