/**
 * 
 */
package root;

import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.Converter;

/**
 * @author Naga Kalyana
 * 
 * Web-Page -> Server: converts the String to " "/ the same String 
 * Server -> Web-Page: converts the object from server to String
 */
public class NoNullString implements Converter {
	public Object getAsObject(FacesContext context, UIComponent comp, String string) {
		if(string ==null || string.length()==0)
			string=" ";
		return string;
	}	
	public String getAsString(FacesContext context, UIComponent component,Object object){
		try{
			if(object==null)
				return "";
			else
				return object.toString();
		}catch(Exception e){
			e.printStackTrace();
		}
		return " ";
	}
}