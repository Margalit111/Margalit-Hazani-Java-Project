package treads;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class hw {
	public static int returnsSum(int[][]mat) throws InterruptedException, ExecutionException{
		ExecutorService ex=Executors.newFixedThreadPool(12);
		Future<Integer>[] futures = new Future[mat.length];
		for(int i=0;i<mat.length;i++) {
	    	 final int index=i;
	    	 futures[i]=ex.submit(()->{ 
		    	int sum=0;
		    	for (int j = 0; j < mat[index].length; j++) {
					sum+=mat[index][j];
				}
		      return sum; 
		     });}
			int num=0;
			for (int i = 0; i < futures.length; i++) {
				num+=futures[i].get();
			}
			ex.shutdown();
		return num;
	}
	   

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

	
}
