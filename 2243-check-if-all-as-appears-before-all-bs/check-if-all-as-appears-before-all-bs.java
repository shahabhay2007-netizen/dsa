class Solution {
    public boolean checkString(String s) {
        String str="";
        for(int i=0;i<s.length();i++)
        {
            str=str+s.charAt(i);
        }
        char ch[]=str.toCharArray();
        Arrays.sort(ch);
        String s1= new String(ch);

        if(s1.equals(s))
        {
            return true;
        }
        return false;

        
    }
}