/**
 * 
 */
package root;

import java.util.ArrayList;
import java.util.List;

import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.event.ValueChangeEvent;
import javax.faces.model.SelectItem;
import javax.servlet.FilterConfig;

import com.icesoft.faces.component.ext.HtmlSelectOneMenu;

/**
 * @author NagaKalyana
 *
 */
public class UserBean {

	/**
	 * 
	 
	public UserBean() {
		// TODO Auto-generated constructor stub
	}
	*/
	
	ServiceLocator serviceLocator = new ServiceLocator();
	
	String userName = null; 
	
	String password = null;
	
	HtmlSelectOneMenu item;

	List items = new ArrayList();

	public List getItems() {
		return items;
	}

	public void setItems(List items) {
		this.items = items;
	}

	public HtmlSelectOneMenu getItem() {
		return item;
	}

	public void setItem(HtmlSelectOneMenu item) {
		this.item = item;
	}

	
	public ServiceLocator getServiceLocator() {
		return serviceLocator;
	}

	public void setServiceLocator(ServiceLocator serviceLocator) {
		this.serviceLocator = serviceLocator;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public void init(boolean init) {
	    try{
	    	if(!init){
	    		return;
	    	}
	    	
	    	init_items();
	    	this.getItem().setValue("user");
	    	
	    	this.getServiceLocator().getAttenManLookServiceImpl().findByUsername(userName);
	    	
	    	
	    	
	    }catch(Exception e){
	    	e.printStackTrace();
	    }
	    
	  }
	
	public void item_action(ValueChangeEvent e) {
		UIComponent comp = e.getComponent();
		FacesContext context = FacesContext.getCurrentInstance();

			}
	
	
	void init_items() {
		items.add(new SelectItem("user"));
		items.add(new SelectItem("administrator"));
		
	}

	
	

}
