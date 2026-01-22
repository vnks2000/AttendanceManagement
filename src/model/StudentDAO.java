package model;

import net.sf.hibernate.HibernateException;
import net.sf.hibernate.Session;

import java.io.Serializable;
import java.util.List;

import org.springframework.orm.hibernate3.support.HibernateDaoSupport;

/**
 * DAO pattern.  
 * No $plugin.mergedir/hibernate-dao-ALL-class-comments.txt found.
 * No $plugin.mergedir/hibernate-dao-student-class-comments.txt found.
*/
public class StudentDAO extends HibernateDaoSupport
{

    /**
     * Insert the object into the database.
     *
     * @param obj The object to save.
     *
     * @return The primary key of the newly inserted object.
     */
    public Serializable save( Student obj ) throws HibernateException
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
    public void update( Student obj ) throws HibernateException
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
        String hql = "from model.Student aTable WHERE aTable.Studentname ";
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
     * @param course The search criteria.
     */
    public List findByCourse( java.lang.String course ) throws HibernateException
    {
        List retval = null;
        Session hibSession = getSessionFactory.openSession();
        String hql = "from model.Student aTable WHERE aTable.Course ";
        if( course == null )
        {
            hql += " IS NULL";
            retval = hibSession.find( hql );

        }
        else
        {
            hql += " ?";
            List objects = hibSession.find(
                hql,
                String.valueOf( course ),
                net.sf.hibernate.type.TypeFactory.basic( java.lang.String.class.getName() ) );
            retval = objects;
        }
        
        return retval;
    }


    /**
     * Finder: 
     *
     * @param semester The search criteria.
     */
    public List findBySemester( java.lang.String semester ) throws HibernateException
    {
        List retval = null;
        Session hibSession = getSessionFactory.openSession();
        String hql = "from model.Student aTable WHERE aTable.Semester ";
        if( semester == null )
        {
            hql += " IS NULL";
            retval = hibSession.find( hql );

        }
        else
        {
            hql += " ?";
            List objects = hibSession.find(
                hql,
                String.valueOf( semester ),
                net.sf.hibernate.type.TypeFactory.basic( java.lang.String.class.getName() ) );
            retval = objects;
        }
        
        return retval;
    }


   // No $plugin.mergedir/hibernate-dao-student-class-code.txt found.



}