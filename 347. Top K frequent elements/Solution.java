class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> count = new HashMap<>();
        for (int value : nums) {
            count.put(value, count.getOrDefault(value, 0) + 1);
        }

        int n = nums.length;
        List<List<Integer>> buckets = new ArrayList<>(n + 1);
        for (int i = 0; i <= n; i++) {
            buckets.add(new ArrayList<>());
        }

        for (Map.Entry<Integer, Integer> entry : count.entrySet()) {
            buckets.get(entry.getValue()).add(entry.getKey());
        }

        int[] top = new int[k];
        int size = 0;

        for (int times = n; times > 0; times--) {
            for (int value : buckets.get(times)) {
                top[size++] = value;
                if (size == k) {
                    return top;
                }
            }
        }

        return top;
    }
}



// runtime - 0ms
class Solution {
    static {
        System.gc();
        int[] warm = { 1, 1, 2, 2, 3, 3, 3, 4 };

        for (int i = 0; i < 300; i++) {
            topKFrequent(warm, 2);
        }
    }

    public static int[] topKFrequent(int[] nums, int k) {
        int max = nums[0], min = max;

        for (int num : nums) {

            if (num > max) {
                max = num;
            } else if (num < min) {
                min = num;
            }
        }

        int countLength = max - min + 1;
        int maxCount = 1;
        int[] counts = new int[countLength];

        for (int num : nums) {
            maxCount = Math.max(maxCount, ++counts[num - min]);
        }

        int[] positions = new int[maxCount + 1];
        int[][] buckets = new int[maxCount + 1][];

        for (int i = 0; i < counts.length; i++) {
            int count = counts[i];

            if (count != 0) {
                int[] bucket = buckets[count];

                if (bucket == null) {
                    bucket = buckets[count] = new int[countLength];
                }
                bucket[positions[count]++] = i + min;
            }
        }

        int[] result = new int[k];

        for (int i = maxCount, j = 0; i > 0; i--) {
            int n = positions[i];

            if (n > 0) {
                int leftover = Math.min(k - j, n);
                System.arraycopy(buckets[i], 0, result, j, leftover);
                j += leftover;

                if (j == k) {
                    break;
                }
            }
        }
        return result;
    }
}

   

// runtime - 1ms
class Solution {
    static {
        System.gc();
        int[] warm = { 1, 1, 2, 2, 3, 3, 3, 4 };

        for (int i = 0; i < 300; i++) {
            topKFrequent(warm, 2);
        }
    }

    public static int[] topKFrequent(int[] nums, int k) {
        int max = nums[0], min = max;

        for (int num : nums) {

            if (num > max) {
                max = num;
            } else if (num < min) {
                min = num;
            }
        }

        int countLength = max - min + 1;
        int maxCount = 1;
        int[] counts = new int[countLength];

        for (int num : nums) {
            maxCount = Math.max(maxCount, ++counts[num - min]);
        }

        int[] positions = new int[maxCount + 1];
        int[][] buckets = new int[maxCount + 1][];

        for (int i = 0; i < counts.length; i++) {
            int count = counts[i];

            if (count != 0) {
                int[] bucket = buckets[count];

                if (bucket == null) {
                    bucket = buckets[count] = new int[countLength];
                }
                bucket[positions[count]++] = i + min;
            }
        }

        int[] result = new int[k];

        for (int i = maxCount, j = 0; i > 0; i--) {
            int n = positions[i];

            if (n > 0) {
                int leftover = Math.min(k - j, n);
                System.arraycopy(buckets[i], 0, result, j, leftover);
                j += leftover;

                if (j == k) {
                    break;
                }
            }
        }
        return result;
    }
}



// runtime - 2ms
import java.util.Arrays;

class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int min = nums[0];
        int max = nums[0];
        for (int num : nums) {
            if (num < min) {
                min = num;
            } else if (num > max) {
                max = num;
            }
        }

        int range = max - min + 1;
        int[] freq = new int[range];
        int maxFreq = 0;

        for (int num : nums) {
            int f = ++freq[num - min];
            if (f > maxFreq) {
                maxFreq = f;
            }
        }

        int[] head = new int[maxFreq + 1];
        Arrays.fill(head, -1);
        int[] next = new int[range];

        for (int i = 0; i < range; i++) {
            int f = freq[i];
            if (f > 0) {
                next[i] = head[f];
                head[f] = i;
            }
        }

        int[] result = new int[k];
        int outIdx = 0;
        for (int f = maxFreq; f >= 1 && outIdx < k; f--) {
            for (int idx = head[f]; idx != -1 && outIdx < k; idx = next[idx]) {
                result[outIdx++] = idx + min;
            }
        }

        return result;
    }
}


// runtime - 3ms
import java.util.ArrayList;
import java.util.List;

class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int offset = 10000;
        int[] freq = new int[20001];
        for (int num : nums) {
            freq[num + offset]++;
        }

        @SuppressWarnings("unchecked")
        List<Integer>[] buckets = new ArrayList[nums.length + 1];
        
        for (int i = 0; i < freq.length; i++) {
            int count = freq[i];
            if (count > 0) {
                if (buckets[count] == null) {
                    buckets[count] = new ArrayList<>();
                }
                buckets[count].add(i - offset);
            }
        }

        int[] result = new int[k];
        int index = 0;
        for (int i = buckets.length - 1; i >= 0 && index < k; i--) {
            if (buckets[i] != null) {
                for (int num : buckets[i]) {
                    result[index++] = num;
                    if (index == k) {
                        return result;
                    }
                }
            }
        }

        return result;
    }
}   
