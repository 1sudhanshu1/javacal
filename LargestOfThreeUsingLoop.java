 class LargestOfThreeUsingLoop {
    public static void main(String[] args) {
        
        int[] numbers = {10, 20, 15};

        // Step 2: Assume the first number is the largest
        int largest = numbers[0];

        // Step 3: Loop through all numbers starting from index 1
        for (int i = 1; i < numbers.length; i++) {
            // Step 4: If current number is bigger than 'largest'
            if (numbers[i] > largest) {
                // Update 'largest'
                largest = numbers[i];
            }
        }

        // Step 5: Print the largest number
        System.out.println("The largest number is: " + largest);
    }
}
