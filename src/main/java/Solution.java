public class Solution {
    /**
     * DO NOT MODIFY THE METHOD NAME OR THE PARAMETERS
     * PLEASE REFER TO THE PROBLEMS.MD FILE FOR QUESTION DETAILS
     **/

    public Solution() {}

    public String everyOtherChar(String str) {
        String str2 = "";
        for (int i = 0; i < str.length(); i++) {
            if (!(str.substring(i, i + 1).equals(" ")) && (i % 2 == 0)) {
                str2+=str.substring(i, i + 1);
            }
        }
        return str2;
    }

    public int halvingSteps(int num) {
        int count = 0;
        while (num > 1) {
            num /= 2;
            count++;
        }
        return count;
    }

    public double factorial(int num) {
        if (num == 0) {
            return (double) 1;
        } else {
            double result = 1;
            for (int i = num; i > 1; i--){
                result *= i;
            }
            return result;
        }
    }

    public String rightTriangle(int rows, String symbol) {
        String result = "";
        for (int row = 1; row <= rows; row++) {
            for (int col = 1; col <= row; col++) {
                result += symbol;
            }
            result += "\n";
        }
        return result;
    }

    public static void main(String[] args){
        Solution s = new Solution();
        System.out.println(s.rightTriangle(3, "*"));
    }

}
