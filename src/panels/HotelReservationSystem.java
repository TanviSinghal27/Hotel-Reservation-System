/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package panels;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import models.Lib;

/**
 *
 * @author V
 */
public class HotelReservationSystem extends JFrame{

    JMenuBar bar;
    JMenu f1,f2,f3,f4,f21,f22,f31,f33;
    JMenuItem f32,f1m1,f1m2,f1m3,f4m1,f4m2,f4m3,f4m4,f4m5;
    JMenuItem f21n1,f21n2,f21n3,f22n1,f22n2,f22n3,f31n1,f31n2,f31n3,f33n1,f33n2,f33n3;
    Container CT;
    CardLayout CL;
    
    AddAccountant acreg;
    AddAdmin adreg;
    AddCustomer csreg;
    AddMaterial matreg;
    AddOrders ordreg;
    EditAccountant acedit;
    EditAdmin adedit;
    EditCustomer csedit;
    EditOrders ordedit;
    DeleteAccountant acdel;
    DeleteAdmin addel;
    DeleteCustomer csdel;
    DeleteOrders orddel;
    ShowAccountant acshow;
    ShowAdmin adshow;
    ShowCustomer csshow;
    ShowOrders ordshow;
    
    welcome wel;
    Login lgn;
    
    JPanel home;
    CardLayout CL2;
    
    public HotelReservationSystem()
    {
        CT=getContentPane();
        CL=new CardLayout();
        CT.setLayout(CL);
        
        bar=new JMenuBar();
        
        f1=new JMenu("Home");
        f2=new JMenu("Admin");
        f3=new JMenu("Accountant");
        f4=new JMenu("List");
        
        
        f1m1=new JMenuItem("Welcome");
        f1m2=new JMenuItem("Login");
        f1m3=new JMenuItem("Exit");
        
        f4m1=new JMenuItem("Admin");
        f4m2=new JMenuItem("Accountant");
        f4m3=new JMenuItem("Customer");
        f4m4=new JMenuItem("Order");
        
        f21=new JMenu("Manage Admin");
        f21n1=new JMenuItem("Add");
        f21n2=new JMenuItem("Edit");
        f21n3=new JMenuItem("Delete");
        f22=new JMenu("Manage Accountant");
        f22n1=new JMenuItem("Add");
        f22n2=new JMenuItem("Edit");
        f22n3=new JMenuItem("Delete");
        
        f31=new JMenu("Manage Customer");
        f31n1=new JMenuItem("Add");
        f31n2=new JMenuItem("Edit");
        f31n3=new JMenuItem("Delete");
        
        f32=new JMenuItem("Add Material");
        
        f33=new JMenu("Manage Orders");
        f33n1=new JMenuItem("Add");
        f33n2=new JMenuItem("Edit");
        f33n3=new JMenuItem("Delete");
        
        
        setJMenuBar(bar);
        
        bar.add(f1);
        bar.add(f2);
        bar.add(f3);
        bar.add(f4);
        
        f1.add(f1m1);
        f1.add(f1m2);
        f1.add(f1m3);
        
        f4.add(f4m1);
        f4.add(f4m2);
        f4.add(f4m3);
        f4.add(f4m4);
        
        f2.add(f21);
        f2.add(f22);
        f21.add(f21n1);
        f21.add(f21n2);
        f21.add(f21n3);
        f22.add(f22n1);
        f22.add(f22n2);
        f22.add(f22n3);
        
        f3.add(f31);
        f3.add(f32);
        f3.add(f33);
        f31.add(f31n1);
        f31.add(f31n2);
        f31.add(f31n3);
        f33.add(f33n1);
        f33.add(f33n2);
        f33.add(f33n3);
        
        
        
        
        f1m1.addActionListener(new A());
        f1m2.addActionListener(new A());
        f1m3.addActionListener(new A());
        f21n1.addActionListener(new A());
        f21n2.addActionListener(new A());
        f21n3.addActionListener(new A());
        f22n1.addActionListener(new A());
        f22n2.addActionListener(new A());
        f22n3.addActionListener(new A());
        f31n1.addActionListener(new A());
        f31n2.addActionListener(new A());
        f31n3.addActionListener(new A());
        f32.addActionListener(new A());
        f33n1.addActionListener(new A());
        f33n2.addActionListener(new A());
        f33n3.addActionListener(new A());
        f4m1.addActionListener(new A());
        f4m2.addActionListener(new A());
        f4m3.addActionListener(new A());
        f4m4.addActionListener(new A());
        f4m4.addActionListener(new A());
        
        home=new JPanel();
        wel=new welcome();
        lgn=new Login();
        
        adreg=new AddAdmin();
        acreg=new AddAccountant();
        adedit=new EditAdmin();
        acedit=new EditAccountant();
        addel=new DeleteAdmin();
        acdel=new DeleteAccountant();
        csreg=new AddCustomer();
        csedit=new EditCustomer();
        csdel=new DeleteCustomer();
        ordreg=new AddOrders();
        ordedit=new EditOrders();
        orddel=new DeleteOrders();
        matreg=new AddMaterial();
        adshow=new ShowAdmin();
        acshow=new ShowAccountant();
        ordshow=new ShowOrders();
        csshow=new ShowCustomer();
        
       CL2=new CardLayout();
       home.setLayout(CL2);
       home.add(wel,"wel_card");
       home.add(lgn,"lgn_card");
       
       CT.add(home,"home");
       CT.add(adreg,"adreg_card");
       CT.add(adedit,"adedit_card");
       CT.add(addel,"addel_card");
       CT.add(acreg,"acreg_card");
       CT.add(acedit,"acedit_card");
       CT.add(acdel,"acdel_card");
       
       CT.add(csreg,"csreg_card");
       CT.add(ordreg,"ordreg_card");
       CT.add(matreg,"matreg_card");
       CT.add(csedit,"csedit_card");
       CT.add(ordedit,"ordedit_card");
       CT.add(csdel,"csdel_card");
       CT.add(orddel,"orddel_card");
       
       CT.add(adshow,"adshow_card");
       CT.add(acshow,"acshow_card");
       CT.add(ordshow,"ordshow_card");
       CT.add(csshow,"csshow_card");
       
       wel.jButton1.addActionListener(new B());
       wel.jButton4.addActionListener(new B());
       lgn.jButton1.addActionListener(new B());
       lgn.jButton4.addActionListener(new B());
       
       f2.setEnabled(false);
       f3.setEnabled(false);
       f4.setEnabled(false);
    }
    
    class B implements ActionListener
    {
        public void actionPerformed(ActionEvent e)
        {
            JButton bt=(JButton)e.getSource();
            if(bt==wel.jButton1)
            {
                CL2.show(home,"lgn_card");
            }
            else if(bt==wel.jButton4)
            {
                System.exit(0);
            }
            else if(bt==lgn.jButton1)
            {
                String ut=new Lib().checkLogin(lgn.jTextField1.getText(), lgn.jTextField2.getText());
                if(ut!=null)
                {
                    if(ut.equalsIgnoreCase("Admin"))
                    {
                        f2.setEnabled(true);
                        f3.setEnabled(true);
                        f4.setEnabled(true);
                    }
                    else if(ut.equalsIgnoreCase("Accountant"))
                    {
                        f3.setEnabled(true);
                        f4.setEnabled(true);
                    }
                    lgn.jTextField1.setText("");
                    lgn.jTextField2.setText("");
                    f1m2.setText("LogOut");
                    wel.jButton1.setVisible(false);
                    CL2.show(home,"wel_card");
                }
                else{
                    JOptionPane.showMessageDialog(HotelReservationSystem.this, "Contact to admin");
                }
            }
             else if(bt==lgn.jButton4)
        {
            CL2.show(home,"wel_card");
        }
        }
       
    }
    
    class A implements ActionListener{
        public void actionPerformed(ActionEvent e)
        {
            JMenuItem mt=(JMenuItem)e.getSource();
            if(mt==f1m1)
            {
                CL.show(CT, "home");
                CL2.show(home,"wel_card");
            }
            else if(mt==f1m2)
            {
                String str=f1m2.getText();
                if(str.equalsIgnoreCase("Login"))
                {
                    CL.show(CT,"home");
                    CL2.show(home,"lgn_card");
                }
                else
                {
                    f1m2.setText("Login");
                    f2.setEnabled(false);
                    f3.setEnabled(false);
                    f4.setEnabled(false);
                    wel.jButton1.setVisible(true);
                    CL.show(CT,"home");
                    CL2.show(home,"wel_card");
                }
            }
            else if(mt==f1m3)
            {
                System.exit(0);
            }
            else if(mt==f21n1)
            {
               CL.show(CT,"adreg_card");
            }
            else if(mt==f21n2)
            {
               CL.show(CT,"adedit_card");
            }
            else if(mt==f21n3)
            {
               CL.show(CT,"addel_card");
            }
            else if(mt==f22n1)
            {
                CL.show(CT,"acreg_card");
            }
            else if(mt==f22n2)
            {
                CL.show(CT,"acedit_card");
            }
            else if(mt==f22n3)
            {
                CL.show(CT,"acdel_card");
            }
            else if(mt==f1m3)
            {
                System.exit(0);
            }
            else if(mt==f31n1)
            {
                CL.show(CT,"csreg_card");
            }
            else if(mt==f31n2)
            {
                CL.show(CT,"csedit_card");
            }
            else if(mt==f31n3)
            {
                CL.show(CT,"csdel_card");
            }
            else if(mt==f32)
            {
                CL.show(CT,"matreg_card");
            }
            else if(mt==f33n1)
            {
                CL.show(CT,"ordreg_card");
            }
            else if(mt==f33n2)
            {
                CL.show(CT,"ordedit_card");
            }
            else if(mt==f33n3)
            {
                CL.show(CT,"orddel_card");
            }
            else if(mt==f4m1)
            {
                CL.show(CT,"adshow_card");
            }
            else if(mt==f4m2)
            {
                CL.show(CT,"acshow_card");
            }
            else if(mt==f4m3)
            {
                CL.show(CT,"csshow_card");
            }
            else if(mt==f4m4)
            {
                CL.show(CT,"ordshow_card");
            }
            
        }
    }
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        HotelReservationSystem obj=new HotelReservationSystem();
        obj.setSize(700,700);
        obj.setVisible(true);
    }
    
}
