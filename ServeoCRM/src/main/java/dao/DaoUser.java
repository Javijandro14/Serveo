package dao;

import Models.User;
import config.DbConnection;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class DaoUser{
    Boolean res = false;
    ResultSet rs = null;
    DbConnection con = new DbConnection();
    User user = new User();
    
    public Boolean createUser(User user) {
        try {
            con.open();
            res = con.executeSql("INSERT INTO public.\"TBL_USERS\" VALUES((SELECT MAX(\"USER_ID\")+1 FROM public.\"TBL_USERS\"),"+user.getIdRole()+",'"+user.getName()+"','"+user.getEmail()+"','"+user.getPhone()+"','"+user.getPassword()+"',(CURRENT_DATE),(CURRENT_DATE))");
            con.close();
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(DaoUser.class.getName()).log(Level.SEVERE, null, ex);
        } catch (Exception ex) {
            Logger.getLogger(DaoUser.class.getName()).log(Level.SEVERE, null, ex);
        }
        return res;
    }

    
    public User findUser(User user) {
        try {
            con.open();
            res = con.executeSql("");
            con.close();
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(DaoUser.class.getName()).log(Level.SEVERE, null, ex);
        } catch (Exception ex) {
            Logger.getLogger(DaoUser.class.getName()).log(Level.SEVERE, null, ex);
        }
        return user;
    }

    
    public List<User> listUser() {
        List<User> lstUser = new ArrayList<>();
        try {
            con.open();
            rs = con.executeQuery("SELECT U.\"USER_ID\", R.\"ROLE_ID\", R.\"NAME\" as \"ROLE\", U.\"USERNAME\", U.\"EMAIL\", U.\"PHONE\", U.\"PASSWORD_HASH\", U.\"CREATE_DATE\", U.\"MOD_DATE\" FROM public.\"TBL_USERS\" as U, public.\"TBL_ROLES\" as R");
            while (rs.next()) {
                user = new User();
                user.setIdUser(rs.getInt("USER_ID"));
                user.setIdRole(rs.getInt("ROLE_ID"));
                user.setName(rs.getString("USERNAME"));
                user.setRole(rs.getString("ROLE"));
                user.setEmail(rs.getString("EMAIL"));
                user.setPhone(rs.getString("PHONE"));
                user.setPassword(rs.getString("PASSWORD_HASH"));
                user.setCreateDate(rs.getString("CREATE_DATE"));
                user.setModDate(rs.getString("MOD_DATE"));
                lstUser.add(user);
            }
            con.close();
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(DaoUser.class.getName()).log(Level.SEVERE, null, ex);
        } catch (Exception ex) {
            Logger.getLogger(DaoUser.class.getName()).log(Level.SEVERE, null, ex);
        }
        return lstUser;
    }

    
    public Boolean updateUser(User user) {
        try {
            con.open();
            System.out.println("UPDATE public.\"TBL_USERS\" SET \"USERNAME\"='"+user.getName()+"',\"EMAIL\"='"+user.getEmail()+"',\"ROLE_ID\"="+user.getIdRole()+",\"PHONE\"='"+user.getPhone()+"',\"PASSWORD_HASH\"='"+user.getPassword()+"', \"MOD_DATE\"=(CURRENT_DATE) WHERE \"USER_ID\"="+user.getIdUser());
            res = con.executeSql("UPDATE public.\"TBL_USERS\" SET \"USERNAME\"='"+user.getName()+"',\"EMAIL\"='"+user.getEmail()+"',\"ROLE_ID\"="+user.getIdRole()+",\"PHONE\"='"+user.getPhone()+"',\"PASSWORD_HASH\"='"+user.getPassword()+"', \"MOD_DATE\"=(CURRENT_DATE) WHERE \"USER_ID\"="+user.getIdUser());
            con.close();
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(DaoUser.class.getName()).log(Level.SEVERE, null, ex);
        } catch (Exception ex) {
            Logger.getLogger(DaoUser.class.getName()).log(Level.SEVERE, null, ex);
        }
        return res;
    }

    
    public Boolean deleteUser(User user) {
        try {
            con.open();
            res = con.executeSql("DELETE FROM public.\"TBL_USERS\" WHERE \"USER_ID\"="+user.getIdUser());
            con.close();
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(DaoUser.class.getName()).log(Level.SEVERE, null, ex);
        } catch (Exception ex) {
            Logger.getLogger(DaoUser.class.getName()).log(Level.SEVERE, null, ex);
        }
        return res;
    }
    
    public Boolean login(User user){
        res = false;
        if("123".equals(user.getName()) && "123".equals(user.getPassword())) res = true;
        return res;
    }
}