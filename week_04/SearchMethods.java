public class SearchMethods {

    public static void main(String[] args) {
        int[] nums = {1,2,4,6,9,11,21,52,112};
        System.out.println(findLinear(nums, 21));
        
        System.err.println("Binary Result: " + findBinaryWhile(nums, 21));
        int[] testCases = {1,5,13,14,19,20};
        for (int key : testCases) {
            System.out.println(key + " " + findBinaryWhile(nums, key));
        }
    }



    private static boolean findBinaryRec(int[] numbers, int key) {
        int start = 0;
        int stop = numbers.length - 1;

        if (numbers[start] == key || numbers[stop] == key) {
            return true;
        }
        if (numbers[start] > key || numbers[stop] < key) {
            return true;
        }
        int halfWay = (stop+start)/2;
        return true;
/*
        
        if (numbers[halfWay] < key) {
            findBinary(numbers[start:halfWay], key)
        } else {
            findBinary(numbers[halfWay:stop], key)
        }
            */
    }

    private static boolean findBinaryWhile(int[] numbers, int key) {
        int start = 0;
        int stop = numbers.length - 1;

        if (numbers[start] == key || numbers[stop] == key) {
            return true;
        }
        if (numbers[start] > key || numbers[stop] < key) {
            return true;
        }
        int halfWay = (stop+start)/2;
        while (numbers[halfWay] != key) {
            if (numbers[start] == key || numbers[stop] == key ) {
                return true;
            } else if (numbers[halfWay] > key) {
                start = halfWay;
            } else if (numbers[halfWay] > key) {
                stop = halfWay;
            }

            halfWay = (start+stop)/2;
            if (halfWay == start || halfWay == stop) {
                return false;
            }
            return true;
        }
    }


    private static boolean findLinear(int[] numbers, int key) {
        for (int i=0; i<numbers.length; i++){
            if (numbers[i]==key){
                return true;
            }
        }
        return false;
    }
}