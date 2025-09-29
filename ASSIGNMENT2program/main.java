package ASSIGNMENT2program;
import java.util.Scanner;

import Series.SquareSeries;



public class main {


	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
	    System.out.print("Enter number of terms (n): ");
	    int n = sc.nextInt();

	    Fibonacci1 fib = new Fibonacci1();
	    cube cube = new cube();
	    SquareSeries square = new SquareSeries();

	    fib.printSeries(n);
	    cube.printSeries(n);
	    square.printSquareSeries(n);

	}

	}


