// class Solution {  
//     public boolean isAnagram(String s, String t) {
//         //your code goes here
//         if(s.length()!=t.length())
//         {
//             return false;
//         }
//         int[] sArr=new int[26];
//         int[] tArr=new int[26];
//         for(int i=0;i<s.length();i++)
//         {
//             sArr[s.charAt(i)-'a']++;
//             tArr[t.charAt(i)-'a']++;
//         }
//         int num=0;
//         while(num<26)
//         {
//             if(sArr[num]!=tArr[num])
//             return false;
//             else
//             {
//                 num++;
//             }
//         }
//         return true;
//     }
// }
//TC-O(n)
//SC-O(1) as both arrays are const


class Solution {  
    public boolean isAnagram(String s, String t) {
        //your code goes here
        if(s.length()!=t.length())
        {
            return false;
        }
        HashMap<Character,Integer> count=new HashMap<>();// int[] count=new count[26/128/256]
        for(int i=0;i<s.length();i++)
        {
            count.merge(s.charAt(i),1,(oldvalue, value)-> oldvalue+value);//merge(key, value, function on what would be new value based on old value and value)
            //(oldvalue, value)-> oldvalue+value can be written as Integer::sum 
            //count.put(s.charAt(i), count.getOrDefault(s.charAt(i),0)+1);
            count.merge(t.charAt(i),-1,(oldvalue, value)-> oldvalue+value);//--> minus as jo upar mai add hoga wo niche minus so in total same char then sab zero as jitta add hua utta minus
        }
        for(int num: count.values())
        {
            if(num!=0)
            return false;
        }
        return true;
    }
}
//TC-O(n)
//SC-O(k) as hashmap value save, if int[] count then O(1) as it can be 26, 128 or 256 so const