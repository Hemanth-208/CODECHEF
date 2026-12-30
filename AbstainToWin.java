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
		    int[] v=new int [n+1];
		    int[] m=new int[n];
		    int maxv=0;
		    for(int i=0;i<n;i++){
		        m[i]=sc.nextInt();
		        v[m[i]]++;
		        maxv=Math.max(maxv,v[m[i]]);
		    }
		    int lc=0;
		    int l1=-1,l2=-1;
		    for(int x=1;x<=n;x++){
		        if(v[x]==maxv){
		            lc++;
		            if(l1==-1)l1=x;
		            else if(l2==-1)l2=x;
		        }
		    }
		    int ans=0;
		    if(lc==1)ans=1;
		    else if(lc==2){
		        if(m[l1-1]==l2)ans++;
		        if(m[l2-1]==l1)ans++;
		    }
		    System.out.println(ans);
		}

	}
}
