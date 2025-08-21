import java.awt.*;
import java.awt.event.*;

class uuu extends Frame implements ActionListener {
    TextField textField;

    uuu() {
        // Component Creation
        textField = new TextField();
        // setBounds method is used to provide
        // position and size of the component
        textField.setBounds(60, 40, 150, 25);
        Button button = new Button("click Here");
        button.setBounds(150, 100, 180, 70);

        // Registering component with a listener
        // this refers to the current instance
        button.addActionListener(this);

        // Add Components
        add(textField);
        add(button);

        // Set layout to null to position components explicitly
        setLayout(null);

        // Set frame properties
        setSize(400, 200);
        setTitle("ActionListener Example");
        setVisible(true);

        // Add a WindowListener to handle closing the frame
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });
    }

    // Implementing the method of ActionListener
    public void actionPerformed(ActionEvent e) {
        // Setting text to the field
        textField.setText("Hello!");
    }

    public static void main(String[] args) {
        new uuu();
    }
}
