class Solution {
    //best case solution
    public int findMaxConsecutiveOnes(int[] nums) 
    {
        int result = 0;
        int count = 0;
        for(int i : nums)
        {
            count = (i == 1) ? count+1 : 0;
            result = Math.max(result,count);
            
        }
        return result;
    }
}