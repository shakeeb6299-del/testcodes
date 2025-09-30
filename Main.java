
/*public class Main {
	public static void main(String[] args) {
		int [] n = {1,2,3,4,5,6};
        for(int x : n){
            System.out.println(x);
        }
	}
}
*/

/*public class Main {
  public static void main(String[] args) {
    for (int i = 1; i <= 3; i++) {
      for (int j = 1; j <= 3; j++) {
        System.out.print(i * j + " ");
      }
      System.out.println();
    }
  }
}*/

/*public class Main {
  public static void main(String[] args) {
    // An array storing different ages
    int ages[] = {20, 22, 18, 35, 48, 26, 87, 70};

    // Get the length of the array
    int length = ages.length;
    
    // Create a 'lowest age' variable and assign the first array element of ages to it
    int max= ages[0];

    // Loop through the elements of the ages array to find the lowest age
    for (int age : ages) {
      // Check if the current age is smaller than the current 'lowest age'
      if (max < age) {
        // If the smaller age is found, update 'lowest age' with that element
        max = age;
      }
    }

    // Output the value of the lowest age
    System.out.println("The lowest age in the array is: " + max);
  }
}*/

// Multidimensional array
public class Main {
  public static void main(String[] args) {
   int[][] numbers = { {1, 2, 3}, {4, 5, 6}, {7, 8, 9} };

    // Loop through the rows
    for (int i = 0; i < numbers.length; i++) {
      // Loop through the columns of each row
      for (int j = 0; j < numbers[i].length; j++) {
        System.out.print(numbers[i][j] + " ");
      }
      System.out.println(); // Move to the next line after each row
    }
}
}