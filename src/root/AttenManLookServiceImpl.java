package root;

import java.util.List;




import net.sf.hibernate.HibernateException;
import model.AdminDAO;
import model.Admin;
import model.AttenManLookService;
public class AttenManLookServiceImpl implements AttenManLookService{
	private AdminDAO adminDAO;

	public AdminDAO getAdminDAO() {
		return adminDAO;
	}

	public void setAdminDAO(AdminDAO adminDAO) {
		this.adminDAO = adminDAO;
	}

	public AttenManLookServiceImpl() {
		// TODO Auto-generated constructor stub
	}
	
	public List findByUsername(String userName) {
		try{
		return this.adminDAO.findByUsername(userName);
		}catch(Exception e){
			e.printStackTrace();
		}
		return null;
	}
	
	

}
