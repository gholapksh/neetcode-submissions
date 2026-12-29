class Solution {
    public int calPoints(String[] operations)
    {
        //when you have C use .pop to remove
        //when you have D double the current sum
        //+ --> add nums together

        Stack<Integer> st = new Stack<>();
        int sum = 0;
        for(String i : operations)
        {
            if(i.equals("+"))
            {
                int top = st.pop();
                int newSum = top + st.peek();
                st.push(top);
                st.push(newSum);
                sum += newSum;
            }
            else if(i.equals("D"))
            {
                st.push(2 * st.peek());
                sum += st.peek();
            }
            else if(i.equals("C"))
            {
                sum -= st.pop();
                
            }
            else
            {
                st.push(Integer.parseInt(i));
                sum += st.peek();
            }
        }
        return sum;
       

        
    }
}