class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();
        char[] arr = s.toCharArray();
        for(int i=0;i<s.length();i++){
            if(i % 2 == 0){
                sb.append(arr[i]);
            }else{
                char ch = (char)(arr[i-1] + (arr[i] - '0'));
                sb.append(ch);
            }
        }
        return sb.toString();
    }
}