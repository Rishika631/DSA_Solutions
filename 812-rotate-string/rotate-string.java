// class Solution {
//     public boolean rotateString(String s, String goal) {
//         int len=s.length();
//         boolean ans=false;
//         if(len!=goal.length())
//         {
//             return false;
//         }
//         for(int i=0;i<len;i++)
//         {
//             if(s.charAt(0)==goal.charAt(i))
//             {
//                 for(int j=0;j<len;j++)
//                 {
//                     if(s.charAt(j)!=goal.charAt((i+j)%len))
//                     {
//                         ans=false;
//                         break;
//                     }
//                     if(j==len-1)
//                     {
//                         return true;
//                     }
//                 }
//             }
//         }
//         return ans;
//     }
// }
//TC->O(n2)
//(number of candidate starting positions i) × (cost of each comparison)
//       up to n                            ×        up to n          = O(n²)
// s    = "aaaaaaaaab"
// goal = "aaaaaaaaaa"   (same length, but not a rotation) almost n2 as n(n-1)
//SC->O(1)
//Every rotation of s is a substring of s + s
// class Solution {
//     public boolean rotateString(String s, String goal) {
//         if(s.length()!=goal.length()) return false;
//         return (s+s).contains(goal);
//     }
// }
//TC->O(n2) same above logic contains uses so same TC
//SC-> o(n) s+s

//knuth moris patt(kmp) theorem 
class Solution {
    public boolean rotateString(String s, String goal) {
        
        if(s.length()!=goal.length()) return false;
        String text=s+s;
        return kmpSearch(text,goal);

    }
    public boolean kmpSearch(String text, String goal)
    {
        int lps[]=computeLps(goal);//longest prefix suffix
        int t_length=text.length();
        int g_length=goal.length();
        int goal_index=0;
        int text_index=0;
        while(text_index<t_length)
        {
            if(text.charAt(text_index)==goal.charAt(goal_index)) //if match
            {
                text_index++;
                goal_index++;
                if(goal_index==g_length)
                {
                    return true;
                }
            }
            else if(goal_index>0)//mismatch but some pattern we have matched
            {
                goal_index=lps[goal_index-1];
            }
            else
            {
                text_index++;
            }
        }
        return false;
    }
    public int[] computeLps(String pattern)
    {
        int p_length=pattern.length();
        int[] lps=new int[p_length];
        int length=0; 
        int index=1;
        while(index<p_length)
        {
            if(pattern.charAt(index)==pattern.charAt(length))//match
            {
                length++;
                lps[index++]=length;
            }
            else if(length>0)// mismatch but before it chars are same so check the old chars if the index char is present or not
            {
                length=lps[length-1];
            }
            else
            {
                lps[index++]=0;
            }
        }
        return lps;
    }
}
//TC-O(2n(text is twice length of string)+m) single loop for lps and text
//SC 2n(lps array + s+s wali string)