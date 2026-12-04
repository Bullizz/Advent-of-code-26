import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.LinkedList;
import java.util.Queue;

public class D2
{	
	char[] waypoints = "roygbv".toCharArray();
	
	public void getAns()
	{
		Queue<Character> program = getProgram();
		int distance = getDistance(program);
		
		System.out.println("D2 ans 1: " + distance);
		
		/*
		 * Ans 2
		 */
		 
		Queue<Character> program2 = new LinkedList<>();
		Object[] programArray = getProgram().stream().toArray();
		int index = 0;
		for(int i = 6; i >= 1; i--)
		{
			index = i;
			if(i == 6)
				index = 0;
			
			for(Object c: programArray)
			{
				if((char) c == waypoints[index])
					program2.add((char) c);
			}
		}
		int distance2 = getDistance(program2);
		
		System.out.println("D2 ans 2: " + distance2);
	}

	private int getDistance(Queue<Character> program)
	{
		int totDistance = 0;
		int waypointsIndex = 0;
		while(!program.isEmpty())
		{
			char nextStep = program.poll();
			int distance = 0;
			
			while(nextStep != waypoints[waypointsIndex])
			{
				distance++;
				waypointsIndex++;
				if(waypointsIndex >= waypoints.length)
					waypointsIndex = 0;
			}
			if(distance == 0)
				distance = 6;
			
			totDistance += distance;
		}
		
		return totDistance;
	}

	private Queue<Character> getProgram()
	{
		File file = new File("src/inputs/D2.txt");
		Queue<Character> q = new LinkedList<>();
		try
		{
			BufferedReader reader = new BufferedReader(new FileReader(file));
			char ch;
			while(true)
			{
				ch = (char) reader.read();
				if(Character.isAlphabetic(ch))
					q.add(ch);
				else
					break;
			}
			reader.close();
		} catch(FileNotFoundException e)
		{
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return q;
	}
}