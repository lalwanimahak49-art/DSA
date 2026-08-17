public class EquilibriumIndex {
    public static void main(String[] args) {

        int[] arr = {1, 2, 5, 2, 1};

        for (int i = 0; i < arr.length; i++) {

            int leftSum = 0;
            int rightSum = 0;

            
            for (int j = 0; j < i; j++) {
                leftSum += arr[j];
            }


            for (int j = i + 1; j < arr.length; j++) {
                rightSum += arr[j];
            }

            if (leftSum == rightSum) {
                System.out.println("Equilibrium Index is: " + i);
                return;
            }
        }

        System.out.println("No Equilibrium Index Found");
    }
}