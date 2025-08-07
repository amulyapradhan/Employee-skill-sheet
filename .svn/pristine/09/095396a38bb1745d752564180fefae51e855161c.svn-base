package com.indosakura.employeeskillsheet.repository;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.dao.DataAccessException;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.indosakura.employeeskillsheet.model.WorkHistoryMaster;

@Repository
public interface WorkHistoryMasterRepository extends JpaRepository<WorkHistoryMaster, Long>, JpaSpecificationExecutor {
	public List<WorkHistoryMaster> findByEmployee_id(Long employeeId);

	@Query(value = "SELECT COUNT(*) FROM work_history_master  WHERE client_id = ?1", nativeQuery = true)
	public Integer countWorkHistoriesByClientName(Integer id);

	@Query(value = "SELECT * FROM work_history_master WHERE employee_id =?1", nativeQuery = true)
	public List<WorkHistoryMaster> getProjectDetails(long employee_id);

	@Query(value = "SELECT * FROM work_history_master WHERE outer_Employee_ID =?1", nativeQuery = true)
	public List<WorkHistoryMaster> getOuterEmployee(Long outempId);
	
	@Transactional
	@Modifying
	@Query(value = "DELETE FROM work_history_master WHERE id = ?1", nativeQuery = true)
	public void deleteBywId(Long id);
	
	@Query(value = "SELECT client_name FROM work_history_master  WHERE id = ?1", nativeQuery = true)
	public String selectClientName(Long long1);
	
	@Transactional
	@Modifying
	@Query(value = "UPDATE work_history_master SET client_id = NULL WHERE id = ?1", nativeQuery = true)
	public void DeleteClientId(Long long1);
	
	
	@Transactional
	@Modifying
	@Query(value = "UPDATE work_history_master SET client_name = NULL WHERE id = ?1", nativeQuery = true)
	public void DeleteClientName(Long long1);
	
	@Query(value = "SELECT * FROM work_history_master WHERE outer_Employee_ID =?1", nativeQuery = true)
	public List<WorkHistoryMaster> getOuterEmployeeWorkHistory(String outempId);
	

}
