class Solution {
    public int majorityElement(int[] nums) {
        int val=nums[0];
        int  c=1;
        for(int i=1;i<nums.length;i++){
            if(val!=nums[i]&& c>0){
                c--;
            }
            else if(val==nums[i]  ){
                c++;
            }
            else{
                val=nums[i];
                c=1;
            }
        }
        return val;
    }
}
