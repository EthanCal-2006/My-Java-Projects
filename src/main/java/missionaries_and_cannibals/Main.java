package missionaries_and_cannibals;

public class Main {
    static void main(String[] args) {
        int[] left = {10, 3};
        int num1 = left[0];
        int num2 = left[1];
        int[] right = {0, 0};

        if(left[0] < left[1]) {
            System.out.println("Impossible to solve");
        }

        while(right[0] != num1 && right[1] != num2) {
            if(left[0] == left[1]) {
                left[0] -= 1;
                left[1] -= 1;
                right[0] += 1;
                right[1] += 1;
                // becomes impossible to do when there are more cannibals than missionaries
            }

            else if(left[0] > left[1]) {
                left[0] -= 1;
                right[0] += 1;
            }

            System.out.println("Missionaries on left: " + left[0]);
            System.out.println("Cannibals on left: " + left[1]);

            System.out.println("Missionaries on right: " + right[0]);
            System.out.println("Cannibals on right: " + right[1]);
            System.out.println("----------------------------------------------");

            if((left[1] > left[0]) || right[1] > right[0]) {
                System.out.println("invalid.");
                break;
            }

        }

    }
}
