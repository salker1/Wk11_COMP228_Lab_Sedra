package com.va.week11.sa;

	import java.util.HashMap;
	import java.util.Map;

	public class InventoryMgmt {

	    private Map<String, Integer> inventory = new HashMap<>();

	    // add stock to item
	    public synchronized void addStock(String productId, int quantity) {
	        int current = inventory.getOrDefault(productId, 0);
	        inventory.put(productId, current + quantity);
	        System.out.println(Thread.currentThread().getName() + " added " + quantity + " of " + productId);
	    }

	    // remove stock from item
	    public synchronized boolean removeStock(String productId, int quantity) {
	        int current = inventory.getOrDefault(productId, 0);
	        if (current >= quantity) {
	            inventory.put(productId, current - quantity);
	            System.out.println(Thread.currentThread().getName() + " removed " + quantity + " of " + productId);
	            return true;
	        }
	        return false;
	    }
	}
	