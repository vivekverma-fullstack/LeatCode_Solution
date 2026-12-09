
class Solution {
    public int findNumbers(int[] nums) {
      int count = 0;
      for(int num : nums){
        if(hasEvenDigit(num)){
            count++;
        }
      }
      return count;
    }
    private boolean hasEvenDigit(int num){
        int digit = 0;
        while( num > 0){
            digit++;
            num /= 10;
        }
        return (digit % 2 == 0);
    }
}
