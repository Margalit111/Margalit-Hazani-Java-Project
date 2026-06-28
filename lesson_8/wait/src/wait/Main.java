package wait;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
	public static Stand findStand(ArrayList<Stand> list, String name) {
	    for (Stand s : list) {
	        if (s.getProdactName().equalsIgnoreCase(name)) {
	            return s; 
	        }
	    }
	    return null; }
	public static Customer findCustomer(ArrayList<Customer> list, String name) {
	    for (Customer c : list) {
	        if (c.getName().equalsIgnoreCase(name)) {
	            return c; 
	        }
	    }
	    return null; }
	public static Importer findImporter(ArrayList<Importer> list, String name) {
	    for (Importer i : list) {
	        if (i.getName().equalsIgnoreCase(name)) {
	            return i; 
	        }
	    }
	    return null; }
	

	public static void main(String[] args) {
		Scanner in=new Scanner(System.in);
		ArrayList <Stand> stands=new ArrayList<>();
		ArrayList <Importer> importers=new ArrayList<>();
		ArrayList <Customer> customers=new ArrayList<>();
		stands.add(new Stand("Apple"));
        importers.add(new Importer("Yossi"));
        customers.add(new Customer("Dana"));
        int choice=0;
        String buyerName="";
        String sellerName="";
        String standName="";
        int amount=0;
        double price;
        while(choice!=5) {
        	System.out.println("menue");
        	System.out.println("1--buy(input buyer name and kind)");
        	System.out.println("2--sell(input seller name, amount,price");
        	System.out.println("3--see all customers names and their total expenses");
        	System.out.println("4--see all stands (name+ available+ amount and price");
        	System.out.println("5--exit");
        	System.out.println("input your choice from 1 to 5");
        	choice=in.nextInt();
        	switch(choice) {
        	case 1:
        		System.out.println("input buyer name");
        		buyerName=in.next();
        		System.out.println("input kindGoods name");
        		standName=in.next();
        		Customer currentC = findCustomer(customers, buyerName);
                Stand currentS = findStand(stands, standName);
                
                if (currentC != null && currentS != null) {
                    currentC.setS(currentS);
                    new Thread(currentC).start(); 
                }
                break;
        	case 2:
        		System.out.println("input seller name");
        		sellerName=in.next();
        		System.out.println("input kindGoods name");
        		standName=in.next();
        		System.out.println("input amount");
        		amount=in.nextInt();
        		System.out.println("input price");
        		price=in.nextDouble();
        		Importer currentI = findImporter(importers, sellerName);
                Stand standToFill = findStand(stands, standName);

                if (currentI != null && standToFill != null) {
                    currentI.setSaleDetails(standToFill, amount, price);
                    new Thread(currentI).start();
                }
                break;
        	case 3:
        		for (Customer c: customers)
        			System.out.println(c);
        		break;
        	case 4:
        		for(Stand s: stands) {
        			System.out.println(s.getProdactName());
        			System.out.println(s.isAvailable());
        			if(s.isAvailable()) {
        				System.out.println(s.getCurrCount());
        				System.out.println(s.getPrice());
        			}
        		}
        		break;
        	case 5:
        		System.out.println("Bye!!!!!!!!");
        		break;
        	}
        }
	}

}
