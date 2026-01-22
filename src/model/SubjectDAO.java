package model;

import net.sf.hibernate.HibernateException;
import net.sf.hibernate.Session;

import java.io.Serializable;
import java.util.List;

import org.springframework.orm.hibernate3.support.HibernateDaoSupport;

/**
 * DAO pattern.  
 * No $plugin.mergedir/hibernate-dao-ALL-class-comments.txt found.
 * No $plugin.mergedir/hibernate-dao-subject-class-comments.txt found.
*/
public class SubjectDAO extends HibernateDaoSupport
{

    /**
     * Insert the object into the database.
     *
     * @param obj The object to save.
     *
     * @return The primary key of the newly inserted object.
     */
    public Serializable save( Subject obj ) throws HibernateException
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
    public void update( Subject obj ) throws HibernateException
    {
        Session hibSession = getSessionFactory.openSession();
        hibSession.update( obj );
        
    }








    /**
     * Finder: 
     *
     * @param code The search criteria.
     */
    public List findByCode( java.math.BigDecimal code ) throws HibernateException
    {
        List retval = null;
        Session hibSession = getSessionFactory.openSession();
        String hql = "from model.Subject aTable WHERE aTable.Code ";
        if( code == null )
        {
            hql += " IS NULL";
            retval = hibSession.find( hql );

        }
        else
        {
            hql += " ?";
            List objects = hibSession.find(
                hql,
                String.valueOf( code ),
                net.sf.hibernate.type.TypeFactory.basic( java.math.BigDecimal.class.getName() ) );
            retval = objects;
        }
        
        return retval;
    }


    /**
     * Finder: 
     *
     * @param subjectname The search criteria.
     */
    public List findBySubjectname( java.lang.String subjectname ) throws HibernateException
    {
        List retval = null;
        Session hibSession = getSessionFactory.openSession();
        String hql = "from model.Subject aTable WHERE aTable.Subjectname ";
        if( subjectname == null )
        {
            hql += " IS NULL";
            retval = hibSession.find( hql );

        }
        else
        {
            hql += " ?";
            List objects = hibSession.find(
                hql,
                String.valueOf( subjectname ),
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
        String hql = "from model.Subject aTable WHERE aTable.Semester ";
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


   // No $plugin.mergedir/hibernate-dao-subject-class-code.txt found.



}