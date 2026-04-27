class Solution {
    public int removeDuplicates(int[] nums) {
        int n = nums.length;  
        if (n <= 2) return n;  // If the array has 2 or fewer elements, return its length  

        int k = 2;  // Since we allow at most 2 duplicates, we can start from index 2  
        for (int i = 2; i < n; i++) {  
            // Only add the number if it's not a duplicate of the last 2 elements  
            if (nums[i] != nums[k - 2]) {  
                nums[k] = nums[i];  // Place the next unique element in the correct position  
                k++;  // Increment k to represent the new length of the array  
            }  
        }  
        return k;  // Return the length of the modified array  
    
    }
}
