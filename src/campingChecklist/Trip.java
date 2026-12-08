package campingTripChecklist;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
/**
 * A trip that has a destination, Date, name of trip, and the items that will be packed.
 * 
 * @author Jared Saltou
 */
public class Trip{
	private boolean fullPacked = false;
	private String name;
	private LocalDate startDate;
	private LocalDate endDate;
	private String destination;
	private ArrayList<PackingItem> packingItems;
	private ArrayList<NoteSection> noteSections = new ArrayList<>();
	
	/**
	 * Constructs a trip with a date,a destination, and an empty ArrayList of PackingItem.
	 * 
	 * @param startDate				The date of the trip
	 * @param endDate				the Date the trip ends
	 * @param destination		The destination of the trip
	 */
	public Trip(String name, String destination, LocalDate startDate, LocalDate endDate) {
		super();
		
		/*
		 * invalid input detection
		 */
		if (destination == null) {
			throw new NullPointerException("destination must have a name!");
		} 
		if (destination.isBlank()) {
			throw new IllegalArgumentException("destination must have a name!");
		}
		if (startDate == null) {
			throw new NullPointerException("There must be a date!");
		}
		
		this.destination = destination;
		this.startDate = startDate;
		this.endDate = endDate;
		this.packingItems = new ArrayList<>();
	}

	/**
	 * Returns the name of the trip.
	 * 
	 * @return the name
	 */
	public String getName() {
		return name;
	}

	/**
	 * Set the name of the trip.
	 * 
	 * @param name the name to set
	 */
	public void setName(String name) {
		/*
		 * Invalid input detection
		 */
		if (name == null) {
			throw new NullPointerException("Must have a name!");
		} 
		if (name.isBlank()) {
			throw new IllegalArgumentException("Must have a name!");
		}
		this.name = name;
	}

	/**
	 * Returns the date of the trip.
	 * 
	 * @return the date
	 */
	public LocalDate getStartDate() {
		return startDate;
	}

	/**
	 * Set the date of the trip.
	 * 
	 * @param date the date to set
	 */
	public void setStartDate(LocalDate startDate) {
		/*
		 * Invalid input detection
		 */
		if (startDate == null) {
			throw new NullPointerException("Must have a date!");
		}
		this.startDate = startDate;
	}
	
	/**
	 * Returns the date of the trip.
	 * 
	 * @return the date
	 */
	public LocalDate getEndDate() {
		return endDate;
	}

	/**
	 * Set the date of the trip.
	 * 
	 * @param date the date to set
	 */
	public void setEndDate(LocalDate endDate) {
		/*
		 * Invalid input detection
		 */
		if (endDate == null) {
			throw new NullPointerException("Must have a date!");
		}
		this.endDate = endDate;
	}
	
	public int getDaysUntil(LocalDate startDate, LocalDate endDate) {
		return (int) startDate.until(endDate, ChronoUnit.DAYS);
	}

	/**
	 * Returns the destination of the trip.
	 * 
	 * @return the destination
	 */
	public String getDestination() {
		return destination;
	}

	/**
	 * Set the destination of the trip.
	 * 
	 * @param destination the destination to set
	 */
	public void setDestination(String destination) {
		/*
		 * Invalid input detection
		 */
		if (destination == null) {
			throw new NullPointerException("destination must have a name!");
		} 
		if (destination.isBlank()) {
			throw new IllegalArgumentException("destination must have a name!");
		}
		this.destination = destination;
	}

	/**
	 * Returns the items of the checking list for a trip.
	 * 
	 * @return the packingItems
	 */
	public ArrayList<PackingItem> getPackingItems() {
		return packingItems;
	}
	
	/**
	 * Add an item to the check list.
	 * 
	 * @param item		New item added to the checklist
	 */
	public void addPackingItem(PackingItem item) {
		packingItems.add(item);
	}
	
	/**
	 * Remove an item from the check list.
	 * 
	 * @param item		Item that is being removed from the list
	 */
	public void removePackingItem(PackingItem item) {
		packingItems.remove(item);
	}
	
	/**
	 * Returns the percentage packed for the trip.
	 * 
	 * @return the percentage packed
	 */
	public double getPackingProgress() {
		if (packingItems.isEmpty()) {
			return 0.0;
		}
		int packed = 0;
		int totalNumberOfItems = 0;
		
		for (PackingItem p : packingItems) {
			if (p.getPacked()) {
				packed++;
			}
			totalNumberOfItems = p.getQuantity() + totalNumberOfItems;
		}
		
		return (double) packed / totalNumberOfItems;
	}
	
	/**
	 * checks if everything is packed
	 * 
	 * @return	true if everything is packed, false otherwise or if packed is 0
	 */
	public boolean isAllPacked() {
		
		int packed = 0;
		int totalNumberOfItems = 0;
		
		for (PackingItem p : packingItems) {
			if (p.getPacked()) {
				packed++;
			}
			totalNumberOfItems = p.getQuantity() + totalNumberOfItems;
		}
		
		if (packed == 0) {
			return false;
		}
		if (packed / totalNumberOfItems == 1) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * gets the note sections
	 * 
	 * @return	the note sections
	 */
	public ArrayList<NoteSection> getNoteSections() {
		return new ArrayList<>(noteSections);
	}

	/**
	 * adds a section to the notes
	 * 
	 * @param noteSection
	 */
	public void addNoteSection(NoteSection noteSection) {
		if (noteSection == null) {
	        throw new NullPointerException("NoteSection cannot be null!");
	    }
	    noteSections.add(noteSection);
	}
	
	/**
	 * removes a section from the notes
	 * 
	 * @param section
	 */
	public void removeNoteSection(NoteSection section) {
		noteSections.remove(section);
	}
}
