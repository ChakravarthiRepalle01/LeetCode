class Solution {
    public List<List<String>> findMismatchedSegments(String s1, String s2) {
        List<List<String>> ans = new ArrayList<>();

        StringBuilder sb1 = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();

        int n = s1.length();

        for(int i = 0 ; i<n ; i++) {
            if(s1.charAt(i) != s2.charAt(i)) {
                sb1.append(s1.charAt(i));
                sb2.append(s2.charAt(i));
            }
            else {
                if(sb1.length()!=0) {
                    List<String> subList = new ArrayList<>();

                    subList.add(sb1.toString());
                    subList.add(sb2.toString());

                    ans.add(subList);
                    
                    sb1 = new StringBuilder();
                    sb2 = new StringBuilder();
                }
            }
        }

        if(sb1.length()!=0) {
            List<String> subList = new ArrayList<>();

            subList.add(sb1.toString());
            subList.add(sb2.toString());

            ans.add(subList);
        }

        return ans;
    }
}