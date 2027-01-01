package Arrays;

import java.util.Scanner;

public class Array {

	Scanner scanner = new Scanner(System.in);

	public void traversal(int[] numbers) {
		System.out.println("The traversal array elements are: ");
		System.out.println("numbers[index] = element. ");
		for (int i = 0; i<=numbers.length; i++) {
			System.out.println("numbers["+i+"]"+ " = "+numbers[i]);
		}
	}

	public void traversal2(int[] numbers) {
		System.out.println("The traversal array elements are: ");
		System.out.println("numbers[index] = element. ");
		for(int num:numbers) {
			System.out.println(num);
		}
	}

	public void reverse_traversal(int[] numbers) {
		System.out.println("The reverse traversal array elements are: ");
		System.out.println("numbers[index] = element. ");
		for (int i = numbers.length -1; i>=0; i--) {
			System.out.println("numbers["+i+"]"+ " = "+numbers[i]);
		}
	}

	public void input(int[] numbers) {
		System.out.println("Please enter "+ numbers.length+" numbers: ");
		for (int i=0; i<=numbers.length; i++) {
			numbers[i] = scanner.nextInt();
		}
	}

	public void update(int[] arr, int index, int value) {
		if (index < 0 || index>arr.length)
			System.out.println("index "+index+" not found");
		else
			arr[index] = value;
	}

	public void delete(int[] arr, int index) {
		if (index < 0 || index>arr.length)
			System.out.println("index "+index+" not found");
		else
			arr[index] = 0;
	}

	public void shift_delete(int[] arr, int index) {
		for (int i = index; i<arr.length -1; i++) 
			arr[i] = arr[i+1];

		arr[arr.length - 1] = Integer.MIN_VALUE;
	}


	public int linearSearch(int[] arr, int value) {
		System.out.println("Linear Search: ");
		for(int i=0; i<arr.length; i++) {
			if (arr[i] == value)
				return i;
		}
		return -1;
	}

	public int BinarySearch(int []a,int findex,int lindex,int svalue)
    	{
        	//{1,2,3,4,5,6}  s=5   f=3  l=5
		while (findex<=lindex){
            		int mid=(findex+lindex)/2;   //m=4
            		if (svalue==a[mid])
                		return mid;
            		if(svalue<a[mid])
                		lindex=mid-1;
            		if(svalue>a[mid])
                		findex=mid+1;
        	}

        	return -1;

    	}
}
