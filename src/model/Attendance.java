package model;

import java.io.Serializable;
import java.math.BigDecimal;
import org.apache.commons.lang.builder.ToStringBuilder;


/** @author Hibernate CodeGenerator */
public class Attendance implements Serializable {

    /** identifier field */
    private String studentname;

    /** identifier field */
    private BigDecimal status;

    /** identifier field */
    private String semester;

    /** identifier field */
    private String subjectname;

    /** identifier field */
    private String month;

    /** full constructor */
    public Attendance(String studentname, BigDecimal status, String semester, String subjectname, String month) {
        this.studentname = studentname;
        this.status = status;
        this.semester = semester;
        this.subjectname = subjectname;
        this.month = month;
    }

    /** default constructor */
    public Attendance() {
    }

    public String getStudentname() {
        return this.studentname;
    }

    public void setStudentname(String studentname) {
        this.studentname = studentname;
    }

    public BigDecimal getStatus() {
        return this.status;
    }

    public void setStatus(BigDecimal status) {
        this.status = status;
    }

    public String getSemester() {
        return this.semester;
    }

    public void setSemester(String semester) {
        this.semester = semester;
    }

    public String getSubjectname() {
        return this.subjectname;
    }

    public void setSubjectname(String subjectname) {
        this.subjectname = subjectname;
    }

    public String getMonth() {
        return this.month;
    }

    public void setMonth(String month) {
        this.month = month;
    }

    public String toString() {
        return new ToStringBuilder(this)
            .append("studentname", getStudentname())
            .append("status", getStatus())
            .append("semester", getSemester())
            .append("subjectname", getSubjectname())
            .append("month", getMonth())
            .toString();
    }

}
