package com.indosakura.employeeskillsheet.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.indosakura.employeeskillsheet.model.EmployeeMaster;

@Repository
public interface EmployeeRepository extends JpaRepository<EmployeeMaster, String>, JpaSpecificationExecutor {

	@Query("SELECT e FROM EmployeeMaster e WHERE e.emp_id = ?1")
	public EmployeeMaster findByemployee_ID(String employee_ID);

	@Query("SELECT e FROM EmployeeMaster e WHERE e.emp_id = ?1 AND e.password  = ?2")
	public EmployeeMaster findByEmployeeIdAndPassword(String employee_ID, String password);

	@Query(value = "select * from employee_master where employee_ID= ?1", nativeQuery = true)
	public EmployeeMaster findByEmpId(String parseLong);

	@Query(value = "SELECT employee_role from employee_master where employee_ID= ?1", nativeQuery = true)
	public EmployeeMaster findEmployeeRole(String employee_ID);

	public EmployeeMaster findById(Long employeeId);

	@Query(value = "SELECT count(*) from employee_master where isworking=1 and employee_ID IS NOT NULL AND employee_type != 'Admin'", nativeQuery = true)
	public Integer findIsWorking();

	@Query(value = "SELECT count(*) from employee_master where isworking=0 and employee_ID IS NOT NULL AND employee_type != 'Admin'", nativeQuery = true)
	public Integer findIsNotWorking();

	@Query(value = "SELECT count(*) from employee_master where employee_type NOT IN ('HR','Sales','Admin')", nativeQuery = true)
	public Integer totalEmpCount();

	public static Specification<EmployeeMaster> hasOnBench(int bench) {
		return (root, query, builder) -> builder.equal(builder.lower(root.get("isWorking")), bench);
	}

	public static Specification<EmployeeMaster> hasCurrExp(int start, int end) {
		return (root, query, builder) -> builder.between(root.get("current_experience"), start, end);
	}

	@Query(value = "SELECT * from employee_master where is_outer_employee = 0 AND employee_id IS NOT NULL AND employee_type != 'ADMIN' AND isworking = 1 order by id ", nativeQuery = true)
	public List<EmployeeMaster> searchIssEmployee();

	@Query("SELECT e FROM EmployeeMaster e WHERE e.emp_id = ?1")
	public EmployeeMaster existsByEmpId(String emp_id);

	@Query(value = "SELECT * from employee_master where employee_role='Sales Manager' AND employee_type= 'Sales'", nativeQuery = true)
	public List<EmployeeMaster> findSalesManagers();

	@Query(value = "select * from employee_master where outer_employee_id= ?1", nativeQuery = true)
	public Optional<EmployeeMaster> findByOuterEmployeeId(String outemployeeId);

	@Query(value = "SELECT * FROM employee_master e WHERE e.employee_role = 'Sales Manager' AND e.employee_type = 'Sales' AND e.isworking = 1", nativeQuery = true)
	public List<EmployeeMaster> findEligibleSalesManagers();

	@Query(value = "SELECT * FROM employee_master WHERE ID = ?1", nativeQuery = true)
	public EmployeeMaster findEmpById(String id);

	@Query(value = "SELECT * FROM employee_master e WHERE e.employee_role = 'manager' AND e.employee_type = 'Sales' AND e.isworking = 1", nativeQuery = true)
	public List<EmployeeMaster> salesManagers();

	@Query("SELECT e FROM EmployeeMaster e WHERE e.mobileNumber = ?1")
	public List<EmployeeMaster> existsByMobileNo(String mobileNumber);

	@Query("SELECT e FROM EmployeeMaster e WHERE e.emailId = ?1 OR e.personalEmailId = ?1")
	public EmployeeMaster existsByEmalId(String emailId);

	@Query("SELECT e FROM EmployeeMaster e WHERE e.emailId = ?1 OR e.personalEmailId = ?1")
	public List<EmployeeMaster> existsByEmalIdmul(String emailId);

	@Query("SELECT e FROM EmployeeMaster e WHERE e.mobileNumber = ?1")
	public EmployeeMaster existsByMobNo(String mobileNumber);

	@Query("SELECT e FROM EmployeeMaster e WHERE e.panCardNo = ?1 AND e.employeeType IS NOT 'ADMIN'")
	public List<EmployeeMaster> existsPANCard(String panCard);

	@Query(value = "SELECT * from employee_master where employee_id IS NOT NULL AND employee_type = 'HR' ", nativeQuery = true)
	public List<EmployeeMaster> getEmpById();
	
	@Query(value = "SELECT * from employee_master where employee_id IS NOT NULL AND employee_type IN ('HR', 'ADMIN') ", nativeQuery = true)
	public List<EmployeeMaster> getHrAdminById();

	@Query(value = "SELECT * from employee_master where employee_id IS NOT NULL AND employee_type != 'ADMIN' order by id", nativeQuery = true)
	public List<EmployeeMaster> searchInnerEmp();
	
	@Query(value = "SELECT * from employee_master where is_outer_employee = 1 AND outer_employee_id IS NOT NULL", nativeQuery = true)
	public List<EmployeeMaster> searchOuterEmp();

}
