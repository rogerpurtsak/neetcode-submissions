class Solution {
    public int[] dailyTemperatures(int[] temperatures) {

        // [30,38,30,36,35,40,28]
        Deque<Integer> stackikas = new ArrayDeque();
        int[] output = new int[temperatures.length]; // [1, 4]
        for (int i=0; i<temperatures.length; i++) { //30

            int main = temperatures[i];

            while (!stackikas.isEmpty() && temperatures[stackikas.peek()] < main) {
                int ajutine = stackikas.pop();
                output[ajutine] = i - ajutine;
            }
            stackikas.push(i);

        }
        return output;
    }
}
