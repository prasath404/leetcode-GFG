class Solution {
    public String reverseVowels(String s) {
        char[] cos= s.toCharArray();
        int right = cos.length-1;
        int left = 0;
        while(left<right){
            while( left<right &&  "aeiouAEIOU".indexOf(cos[left]) == -1){
                left++;
            }
            while( left<right &&  "aeiouAEIOU".indexOf(cos[right]) == -1){
                right--;
            }
        char temp = cos[left];
        cos[left]= cos[right];
        cos[right]=temp;

        left++;
        right--;


        }
        String result = new String(cos);
        return result;

    }
}