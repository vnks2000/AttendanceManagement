package model;

import java.io.Serializable;
import java.math.BigDecimal;
import org.apache.commons.lang.builder.ToStringBuilder;


/** @author Hibernate CodeGenerator */
public class Subject implements Serializable {

    /** identifier field */
    private BigDecimal code;

    /** identifier field */
    private String subjectname;

    /** identifier field */
    private String semester;

    /** full constructor */
    public Subject(BigDecimal code, String subjectname, String semester) {
        this.code = code;
        this.subjectname = subjectname;
        this.semester = semester;
    }

    /** default constructor */
    public Subject() {
    }

    public BigDecimal getCode() {
        return this.code;
    }

    public void setCode(BigDecimal code) {
        this.code = code;
    }

    public String getSubjectname() {
        return this.subjectname;
    }

    public void setSubjectname(String subjectname) {
        this.subjectname = subjectname;
    }

    public String getSemester() {
        return this.semester;
    }

    public void setSemester(String semester) {
        this.semester = semester;
    }

    public String toString() {
        return new ToStringBuilder(this)
            .append("code", getCode())
            .append("subjectname", getSubjectname())
            .append("semester", getSemester())
            .toString();
    }

}
