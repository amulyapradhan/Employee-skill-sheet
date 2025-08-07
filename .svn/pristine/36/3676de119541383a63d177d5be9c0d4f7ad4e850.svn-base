package com.indosakura.employeeskillsheet.repository;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.indosakura.employeeskillsheet.model.SkillsMaster;

@Repository
public interface SkillsMasterRepository extends JpaRepository<SkillsMaster, Long>, JpaSpecificationExecutor{

	@Query(value = "SELECT * FROM skills_master WHERE employee_ID=?1", nativeQuery = true)
	List<SkillsMaster> findByEmployeeId(String employeeId);

	@Override
	<S extends SkillsMaster> List<S> saveAll(Iterable<S> entities);

	void save(List<SkillsMaster> existingSkillsList);
	
	@Query(value = "SELECT * FROM skills_master WHERE outer_employee_id=?1", nativeQuery = true)
	public List<SkillsMaster> findByOuterEmployeeId(String outemployeeId);

	@Transactional
	@Modifying
	@Query(value = "DELETE FROM skills_master WHERE id = ?1", nativeQuery = true)
	public void deletebywid(Long id);
}
