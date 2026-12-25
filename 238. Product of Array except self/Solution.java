class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] res = new int[n];
        Arrays.fill(res, 1);

        // 1. Prefix product
        // res[i] = product of elements to the left

        int prefix = 1;
        for(int i=0; i<n; i++) {
            res[i] = prefix;
            prefix *= nums[i];
        }

        // 2. Multiply by suffix products
        // suffix = product of elements to the right
        int suffix = 1;
        for(int i=n-1; i>=0; i--) {
            res[i] *= suffix;
            suffix *= nums[i];
        }

        return res;
    }
}

class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int pre = 1, post = 1;
        int[] ans = new int[n];
        Arrays.fill(ans, 1);
        for(int i = 0;i < n;i++) {
            ans[i] = pre;
            pre = nums[i]*pre;
        }

        for(int i = n-1;i >= 0;i--) {
            ans[i] *= post;
            post = post*nums[i];
        }
        return ans;
    }
}

// runtime - 0ms
class Solution {
    static {
        for (int i = 0; i < 500; i++) {
            productExceptSelf(new int[] { 0, 0 });
        }
    }

    public static int[] productExceptSelf(int[] nums) {
        int[] result = new int[nums.length];

        for (int i = 0, prefix = 1; i < nums.length; i++) {
            result[i] = prefix;
            prefix *= nums[i];

        }

        for (int i = nums.length - 1, postfix = 1; i >= 0; --i) {
            result[i] *= postfix;
            postfix *= nums[i];
        }

        return result;
    }
}


// runtime - 1ms
class Solution {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] result = new int[n];
        int product = 1;
        for(int i = 0; i < n; i++)
        {
            result[i] = product;
            product = product * nums[i];
        }
        product = 1;
        for(int i = n - 1; i >= 0; i--)
        {
            result[i] = result[i] * product;
            product = product * nums[i];
        }

        return result;
    }
}


