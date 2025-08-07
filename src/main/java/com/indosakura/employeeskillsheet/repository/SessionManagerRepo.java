package com.indosakura.employeeskillsheet.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.indosakura.employeeskillsheet.model.SessionManager;

@Repository
public interface SessionManagerRepo extends JpaRepository<SessionManager, Integer>, JpaSpecificationExecutor {

	@Query(value = "SELECT * FROM session_manager WHERE Session_id = ?1 AND status = true AND username = ?2", nativeQuery = true)
	public List<SessionManager> findBySessionIdAndUserWorking(String sessionId,String userId);

	@Query(value = "SELECT * FROM session_manager WHERE Session_id = ?1 AND status = true", nativeQuery = true)
	public List<SessionManager> findBySessionId(String sessionId);
	
	@Query(value = "SELECT * FROM session_manager WHERE username = ?1 AND status = true", nativeQuery = true)
	public List<SessionManager> findByUserId(String userId);
}
