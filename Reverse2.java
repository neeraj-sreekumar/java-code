import java.util.Arrays;
	class Reverse2{
			public static void main(String[] args)
			{
			int[] number={5,2,9,1,5,6};
			System.out.println("Array is" +Arrays.toString(number));
			Arrays.sort(number);
			System.out.println("after sort array[0] : "+number[0]);
			System.out.println("sorted array : "+Arrays.toString(number));
			
			System.out.println("descending array is ");
			int[] rev=new int[number.length];
			int index=0;
			for(int i=number.length-1;i>=0;i--){
				rev[index]=number[i];
				index++;
			}
			System.out.println(Arrays.toString(rev));
			}
		}