package com.indosakura.employeeskillsheet.service.impl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;

import com.indosakura.employeeskillsheet.model.ClientMaster;
import com.indosakura.employeeskillsheet.repository.ClientMasterRepository;
import com.indosakura.employeeskillsheet.repository.WorkHistoryMasterRepository;
import com.indosakura.employeeskillsheet.service.ClientMasterService;

@Service
@javax.transaction.Transactional
public class ClientMasterServiceImpl implements ClientMasterService {
	/**
	 * 
	 */
	@Autowired
	private ClientMasterRepository clientMasterRepository;
	@Autowired
	private WorkHistoryMasterRepository workHistoryMasterRepository;

	/**
	 *
	 */
	@Override
	public void save(ClientMaster clientMaster) {
		clientMasterRepository.save(clientMaster);
	}

	/**
	 *
	 */
	@Override
	public boolean checkForClient(String clientname) {
		ClientMaster isExist = clientMasterRepository.findByClientName(clientname);

		if (isExist == null) {
			return false;
		} else {
			return true;
		}

	}

	/**
	 *
	 */
	@Override
	public List<ClientMaster> getAllClients() {

		List<ClientMaster> clientList = clientMasterRepository.findAll();

		return clientList;
	}

	/**
	 *
	 */
	@Override
	public void deleteClient(Integer id) {

		clientMasterRepository.deleteById(id);

	}

	/**
	 *
	 */
	@Override
	public boolean checkForId(Integer Id) {
		Optional<ClientMaster> isIdExist = clientMasterRepository.findById(Id);
		if (isIdExist == null) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 *
	 */
	@Override
	@Transactional
	public void deleteClientIfNotPresentInOtherTables(Integer id, Model model) {
		// Integer employeeCount = employeeRepository.countEmployeesByClientName(id);
		Integer workHistoryCount = workHistoryMasterRepository.countWorkHistoriesByClientName(id);
		// Integer skillCount = skillMasterRepository.countSkillsByClientName(id);

		if (workHistoryCount == 0) {
			clientMasterRepository.deleteByClientName(id);
			//String errorMessage = "Client data deleted.";
			//model.addAttribute("errorMessage", errorMessage);
		} else {
			 //throw new IllegalStateException("Cannot delete client. Client id is present in other tables.");
			String errorMessage = "Cannot delete client. Client ID is present in other tables.";
			model.addAttribute("errorMessage", errorMessage);
		}
	}

}
