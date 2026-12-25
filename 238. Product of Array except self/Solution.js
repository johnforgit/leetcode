/**
 * @param {number[]} nums
 * @return {number[]}
 */
var productExceptSelf = function(nums) {
    const n = nums.length;
    const result = Array(n).fill(1);

    // 1. Prefix product
    // res[i] = product of elements to the left
    let prefix = 1;
    for(let i=0; i<n; i++) {
        result[i] = prefix;
        prefix *= nums[i];
    }

    // 2. Multiply by suffix products
    // suffix = product of elements to the right
    let suffix = 1;
    for(let i=n-1; i>=0; i--) {
        result[i] *= suffix;
        suffix *= nums[i];
    }
    return result;
};


// runtime - 0ms
/**
 * @param {number[]} nums
 * @return {number[]}
 */
var productExceptSelf = function(nums) {
    let n=nums.length;
    let a=Array(n).fill(0),p=1;
    for(let i=0;i<n;i++){
        p=p*nums[i];
        a[i]=p;
    }
    
    p=1;
    for(let i=n-1;i>0;i--){
        a[i]=p*a[i-1];
        p=p*nums[i];
    }
    a[0]=p;
    return a;
};

// runtime - 1ms
/**
 * @param {number[]} nums
 * @return {number[]}
 */
var productExceptSelf = function (nums) {
    const result = []
    let k = 1

    for (let i = 0; i < nums.length; i++) {
        result[i] = k
        k *= nums[i]
    }

    k = 1

    for (let i = nums.length - 1; i >= 0; i--) {
        result[i] *= k
        k *= nums[i]
    }

    return result
};

// [5,2,3,4]

// 1, 5
// 5, 10


// runtime - 2ms
/**
 * @param {number[]} nums
 * @return {number[]}
 */
var productExceptSelf = function(nums) {
    let n = nums.length;
    let ans = new Array(n, 1);
    // let right = new Array(n);
    let LP = 1, RP = 1;
    for(let i = 0; i<n; i++){
        ans[i] = LP;
        LP *= nums[i];
    }

    for(let i = n-1; i>= 0; i--){
        ans[i] = ans[i] * RP;
        RP *= nums[i];
    }

    return ans;
};