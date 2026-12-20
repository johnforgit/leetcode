class Solution
{
    public long subArrayRanges(int[] nums)
    {
        Stack<Integer> stack = new Stack<>();
        long ans = 0;
        int n = nums.length;

        // find the sum of all the minimum elements
        for(int right=0; right<=n; ++right) {
            while(
            // while the stack is not empty and 
            // if we have reached the end of the array or
            // if nums[first element in the stack] is greater than or
            // equal to nums[right]
                !stack.isEmpty() 
                && (right==n || nums[stack.peek()] >= nums[right]) 
            ) {
                // get the element at the top of the stack and pop it
                int mid = stack.peek();
                stack.pop();

                // if the stack is empty left is -1, otherwise
                // it's the element at the top of the stack
                int left = stack.isEmpty() ? -1 : stack.peek();
                ans -= (long) nums[mid] * (right-mid) * (mid-left);
            }
            stack.add(right);
        }

        // find the sum of all the maximum
        stack.clear();
        for(int right=0; right<=n; ++right) {
            while(
                !stack.isEmpty() &&
                (right == n || nums[stack.peek()] <= nums[right])
            ) {
                
                int mid = stack.peek();
                stack.pop();
                int left = stack.isEmpty() ? -1 : stack.peek();
                ans += (long) nums[mid] * (right-mid) * (mid-left);
            }
            stack.add(right);
        }
        return ans;
    }
}


// runtime - 3ms
class Solution {
    public long subArrayRanges(int[] nums) {

        int n = nums.length;

        long sumMax = 0;
        long sumMin = 0;

        // Calculate contribution of maximum elements
        for (int i = 0; i < n; i++) {

            int left = i - 1;
            while (left >= 0 && nums[left] <= nums[i]) {
                left--;
            }

            int right = i + 1;
            while (right < n && nums[right] < nums[i]) {
                right++;
            }

            long count = (long)(i - left) * (right - i);

            sumMax += count * nums[i];
        }

        // Calculate contribution of minimum elements
        for (int i = 0; i < n; i++) {

            int left = i - 1;
            while (left >= 0 && nums[left] >= nums[i]) {
                left--;
            }

            int right = i + 1;
            while (right < n && nums[right] > nums[i]) {
                right++;
            }

            long count = (long)(i - left) * (right - i);

            sumMin += count * nums[i];
        }

        return sumMax - sumMin;
    }
}


// runtime - 4ms
class Solution {
    public long subArrayRanges(int[] arr) {
        int n = arr.length;
            int MOD = 1_000_000_007;

            int[] leftsmaller = new int[n];
            int[] leftgreater = new int[n];
            int[] rightsmaller = new int[n];
            int[] rightgreater = new int[n];

            int[] stack = new int[n];
            int[] stack2 = new int[n];
            int top = -1,top2=-1;

            // Previous Smaller Element
            for (int i = 0; i < n; i++) {

                while (top >= 0 &&
                        arr[stack[top]] >= arr[i]) {
                    top--;
                }

                leftsmaller[i] = (top == -1)
                        ? i + 1
                        : i - stack[top];

                stack[++top] = i;
            }
            // Previous greater Element
            for (int i = 0; i < n; i++) {

                while (top2 >= 0 && arr[stack2[top2]] <= arr[i]) {
                    top2--;
                }

                leftgreater[i] = (top2 == -1)
                        ? i + 1
                        : i - stack2[top2];

                stack2[++top2] = i;
            }

            // Next Smaller or Equal Element
            top = -1;

            for (int i = n - 1; i >= 0; i--) {

                while (top >= 0 &&
                        arr[stack[top]] > arr[i]) {
                    top--;
                }

                rightsmaller[i] = (top == -1)
                        ? n - i
                        : stack[top] - i;

                stack[++top] = i;
            }
            top2 = -1;

            for (int i = n - 1; i >= 0; i--) {

                while (top2 >= 0 &&
                        arr[stack2[top2]] < arr[i]) {
                    top2--;
                }

                rightgreater[i] = (top2 == -1)
                        ? n - i
                        : stack2[top2] - i;

                stack2[++top2] = i;
            }

            // Calculate contribution
            long smallestSum = 0;
            long largestSum=0;

            for (int i = 0; i < n; i++) {

                long contribution =
                        (long) arr[i] * leftsmaller[i] * rightsmaller[i];

                smallestSum = (smallestSum + contribution) ;

                contribution = (long) arr[i] * leftgreater[i] * rightgreater[i];
                largestSum = (largestSum + contribution) ;
            }

            return (largestSum-smallestSum);
    }
}


// runtime - 6ms
class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long[] negated = new long[n];
        long[] values = new long[n];
        for (int i = 0; i < n; i++) {
            values[i] = nums[i];
            negated[i] = -(long) nums[i];
        }
        // Sum of ranges = sum of maxima - sum of minima (minima = -max of negated values).
        return sumOfMaxima(values) + sumOfMaxima(negated);
    }

    // Sum over all subarrays of their maximum, by each element's contribution.
    private long sumOfMaxima(long[] values) {
        int n = values.length;
        long total = 0;
        int[] stack = new int[n + 1]; // indices with decreasing values
        int top = 0;
        for (int right = 0; right <= n; right++) {
            while (top > 0 && (right == n || values[stack[top - 1]] <= values[right])) {
                int middle = stack[--top];
                int left = top > 0 ? stack[top - 1] : -1;
                // values[middle] is the max of subarrays starting in (left, middle]
                // and ending in [middle, right).
                total += values[middle] * (middle - left) * (right - middle);
            }
            stack[top++] = right;
        }
        return total;
    }
}


// runtime - 16ms

class Solution {
    public long subArrayRanges(int[] nums) {
        long sum = 0;
        for(int i=0;i<nums.length;i++){
           int min = nums[i];
           int max = nums[i];
           for(int j=i;j<nums.length;j++){
            max = Math.max(max,nums[j]);
            min = Math.min(min,nums[j]);
            sum+=max-min;
           }
        }
        return sum;
    }
}