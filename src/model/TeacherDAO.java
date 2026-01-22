package model;

import net.sf.hibernate.HibernateException;
import org.hibernate.Session;

import java.io.Serializable;
import java.util.List;

import org.springframework.orm.hibernate3.support.HibernateDaoSupport;

/**
 * DAO pattern.  
 * No $plugin.mergedir/hibernate-dao-ALL-class-comments.txt found.
 * No $plugin.mergedir/hibernate-dao-teacher-class-comments.txt found.
*/
public class TeacherDAO extends HibernateDaoSupport
{

    /**
     * Insert the object into the database.
     *
     * @param obj The object to save.
     *
     * @return The primary key of the newly inserted object.
     */
    public Serializable save( Teacher obj ) throws HibernateException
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
    public void update( Teacher obj ) throws HibernateException
    {
        Session hibSession = getSessionFactory.openSession();
        hibSession.update( obj );
        
    }








    /**
     * Finder: 
     *
     * @param teachername The search criteria.
     */
    public List findByTeachername( java.lang.String teachername ) throws HibernateException
    {
        List retval = null;
        Session hibSession = getSessionFactory.openSession();
        String hql = "from model.Teacher aTable WHERE aTable.Teachername ";
        if( teachername == null )
        {
            hql += " IS NULL";
            retval = hibSession.find( hql );

        }
        else
        {
            hql += " ?";
            List objects = hibSession.find(
                hql,
                String.valueOf( teachername ),
                net.sf.hibernate.type.TypeFactory.basic( java.lang.String.class.getName() ) );
            retval = objects;
        }
        
        return retval;
    }


   // No $plugin.mergedir/hibernate-dao-teacher-class-code.txt found.



}