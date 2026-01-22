package root;

public class ServiceLocator {

	public ServiceLocator() {
		// TODO Auto-generated constructor stub
	}
	
	AttenManLookServiceImpl attenManLookServiceImpl = new AttenManLookServiceImpl();

	public AttenManLookServiceImpl getAttenManLookServiceImpl() {
		return attenManLookServiceImpl;
	}

	public void setAttenManLookServiceImpl(
			AttenManLookServiceImpl attenManLookServiceImpl) {
		this.attenManLookServiceImpl = attenManLookServiceImpl;
	}
	
	

}
