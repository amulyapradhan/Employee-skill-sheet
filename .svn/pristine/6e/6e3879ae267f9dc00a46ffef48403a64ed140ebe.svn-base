package com.indosakura.employeeskillsheet.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.ui.Model;

import com.indosakura.employeeskillsheet.model.ClientMaster;

@Service
public interface ClientMasterService {

	public void save(ClientMaster clientMaster);


	public boolean checkForClient(String clientname);


	public List<ClientMaster> getAllClients();


	public void deleteClient(Integer id);
	
	public boolean checkForId(Integer Id);


	void deleteClientIfNotPresentInOtherTables(Integer id, Model model);
	
	
}
