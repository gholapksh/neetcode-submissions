class Solution {
    public boolean hasDuplicate(int[] nums) 
    {
        Arrays.sort(nums);
        //iterate thru the array to check for every element 
        for(int i = 0; i < nums.length - 1; i++)
        {
            if(nums[i] == nums[i+1])
            {
                return true;
            }
        }
        return false;   
    }
}