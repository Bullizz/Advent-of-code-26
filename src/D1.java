import java.util.HashMap;

import inputs.Date;

public class D1
{
	public void getAns()
	{
		Integer[] IDs = Date.getD1Input();
		
		HashMap<Integer, Integer> hashMap = new HashMap<>();
		for(int id: IDs)
		{
			int idAmount = 0;
			if(hashMap.containsKey(id))
				idAmount = hashMap.get(id);
			
			hashMap.put(id, idAmount + 1);
		}
		
		int hashSz = hashMap.size();
		int[][] hashArr = new int[hashSz][2];
			int index = 0;
		
		Object[] arr = hashMap.entrySet().stream().toArray();
		for(Object arrEntry: arr)
		{
			String entry = String.valueOf(arrEntry);
			String[] entryDiv = entry.split("=");
				int value = Integer.valueOf(entryDiv[0]);
				int amount = Integer.valueOf(entryDiv[1]);
			hashArr[index] = new int[]{value, amount};
			
			index++;
		}
		
		int wrongCounter = 0;
		while(true)
		{
			wrongCounter = 0;
			for(int i = 0; i < hashSz - 1; i++)
			{
				if(hashArr[i + 1][1] > hashArr[i][1])
				{
					int[] temp = hashArr[i];
					hashArr[i] = hashArr[i + 1];
					hashArr[i + 1] = temp;
					
					wrongCounter++;
				}
			}
			if(wrongCounter == 0)
				break;
		}
		
		int prod = 1;
		for(int j = 0; j < 3; j++)
			prod *= hashArr[j][0];
		
		System.out.println("D1 ans 1: " + prod);
		
		prod = 1;
		for(int k = 1; k <= 3; k++)
			prod *= hashArr[hashSz - k][0];
		
		System.out.println("D1 ans 2: " + prod);
	}
}