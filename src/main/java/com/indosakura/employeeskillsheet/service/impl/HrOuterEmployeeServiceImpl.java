package com.indosakura.employeeskillsheet.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.indosakura.employeeskillsheet.model.OuterEmployeeMaster;
import com.indosakura.employeeskillsheet.repository.HrOuterEmpRepository;
import com.indosakura.employeeskillsheet.service.HrOuterEmployeeService;

@Service
public class HrOuterEmployeeServiceImpl implements HrOuterEmployeeService {

	@Autowired
	private HrOuterEmpRepository hrOuterEmpRepository;

	@Override
	public List<OuterEmployeeMaster> getOuterEmpByPaginate() {
		return hrOuterEmpRepository.findOuterEmp();
	}

}
