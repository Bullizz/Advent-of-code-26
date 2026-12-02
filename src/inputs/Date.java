package inputs;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.LinkedList;

public class Date
{

	public static Integer[] getD1Input()
	{
		File file = new File("src/inputs/D1.txt");
		
		LinkedList<Integer> list = new LinkedList<>();

		BufferedReader fileReader;
		try {
			String line;
			fileReader = new BufferedReader(new FileReader(file.getCanonicalPath()));
			while((line = fileReader.readLine()) != null)
				list.add(Integer.valueOf(line));
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
			
		Integer[] retArr = new Integer[list.size()];
		
		
		return list.toArray(retArr);
	}
}