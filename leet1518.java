class Solution {
    public int numWaterBottles(int numBottles, int numExchange) {
        int sum = numBottles;
        while (numBottles > numExchange || numBottles == numExchange){
            int eBottle = numBottles % numExchange;
            int fBottle = numBottles / numExchange;
            sum = sum + fBottle;
            numBottles = eBottle+fBottle;
        }
        return sum;
    }
}
