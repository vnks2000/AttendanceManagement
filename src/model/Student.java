package model;

import java.io.Serializable;
import java.math.BigDecimal;
import org.apache.commons.lang.builder.ToStringBuilder;


/** @author Hibernate CodeGenerator */
public class Student implements Serializable {

    /** identifier field */
    private BigDecimal studentid;

    /** nullable persistent field */
    private String studentname;

    /** nullable persistent field */
    private String course;

    /** nullable persistent field */
    private String semester;

    /** full constructor */
    public Student(BigDecimal studentid, String studentname, String course, String semester) {
        this.studentid = studentid;
        this.studentname = studentname;
        this.course = course;
        this.semester = semester;
    }

    /** default constructor */
    public Student() {
    }

    /** minimal constructor */
    public Student(BigDecimal studentid) {
        this.studentid = studentid;
    }

    public BigDecimal getStudentid() {
        return this.studentid;
    }

    public void setStudentid(BigDecimal studentid) {
        this.studentid = studentid;
    }

    public String getStudentname() {
        return this.studentname;
    }

    public void setStudentname(String studentname) {
        this.studentname = studentname;
    }

    public String getCourse() {
        return this.course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public String getSemester() {
        return this.semester;
    }

    public void setSemester(String semester) {
        this.semester = semester;
    }

    public String toString() {
        return new ToStringBuilder(this)
            .append("studentid", getStudentid())
            .toString();
    }

}
