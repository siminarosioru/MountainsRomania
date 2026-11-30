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
	JTextField nume = new JTextField();		//add first field for the client's name
	JTextField prenume = new JTextField();	//add second field for the client's first name
	JTextField buletin = new JTextField();	//add third field for the client's identity card or passport

	//set position and size of fields
	nume.setBounds(20, 30, 150, 25);
	prenume.setBounds(20, 60, 150, 25);
	buletin.setBounds(20, 90, 150, 25);


	//create "Add client" button
	JButton addClient = new JButton("Add client ");

	//button position
	addClient.setBounds(20, 130, 150, 30);

	//add the elements to the window
	frame.add(nume);
	frame.add(prenume);
	frame.add(buletin);
	frame.add(addClient);


	//the customer table
	//table column names
	String[] coloane = {"Nr: ", "Nume: ", "Prenume: ", "Buletin / Pasaport: ", "Camera"};

	//create the table model
	model = new DefaultTableModel(coloane, 0);

	//create the table based on the model
	JTable table = new JTable(model);



}
