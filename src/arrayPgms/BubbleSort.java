package arrayPgms;

public class BubbleSort {
      
	public static void main(String[] args) 
	{
		int []arr= {9,7,5,3,1};
		for(int j=0;j<arr.length-1; j++)
		{
			for(int i=0; i<arr.length-1; i++)
			{
				if(arr[i]>arr[i+1])
				{
					int temp=arr[i];
					arr[i]=arr[i+1];
					arr[i+1]=temp;
				}
			}
		}
		for(int k=0;k<arr.length;k++)
		{
			System.out.print(arr[k]+" ");
		}
		
	}

}
