class Solution {
    public int firstMatchingIndex(String s) {
        int n=s.length();
        for(int i=0;i<n;i++){
            int p1=i;
            int p2=n-i-1;
            if(p1<n&&p2>=0){
                if(s.charAt(p1)==s.charAt(p2)){
                    return i;
                }
            }
        }
        return -1;
    }
}