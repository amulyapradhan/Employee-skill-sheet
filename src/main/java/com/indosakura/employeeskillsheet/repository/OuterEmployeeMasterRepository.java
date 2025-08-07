package com.indosakura.employeeskillsheet.repository;

import java.util.List;
import java.util.Optional;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.indosakura.employeeskillsheet.model.OuterEmployeeMaster;

@Repository
public interface  OuterEmployeeMasterRepository extends JpaRepository<OuterEmployeeMaster, String>, JpaSpecificationExecutor{

	@Query(value = "SELECT * FROM outer_employee_master WHERE outer_Employee_ID = ?1" ,nativeQuery = true )
	OuterEmployeeMaster findByOutId(String outemployeeId);

	@Query(value = "SELECT * FROM outer_employee_master WHERE outer_Employee_ID = ?1" ,nativeQuery = true )
	Optional<OuterEmployeeMaster> findByOuterEmployeeId(String outemployeeId);

	@Query("SELECT e FROM OuterEmployeeMaster e WHERE e.personalEmail = ?1")
	public List<OuterEmployeeMaster> existsByEmailId(String personalEmail);
	
	@Query(value = "SELECT * FROM outer_employee_master WHERE register_date <= CURRENT_DATE - INTERVAL 3 MONTH",nativeQuery = true)
	public List<OuterEmployeeMaster> selectAllOutEmployeeAfter3MonthsDuration();
	
	@Query(value = "SELECT oem.* FROM outer_employee_master AS oem JOIN employee_master AS em ON oem.outer_employee_id = em.outer_employee_id WHERE em.is_outer_employee = '1'" , nativeQuery = true)
	public List<OuterEmployeeMaster> getOuterEmployee();

}
