package model;

import java.io.Serializable;
import org.apache.commons.lang.builder.ToStringBuilder;


/** @author Hibernate CodeGenerator */
public class Admin implements Serializable {

    /** identifier field */
    private String username;

    /** identifier field */
    private String password;

    /** identifier field */
    private String usertype;

    /** full constructor */
    public Admin(String username, String password, String usertype) {
        this.username = username;
        this.password = password;
        this.usertype = usertype;
    }

    /** default constructor */
    public Admin() {
    }

    public String getUsername() {
        return this.username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return this.password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getUsertype() {
        return this.usertype;
    }

    public void setUsertype(String usertype) {
        this.usertype = usertype;
    }

    public String toString() {
        return new ToStringBuilder(this)
            .append("username", getUsername())
            .append("password", getPassword())
            .append("usertype", getUsertype())
            .toString();
    }

}
