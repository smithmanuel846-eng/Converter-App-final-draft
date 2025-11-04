

import java.awt.Color;
import java.awt.Font;

import javax.swing.border.Border;
import javax.swing.*;
//This program will perfrom simple unit conversions
public class ConverterRunner {
   
    public static void main(String[] args) {
        //JFrame initialization
        JFrame frame = new JFrame(); // creates new frame
        frame.setTitle("Java Unit Converter");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500,500);//sets x dimension and y dimension
        //will make frame visible  
        frame.setLayout(null);
        frame.getContentPane().setBackground(new Color(201, 20, 20)); //sets background color of frame to black
          
        

        
        
        
        //ImageIcon initialization
        ImageIcon image = new ImageIcon("c:\\\\Users\\\\cop57\\\\.vscode\\\\Main\\\\src\\\\NAME.png"); //creates new image icon
        ImageIcon image2 = new ImageIcon("c:\\\\Users\\\\cop57\\\\.vscode\\\\Main\\\\src\\\\unit.jpg");
        frame.setIconImage(image2.getImage()); //sets image to frame
        
        //border initialization
        Border border = BorderFactory.createLineBorder(new Color(255, 255, 255, 3)); //creates red border with thickness of 3

        int width = 50;
    int height = 50;
//Label initialization
       JLabel label = new JLabel(); //creates new label
       label.setText("Please input the units you are converting from and to");//sets text of label
        frame.add(label);
        image = new ImageIcon(image.getImage().getScaledInstance(width, height, java.awt.Image.SCALE_SMOOTH)); //scales image to fit label
        label.setIcon(image);
        label.setHorizontalTextPosition(JLabel.CENTER);
        label.setVerticalTextPosition(JLabel.TOP);
        label.setFont(new Font("MV Boli", Font.PLAIN,18)); //sets font of text
        label.setForeground(new Color(255,255,255)); //sets font color of text
        
        label.setVerticalAlignment(JLabel.TOP); 
        label.setHorizontalAlignment(JLabel.LEFT); //sets position of image and text within label
        label.setBounds(0,0,500,500);
 
        JLabel inputLabel = new JLabel("Enter initial units:");
        inputLabel.setBounds(20, 100, 120, 25);
        inputLabel.setForeground(Color.WHITE);
        frame.add(inputLabel);
        


         JLabel inputLabel2 = new JLabel("Enter final units:");
        inputLabel2.setBounds(20, 200, 120, 25);
        inputLabel2.setForeground(Color.WHITE);
        frame.add(inputLabel2);



         JLabel inputLabel3 = new JLabel("Enter #:");
        inputLabel3.setBounds(20, 300, 120, 25);
        inputLabel3.setForeground(Color.WHITE);
        frame.add(inputLabel3);

//Text field initialization
        JTextField inputField = new JTextField();
        inputField.setBounds(140, 100, 200, 25);
        inputField.setFont(new Font("SansSerif", Font.PLAIN, 14));
        frame.add(inputField);



         JTextField inputField2 = new JTextField();
        inputField2.setBounds(140, 200, 200, 25);
        inputField2.setFont(new Font("SansSerif", Font.PLAIN, 14));
        frame.add(inputField2);


         JTextField inputField3 = new JTextField();
        inputField3.setBounds(140, 300, 200, 25);
        inputField3.setFont(new Font("SansSerif", Font.PLAIN, 14));
        frame.add(inputField3);


boolean converted = false;
 
        //JButton initialization
       

            

        JButton convertButton = new JButton("Convert");
        convertButton.setBounds(150,350,200,50);
        convertButton.setFont(new Font("SansSerif", Font.PLAIN, 14));
        convertButton.setBackground(Color.WHITE);
        convertButton.setForeground(Color.BLACK);  
        convertButton.addActionListener(e ->{
            // Action to perform when button is clicked
            String units1 = inputField.getText();
            String units2 = inputField2.getText();
            String numText = inputField3.getText();
            double num = Double.parseDouble(numText);


 
 Converter converter = new Converter(num);
 if (units1.equalsIgnoreCase("inches") && (units2.equalsIgnoreCase("centimeters"))) {
     double result = converter.InchtoCm(num);
    JOptionPane.showMessageDialog(null, result + " " + units2 ); 
   
    
 }

  if (units1.equalsIgnoreCase("centimeters") && units2.equalsIgnoreCase("inches")) {
     double result = converter.CenttoIn(num);
    JOptionPane.showMessageDialog(null, result + " " + units2 ); 
    
 }

 if (units1.equalsIgnoreCase("inches") && units2.equalsIgnoreCase("milimeters")) {
    double  result = converter.Inchtomil(num);
    JOptionPane.showMessageDialog(null, result + " " + units2);
    
}

if (units1.equalsIgnoreCase("milimeters") && units2.equalsIgnoreCase("inches")) {
   double result = converter.Militoinch(num);
    JOptionPane.showMessageDialog(null, result + " " + units2);
    
}

if (units1.equalsIgnoreCase("miles") && units2.equalsIgnoreCase("kilometers")) {
     double result = converter.Miltokilo(num);
    JOptionPane.showMessageDialog(null, result + " " + units2);
    
}

if (units1.equalsIgnoreCase("kilometers") && units2.equalsIgnoreCase("miles")){

     double result = converter.Kilotomile(num);
    JOptionPane.showMessageDialog(null, result + " " + units2);
   

}

if(units1.equalsIgnoreCase("yards") && units2.equalsIgnoreCase("feet")){

     double result = converter.YardtoFeet(num);
    JOptionPane.showMessageDialog(null,result + " " + units2);
    

}

if (units1.equalsIgnoreCase("inches") && units2.equalsIgnoreCase("feet")){

    double  result = converter.InchtoFeet(num);
    JOptionPane.showMessageDialog(null, result + " " + units2);
    


}

if (units1.equalsIgnoreCase("feet") && units2.equalsIgnoreCase("yards")){

     double result = converter.feetToYards(num);
    JOptionPane.showMessageDialog(null, result + " " + units2);
    
}

if (units1.equalsIgnoreCase("feet") && units2.equalsIgnoreCase("inches")){

    double result = converter.FeettoInch(num);
    JOptionPane.showMessageDialog(null, result + " " + units2);
    
}

if (units1.equalsIgnoreCase("fahrenheit") && units2.equalsIgnoreCase("celsius")){

    double result = converter.FtoC(num);
    JOptionPane.showMessageDialog(null, result + " " + units2);
    
}

if (units1.equalsIgnoreCase("celsius") && units2.equalsIgnoreCase("fahrenheit")){

    double result = converter.CtoF(num);
    JOptionPane.showMessageDialog(null, result + " " + units2);
    
}


if (units1.equalsIgnoreCase("pounds") && units2.equalsIgnoreCase("ounces")){

    double result = converter.PoundtoO(num);
    JOptionPane.showMessageDialog(null, result + " " + units2);
    
}

if (units1.equalsIgnoreCase("ounces") && units2.equalsIgnoreCase("pounds")){

    double result = converter.OtoPound(num);
    JOptionPane.showMessageDialog(null, result + " " + units2);
    
}



if (units1.equalsIgnoreCase("gallons") && units2.equalsIgnoreCase("litres")){

    double result = converter.GallontoLitre(num);
    JOptionPane.showMessageDialog(null, result + " " + units2);
    
}



if (units1.equalsIgnoreCase("litres") && units2.equalsIgnoreCase("gallons")){

    double result = converter.LitretoGallon(num);
    JOptionPane.showMessageDialog(null, result + " " + units2);
    
}   


if (units1.equalsIgnoreCase("pounds") && units2.equalsIgnoreCase("kilograms")) {
    double result = converter.poundtoKg(num);
    JOptionPane.showMessageDialog(null, result + " " + units2);
}

if (units1.equalsIgnoreCase("kilograms") && units2.equalsIgnoreCase("pounds")) {
    double result = converter.KgtoPound(num);
    JOptionPane.showMessageDialog(null, result + " " + units2);
}




if(units1.isEmpty() || units2.isEmpty() || numText.isEmpty()) {
  JOptionPane.showMessageDialog(null, "Please fill in all fields."); 
 }     
 

 });

        frame.add(convertButton);
         frame.setVisible(true);
        
        
        }
    
    
    }
       
         
      
       
      