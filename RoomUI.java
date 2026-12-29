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

  //create the rooms
  public static void initializareCamere() {
		if(camere.isEmpty()) {
			camere.add(new Room(1, 2, true, false));
			camere.add(new Room(2, 3, true, true));
			camere.add(new Room(3, 2, false, false));
			camere.add(new Room(4, 4, true, true));
			camere.add(new Room(5, 2, true,false));
		}
	}
  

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

		//show the rooms in the table
		actualizareTabel();

		//use JScrollPane to manage a viewport
		JScrollPane scroll = new JScrollPane(table);
		scroll.setBounds(20, 20, 440, 200);
		frame.add(scroll);


		//add a new button for deleting the room
		JButton stergereCamera = new JButton("Sterge camera");
		stergereCamera.setBounds(20, 230, 150, 30);
		frame.add(stergereCamera);

		//"Sterge camera" button action for deleting the room
		stergereCamera.addActionListener(e -> {
			//get the selected row
			int row = table.getSelectedRow();

			//add if loop
			if(row != -1) {
				int raspuns = JOptionPane.showConfirmDialog(frame, 
						"Doriti sa stergeti camera selectata?", 
						"Confirmare", JOptionPane.YES_NO_OPTION);
			}
			
		});
		
  	}
  
}
