package arrayprogram;

public class MultDimArry {

	public static void main(String[] args) {
		// Multi dimensional array 
		
		int[][] marks=new int[3][2];
		
		marks[0][0]=10;
		marks[0][1]=20;
		marks[1][0]=30;    ////using NESTED FOR LOOP
		marks[1][1]=40;
		marks[2][0]=50;
		marks[2][1]=60;
		
		for(int i=0;i<3;i++)//0
			for(int j=0;j<2;j++) //0 1
			
		{
			
			 System.out.println(marks[i][j]); //marks[0][0]  marks[0][1]
		}
		
		
		
	}

}
