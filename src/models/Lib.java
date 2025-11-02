/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package models;
import java.sql.*;
import javax.swing.JOptionPane;

/**
 *
 * @author V
 */
public class Lib {

    public Connection create_connection()
    {
        Connection cn=null; 
        try
        {
            Class.forName("com.mysql.jdbc.Driver");
            String path="jdbc:mysql://localhost:3306/hotel";
            String dbUsers="root";
            String pass="";
            cn=DriverManager.getConnection(path,dbUsers,pass);
         
        }
        catch(Exception e)
        {
            JOptionPane.showMessageDialog(null,"Exception:"+ e);
        }
        return cn; 
    }
    public String checkLogin(String email,String password)
    {
        String ut=null;
        try{
            Connection cn=create_connection();
            String sql="select * from logindata where email=? and pass=?";
            PreparedStatement p1=cn.prepareStatement(sql);
            p1.setString(1, email);
            p1.setString(2, password);
            
            ResultSet r1=p1.executeQuery();
            if(r1.next())
            {
                ut=r1.getString("usertype");
            }
        }
        catch(Exception e)
        {
            JOptionPane.showMessageDialog(null,""+ e);
        }
        return ut;
    }
}
