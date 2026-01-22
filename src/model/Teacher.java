package model;

import java.io.Serializable;
import java.math.BigDecimal;
import org.apache.commons.lang.builder.ToStringBuilder;


/** @author Hibernate CodeGenerator */
public class Teacher implements Serializable {

    /** identifier field */
    private BigDecimal teacherid;

    /** nullable persistent field */
    private String teachername;

    /** full constructor */
    public Teacher(BigDecimal teacherid, String teachername) {
        this.teacherid = teacherid;
        this.teachername = teachername;
    }

    /** default constructor */
    public Teacher() {
    }

    /** minimal constructor */
    public Teacher(BigDecimal teacherid) {
        this.teacherid = teacherid;
    }

    public BigDecimal getTeacherid() {
        return this.teacherid;
    }

    public void setTeacherid(BigDecimal teacherid) {
        this.teacherid = teacherid;
    }

    public String getTeachername() {
        return this.teachername;
    }

    public void setTeachername(String teachername) {
        this.teachername = teachername;
    }

    public String toString() {
        return new ToStringBuilder(this)
            .append("teacherid", getTeacherid())
            .toString();
    }

}
