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
class Solution {
    public boolean rotateString(String s, String goal) {
        if(s.length()!=goal.length()) return false;
        return (s+s).contains(goal);
    }
}
//TC->O(n2) same above logic contains uses so same TC
//SC-> o(n) s+s