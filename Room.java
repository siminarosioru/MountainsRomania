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
    
  }
