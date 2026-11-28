package chalet;

//The ReceptionUI class is the interface through which one can add a client, book a room or delete a client.
public class ReceptionUI
{
  	//create the JFrame class, which represents the "Chalet Reception"
	JFrame frame = new JFrame("Chalet Reception");
	
	frame.setSize(600, 400);
	frame.setLayout(null);
	frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);


	//create TEXT-type fields for data entry
	//add first field for the client's name
	JTextField nume = new JTextField();

}
