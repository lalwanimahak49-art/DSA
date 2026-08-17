public class HouseRobber {
    public static void main(String[] args) {

        int[] houses = {6, 7, 1, 3, 8, 2, 4};

        int prev2 = 0;
        int prev1 = 0;

        for (int i = 0; i < houses.length; i++) {

            int pick = houses[i] + prev2;
            int notPick = prev1;

            int current = Math.max(pick, notPick);

            prev2 = prev1;
            prev1 = current;
        }

        System.out.println("Maximum Stolen Value = " + prev1);
    }
}