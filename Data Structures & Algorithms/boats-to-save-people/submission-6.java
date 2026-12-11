class Solution {
    public int numRescueBoats(int[] people, int limit) {
        int boat=0;

        Arrays.sort(people);

        int st=0,end=people.length-1;

        while(st<=end){
            if(people[st]+people[end]<=limit){
                st++;
                end--;
            }
            else{
                end--;
            }
            boat++;
        }

        return boat;
    }
}