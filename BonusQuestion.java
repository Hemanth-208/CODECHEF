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
		    int m=sc.nextInt();
		    int k=sc.nextInt();
		    int[] ans=new int[n];
		    String[] l=new String[n];
		    for(int i=0;i<n;i++){
		        l[i]=sc.next();
		        int ans1=0;
		        for(int j=0;j<m;j++){
		            if(l[i].charAt(j)=='1')ans1++;
		        }
		        ans[i]=ans1;
		    }
		    int max=0;
		    for(int j=0;j<m;j++){
		        int p=0;
		        for(int i=0;i<n;i++){
		            int fs=ans[i]+(l[i].charAt(j)=='0'?1:0);
		            if(fs>=k)p++;
		        }
		        max=Math.max(max,p);
		    }
		    System.out.println(max);
		    
		}

	}
}
