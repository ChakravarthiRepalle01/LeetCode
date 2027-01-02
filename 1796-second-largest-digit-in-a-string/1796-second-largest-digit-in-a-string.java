class Solution {
    public int secondHighest(String s) {
        int n = s.length();

        int largest = -1;
        int secLargest = -1;

        for(int i = 0 ; i<n ; i++) {
            char ch = s.charAt(i);

            if(ch >= '0' && ch <= '9') {
                int num = (ch - '0');

                if(num > largest) {
                    secLargest = largest;
                    largest = num;
                }
                else if(num > secLargest && num < largest) {
                    secLargest = num;
                }
            }
        }
        return secLargest;
    }
}