class Solution {
    public int largestAltitude(int[] gain) {
        int currentAlt = 0;
        int highAlt = 0;
        for(int g : gain){
            currentAlt += g;
            highAlt = Math.max(highAlt, currentAlt);
        }
        return highAlt;
    }
}