package com.indosakura.employeeskillsheet.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.indosakura.employeeskillsheet.model.ClientMaster;

@Repository
public interface ClientMasterRepository extends JpaRepository<ClientMaster, Integer>

{

	@Query(value = "SELECT * FROM client_master WHERE id = ?1", nativeQuery = true)
	public ClientMaster findByClientName(String clientName);

	/*
	 * @Query("SELECT COUNT(w) FROM WorkHistoryMaster w WHERE w.clientMaster.clientName = :clientName"
	 * ) int countWorkHistoriesByClientName(@Param("clientName") String clientName);
	 */
	@Transactional
	@Modifying
	@Query(value = "DELETE FROM client_master WHERE id = ?1", nativeQuery = true)
	public void deleteByClientName(Integer id);

	@Query(value = "SELECT client_name FROM client_master", nativeQuery = true)
    List<String> findAllClientNames();
}
