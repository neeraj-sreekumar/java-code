import java.util.Arrays;
class SortArray{
		public static void main(String[] args)
		{
			int[] numbers={5,2,9,1,5,6};
			System.out.println("array is : " +Arrays.toString(numbers));
			System.out.println("before sort array[0] : " +numbers[0]);
			Arrays.sort(numbers);
			System.out.println("after sort array[0] : " +numbers[0]);
			System.out.println("sort array : " +Arrays.toString(numbers));
			
			System.out.println("descending order is :" );
			int []rev=new int[numbers.length];
			int index=0;
			for(int i=numbers.length-1;i>=0;i--){
				
				rev[index]=numbers[i];
				index++;
			}
			System.out.println(Arrays.toString(rev));
			
		}
	}
			 