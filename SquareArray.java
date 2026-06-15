public class SquareArray {
    public static void main(String[] args) {
        int[] numbers = {6, 2, 5, 8, 5};
        int[] squaredNumbers = squareArray(numbers);

        for (int num : squaredNumbers) {
            System.out.print(num + " ");
        }
    }

    public static int[] squareArray(int[] arr) {
        int[] result = new int[arr.length];
        for (int count = 0; count < arr.length; count++) {
            result[count] = arr[count] * arr[count];
        }
        return result;
    }
}