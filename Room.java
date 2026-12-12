package chalet;

//create the Room class for rooms
public class Room
  {
    //private variables
    private int m_nrCamera;
	  private int m_nrPaturi;
	  private boolean m_baieProprie;
	  private boolean ocupata;


	//constructor
	public Room(int nrCamera, int nrPaturi, boolean baieProprie, boolean ocupata) {
		this.m_nrCamera = nrCamera;
		this.m_nrPaturi = nrPaturi;
		this.m_baieProprie = baieProprie;
		this.ocupata = ocupata;
	}

	//another constructor to create the relationship with ReceptionUI
	public Room(int nrCamera ) {
		this.m_nrCamera = nrCamera;
		this.m_nrPaturi = 2;
		this.m_baieProprie = true;
		this.ocupata = false;
	}

	//add a getter function for the room number
	public int getNrCamera() {
		return m_nrCamera;
	}

	//add a getter function for the number of beds
	public int getNrPaturi() {
		return m_nrPaturi;
	}

	//add a getter function for the private bathroom
	public boolean getBaieProprie() {
		return m_baieProprie;
	}

	//add a getter function for the question: is the room occupied?
	public boolean getOcupata() {
		return ocupata;
	}

	//add a setter function for the question: is the room occupied?
	public void setOcupata(boolean ocupata) {
		this.ocupata =ocupata;
	}

	//create a function that returns a string representation of the object
	public String toString() {
		return "Camera" + m_nrCamera + 
				(ocupata ? " (ocupata)" : " (libera)");
	}
	  
  }
