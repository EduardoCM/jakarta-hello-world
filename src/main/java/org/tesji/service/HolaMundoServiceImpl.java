package org.tesji.service;

import org.tesji.dao.HolaMundoDAO;
import org.tesji.dao.HolaMundoDAOImpl;

public class HolaMundoServiceImpl implements HelloWroldService {

	private HolaMundoDAO dao = new HolaMundoDAOImpl();
	
	@Override
	public String guardarSaludo(String name, String email) {
		
		dao.guardarSaludo(name, email);
		
		return null;
	}
	
	

}
