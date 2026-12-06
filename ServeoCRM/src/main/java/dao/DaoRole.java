package dao;

import Models.Role;
import config.DbConnection;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class DaoRole{
    Boolean res = false;
    ResultSet rs = null;
    DbConnection con = new DbConnection();
    Role role = new Role();
    
    public Boolean createRole(Role role) {
        try {
            con.open();
            res = con.executeSql("INSERT INTO TBL_ROLES VALUES((SELECT MAX(IDAREA)+1 FROM [TBL_TIME_SHEETS]),"+role.getName()+","+role.getDescription()+",CONVERT(DATE,GETDATE()),CONVERT(DATE,GETDATE()))");
            con.close();
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(DaoRole.class.getName()).log(Level.SEVERE, null, ex);
        } catch (Exception ex) {
            Logger.getLogger(DaoRole.class.getName()).log(Level.SEVERE, null, ex);
        }
        return res;
    }

    
    public Role findRole(Role role) {
        try {
            con.open();
            res = con.executeSql("");
            con.close();
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(DaoRole.class.getName()).log(Level.SEVERE, null, ex);
        } catch (Exception ex) {
            Logger.getLogger(DaoRole.class.getName()).log(Level.SEVERE, null, ex);
        }
        return role;
    }

    
    public List<Role> listRole() {
        List<Role> lstRole = new ArrayList<>();
        try {
            con.open();
            rs = con.executeQuery("SELECT \"ROLE_ID\", \"NAME\", \"DESCRIPTION\", \"CREATE_DATE\", \"MOD_DATE\" FROM public.\"TBL_ROLES\"");
            while (rs.next()) {
                role = new Role();
                role.setIdRole(rs.getInt("ROLE_ID"));
                role.setName(rs.getString("NAME"));
                role.setDescription(rs.getString("DESCRIPTION"));
                role.setCreateDate(rs.getString("CREATE_DATE"));
                role.setModDate(rs.getString("MOD_DATE"));
                lstRole.add(role);
            }
            con.close();
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(DaoRole.class.getName()).log(Level.SEVERE, null, ex);
        } catch (Exception ex) {
            Logger.getLogger(DaoRole.class.getName()).log(Level.SEVERE, null, ex);
        }
        return lstRole;
    }

    
    public Boolean updateRole(Role role) {
        try {
            con.open();
            res = con.executeSql("UPDATE TBL_ROLES SET ROLE_NAME="+role.getName()+",ROLE_DESCRIPTION="+role.getDescription()+",CONVERT(DATE,GETDATE()) WHERE ROLE_ID="+role.getIdRole());
            con.close();
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(DaoRole.class.getName()).log(Level.SEVERE, null, ex);
        } catch (Exception ex) {
            Logger.getLogger(DaoRole.class.getName()).log(Level.SEVERE, null, ex);
        }
        return res;
    }

    
    public Boolean deleteRole(Role role) {
        try {
            con.open();
            res = con.executeSql("DELETE FROM TBL_ROLES WHERE ROLE_ID="+role.getIdRole());
            con.close();
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(DaoRole.class.getName()).log(Level.SEVERE, null, ex);
        } catch (Exception ex) {
            Logger.getLogger(DaoRole.class.getName()).log(Level.SEVERE, null, ex);
        }
        return res;
    }
}