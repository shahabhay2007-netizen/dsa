class Solution {
    public int smallestNumber(int n, int t) {
        int flag=0;
        
        while(true)
        {
            int temp=n;
            int prod=1;
            while(temp>0)
            {
                int digit=temp%10;
                prod=prod*digit;
                temp=temp/10;
            }
            if(prod%t!=0)
            {
                n=n+1;
            }
            else
            {
                flag=1;
            }
             if(flag==1)
            {
              break;
            }
         

        }
        return n;
       
    }
}