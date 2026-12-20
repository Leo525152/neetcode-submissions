class Solution {
    public boolean isAnagram(String s, String t) {

        char[] s1 = s.toCharArray();
         char[] t1 = t.toCharArray();

        // s1 = Arrays.sort(s1);
        // t1 = Arrays.sort(t1);
        //  for(int i = 0; i < s1.length; i++){
        //     if(s1[i] == t[i]){

        //     }else{
        //         return false;
        //     }


        //  }


Arrays.sort(s1);
Arrays.sort(t1);

if (Arrays.equals(s1, t1)) {
    return true;
}   else{
    return false;
}

    }
}
