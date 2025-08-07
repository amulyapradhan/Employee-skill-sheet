package com.indosakura.employeeskillsheet.service;

import java.io.IOException;
import java.text.ParseException;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.ui.Model;
import org.springframework.web.multipart.MultipartFile;

import com.indosakura.employeeskillsheet.model.EmployeeMaster;
import com.indosakura.employeeskillsheet.model.MergeBody;
import com.indosakura.employeeskillsheet.model.OuterEmpViewData;
import com.indosakura.employeeskillsheet.model.OuterEmployeeMaster;
import com.indosakura.employeeskillsheet.model.ProfileView;
import com.indosakura.employeeskillsheet.model.SearchForUpdate;
import com.indosakura.employeeskillsheet.model.SelectionStatusForOutEmp;
import com.indosakura.employeeskillsheet.model.ValidateCondition;

@Service
public interface EmployeeMasterService {

	public EmployeeMaster findByEmployeeIdAndPassword(String employeeId, String password);

	public void save(EmployeeMaster employee);

	public void saveOuterEmployee(OuterEmployeeMaster outemployee,MultipartFile profilePic, String[] major, String[] degree,
			String[] instituteName, String[] yearOfPassing, String[] pastCompanyName, String[] pastDepartment,
			String[] pastDesignation, String[] pastDateOfJoining, String[] pastReleaseDate, String[] projectName,
			String[] clientName, String[] industry, String[] projectTimeFrom, String[] projectTimeTo, String[] role,
			Integer[] numberOfPeople, String[] workPlace, String[] projectDetail, String[] technicalDescription,
			String[] skillsType, String[] skillsName, String[] skillsLevel, String[] skillsExperience,
			String[] skillsDegree, String[] techyearOfPassing, String[] langaugeType, int[] speaking, int[] reading,
			int[] writing, String[] degreeCertification, String[] langYearOfpassing);

	public Model getAll(Model model, ValidateCondition validationModel);

	public EmployeeMaster getEmployeeById(String id);

	public EmployeeMaster findEmployeeRole(String id);

	public Model getChartValue(Model model);

	public List<EmployeeMaster> getEMpByPaginate();

//	public ProfileView getProfileDetails(String id);

	// ADDED[S] Amulya For Employee Update
	public SearchForUpdate updateEmployeeByEmployeeId(String employeeId, SearchForUpdate searchForUpdate,
			MultipartFile profilePic, String[] major, String[] degree, String[] instituteName, String[] yearOfPassing,
			String[] pastCompanyName, String[] pastDepartment, String[] pastDesignation, String[] pastDateOfJoining,
			String[] pastReleaseDate, String[] languageType, String[] speaking, String[] reading, String[] writing,
			String[] certification, String[] languageYearOfPassing, String[] skillType, String[] skillName,
			String[] skillLevel, String[] experience, String[] degreeCert, String[] techYop, String[] projectName,
			String[] clientId, String[] clientCheckBox, String[] industry, String[] salesManagerId, String[] projectTimeFrom,
			String[] projectTimeTo, String[] role, String[] numberOfPeople, String[] workPlace, String[] projectDetail,
			String[] technicalDescription) throws Exception;

	// ADDED[E] Amulya For Employee Update
	// ADDED[S] Amulya For Employee Register
	EmployeeMaster saveEmployee(EmployeeMaster employee, MultipartFile profilePic, String[] major, String[] degree,
			String[] instituteName, String[] yearOfPassing, String[] pastCompanyName, String[] pastDepartment,
			String[] pastDesignation, String[] pastDateOfJoining, String[] pastReleaseDate, String[] projectName,
			String[] clientId, String[] clientCheckBox, String[] industry, String[] salesManagerId, String[] projectTimeFrom,
			String[] projectTimeTo, String[] role, Integer[] numberOfPeople, String[] workPlace, String[] projectDetail,
			String[] technicalDescription, String[] skillsType, String[] skillsName, String[] skillsLevel,
			String[] skillsExperience, String[] skillsDegree, String[] langaugeType, int[] speaking, int[] reading,
			int[] writing, String[] degreeCertification, String[] langYearOfpassing, String[] techYearOfpassing);

	SearchForUpdate searchForUpdateEmployee(String id);

	// ADDED[E] Amulya For Employee Register
	public OuterEmpViewData outerEmpView(String empid, String id) throws Exception;

	public Model updateOutEmpProfileStatus(Model model, String empId, String id,
			SelectionStatusForOutEmp selectionStatus) throws Exception;

	public EmployeeMaster getDetailsForUpdate(String emp_id);

	public Model updateOnboardingStatus(Model model, String empId, String id, SelectionStatusForOutEmp selectionStatus)
			throws Exception;

	// ADDED [S] Pavan for Update employee by HR
	public EmployeeMaster updateEmployeeByHr(Long employeeId, EmployeeMaster updatedEmployee, String[] major,
			String[] degree, String[] instituteName, String[] yearOfPassing, String[] pastCompanyName,
			String[] pastDepartment, String[] pastDesignation, String[] pastDateOfJoining, String[] pastReleaseDate,
			String[] projectName, int[] clientId, String[] industry, int[] salesManagerId, String[] projectTimeFrom,
			String[] projectTimeTo, String[] role, int[] numberOfPeople, String[] workPlace, String[] projectDetail,
			String[] technicalDescription, String[] skillsType, String[] skillsName, String[] skillsLevel,
			String[] skillsExperience, String[] skillsDegree);

	// ADDED [E] Pavan for Update employee by HR
	ProfileView updateEmployeeDetailsByHr(String empId, String id, ProfileView profileView, String[] projectName,
			String[] clientId,String[] clientCheckBox, String[] industry, String[] salesManagerId, String[] projectTimeFrom,
			String[] projectTimeTo, String[] role, Integer[] numberOfPeople, String[] workPlace, String[] projectDetail,
			String[] technicalDescription, Model model) throws Exception;

	public EmployeeMaster updateEmployeeByHr(Long id, EmployeeMaster employee, String[] major, String[] degree,
			String[] instituteName, String[] yearOfPassing, String[] pastCompanyName, String[] pastDepartment,
			String[] pastDesignation, String[] pastDateOfJoining, String[] pastReleaseDate, String[] projectName,
			String[] clientId, String[] industry, int[] salesManagerId, String[] projectTimeFrom,
			String[] projectTimeTo, String[] role, int[] numberOfPeople, String[] workPlace, String[] projectDetail,
			String[] technicalDescription, String[] skillsType, String[] skillsName, String[] skillsLevel,
			String[] skillsExperience, String[] skillsDegree);

	ProfileView getProfileDetails(String id, String flag);

	public SearchForUpdate searchForUpdate(String employeeId);

	SearchForUpdate updateEmpProfileByHr(String employeeId, SearchForUpdate searchForUpdate, MultipartFile profilePic,
			String[] major, String[] degree, String[] instituteName, String[] yearOfPassing, String[] pastCompanyName,
			String[] pastDepartment, String[] pastDesignation, String[] pastDateOfJoining, String[] pastReleaseDate,
			String[] languageType, String[] speaking, String[] reading, String[] writing, String[] certification,
			String[] languageYearOfPassing, String[] skillType, String[] skillName, String[] skillLevel,
			String[] experience, String[] degreeCert, String[] techYearOfPassing, String[] projectName,
			String[] clientId,String[] clientCheckBox, String[] industry, String[] salesManagerId, String[] projectTimeFrom,
			String[] projectTimeTo, String[] role, String[] numberOfPeople, String[] workPlace, String[] projectDetail,
			String[] technicalDescription);

	public List<EmployeeMaster> getemployeeDetails();

	SearchForUpdate searchForProfileEmployee(String id);

	SearchForUpdate updateByEmployeeId(String employeeId, SearchForUpdate searchForUpdate, MultipartFile profilePic,
			String[] major, String[] degree, String[] instituteName, String[] yearOfPassing, String[] pastCompanyName,
			String[] pastDepartment, String[] pastDesignation, String[] pastDateOfJoining, String[] pastReleaseDate,
			String[] languageType, String[] speaking, String[] reading, String[] writing, String[] certification,
			String[] languageYearOfPassing, String[] skillType, String[] skillName, String[] skillLevel,
			String[] experience, String[] degreeCert, String[] techYop, String[] projectName, String[] clientId,String[] clientCheckBox,
			String[] industry, String[] salesManagerId, String[] projectTimeFrom, String[] projectTimeTo, String[] role,
			String[] numberOfPeople, String[] workPlace, String[] projectDetail, String[] technicalDescription);

	public String mergeOuterEmployeeById(String id, String empid, MergeBody mergeBody) throws Exception;

	public String employeeExcelUpdate(MultipartFile profilePic, String id) throws IOException, ParseException;

	EmployeeMaster findByEmployeeId(String employeeId);

}
