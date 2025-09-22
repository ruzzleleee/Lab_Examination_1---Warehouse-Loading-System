package myProject;

import java.util.*;

public class WarehouseLoadingSystem {
	
	private static Scanner scan = new Scanner(System.in);
	private static ArrayDeque<Items> warehouseStack = new ArrayDeque<>();
	private static ArrayDeque<Trucks> truckQueue = new ArrayDeque<>();
	
	public static void main(String[] args) {
		int choice = 0;
		do {
			options();
			System.out.println("Enter option:");
			choice = scan.nextInt();
			
			switch (choice) {
				case 1 -> storeItem();
				case 2 -> viewWarehouseStack();
				case 3 -> registerTruck();
				case 4 -> viewWaitingTrucks();
				case 5 -> loadNextTruck();
				case 0 -> System.out.println("Exiting program...");
				default -> System.out.println("Invalid choice");
			}
		} while (choice != 0);

		
		
		
		
		
		
		
		
		
		
	}
	
	public static void options() {
		System.out.println(""" 
				=== Warehouse Loading System ===
 [1] Store item (push)
 [2] View warehouse stack
 [3] Register arriving truck (enqueue)
 [4] View waiting trucks
 [5] Load next truck (pop item + poll truck)
 [0] Exit
				""");
	}
	
	public static void storeItem() {
		System.out.println("\nEnter code: ");
		String id = scan.next();
		System.out.println("Enter name: ");
		String name = scan.next();
		System.out.println("Enter quantity");
		int quantity = scan.nextInt();
		
		Items productItems = new Items(id, name, quantity);
		warehouseStack.push(productItems);
		System.out.println("Item stored: " + productItems);
	}
	
	public static void viewWarehouseStack() {
		System.out.println("\nTOP >");
		for(Items storedItems : warehouseStack) {
			System.out.println(storedItems);
		}
		System.out.println("< BOTTOM");
	}
	
	public static void registerTruck() {
		System.out.println("\nEnter plate: ");
		String plate = scan.next();
		System.out.println("Enter driver: ");
		String driver = scan.next();
		
		Trucks registeredTrucks = new Trucks(plate, driver);
		truckQueue.offer(registeredTrucks);
		System.out.println("Truck registered: " + registeredTrucks);
	}
	
	public static void viewWaitingTrucks() {
		System.out.println("\nTOP >");
		for(Trucks waitingTrucks : truckQueue) {
			System.out.println(waitingTrucks);
		}
		System.out.println("< BOTTOM");
	}
	
	public static void loadNextTruck() {
		if(warehouseStack.isEmpty() || truckQueue.isEmpty()) {
			System.out.println("Failed to load: Either no Truck or no Item");
			return;
		}
		
		Items item = warehouseStack.pop();
		Trucks truck = truckQueue.poll();
		System.out.println("\nLoaded: " + item + ">" + truck);
		
	}

}
