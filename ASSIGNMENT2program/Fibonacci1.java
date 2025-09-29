package ASSIGNMENT2program;

public class Fibonacci1 {
	public void printSeries(int n) {
        int a = 0, b = 1;
        System.out.print("Fibonacci Series: ");
        for (int i = 0; i < n; i++) {
            System.out.print(a + " ");
            int c = a + b;
            a = b;
            b = c;
        }
        System.out.println();
    }



	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
