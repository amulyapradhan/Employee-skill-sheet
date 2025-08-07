package com.indosakura.employeeskillsheet.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.indosakura.employeeskillsheet.model.WorkHistoryMaster;
import com.indosakura.employeeskillsheet.repository.WorkHistoryMasterRepository;
import com.indosakura.employeeskillsheet.service.WorkHistoryService;

@Service
public class WorkHistoryServiceImpl implements WorkHistoryService {

	@Autowired
	private WorkHistoryMasterRepository workHistoryMasterRepository;
	
	@Override
	public List<WorkHistoryMaster> findByEmployeeId(String Str) {
		
		List<WorkHistoryMaster> workHistoryMasters = workHistoryMasterRepository.getProjectDetails(Integer.parseInt(Str));
		
		workHistoryMasters.forEach(i -> {
			i.getProjectTimeFrom();
			i.getProjectTimeTo();
			System.out.println(i.getProjectTimeFrom() +"   ====    "+i.getProjectTimeTo());
		});
		
		
		
		return workHistoryMasters;
	}

}
