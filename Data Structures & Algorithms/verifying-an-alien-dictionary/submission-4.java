class Solution {
    public boolean isAlienSorted(String[] words, String order) {
        int[] alienOrder = new int[26];

        for(int i=0;i<order.length();i++){
            alienOrder[order.charAt(i)-'a']=i;
        }

        for(int i=1;i<words.length;i++){
            String first = words[i-1];
            String second = words[i];

            int j=0;

            while(j<first.length()){
                if(j==second.length()){
                    return false;
                }

                if(first.charAt(j)!=second.charAt(j)){
                    if(alienOrder[first.charAt(j)-'a']>alienOrder[second.charAt(j)-'a']){
                        return false;
                    }
                    else{
                        break;
                    }
                }
                j++;
            }
        }

        return true;
    }
}