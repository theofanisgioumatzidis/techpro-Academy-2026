
public class recursive {
    public static void main(String[] args) {
        int[] numbers = {4, 7, 2, 9, 51, 7};
        System.out.println(sum(numbers, 0));

        System.out.println("Contains: " + contains(numbers, 0, 10));

        System.out.println("Print Reverse");
        printReverse(numbers, 0);
        System.out.println();
        System.out.println("countOccurrences: " + countOccurrences(numbers, 0, 90));

        System.out.println("find max: " + findMax(numbers, 0));
    }


    static int sum(int[] numbers, int index) {
        if (index == (numbers.length - 1) ) {
            return numbers[index];
        }
        return (sum(numbers, index + 1) + numbers[index]);

    }

    static int findMax(int[] numbers, int index) {
        if (index == (numbers.length-1)) {
            return numbers[index];
        }

        int max = findMax(numbers, index + 1);
        if (numbers[index] > max) {
            return numbers[index];
        } else {
            return max;
        }
    }

    static boolean contains(int[] numbers, int index, int target) {
        if (numbers[index] == target) { 
            return true;
        }
        if (index == (numbers.length-1)) {
            return false;
        }
        return contains(numbers, index+1, target);

    }

    static void printReverse(int[] numbers, int index) {
        if (index >= numbers.length) {
            return;
        }
        System.out.print(numbers[numbers.length - index - 1] + " | ");
        printReverse(numbers, index + 1);
    }

    static int countOccurrences(int[] numbers, int index, int target) {
        if (index == (numbers.length-1)) {
            if (numbers[index] == target) { 
                return 1;
            } else {
                return 0;
            }
        } else {
            if (numbers[index] == target) { 
                return countOccurrences(numbers, index + 1, target) + 1;
            } else {
                return countOccurrences(numbers, index + 1, target);
            }
        }

    }

}
