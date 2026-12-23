package DSA_LeetCode.Easy;// Intuition
// My first thought was to check every possible pair of elements in the array.
// If the sum of two elements equals the target, I can return their indices.

// Approach
// 1. Use two nested for loops to traverse the array.
// 2. The outer loop selects the first element using index i.
// 3. The inner loop selects the second element using index j = i + 1.
// 4. Check whether the sum of nums[i] and nums[j] equals the target.
// 5. If true, return both indices as an integer array.
// 6. If no pair is found, return an empty array.

// Complexity
// Time complexity: O(n²)
// Space complexity: O(1)

class Solution {
    public int[] twoSum(int[] nums, int target) {
        for(int i = 0; i < nums.length; i++) {
            for(int j = i + 1; j < nums.length; j++) {
                if(nums[i] + nums[j] == target) {
                    return new int[]{i, j};
                }
            }
        }
        return new int[]{};
    }
}