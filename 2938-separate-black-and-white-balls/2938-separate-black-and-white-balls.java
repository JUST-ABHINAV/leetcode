class Solution {
    public long minimumSteps(String s) {
        long sum=0L;
        // boolean flag=false;
        int count=0;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='1'){
                count++;
            }
            else{
                sum+=count;
            }
        }
            return sum;
        }
    }
