package com.va.week11.sa;

public class DriverClass_SedraAlkero {
	
	public static void main(String[] args) {

	        // shared inventory object
	        InventoryMgmt inventory = new InventoryMgmt();

	        // thread 1 - adds stock
	        Thread t1 = new Thread(() -> {
	            inventory.addStock("Item1", 10);
	        }, "Add-Thread");

	        // thread 2 - removes stock
	        Thread t2 = new Thread(() -> {
	            inventory.removeStock("Item1", 4);
	        }, "Remove-Thread");

	        // thread 3 - adds more stock
	        Thread t3 = new Thread(() -> {
	            inventory.addStock("Item1", 6);
	        }, "Restock-Thread");

	        // start threads
	        t1.start();
	        t2.start();
	        t3.start();
	    }
	}
