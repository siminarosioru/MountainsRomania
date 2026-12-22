package chalet;

//imports for the graphical interface
import javax.swing.JFrame;

//create the RoomUI class for table with rooms
public class RoomUI 
{
  //the connection between the ReceptionUI interface and the list of rooms
  public static ArrayList<Room> camere = new ArrayList<>();

  //declare the model
  private static DefaultTableModel model;

  //declare the table
  private static JTable table;
	
  //constructor
	public RoomUI()
	{
		//create the JFrame class, which represents the "Rooms"
		JFrame frame = new JFrame("Rooms");

		frame.setSize(500, 300);
		frame.setLayout(null);
		frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);


		//create the table columns
		String[] coloane = {"Camera", "Paturi", "Baie", "Status"};

		//create the table model
		model = new DefaultTableModel(coloane, 0);

		//create the table based on the model
		table = new JTable(model);

		

		
  	}
  
}
