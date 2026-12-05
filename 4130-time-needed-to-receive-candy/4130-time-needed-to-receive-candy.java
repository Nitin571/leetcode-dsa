class Solution {
    public int candyDistribution(int numAdults, int numChildren) {
        int time = 0;
        int bob = numChildren + 1;

        while(bob > 0){
            int c = Math.min(8, bob);
            int a = Math.min(4, numAdults);

            if (c < 8) {
                a = Math.min(12 - c, numAdults);
            } 
            else if (a < 4) {
                c = Math.min(12 - a, bob);
            }

            bob -= c;
            numAdults -= a;

            if (bob > 0) {
                time += 5;
            }
        }
        return time;
    }
}