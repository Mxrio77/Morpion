package morpion;
import java.awt.*;
import java.awt.event.*;

public class morpion extends WindowAdapter implements ActionListener{
    Frame f;
    Button b1, b2, b3, b4, b5, b6, b7, b8, b9, brestart;
    Label l1;
    boolean tourX = true;


    morpion() {
    f = new Frame("Jeu du Morpion");
    

        
    
        f.setSize(500, 500);
        f.setLayout(null);
        f.setVisible(true);
        f.setBackground(Color.ORANGE);
        
        Label titre = new Label("Tic-Tac-Toe Game");
        titre.setBounds(90,50,300,50);
        titre.setFont(new Font("Arial", Font.BOLD, 30 ));
        titre.setForeground(Color.BLACK);
       
         titre.setBackground(Color.ORANGE);
        titre.setAlignment(Label.CENTER);
        

        b1= new Button("");
        b1.setBounds(100, 150, 90, 90);
        
        b2= new Button("");
        b2.setBounds(100, 250, 90, 90);

        b3= new Button("");
        b3.setBounds(100, 350, 90, 90);

        b4= new Button("");
        b4.setBounds(200, 150, 90, 90);

        b5= new Button("");
        b5.setBounds(200, 250, 90, 90);

        b6= new Button("");
        b6.setBounds(200, 350, 90, 90);

        b7= new Button("");
        b7.setBounds(300, 150, 90, 90);

        b8= new Button("");
        b8.setBounds(300, 250, 90, 90);

        b9= new Button("");
        b9.setBounds(300, 350, 90, 90);

        brestart= new Button("Restart");
        brestart.setBounds(200, 450, 90, 25);

         l1 = new Label();
        l1.setBackground(Color.yellow);
        l1.setBounds(200, 100, 90, 30);
        f.add(l1);
        l1.setVisible(false);
        l1.setFont(new Font("Verdana", Font.BOLD, 12));

        



        f.addWindowListener(this);
        f.add(titre);
        f.add(b1);
        f.add(b2);
        f.add(b3);
        f.add(b4);
        f.add(b5);
        f.add(b6);
        f.add(b7);
        f.add(b8);
        f.add(b9);
        f.add(brestart);
        
        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        b4.addActionListener(this);
        b5.addActionListener(this);
        b6.addActionListener(this);
        b7.addActionListener(this);
        b8.addActionListener(this);
        b9.addActionListener(this);
        brestart.addActionListener(this);
        
    }

    


    

    public void windowClosing(WindowEvent e) {
        f.dispose();
        System.exit(0);
    }

    public void actionPerformed(ActionEvent e) {
        
        

        if(e.getSource()==b1){
            
            b1.setEnabled(false);
            if(tourX) {
            b1.setLabel("X");
            b1.setFont(new Font("Arial", Font.BOLD, 40));
            tourX = false;
            } 
            else {
            b1.setLabel("O");
            b1.setFont(new Font("Arial", Font.BOLD, 40));
            tourX = true;
            }     
            checkWin();
        }

        if(e.getSource()==b2){
            b2.setEnabled(false);
            if(tourX) {
            b2.setLabel("X");
            b2.setFont(new Font("Arial", Font.BOLD, 40));
            tourX = false;
            } 
            else {
            b2.setLabel("O");
            b2.setFont(new Font("Arial", Font.BOLD, 40));
            tourX = true;
            }     
            checkWin();
        }

        if(e.getSource()==b3){
            b3.setEnabled(false);
            if(tourX) {
            b3.setLabel("X");
            b3.setFont(new Font("Arial", Font.BOLD, 40));
            tourX = false;
            } 
            else {
            b3.setLabel("O");
            b3.setFont(new Font("Arial", Font.BOLD, 40));
            tourX = true;
            }     
            checkWin();
        }

        if(e.getSource()==b4){
            b4.setEnabled(false);
            if(tourX) {
            b4.setLabel("X");
            b4.setFont(new Font("Arial", Font.BOLD, 40));
            tourX = false;
            } 
            else {
            b4.setLabel("O");
            b4.setFont(new Font("Arial", Font.BOLD, 40));
            tourX = true;
            }     
            checkWin();
        }

        if(e.getSource()==b5){
            b5.setEnabled(false);
            if(tourX) {
            b5.setLabel("X");
            b5.setFont(new Font("Arial", Font.BOLD, 40));
            tourX = false;
            } 
            else {
            b5.setLabel("O");
            b5.setFont(new Font("Arial", Font.BOLD, 40));
            tourX = true;
            }     
            checkWin();
        }

        if(e.getSource()==b6){
            b6.setEnabled(false);
            if(tourX) {
            b6.setLabel("X");
            b6.setFont(new Font("Arial", Font.BOLD, 40));
            tourX = false;
            } 
            else {
            b6.setLabel("O");
            b6.setFont(new Font("Arial", Font.BOLD, 40));
            tourX = true;
            }     
            checkWin();
        }

        if(e.getSource()==b7){
            b7.setEnabled(false);
            if(tourX) {
            b7.setLabel("X");
            b7.setFont(new Font("Arial", Font.BOLD, 40));
            tourX = false;
            } 
            else {
            b7.setLabel("O");
            b7.setFont(new Font("Arial", Font.BOLD, 40));
            tourX = true;
            }     
            checkWin();
        }

        if(e.getSource()==b8){
            b8.setEnabled(false);
            if(tourX) {
            b8.setLabel("X");
            b8.setFont(new Font("Arial", Font.BOLD, 40));
            tourX = false;
            } 
            else {
            b8.setLabel("O");
            b8.setFont(new Font("Arial", Font.BOLD, 40));
            tourX = true;
            }     
            checkWin();
        }

        if(e.getSource()==b9){
            b9.setEnabled(false);
            if(tourX) {
            b9.setLabel("X");
            b9.setFont(new Font("Arial", Font.BOLD, 40));
            tourX = false;
            } 
            else {
            b9.setLabel("O");
            b9.setFont(new Font("Arial", Font.BOLD, 40));
            tourX = true;
            } 
            checkWin();
        }

        if(e.getSource()==brestart) {
            b1.setEnabled(true); b1.setLabel("");
            b2.setEnabled(true); b2.setLabel("");
            b3.setEnabled(true); b3.setLabel("");
            b4.setEnabled(true); b4.setLabel("");
            b5.setEnabled(true); b5.setLabel("");
            b6.setEnabled(true); b6.setLabel(""); 
            b7.setEnabled(true); b7.setLabel("");
            b8.setEnabled(true); b8.setLabel("");
            b9.setEnabled(true); b9.setLabel("");
            tourX = true;
            l1.setVisible(false);
        }

        b1.getLabel();
        b2.getLabel();
        b3.getLabel();
        b4.getLabel();
        b5.getLabel();
        b6.getLabel();
        b7.getLabel();
        b8.getLabel();
        b9.getLabel();

       
    }

    
        
    
    private void checkWin() {
        Button[] boutons = {b1,b2,b3,b4,b5,b6,b7,b8,b9};

            if(!b1.getLabel().equals("") && 
            b1.getLabel().equals(b4.getLabel()) && 
            b4.getLabel().equals(b7.getLabel()))  {

                String gagnant = b1.getLabel();
                l1.setText(gagnant + " Player win !");
                l1.setAlignment(Label.CENTER);
                l1.setVisible(true);
                f.repaint();
                for(Button b : boutons) {
                 b.setEnabled(false);
                 }
                
            }

            else if(!b2.getLabel().equals("") && 
            b2.getLabel().equals(b5.getLabel()) && 
            b5.getLabel().equals(b8.getLabel())) {

                String gagnant = b2.getLabel();
                l1.setText(gagnant + " Player win !");
                l1.setAlignment(Label.CENTER);
                l1.setVisible(true);
                f.repaint();
                for(Button b : boutons) {
                 b.setEnabled(false);
                 }
            }

            else if(!b3.getLabel().equals("") && 
            b3.getLabel().equals(b6.getLabel()) && 
            b6.getLabel().equals(b9.getLabel())) {

                String gagnant = b3.getLabel();
                l1.setText(gagnant + " Player win !");
                l1.setAlignment(Label.CENTER);
                l1.setVisible(true);
                f.repaint();
                for(Button b : boutons) {
                 b.setEnabled(false);
                 }
            }

            else if(!b1.getLabel().equals("") && 
            b1.getLabel().equals(b2.getLabel()) && 
            b2.getLabel().equals(b3.getLabel())) {

                String gagnant = b1.getLabel();
                l1.setText(gagnant + " Player win !");
                l1.setAlignment(Label.CENTER);
                l1.setVisible(true);
                f.repaint();
                for(Button b : boutons) {
                 b.setEnabled(false);
                 }
            }

            else if(!b4.getLabel().equals("") && 
            b4.getLabel().equals(b5.getLabel()) && 
            b5.getLabel().equals(b6.getLabel())) {

                String gagnant = b4.getLabel();
                l1.setText(gagnant + " Player win !");
                l1.setAlignment(Label.CENTER);
                l1.setVisible(true);
                f.repaint();
                for(Button b : boutons) {
                 b.setEnabled(false);
                 }
            }

        else if(!b7.getLabel().equals("") && 
            b7.getLabel().equals(b8.getLabel()) && 
            b8.getLabel().equals(b9.getLabel())) {

                String gagnant = b7.getLabel();
                l1.setText(gagnant + " Player win !");
                l1.setAlignment(Label.CENTER);
                l1.setVisible(true);
                f.repaint();
                for(Button b : boutons) {
                 b.setEnabled(false);
                 }
            }

            else if(!b1.getLabel().equals("") && 
            b1.getLabel().equals(b5.getLabel()) && 
            b5.getLabel().equals(b9.getLabel())) {

                String gagnant = b1.getLabel();
                l1.setText(gagnant + " Player win !");
                l1.setAlignment(Label.CENTER);
                l1.setVisible(true);
                f.repaint();
                for(Button b : boutons) {
                 b.setEnabled(false);
                 }
            }

            else if(!b7.getLabel().equals("") && 
            b7.getLabel().equals(b5.getLabel()) && 
            b5.getLabel().equals(b3.getLabel())) {

                String gagnant = b7.getLabel();
                l1.setText(gagnant + " Player win !");
                l1.setAlignment(Label.CENTER);
                l1.setVisible(true);
                f.repaint();
                for(Button b : boutons) {
                 b.setEnabled(false);
                 }
            }

            else if((!b1.getLabel().equals("") &&
             !b2.getLabel().equals("") &&
             !b3.getLabel().equals("") &&
             !b4.getLabel().equals("") &&
             !b5.getLabel().equals("") &&
             !b6.getLabel().equals("") &&
             !b7.getLabel().equals("") &&
             !b8.getLabel().equals("") &&
             !b9.getLabel().equals(""))
             ) {
                l1.setText(" Draw !");
                l1.setAlignment(Label.CENTER);
                l1.setVisible(true);
                f.repaint();
                for(Button b : boutons) {
                 b.setEnabled(false);
                 }
            }
        
    }

public static void main(String[] args) {
        new morpion();
    }
}