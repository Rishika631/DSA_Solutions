class Solution {  
    public boolean isAnagram(String s, String t) {
        //your code goes here
        if(s.length()!=t.length())
        {
            return false;
        }
        int[] sArr=new int[26];
        int[] tArr=new int[26];
        for(int i=0;i<s.length();i++)
        {
            sArr[s.charAt(i)-'a']++;
            tArr[t.charAt(i)-'a']++;
        }
        int num=0;
        while(num<26)
        {
            if(sArr[num]!=tArr[num])
            return false;
            else
            {
                num++;
            }
        }
        return true;
    }
}
//TC-O(n)
//SC-O(1) as both arrays are const