class Solution {
    public boolean checkInclusion(String s1, String s2) {

        if(s1.length() > s2.length()) return false;

        int arr[] = new int[26];
        int window[] = new int[26];

        for(int i = 0; i < s1.length(); i++){
            arr[s1.charAt(i)-'a']++;
            window[s2.charAt(i)-'a']++;
        }

        for(int i = 0; i <= s2.length()-s1.length(); i++){

            if(Arrays.equals(arr, window)){
                return true;
            }

            if(i+s1.length() < s2.length()){
                window[s2.charAt(i)-'a']--;
                window[s2.charAt(i+s1.length())-'a']++;
            }
        }

        return false;
    }
}