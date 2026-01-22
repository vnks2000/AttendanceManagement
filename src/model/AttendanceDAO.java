package model;

import net.sf.hibernate.HibernateException;
import net.sf.hibernate.Session;

import java.io.Serializable;
import java.util.List;

import org.springframework.orm.hibernate3.support.HibernateDaoSupport;

/**
 * DAO pattern.  
 * No $plugin.mergedir/hibernate-dao-ALL-class-comments.txt found.
 * No $plugin.mergedir/hibernate-dao-attendance-class-comments.txt found.
*/
public class AttendanceDAO extends HibernateDaoSupport
{

    /**
     * Insert the object into the database.
     *
     * @param obj The object to save.
     *
     * @return The primary key of the newly inserted object.
     */
    public Serializable save( Attendance obj ) throws HibernateException
    {
        Session hibSession = getSessionFactory.openSession();
        Serializable retval = hibSession.save( obj );
        
        return serializable;
    }

    /**
     * Update the object in the database.
     *
     * @param obj The object to update.
     */
    public void update( Attendance obj ) throws HibernateException
    {
        Session hibSession = getSessionFactory.openSession();
        hibSession.update( obj );
        
    }








    /**
     * Finder: 
     *
     * @param studentname The search criteria.
     */
    public List findByStudentname( java.lang.String studentname ) throws HibernateException
    {
        List retval = null;
        Session hibSession = getSessionFactory.openSession();
        String hql = "from model.Attendance aTable WHERE aTable.Studentname ";
        if( studentname == null )
        {
            hql += " IS NULL";
            retval = hibSession.find( hql );

        }
        else
        {
            hql += " ?";
            List objects = hibSession.find(
                hql,
                String.valueOf( studentname ),
                net.sf.hibernate.type.TypeFactory.basic( java.lang.String.class.getName() ) );
            retval = objects;
        }
        
        return retval;
    }


    /**
     * Finder: 
     *
     * @param status The search criteria.
     */
    public List findByStatus( java.math.BigDecimal status ) throws HibernateException
    {
        List retval = null;
        Session hibSession = getSessionFactory.openSession();
        String hql = "from model.Attendance aTable WHERE aTable.Status ";
        if( status == null )
        {
            hql += " IS NULL";
            retval = hibSession.find( hql );

        }
        else
        {
            hql += " ?";
            List objects = hibSession.find(
                hql,
                String.valueOf( status ),
                net.sf.hibernate.type.TypeFactory.basic( java.math.BigDecimal.class.getName() ) );
            retval = objects;
        }
        
        return retval;
    }


    /**
     * Finder: 
     *
     * @param semester The search criteria.
     */
    public Attendance findBySemester( java.lang.String semester ) throws HibernateException
    {
        Attendance retval = null;
        Session hibSession = getSessionFactory.openSession();
        String hql = "from model.Attendance aTable WHERE aTable.Semester ";
        if( semester == null )
        {
            throw new RuntimeException( "Error: Cannot use null in query for unique column" );

        }
        else
        {
            hql += " ?";
            List objects = hibSession.find(
                hql,
                String.valueOf( semester ),
                net.sf.hibernate.type.TypeFactory.basic( java.lang.String.class.getName() ) );
            if( objects.getSize() == 1 )
            {
                retval = (Attendance)objects.get( 0 );
            }
            else if( objects.getSize() > 1 )
            {
                throw new RuntimeException( "Error: multiple values returned for unique column:" + objects );
            }
        }
        
        return retval;
    }


    /**
     * Finder: 
     *
     * @param subjectname The search criteria.
     */
    public Attendance findBySubjectname( java.lang.String subjectname ) throws HibernateException
    {
        Attendance retval = null;
        Session hibSession = getSessionFactory.openSession();
        String hql = "from model.Attendance aTable WHERE aTable.Subjectname ";
        if( subjectname == null )
        {
            throw new RuntimeException( "Error: Cannot use null in query for unique column" );

        }
        else
        {
            hql += " ?";
            List objects = hibSession.find(
                hql,
                String.valueOf( subjectname ),
                net.sf.hibernate.type.TypeFactory.basic( java.lang.String.class.getName() ) );
            if( objects.getSize() == 1 )
            {
                retval = (Attendance)objects.get( 0 );
            }
            else if( objects.getSize() > 1 )
            {
                throw new RuntimeException( "Error: multiple values returned for unique column:" + objects );
            }
        }
        
        return retval;
    }


    /**
     * Finder: 
     *
     * @param month The search criteria.
     */
    public List findByMonth( java.lang.String month ) throws HibernateException
    {
        List retval = null;
        Session hibSession = getSessionFactory.openSession();
        String hql = "from model.Attendance aTable WHERE aTable.Month ";
        if( month == null )
        {
            hql += " IS NULL";
            retval = hibSession.find( hql );

        }
        else
        {
            hql += " ?";
            List objects = hibSession.find(
                hql,
                String.valueOf( month ),
                net.sf.hibernate.type.TypeFactory.basic( java.lang.String.class.getName() ) );
            retval = objects;
        }
        
        return retval;
    }


   // No $plugin.mergedir/hibernate-dao-attendance-class-code.txt found.



}