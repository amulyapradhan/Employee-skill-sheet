package com.indosakura.employeeskillsheet.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.indosakura.employeeskillsheet.model.MergedEmpHistory;

@Repository
public interface MergedEmpRepository extends JpaRepository<MergedEmpHistory, Integer>{

	@Query(value = "select * from merged_emp_history ", nativeQuery = true)
	List<MergedEmpHistory> getMergedEmpById();

}
