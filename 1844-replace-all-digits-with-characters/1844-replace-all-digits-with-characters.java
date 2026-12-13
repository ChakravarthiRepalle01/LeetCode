class Solution {
    public String replaceDigits(String s) {
        int n = s.length();

        StringBuilder sb = new StringBuilder(s);

        for(int i = 1 ; i<n ; i+=2) {
            sb.setCharAt(i , shift(sb.charAt(i-1) , (int)(sb.charAt(i) - '0')));
        }

        return sb.toString();
    }

    public static char shift(char c , int i) {
        return (char)(c + i);
    }

}