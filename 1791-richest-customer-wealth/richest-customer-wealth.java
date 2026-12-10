
class Solution {
    public int maximumWealth(int[][] accounts) {
            int TotalSum = 0;
            int MaxWealth = 0;
            for(int i = 0; i < accounts.length; i++){
                for(int j = 0; j < accounts[i].length; j++){
                    int num = accounts[i][j];
                        TotalSum = TotalSum + num;
                }
                MaxWealth = Math.max(MaxWealth, TotalSum);
                TotalSum = 0;
            }
            return MaxWealth;
    }
}
