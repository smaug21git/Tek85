package assignment;

public class Second_minimum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] arr= {2,4,8,3,1,6};
		int min= Integer.MAX_VALUE;
		int smin=Integer.MAX_VALUE;
		
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]<min)
			{
				smin=min;
				min=arr[i];
			}
			else if(arr[i]<smin && arr[i]!=min)
			{
				smin=arr[i];
			}
		}
		System.out.println(smin);
	}

}
