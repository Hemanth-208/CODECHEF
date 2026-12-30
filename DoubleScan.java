import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
		Scanner sc=new Scanner(System.in);
		int t=sc.nextInt();
		while(t-->0){
		    int n=sc.nextInt();
		    int x=sc.nextInt();
		    Map<Integer,Integer> m=new HashMap<>();
		    int total=0;
		    for(int i=0;i<n;i++){
		        int X=sc.nextInt();
		        total+=X;
		        m.put(X,m.getOrDefault(X,0)+1);
		    }
		    System.out.println(m.containsKey(x-total) && m.get(x-total)==1?"yes":"no");
		}

	}
}
