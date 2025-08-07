package com.indosakura.employeeskillsheet.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;

import com.indosakura.employeeskillsheet.model.OuterEmployeeMaster;

public interface HrOuterEmpRepository extends JpaRepository<OuterEmployeeMaster, String>, JpaSpecificationExecutor {

	@Query(value="SELECT count(*) from outer_employee_master e JOIN employee_master f ON f.outer_employee_id = e.outer_employee_id where e.profile_status=1 and f.employee_ID IS NULL",nativeQuery = true)
	public Integer findIsShortlisted();
	
	@Query(value="SELECT count(*) from outer_employee_master e JOIN employee_master f ON f.outer_employee_id = e.outer_employee_id where e.profile_status=0 and f.employee_ID IS NULL",nativeQuery = true)
	public Integer findisRejected();
	
	@Query(value="SELECT count(*) from outer_employee_master e JOIN employee_master f ON f.outer_employee_id = e.outer_employee_id where e.selection_status=1 and f.employee_ID IS NULL",nativeQuery = true)
	public Integer findIsSelected();
	
	@Query(value="SELECT count(*) from outer_employee_master e JOIN employee_master f ON f.outer_employee_id = e.outer_employee_id where e.selection_status=0 and f.employee_ID IS NULL",nativeQuery = true)
	public Integer findIsNotSelected();
	
	@Query(value="SELECT * from outer_employee_master e JOIN employee_master f ON f.outer_employee_id = e.outer_employee_id WHERE is_outer_employee = 1",nativeQuery = true)
	public List<OuterEmployeeMaster> findOuterEmp();
	
	@Query(value="SELECT count(*) from outer_employee_master e JOIN employee_master f ON f.outer_employee_id = e.outer_employee_id WHERE client_interview_status = 1 and f.employee_ID IS NULL",nativeQuery = true)
	public Integer findIsSelectedForClient();

	@Query(value="SELECT count(*) from outer_employee_master e JOIN employee_master f ON f.outer_employee_id = e.outer_employee_id WHERE client_interview_status = 0 and f.employee_ID IS NULL",nativeQuery = true)
	public Integer findIsNotSelectedForClient();

	@Query(value="SELECT count(*) from outer_employee_master e JOIN employee_master f ON f.outer_employee_id = e.outer_employee_id WHERE onboard_status = 1 and f.employee_ID IS NULL",nativeQuery = true)
	public Integer findIsOnboarded();
	
	@Query(value="SELECT count(*) from outer_employee_master e JOIN employee_master f ON f.outer_employee_id = e.outer_employee_id WHERE onboard_status = 0 and f.employee_ID IS NULL",nativeQuery = true)
	public Integer findIsNotOnboarded();
}
