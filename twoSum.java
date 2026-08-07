public class twoSum {
    /* Purpose: Find two numbers in an array that add up to a target value and return their indices */

    // first solution is to use a brute force approach, 
    // which is to check every pair of numbers in the array and see if they add up to the target. 
    // This has a time complexity of O(n^2) and a space complexity of O(1).
    // public int[] twoSum(int[] nums, int target) {
    //     //. you  are given an array of integers nums and an integer target, return indices of the two numbers such that they add up to target.
    //     for (int i = 0; i < nums.length; i++){ // iterate through the array
    //         for(int j = i + 1; j < nums.length; j++){ // iterate through the array starting from the next index
    //             if(nums[i] + nums[j] == target) { // check if the sum of the two numbers is equal to the target
    //                 return new int[] {i, j}; // if it is, return the indices of the two numbers
    //             }
    //         }

    //     }
    //     return nums; // if no solution is found, return the original array
    // }

    /**
     * 

        Example 1:

        Input: nums = [2,7,11,15], target = 9
        Output: [0,1]
        Explanation: Because nums[0] + nums[1] == 9, we return [0, 1].

        Example 2:

        Input: nums = [3,2,4], target = 6
        Output: [1,2]

        Example 3:

        Input: nums = [3,3], target = 6
        Output: [0,1]

     */
}