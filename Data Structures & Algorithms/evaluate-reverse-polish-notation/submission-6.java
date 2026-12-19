class Solution {
    public int evalRPN(String[] tokens) {
        // ["1","2","+","3","*","4","-"]
        // 

        Deque<Integer> stackikas = new ArrayDeque();
        for (String each: tokens) {
            if (each.equals("+")) {
                Integer ajutine = 0;
                ajutine += stackikas.pop();
                ajutine += stackikas.pop();
                stackikas.push(ajutine);
            }
            else if (each.equals("-")) {
                Integer esimene = stackikas.pop();
                Integer teine = stackikas.pop();
                stackikas.push(teine - esimene);
            }
            else if (each.equals("*")) {
                Integer esimene = stackikas.pop();
                Integer teine = stackikas.pop();
                stackikas.push(esimene * teine);
            }
            else if (each.equals("/")) {
                Integer esimene = stackikas.pop(); //
                Integer teine = stackikas.pop(); //
                stackikas.push(teine / esimene);
            }
            else {
                stackikas.push(Integer.valueOf(each));
            }
        }
        return stackikas.pop();
    }
}
