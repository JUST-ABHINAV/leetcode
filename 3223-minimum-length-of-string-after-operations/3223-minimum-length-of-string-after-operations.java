class Solution {
    public int minimumLength(String s) {
        if(s.length()<3)return s.length();
        int[] freq=new int[26];
        int sum=0;
        for (int i=0;i<s.length();i++){
            freq[s.charAt(i)-'a']++;
        }
        for (int i:freq){
            if(i==0)continue;
            else if(i%2!=0)sum+=1;
            else sum+=2;
        }
        return sum;
    }
}