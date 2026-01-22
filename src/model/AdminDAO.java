package model;

import net.sf.hibernate.HibernateException;
import org.hibernate.Session;

import java.io.Serializable;
import java.util.List;

import org.springframework.orm.hibernate3.support.HibernateDaoSupport;

/**
 * DAO pattern.  
 * No $plugin.mergedir/hibernate-dao-ALL-class-comments.txt found.
 * No $plugin.mergedir/hibernate-dao-admin-class-comments.txt found.
*/
public class AdminDAO extends HibernateDaoSupport
{

    /**
     * Insert the object into the database.
     *
     * @param obj The object to save.
     *
     * @return The primary key of the newly inserted object.
     */
    public Serializable save( Admin obj ) throws HibernateException
    {
        Session hibSession = getSessionFactory().openSession();
        Serializable retval = hibSession.save( obj );
        
        return retval;
    }

    /**
     * Update the object in the database.
     *
     * @param obj The object to update.
     */
    public void update( Admin obj ) throws HibernateException
    {
        Session hibSession = getSessionFactory().openSession();
        hibSession.update( obj );
        
    }








    /**
     * Finder: 
     *
     * @param username The search criteria.
     */
    public List findByUsername( java.lang.String username ) throws HibernateException
    {
        List retval = null;
        Session hibSession = getSessionFactory().openSession();
        String hql = "from model.Admin aTable WHERE aTable.Username ";
        if( username == null )
        {
            hql += " IS NULL";
            retval = getHibernateTemplate().find( hql );

        }
        else
        {
            hql += " ?";
            List objects = getHibernateTemplate().findByNamedParam(
                hql,
                String.valueOf( username ),
                net.sf.hibernate.type.TypeFactory.basic( java.lang.String.class.getName() ) );
            retval = objects;
        }
        
        return retval;
    }


    /**
     * Finder: 
     *
     * @param password The search criteria.
     */
    public List findByPassword( java.lang.String password ) throws HibernateException
    {
        List retval = null;
        Session hibSession = getSessionFactory().openSession();
        String hql = "from model.Admin aTable WHERE aTable.Password ";
        if( password == null )
        {
            hql += " IS NULL";
            retval = getHibernateTemplate().find( hql );

        }
        else
        {
            hql += " ?";
            List objects = getHibernateTemplate().findByNamedParam(
                hql,
                String.valueOf( password ),
                net.sf.hibernate.type.TypeFactory.basic( java.lang.String.class.getName() ) );
            retval = objects;
        }
        
        return retval;
    }


    /**
     * Finder: 
     *
     * @param usertype The search criteria.
     */
    public List findByUsertype( java.lang.String usertype ) throws HibernateException
    {
        List retval = null;
        Session hibSession = getSessionFactory().openSession();
        String hql = "from model.Admin aTable WHERE aTable.Usertype ";
        if( usertype == null )
        {
            hql += " IS NULL";
            retval = getHibernateTemplate().find( hql );

        }
        else
        {
            hql += " ?";
            List objects = getHibernateTemplate().findByNamedParam(
                hql,
                String.valueOf( usertype ),
                net.sf.hibernate.type.TypeFactory.basic( java.lang.String.class.getName() ) );
            retval = objects;
        }
        
        return retval;
    }


   // No $plugin.mergedir/hibernate-dao-admin-class-code.txt found.



}