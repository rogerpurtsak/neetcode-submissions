class Solution {
    public int[] dailyTemperatures(int[] temperatures) {

        // [30,38,30,36,35,40,28]
        int[] output = new int[temperatures.length]; // [1, 4]
        for (int i=0; i<temperatures.length; i++) { //30
            for (int j=i+1; j<temperatures.length; j++) { //36
                
                int main = temperatures[i]; //30
                int other = temperatures[j]; //36

                if (main < other) { 
                    output[i] = j - i; // 4-2 = 2
                    break;
                }

                else {
                    continue;
                }
            }
        }
        return output;
    }
}
