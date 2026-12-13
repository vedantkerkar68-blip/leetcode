class Solution {
    public String replaceDigits(String s) {
        
        StringBuffer s1=new StringBuffer(s);

        for(int i=1;i<s1.length();i+=2){
            
            s1.setCharAt(i,(char) (s1.charAt(i-1)+(s1.charAt(i)-'0')));
        }
        return s1.toString();
    }
}