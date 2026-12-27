class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()) return false;
        //create buckets count having indx for all characters
        int[] counts = new int[26];
        //count the occurance of each charac in s
        //s.charAt(i)gives character at "i"index
     //s.charAt(i)-'a'character ko number(i.e the ind of counts) m convert krta h
        for(int i =0;i<s.length();i++){
           counts[s.charAt(i)-'a']++;//inc cont for each char jab wo aaye
        }
        //dec count for each char in t
        for(int i =0;i<t.length();i++){
            counts[t.charAt(i)-'a']--;
        }
        //check freq/count is empty or not
        for(int i=0;i<26;i++){
            if(counts[i]!=0) return false;
        }
        return true;//both strings are anagram
    }
}