class Solution {
    public int[] replaceElements(int[] arr) 
    {
        //iterate thru the loop and check what is the next biggest number
        //then replace the num with largest num
        int[] answer = new int[arr.length];
        int rightMax = -1;
        for(int i = arr.length - 1; i >= 0; i--)
        {
            answer[i] = rightMax;
            rightMax = Math.max(rightMax, arr[i]);
        }
        return answer;

        //use recursion?
        //last element = -1
        // max(arr[i], new[i-1])
    }
}