package com.indosakura.employeeskillsheet.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.indosakura.employeeskillsheet.model.OuterEmployeeMaster;

@Service
public interface HrOuterEmployeeService {

	public List<OuterEmployeeMaster> getOuterEmpByPaginate();
}
