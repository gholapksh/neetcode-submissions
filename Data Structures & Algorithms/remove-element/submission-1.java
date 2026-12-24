class Solution {
    public int removeElement(int[] nums, int val) 
    {
        /*List<Integer> arr = new ArrayList<>();
        for(int num : nums)
        {
            if(num != val)
            {
                arr.add(num);
            }
        }
        for(int i = 0; i < arr.size(); i++)
        {
            nums[i] = arr.get(i);
        }
        return arr.size();*/

        int k = 0;
        for(int i = 0; i < nums.length; i++)
        {
            if(nums[i] != val)
            {
                nums[k] = nums[i];
                k++;
                
            }
        }
        return k;

    }
}
