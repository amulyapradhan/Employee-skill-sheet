package com.indosakura.employeeskillsheet.service.impl;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.Period;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

import javax.transaction.Transactional;

import org.apache.commons.lang3.ObjectUtils;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;
import org.springframework.web.multipart.MultipartFile;

import com.indosakura.employeeskillsheet.model.ClientMaster;
import com.indosakura.employeeskillsheet.model.CompareDatesForOutEmp;
import com.indosakura.employeeskillsheet.model.EduationalDetailsForView;
import com.indosakura.employeeskillsheet.model.EducationDetalisForUpdate;
import com.indosakura.employeeskillsheet.model.EmployeeMaster;
import com.indosakura.employeeskillsheet.model.LanguageSkillForUpdate;
import com.indosakura.employeeskillsheet.model.LanguageSkillsForView;
import com.indosakura.employeeskillsheet.model.MergeBody;
import com.indosakura.employeeskillsheet.model.MergedEmpHistory;
import com.indosakura.employeeskillsheet.model.OuterEmpViewData;
import com.indosakura.employeeskillsheet.model.OuterEmployeeMaster;
import com.indosakura.employeeskillsheet.model.PastEmployeerForUpdate;
import com.indosakura.employeeskillsheet.model.ProfileView;
import com.indosakura.employeeskillsheet.model.ProjectExpForUpdate;
import com.indosakura.employeeskillsheet.model.ProjectExpForView;
import com.indosakura.employeeskillsheet.model.SearchForUpdate;
import com.indosakura.employeeskillsheet.model.SelectionStatusForOutEmp;
import com.indosakura.employeeskillsheet.model.SkillsMaster;
import com.indosakura.employeeskillsheet.model.TechnicalSkillForUpdate;
import com.indosakura.employeeskillsheet.model.TechnicalSkillsForView;
import com.indosakura.employeeskillsheet.model.ValidateCondition;
import com.indosakura.employeeskillsheet.model.WorkHistoryMaster;
import com.indosakura.employeeskillsheet.repository.ClientMasterRepository;
import com.indosakura.employeeskillsheet.repository.EmployeeRepository;
import com.indosakura.employeeskillsheet.repository.HrOuterEmpRepository;
import com.indosakura.employeeskillsheet.repository.MergedEmpRepository;
import com.indosakura.employeeskillsheet.repository.OuterEmployeeMasterRepository;
import com.indosakura.employeeskillsheet.repository.SkillsMasterRepository;
import com.indosakura.employeeskillsheet.repository.WorkHistoryMasterRepository;
import com.indosakura.employeeskillsheet.service.EmployeeMasterService;

@Service
public class EmployeeMasterServiceImpl implements EmployeeMasterService {

	private final EmployeeRepository employeeRepository;
	private final OuterEmployeeMasterRepository outerEmployeeRepository;
	private final SkillsMasterRepository skillsMasterRepository;
	private final WorkHistoryMasterRepository workHistoryMasterRepo;

	@Autowired
	public EmployeeMasterServiceImpl(EmployeeRepository employeeRepository,
			OuterEmployeeMasterRepository outerEmployeeRepository, SkillsMasterRepository skillsMasterRepository,
			WorkHistoryMasterRepository workHistoryMasterRepo) {
		super();
		this.employeeRepository = employeeRepository;
		this.outerEmployeeRepository = outerEmployeeRepository;
		this.skillsMasterRepository = skillsMasterRepository;
		this.workHistoryMasterRepo = workHistoryMasterRepo;
	}

	@Autowired
	private ClientMasterRepository clientMasterRepository;

	@Override
	public EmployeeMaster findByEmployeeIdAndPassword(String employeeId, String password) {
		// TODO Auto-generated method stub
		return employeeRepository.findByEmployeeIdAndPassword(employeeId, password);
	}

	@Override
	public EmployeeMaster findByEmployeeId(String employeeId) {
		// TODO Auto-generated method stub
		return employeeRepository.findByEmpId(employeeId);
	}

	@Override
	public void save(EmployeeMaster employee) {
		// TODO Auto-generated method stub
		employeeRepository.save(employee);
	}

	@Override
	public Model getAll(Model model, ValidateCondition validationModel) {

		Specification<EmployeeMaster> specification = Specification.where(null);

		String expRange = new String();
		String onBench = new String();
		Integer start = null;
		Integer end = null;
		Integer bench = null;
		if (validationModel.getOnBench() != null && !validationModel.getOnBench().isBlank()) {
			onBench = validationModel.getOnBench();
			if (onBench.equals("Yes"))
				bench = 1;
			else if (onBench.equals("No"))
				bench = 0;
		}
		if (validationModel.getExperienceRange() != null && !validationModel.getExperienceRange().isBlank()) {
			expRange = validationModel.getExperienceRange();

			if (expRange.equals("0-1 Years")) {
				start = 0;
				end = 1;
			} else if (expRange.equals("2-5 Years")) {
				start = 2;
				end = 5;
			} else if (expRange.equals("Above 5 years")) {
				start = 5;
				end = 100;
			}
		}
		Integer flag = 0;
		if (bench != null) {
			specification = specification.and(EmployeeRepository.hasOnBench(bench));
		}
		if (expRange != null && !expRange.isEmpty()) {
			specification = specification.and(EmployeeRepository.hasCurrExp(start, end));
		}

		List<EmployeeMaster> returnEmployees = employeeRepository.findAll(specification);

		model.addAttribute("employees", returnEmployees);
		return model;
	}

	public EmployeeMaster getEmployeeById(String id) {
//		for (EmployeeMaster employee : id) {
//            if (employee.getId().equals(id)) {
//                return employee;
//            }
//        }
//        return null; // Employee not found

		EmployeeMaster employeeMaster = employeeRepository.findById(Long.parseLong(id));
		if (employeeMaster.getSkillsMaster() == null || employeeMaster.getSkillsMaster().isEmpty()) {
			employeeMaster.setSkillsMaster(new ArrayList<SkillsMaster>(List.of(new SkillsMaster())));
		}
		if (employeeMaster.getWorkHistoryMaster() == null || employeeMaster.getWorkHistoryMaster().isEmpty()) {
			employeeMaster.setWorkHistoryMaster(new ArrayList<WorkHistoryMaster>(List.of(new WorkHistoryMaster())));
		}
		return employeeMaster;
	}

	@Override
	public EmployeeMaster findEmployeeRole(String id) {

		return employeeRepository.findEmployeeRole(id);
	}

	@Autowired
	private HrOuterEmpRepository hrOuterEmpRepository;

	@Override
	public Model getChartValue(Model model) {
		Integer isWorkingCount = employeeRepository.findIsWorking();
		Integer isNotWorkingCount = employeeRepository.findIsNotWorking();
		model.addAttribute("notactive", isNotWorkingCount != null ? isNotWorkingCount : 0);
		model.addAttribute("active", isWorkingCount != null ? isWorkingCount : 0);
		Integer isShortListed = hrOuterEmpRepository.findIsShortlisted();
		Integer isRejected = hrOuterEmpRepository.findisRejected();
		model.addAttribute("shortlisted", isShortListed != null ? isShortListed : 0);
		model.addAttribute("rejected", isRejected != null ? isRejected : 0);
		Integer isSelected = hrOuterEmpRepository.findIsSelected();
		Integer isNotSelected = hrOuterEmpRepository.findIsNotSelected();
		model.addAttribute("selected", isSelected != null ? isSelected : 0);
		model.addAttribute("notselected", isNotSelected != null ? isNotSelected : 0);
		AtomicInteger countOnProject = new AtomicInteger(0);
		AtomicInteger longTermCount = new AtomicInteger(0);
		AtomicInteger shortTermCount = new AtomicInteger(0);
		Integer countOnBench = 0;
		Integer totalCountOfEmp = employeeRepository.totalEmpCount();
		Date presentDate = new Date();
		List<WorkHistoryMaster> workHistoryMasters = workHistoryMasterRepo.findAll();
		Set<Integer> empIds = new HashSet();
		Set<String> projectNames = new HashSet();
		workHistoryMasters.forEach(i -> {
			if (i.getProjectTimeFrom() != null && i.getProjectTimeTo() != null && i.getEmployee() != null
					&& i.getEmployee().getEmployeeType() != null) {
				if (!i.getEmployee().getEmployeeType().equalsIgnoreCase("HR")
						&& !i.getEmployee().getEmployeeType().equalsIgnoreCase("Sales")
						&& !i.getEmployee().getEmployeeType().equalsIgnoreCase("Admin")
						&& !empIds.contains(Integer.parseInt(i.getEmployee().getId().toString()))
						&& i.getProjectName() != null && !i.getProjectName().isEmpty()
						&& presentDate.after(i.getProjectTimeFrom()) && presentDate.before(i.getProjectTimeTo())
						&& i.getEmployee().getIsWorking() == 1) {
					countOnProject.getAndAdd(1);
					empIds.add(Integer.parseInt(i.getEmployee().getId().toString()));
					if (i.getProjectTimeTo() != null) {
						SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
						long monthsBetween = ChronoUnit.MONTHS.between(
								LocalDate.parse(sdf.format(new Date()), DateTimeFormatter.ISO_DATE),
								LocalDate.parse(i.getProjectTimeTo().toString().substring(0, 10)));
						System.out.println(monthsBetween);
//						if (!projectNames.contains(i.getProjectName())) {
						if (monthsBetween <= 3) {
							shortTermCount.getAndAdd(1);
						} else if (monthsBetween > 3) {
							longTermCount.getAndAdd(1);
						}
						projectNames.add(i.getProjectName());
					}
//					}
				}

			}
		});
		countOnBench = Math.subtractExact(totalCountOfEmp.intValue(), countOnProject.intValue());

		Integer isClientInterviewSelected = hrOuterEmpRepository.findIsSelectedForClient();
		Integer isClientInterviewNotSelected = hrOuterEmpRepository.findIsNotSelectedForClient();
		Integer isOnboardJoined = hrOuterEmpRepository.findIsOnboarded();
		Integer isOnboardNotJoined = hrOuterEmpRepository.findIsNotOnboarded();
		model.addAttribute("onproject", countOnProject);
		model.addAttribute("onbench", countOnBench);
		model.addAttribute("shortlisted", isShortListed);
		model.addAttribute("rejected", isRejected);
		model.addAttribute("longterm", longTermCount);
		model.addAttribute("shortterm", shortTermCount);
		model.addAttribute("clientselected", isClientInterviewSelected);
		model.addAttribute("clientnotselected", isClientInterviewNotSelected);
		model.addAttribute("onboardjoined", isOnboardJoined);
		model.addAttribute("onboardnotjoined", isOnboardNotJoined);
		return model;

	}

	@Override
	public List<EmployeeMaster> getEMpByPaginate() {

		return employeeRepository.searchIssEmployee();

	}

	// Gayatri[s]outer_employee
	@Transactional
	public void saveOuterEmployee(OuterEmployeeMaster outemployee,MultipartFile profilePic, String[] major, String[] degree,
			String[] instituteName, String[] yearOfPassing, String[] pastCompanyName, String[] pastDepartment,
			String[] pastDesignation, String[] pastDateOfJoining, String[] pastReleaseDate, String[] projectName,
			String[] clientName, String[] industryDomain, String[] projectTimeFrom, String[] projectTimeTo,
			String[] role, Integer[] numberOfPeople, String[] workPlace, String[] projectDetail,
			String[] technicalDescription, String[] skillsType, String[] skillsName, String[] skillsLevel,
			String[] skillsExperience, String[] skillsDegree, String[] techyearOfPassing, String[] langaugeType,
			int speaking[], int[] reading, int[] writing, String[] degreeCertification, String[] langYearOfpassing) {
		// Save SkillsMaster and WorkHistoryMaster entities first
		OuterEmployeeMaster outemp1 = outemployee;
		List<SkillsMaster> skillsList1 = outemployee.getSkillsMaster();
		List<WorkHistoryMaster> workHistoryMaster1 = outemployee.getWorkHistoryMaster();
		outemp1.setSkillsMaster(new ArrayList<>());
		outemp1.setWorkHistoryMaster(new ArrayList<>());

		Long out = outerEmployeeRepository.count();
		outemp1.setOuter_emp_id(out + 1 + "");
		outemp1.setOuter_emp_id(out + 1 + "");
		outemp1.getEmployeeMaster().setPassword("");
		outemp1.getEmployeeMaster().setOuteremp(outemployee);
		outemp1.setProfileStatus(1);
		outemp1.setSelectionStatus(0);
		outemp1.setOnboardStatus(0);
		outemp1.setClient_interview_status(0);
		outemp1.getEmployeeMaster().setIsOuterEmployee("1");
		List<CompareDatesForOutEmp> o = new ArrayList<>();
		if (pastDesignation != null && pastDesignation.length > 0 && pastDateOfJoining != null
				&& pastDateOfJoining.length > 0) {
			for (int i = 0; i < pastDesignation.length; i++) {
				CompareDatesForOutEmp compareDatesForOutEmp = new CompareDatesForOutEmp();
				compareDatesForOutEmp.setCompanyName(
						pastCompanyName[i] != null && !pastCompanyName[i].isEmpty() ? pastCompanyName[i] : null);
				compareDatesForOutEmp.setDateOfJoining(pastDateOfJoining[i] != null && !pastDateOfJoining[i].isEmpty()
						? convertStringToDate(pastDateOfJoining[i])
						: null);
				compareDatesForOutEmp.setDesignation(
						pastDesignation[i] != null && !pastDesignation[i].isEmpty() ? pastDesignation[i] : null);
				o.add(compareDatesForOutEmp);
			}
			o.sort(Comparator.nullsFirst(Comparator.comparing(CompareDatesForOutEmp::getDateOfJoining)));
		}
		if (o != null && !o.isEmpty()) {
			outemp1.getEmployeeMaster()
					.setEmployeeRole(o.get(o.size() - 1).getDesignation() != null
							&& !o.get(o.size() - 1).getDesignation().isEmpty() ? o.get(o.size() - 1).getDesignation()
									: null);
			outemp1.getEmployeeMaster()
					.setCurrentCompany(o.get(o.size() - 1).getCompanyName() != null
							&& !o.get(o.size() - 1).getCompanyName().isEmpty() ? o.get(o.size() - 1).getCompanyName()
									: null);
		}
		EmployeeMaster e = employeeRepository.save(outemp1.getEmployeeMaster());
//		outemployee.getEmployeeMaster().setOuteremp(outemployee);
		// Save the OuterEmployee entity and return the saved instance

		List<SkillsMaster> skillsList = new ArrayList<>();

		if (skillsList1 != null && !skillsList1.isEmpty()) {
			for (SkillsMaster skillsMaster : skillsList1) {
				if ((skillsMaster.getLanguageType() != null && !skillsMaster.getLanguageType().isEmpty())
						|| (skillsMaster.getTechType() != null && !skillsMaster.getTechType().isEmpty())) {
					SkillsMaster skill = new SkillsMaster();
//					skill.setId(skillsMaster.getId());
					if (skillsMaster.getLanguageType() != null && !skillsMaster.getLanguageType().isEmpty()) {
						skill.setLanguageType(skillsMaster.getLanguageType());
						skill.setReading(skillsMaster.getReading() != 5 ? skillsMaster.getReading() : null);
						skill.setSpeaking(skillsMaster.getSpeaking() != 5 ? skillsMaster.getSpeaking() : null);
						skill.setWriting(skillsMaster.getWriting() != 5 ? skillsMaster.getWriting() : null);
						skill.setDegreeCertification(skillsMaster.getDegreeCertification());
						skill.setYearOfpassing(skillsMaster.getYearOfpassing());

					}
					if (skillsMaster.getTechType() != null && !skillsMaster.getTechType().isEmpty()) {
						skill.setTechType(skillsMaster.getTechType());
						skill.setTechSkillName(skillsMaster.getTechSkillName());
						skill.setTechLevel(skillsMaster.getTechLevel());
						skill.setTechExperienece(skillsMaster.getTechExperienece());
						skill.setTechDegree(skillsMaster.getTechDegree());
						skill.setTechYearOfpassing(skillsMaster.getTechYearOfpassing());
					}
					skill.setOuteremp(outemployee);
					skillsList.add(skill);

				}
			}

		}
		List<WorkHistoryMaster> worklist = new ArrayList<>();

		if (workHistoryMaster1 != null && !workHistoryMaster1.isEmpty()) {
			for (WorkHistoryMaster workMaster : workHistoryMaster1) {
				if ((workMaster.getMajor() != null && !workMaster.getMajor().isEmpty())
						|| (workMaster.getPastCompanyName() != null && !workMaster.getPastCompanyName().isEmpty())
						|| (workMaster.getProfileSummery() != null && !workMaster.getProfileSummery().isEmpty())
						|| (workMaster.getProjectName() != null && !workMaster.getProjectName().isEmpty())) {
					WorkHistoryMaster work = new WorkHistoryMaster();
//					skill.setId(skillsMaster.getId());
					if (workMaster.getMajor() != null && !workMaster.getMajor().isEmpty()) {
						work.setMajor(workMaster.getMajor());
						work.setInstituteName(workMaster.getInstituteName());
						work.setDegree(workMaster.getDegree());
						work.setYearOfPassing(workMaster.getYearOfPassing());
					}

					if (workMaster.getPastCompanyName() != null && !workMaster.getPastCompanyName().isEmpty()) {
						work.setPastCompanyName(workMaster.getPastCompanyName());
						work.setPastDepartment(workMaster.getPastDepartment());
						work.setPastDesignation(workMaster.getPastDesignation());
						work.setPastDateOfJoining(workMaster.getPastDateOfJoining());
						work.setPastReleaseDate(workMaster.getPastReleaseDate());
					}

					if (workMaster.getProjectName() != null && !workMaster.getProjectName().isEmpty()) {
						work.setProjectName(workMaster.getProjectName());
						work.setClientName(workMaster.getClientName());
						work.setIndustry(workMaster.getIndustry());
						work.setProjectTimeFrom(workMaster.getProjectTimeFrom());
						work.setProjectTimeTo(workMaster.getProjectTimeTo());
						work.setRole(workMaster.getRole());
						work.setNumberOfPeople(workMaster.getNumberOfPeople());
						work.setWorkPlace(workMaster.getWorkPlace());
						work.setProjectDetail(workMaster.getProjectDetail());
						work.setTechnicalDescription(workMaster.getTechnicalDescription());
					}
					work.setProfileSummery(workMaster.getProfileSummery());
					work.setOuteremp(outemployee);
					worklist.add(work);

				}
			}

		}

// Set SkillsMaster

		Integer k = Math.max(skillsType != null ? skillsType.length : 0,
				langaugeType != null ? langaugeType.length : 0);
		for (int i = 0; i < k; i++) {
			SkillsMaster skillsMaster = new SkillsMaster();
			if (skillsType != null && skillsType.length > i) {
				if (skillsType[i] != null && !skillsType[i].isEmpty()) {

					if (skillsType.length > 0) {

						skillsMaster
								.setTechType(skillsType[i] != null && !skillsType[i].isEmpty() ? skillsType[i] : null);
					}
					if (skillsName.length > 0) {
						skillsMaster.setTechSkillName(
								skillsName[i] != null && !skillsName[i].isEmpty() ? skillsName[i] : null);
					}
					if (skillsLevel.length > 0) {
						skillsMaster.setTechLevel(
								skillsLevel[i] != null && !skillsLevel[i].isEmpty() ? skillsLevel[i] : null);
					}
					if (skillsExperience.length > 0) {
						skillsMaster.setTechExperienece(
								skillsExperience[i] != null && !skillsExperience[i].isEmpty() ? skillsExperience[i]
										: null);
					}
					if (skillsDegree.length > 0) {
						skillsMaster.setTechDegree(
								skillsDegree[i] != null && !skillsDegree[i].isEmpty() ? skillsDegree[i] : null);
					}
					if (techyearOfPassing.length > 0) {
						skillsMaster
								.setTechYearOfpassing(techyearOfPassing[i] != null && !techyearOfPassing[i].isEmpty()
										? convertStringToDate(techyearOfPassing[i])
										: null);
					}
					skillsMaster.setOuteremp(outemployee);
					skillsList.add(skillsMaster);
				}
			}

			if (langaugeType != null && langaugeType.length > i) {

				if (langaugeType[i] != null && !langaugeType[i].isEmpty()) {

					if (langaugeType.length > 0) {
						skillsMaster.setLanguageType(langaugeType[i] != null ? langaugeType[i] : null);
					}
					if (speaking.length > 0) {
						skillsMaster.setSpeaking(speaking[i] != 5 ? speaking[i] : null);
					}
					if (reading.length > 0) {
						skillsMaster.setReading(reading[i] != 5 ? reading[i] : null);
					}
					if (writing.length > 0) {
						skillsMaster.setWriting(writing[i] != 5 ? writing[i] : null);
					}
					if (degreeCertification.length > 0) {
						skillsMaster.setDegreeCertification(
								degreeCertification[i] != null && !degreeCertification[i].isEmpty()
										? degreeCertification[i]
										: null);
					}
					if (langYearOfpassing.length > 0) {
						skillsMaster.setYearOfpassing(langYearOfpassing[i] != null && !langYearOfpassing[i].isEmpty()
								? convertStringToDate(langYearOfpassing[i])
								: null);
					}
					skillsMaster.setOuteremp(outemployee);
					skillsList.add(skillsMaster);
				}
			}

		}
		outemployee.setSkillsMaster(new ArrayList<>());

		// Set WorkHistoryMaster

		// Set WorkHistoryMaster for Education Details
		Integer j = Math.max(instituteName != null ? instituteName.length : 0,
				pastCompanyName != null ? pastCompanyName.length : 0);
		j = Math.max(j, projectName != null ? projectName.length : 0);
		for (int i = 0; i < j; i++) {
			WorkHistoryMaster workHistory = new WorkHistoryMaster();
			if (instituteName != null && instituteName.length > i) {
				if (instituteName[i] != null && !instituteName[i].isEmpty()) {

					if (major.length > 0) {
						workHistory.setMajor(major[i] != null && !major[i].isEmpty() ? major[i] : null);
					}
					if (instituteName.length > 0) {
						workHistory.setInstituteName(
								instituteName[i] != null && !instituteName[i].isEmpty() ? instituteName[i] : null);
					}
					if (degree.length > 0) {
						workHistory.setDegree(degree[i] != null && !degree[i].isEmpty() ? degree[i] : null);
					}
					if (yearOfPassing.length > 0) {
						workHistory.setYearOfPassing(yearOfPassing[i] != null && !yearOfPassing[i].isEmpty()
								? convertStringToDate(yearOfPassing[i])
								: null);
					}
					workHistory.setOuteremp(outemployee);
					worklist.add(workHistory);
				}
			}

			// Set WorkHistoryMaster for past company Details
			if (pastCompanyName != null && pastCompanyName.length > i) {

				if (pastCompanyName[i] != null && !pastCompanyName[i].isEmpty()) {
					if (pastCompanyName.length > 0) {
						workHistory.setPastCompanyName(pastCompanyName[i] != null ? pastCompanyName[i] : null);
					}
					if (pastDepartment.length > 0) {
						workHistory.setPastDepartment(
								pastDepartment[i] != null && !pastDepartment[i].isEmpty() ? pastDepartment[i] : null);
					}
					if (pastDesignation.length > 0) {
						workHistory.setPastDesignation(
								pastDesignation[i] != null && !pastDesignation[i].isEmpty() ? pastDesignation[i]
										: null);
					}
					if (pastDateOfJoining.length > 0) {
						workHistory.setPastDateOfJoining(pastDateOfJoining[i] != null && !pastDateOfJoining[i].isEmpty()
								? convertStringToDate(pastDateOfJoining[i])
								: null);
					}
					if (pastReleaseDate.length > 0) {
						workHistory.setPastReleaseDate(pastReleaseDate[i] != null && !pastReleaseDate[i].isEmpty()
								? convertStringToDate(pastReleaseDate[i])
								: null);
					}

					workHistory.setOuteremp(outemployee);
					worklist.add(workHistory);
				}
			}

			// Set WorkHistoryMaster for project Details
			if (projectName != null && projectName.length > i) {

				if (projectName[i] != null && !projectName[i].isEmpty()) {

					if (projectName.length > 0) {
						workHistory.setProjectName(
								projectName[i] != null && !projectName[i].isEmpty() ? projectName[i] : null);
					}
					if (clientName.length > 0) {
						workHistory.setClientName(
								clientName[i] != null && !clientName[i].isEmpty() ? clientName[i] : null);
					}
					if (industryDomain.length > 0) {
						workHistory.setIndustry(
								industryDomain[i] != null && !industryDomain[i].isEmpty() ? industryDomain[i] : null);
					}
					if (projectTimeFrom.length > 0) {
						workHistory.setProjectTimeFrom(projectTimeFrom[i] != null && !projectTimeFrom[i].isEmpty()
								? convertStringToDate(projectTimeFrom[i])
								: null);
					}
					if (projectTimeTo.length > 0) {
						workHistory.setProjectTimeTo(projectTimeTo[i] != null && !projectTimeTo[i].isEmpty()
								? convertStringToDate(projectTimeTo[i])
								: null);
					}
					if (role.length > 0) {
						workHistory.setRole(role[i] != null && !role[i].isEmpty() ? role[i] : null);
					}
					if (numberOfPeople.length > 0) {
						if (numberOfPeople[i] != null && numberOfPeople[i] != 0) {
							workHistory.setNumberOfPeople(numberOfPeople[i]);
						} else {
							workHistory.setNumberOfPeople(null);
						}
					}
					if (workPlace.length > 0) {
						workHistory.setWorkPlace(workPlace[i] != null && !workPlace[i].isEmpty() ? workPlace[i] : null);
					}
					if (projectDetail.length > 0) {
						workHistory.setProjectDetail(
								projectDetail[i] != null && !projectDetail[i].isEmpty() ? projectDetail[i] : null);
					}
					if (technicalDescription.length > 0) {
						workHistory.setTechnicalDescription(
								technicalDescription[i] != null && !technicalDescription[i].isEmpty()
										? technicalDescription[i]
										: null);
					}
					workHistory.setOuteremp(outemployee);
					worklist.add(workHistory);
				}
			}
		}
		outemployee.setWorkHistoryMaster(new ArrayList<>());

		outerEmployeeRepository.save(outemployee);
		// Save SkillsMaster and WorkHistoryMaster entities

		skillsMasterRepository.saveAll(skillsList); //
		workHistoryMasterRepo.saveAll(worklist);

	}
//gayatri[E]outer_Employee

	@Override
	public ProfileView getProfileDetails(String id, String flag) {
		EmployeeMaster employeeMaster = employeeRepository.findByEmpId(id);
		ProfileView profileView = null;
		if (employeeMaster != null) {
			profileView = new ProfileView();
			profileView.setId(employeeMaster.getId());
			profileView.setEmp_id(employeeMaster.getEmp_id() != null ? employeeMaster.getEmp_id() : "");
			String firstName1 = employeeMaster.getFirstName();
			String middleName1 = employeeMaster.getMiddleName() != null ? " " + employeeMaster.getMiddleName() : "";
			String lastName1 = employeeMaster.getLastName() != null ? " " + employeeMaster.getLastName() : "";
			profileView.setName(firstName1 + middleName1 + lastName1);
			profileView.setAddress((employeeMaster.getAddress() != null ? employeeMaster.getAddress() : "") + " "
					+ (employeeMaster.getCity() != null ? employeeMaster.getCity() : "") + " "
					+ (employeeMaster.getState() != null ? employeeMaster.getState() : "") + " "
					+ (employeeMaster.getCountry() != null ? employeeMaster.getCountry() : "") + " "
					+ (employeeMaster.getPostalCode() != null ? employeeMaster.getPostalCode().toString() : ""));
			profileView.setNearestStation(
					employeeMaster.getNearestStation() != null ? employeeMaster.getNearestStation() : "");
			profileView.setGender(employeeMaster.getGender() != null ? employeeMaster.getGender() : "");
			profileView.setNationality(employeeMaster.getNationality() != null ? employeeMaster.getNationality() : "");
			String inJapan = employeeMaster.getInJapan() != null && employeeMaster.getInJapan().equals(1) ? "Yes"
					: "No";
			profileView.setInJapan(inJapan);
//			profileView.setAge(calculateAge(employeeMaster.getDob().toString().substring(0, 10)));
			profileView.setAge(employeeMaster.getAge() != null ? employeeMaster.getAge() : 0);
			// profileView.setAvailableFrom(employeeMaster.getAvailableFrom().toString()!=
			// null? employeeMaster.getAvailableFrom().toString():"");
			profileView.setNameFurigana(
					employeeMaster.getFullNameFurigana() != null && !employeeMaster.getFullNameFurigana().isEmpty()
							? employeeMaster.getFullNameFurigana()
							: "");
			profileView.setExperience(
					employeeMaster.getCurrent_experience() != null && !employeeMaster.getCurrent_experience().isEmpty()
							? employeeMaster.getCurrent_experience()
							: "");
			profileView.setAvailableFrom(
					employeeMaster.getAvailableFrom() != null ? formatDate(employeeMaster.getAvailableFrom().toString())
							: "");
			List<ClientMaster> clients = clientMasterRepository.findAll();
			profileView.setListClient(clients.stream().filter(i -> i.getClientname() != null)
					.map(i -> i.getClientname()).collect(Collectors.toList()));
			List<EmployeeMaster> salesEmp = employeeRepository.findSalesManagers();
			profileView
					.setSalesManager(salesEmp.stream()
							.map(i -> i.getFirstName() + " " + i.getMiddleName() != null ? i.getMiddleName()
									: "" + " " + i.getLastName() != null ? i.getLastName() : "")
							.collect(Collectors.toList()));
			List<EduationalDetailsForView> eduationalDetailsForViews = new ArrayList<>();
			List<TechnicalSkillsForView> techicalSkillsForView = new ArrayList<>();
			List<LanguageSkillsForView> languageSkillsForViews = new ArrayList<>();
			List<ProjectExpForView> projectEcpoForView = new ArrayList<>();
			List<String> profileSummary = new ArrayList<>();
			List<WorkHistoryMaster> work = workHistoryRepository.findByEmployee_id(employeeMaster.getId());
			work.forEach(i -> {

				if (i.getProfileSummery() != null && !i.getProfileSummery().isEmpty()) {
					profileSummary.add(i.getProfileSummery());
				}
				if (i.getInstituteName() != null && !i.getInstituteName().isEmpty()) {
					EduationalDetailsForView e = new EduationalDetailsForView();
					e.setDegree(i.getDegree() != null ? i.getDegree() : "");
					e.setInstituteName(i.getInstituteName() != null ? i.getInstituteName() : "");
					e.setMajor(i.getMajor() != null ? i.getMajor() : "");
					e.setYearOfPassing(
							i.getYearOfPassing() != null ? i.getYearOfPassing().toString().replace("-", "/") : "");
					eduationalDetailsForViews.add(e);
				}
				if (i.getProjectName() != null && !i.getProjectName().isEmpty()) {
					ProjectExpForView p = new ProjectExpForView();
					p.setId(i.getId().toString());
					p.setProjectName(i.getProjectName() != null ? i.getProjectName() : "");

					Boolean checkFlag = false;
					String clientName = workHistoryMasterRepo.selectClientName(i.getId());
					String clientNames = "";
					if (clientName != null && !clientName.isEmpty()) {
						clientNames = clientName;
						checkFlag = true;
					} else {
						if (i.getClientId() != null && !i.getClientId().equals("")) {
							Optional<ClientMaster> m = clientMasterRepository.findById(i.getClientId());
							clientNames = m.get().getClientname();
						}
						checkFlag = false;

					}
					p.setFlageCheck(checkFlag);
					p.setClientName(clientNames);
					System.out.println("flag ===== " + checkFlag);
					System.out.println("client name ==== " + clientNames);

					/*
					 * if (i.getClientId() != null) { Optional<ClientMaster> m =
					 * clientMasterRepository.findById(i.getClientId());
					 * p.setClientName(m.get().getClientname()); }
					 */

					p.setIndustry(i.getIndustry() != null ? i.getIndustry() : "");
					p.setRole(i.getRole() != null ? i.getRole() : "");
					p.setProjectDetails(i.getProjectDetail() != null ? i.getProjectDetail() : "");
					p.setNoOfPeople(i.getNumberOfPeople() != null ? i.getNumberOfPeople().toString() : "");
					p.setWorkplace(i.getWorkPlace() != null ? i.getWorkPlace() : "");
					p.setTechDesc(i.getTechnicalDescription() != null ? i.getTechnicalDescription() : "");
					p.setProjectDetails(i.getProjectDetail() != null ? i.getProjectDetail() : "");
					p.setStartTimePeriod(
							i.getProjectTimeFrom() != null ? formatDateExp(i.getProjectTimeFrom().toString()) : null);
					p.setEndTimePeriod(
							i.getProjectTimeTo() != null ? formatDateExp(i.getProjectTimeTo().toString()) : null);
//					SimpleDateFormat time1 = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
//					time1.setTimeZone(TimeZone.getTimeZone("IST"));
					SimpleDateFormat time2 = new SimpleDateFormat("E MMM dd HH:mm:ss z yyyy", Locale.US);

					time2.setTimeZone(TimeZone.getTimeZone("JST"));
//					if (flag.equals("view")) {
					if (i.getProjectTimeFrom() != null) {
						String timeFrom = time2.format(i.getProjectTimeFrom());
						try {
							p.setStartTimePeriodString(timeFrom != null ? time2.parse(timeFrom) : null);
						} catch (ParseException e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						}

					}
					if (i.getProjectTimeTo() != null) {
						String timeTo = time2.format(i.getProjectTimeTo());
						try {
							p.setEndTimePeriodString(timeTo != null ? time2.parse(timeTo) : null);
						} catch (ParseException e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						}
					}
//					} else if (flag.equals("update")) {

//						try {
//							p.setStartTimePeriodString(
//									i.getProjectTimeFrom1() != null ? time1.parse(i.getProjectTimeFrom1()) : null);
//						} catch (ParseException e1) {
//							e1.printStackTrace();
//						}
//
//						p.setEndTimePeriodString(i.getProjectTimeTo() != null ? i.getProjectTimeTo() : null);

//					}
					if (i.getSalesManagerId() != null) {
						EmployeeMaster e = employeeRepository
								.findById(Long.parseLong(i.getSalesManagerId().toString()));
						if (e != null) {
							String firstName = e.getFirstName();
							String middleName = e.getMiddleName() != null ? e.getMiddleName() : "";
							String lastName = e.getLastName() != null ? e.getLastName() : "";

							p.setSalesManager(firstName + " " + middleName + " " + lastName);
						}
					}
					projectEcpoForView.add(p);
				}
			});
			if (!profileSummary.isEmpty()) {
				profileView.setProfileSummary(profileSummary.get(0));
			}
			if (eduationalDetailsForViews.isEmpty()) {
				eduationalDetailsForViews.add(new EduationalDetailsForView());
			}
			if (projectEcpoForView.isEmpty()) {
				ProjectExpForView p = new ProjectExpForView();
				p.setFlageCheck(false);
				projectEcpoForView.add(p);
			}
			profileView.setEducationalDetails(eduationalDetailsForViews);
			profileView.setProjectViewExp(projectEcpoForView);
			Map<Integer, String> levels = new HashMap<>();
			levels.put(0, "NA");
			levels.put(1, "Beginner");
			levels.put(2, "Intermediate");
			levels.put(3, "Advanced");
			employeeMaster.getSkillsMaster().forEach(j -> {
				if (j.getLanguageType() != null && !j.getLanguageType().isEmpty()) {
					LanguageSkillsForView l = new LanguageSkillsForView();
					l.setLanguage(j.getLanguageType() != null ? j.getLanguageType() : "");
					l.setReading(j.getReading() != null ? levels.get(j.getReading()) + "" : "NA");
					l.setSpeaking(j.getSpeaking() != null ? levels.get(j.getSpeaking()) + "" : "NA");
					l.setWriting(j.getWriting() != null ? levels.get(j.getWriting()) + "" : "NA");
					l.setCert(j.getDegreeCertification() != null && !j.getDegreeCertification().isEmpty()
							? j.getDegreeCertification()
							: "NA");
					l.setYearOfPassing(
							j.getYearOfpassing() != null ? j.getYearOfpassing().toString().replace("-", "/") : "NA");
					languageSkillsForViews.add(l);
				}
				Map<Integer, String> techlevels = new HashMap<>();
				techlevels.put(0, "No Work Experience");
				techlevels.put(1, "Beginner");
				techlevels.put(2, "Intermediate");
				techlevels.put(3, "Advanced");
				if (j.getTechSkillName() != null && !j.getTechSkillName().isEmpty()) {
					TechnicalSkillsForView v = new TechnicalSkillsForView();
					v.setType(j.getTechType() != null ? j.getTechType() : "");
					v.setSkillName(j.getTechSkillName() != null ? j.getTechSkillName() : "");
					v.setExperience(j.getTechExperienece() != null ? j.getTechExperienece() : "NA");
					v.setCert(j.getTechDegree() != null && !j.getTechDegree().isEmpty() ? j.getTechDegree() : "NA");
					v.setLevel(j.getTechLevel() != null && !j.getTechLevel().isEmpty()
							? techlevels.get(Integer.parseInt(j.getTechLevel()))
							: "NA");
					v.setTechYearOfPassing(
							j.getTechYearOfpassing() != null ? j.getTechYearOfpassing().toString().replace("-", "/")
									: null);
					techicalSkillsForView.add(v);
				}
			});
			if (languageSkillsForViews.isEmpty()) {
				languageSkillsForViews.add(new LanguageSkillsForView());
			}
			if (techicalSkillsForView.isEmpty()) {
				techicalSkillsForView.add(new TechnicalSkillsForView());
			}
			profileView.setLanguageSkills(languageSkillsForViews);
			profileView.setTechnicalSkills(techicalSkillsForView);
		}
		return profileView;
	}

	public static String formatDate(String inputDate) {
		DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

		String formattedDateStr = "";
		inputDate = inputDate.substring(0, 10);
		// Parse the input date string to a LocalDateTime object
		LocalDate inputDateTime = LocalDate.parse(inputDate, inputFormatter);

		// Create a DateTimeFormatter for the desired output format
		DateTimeFormatter outputFormatter = DateTimeFormatter.ofPattern("yyyy/MM/dd");

		// Format the LocalDateTime object to the desired format
		formattedDateStr = inputDateTime.format(outputFormatter);

		return formattedDateStr;
	}

	public static LocalDate formatDateExp(String inputDate) {
		DateTimeFormatter inputFormatter = DateTimeFormatter
				.ofPattern("[yyyy/MM/dd]" + "[yyyy-MM-dd]" + "[E MMM dd HH:mm:ss z yyyy]");
//		inputDate = inputDate.substring(0, 10);
		LocalDate localDate = LocalDate.parse(inputDate, inputFormatter);

		return localDate;

	}

	// ADDED[S] Amulya For Employee Update
	@Autowired
	private SkillsMasterRepository skillsRepository;

	@Autowired
	private WorkHistoryMasterRepository workHistoryRepository;

	public SearchForUpdate updateEmployeeByEmployeeId(String employeeId, SearchForUpdate searchForUpdate,
			MultipartFile profilePic, String[] major, String[] degree, String[] instituteName, String[] yearOfPassing,
			String[] pastCompanyName, String[] pastDepartment, String[] pastDesignation, String[] pastDateOfJoining,
			String[] pastReleaseDate, String[] languageType, String[] speaking, String[] reading, String[] writing,
			String[] certification, String[] languageYearOfPassing, String[] skillType, String[] skillName,
			String[] skillLevel, String[] experience, String[] degreeCert, String[] techYop, String[] projectName,
			String[] clientId, String[] clientCheckBox, String[] industry, String[] salesManagerId,
			String[] projectTimeFrom, String[] projectTimeTo, String[] role, String[] numberOfPeople,
			String[] workPlace, String[] projectDetail, String[] technicalDescription) {
		EmployeeMaster employeeMaster = employeeRepository.findById(searchForUpdate.getId());
		if (employeeMaster == null) {
			throw new RuntimeException("Employee not found");
		}
//		List<Date> dates = searchForUpdate.getPastEmployeer().stream().map(i -> i.getPastDateOfJoining())
//				.collect(Collectors.toList());
//		if (pastDateOfJoining != null && pastDateOfJoining.length > 0)
//			Arrays.asList(pastDateOfJoining).forEach(i -> {
//				dates.add(convertStringToDate(i));
//			});
//		if (dates != null && !dates.isEmpty())
//			dates.sort(Comparator.nullsFirst(Comparator.naturalOrder()));
//		if (dates.get(dates.size() - 1) != null) {
//			employeeMaster.setJoiningDate(dates.get(dates.size() - 1));
//		}
		employeeMaster.setFirstName(searchForUpdate.getFirstName());
		employeeMaster.setMiddleName(searchForUpdate.getMiddleName());
		employeeMaster.setLastName(searchForUpdate.getLastName());
		employeeMaster.setPassword(searchForUpdate.getPassword());
		employeeMaster.setNationality(searchForUpdate.getNationality());
		employeeMaster.setMaritalStatus(searchForUpdate.getMaritalStatus());
		employeeMaster.setFullNameFurigana(searchForUpdate.getFullNameF());
		employeeMaster.setGender(searchForUpdate.getGender());
		employeeMaster.setPersonalEmailId(searchForUpdate.getPersonalEmailId());
		employeeMaster.setPanCardNo(searchForUpdate.getPanCardNo());
		employeeMaster
				.setIsWorking(Integer.valueOf(searchForUpdate.getIsWorking()) != null ? searchForUpdate.getIsWorking()
						: employeeMaster.getIsWorking());
		employeeMaster.setEmailId(searchForUpdate.getEmailId() != null && !searchForUpdate.getEmailId().isEmpty()
				? searchForUpdate.getEmailId()
				: employeeMaster.getEmailId() != null && !employeeMaster.getEmailId().isEmpty()
						? employeeMaster.getEmailId()
						: null);
		employeeMaster.setMobileNumber(searchForUpdate.getMobileNumber());
		employeeMaster.setCity(searchForUpdate.getCity());
		employeeMaster.setAddress(searchForUpdate.getAddress());
		employeeMaster.setPostalCode(searchForUpdate.getPostalCode());
		employeeMaster.setNearestStation(searchForUpdate.getNearestStation());
		employeeMaster.setCountry(searchForUpdate.getCountry());
		employeeMaster.setCurrent_experience(searchForUpdate.getCurrent_experience());
		employeeMaster.setDepartment(searchForUpdate.getDepartment());
		employeeMaster.setDob(searchForUpdate.getDob());
		LocalDate currentDate = LocalDate.now();
		LocalDate dobLocalDate = searchForUpdate.getDob().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
		Period agePeriod = Period.between(dobLocalDate, currentDate);
		employeeMaster.setAge(agePeriod.getYears());
		employeeMaster.setVisaType(searchForUpdate.getVisaType());
		employeeMaster.setEmployeeType(
				searchForUpdate.getEmployeeType() != null && !searchForUpdate.getEmployeeType().isEmpty()
						? searchForUpdate.getEmployeeType()
						: employeeMaster.getEmployeeType() != null && !employeeMaster.getEmployeeType().isEmpty()
								? employeeMaster.getEmployeeType()
								: null);
		employeeMaster.setEmployeeRole(
				searchForUpdate.getEmployeeRole() != null && !searchForUpdate.getEmployeeRole().isEmpty()
						? searchForUpdate.getEmployeeRole()
						: employeeMaster.getEmployeeRole() != null && !employeeMaster.getEmployeeRole().isEmpty()
								? employeeMaster.getEmployeeRole()
								: null);
		employeeMaster.setVisaExpiry(searchForUpdate.getVisaExpiry());
		employeeMaster.setAddress(searchForUpdate.getAddress());
		employeeMaster.setState(searchForUpdate.getState());
		if (!profilePic.isEmpty()) {
			employeeMaster.setFilename(profilePic.getOriginalFilename());
			employeeMaster.setContentType(profilePic.getContentType());
			try {
				employeeMaster.setProfilePicPath(profilePic.getBytes());
//							employeeRepository.save(employee); // Assuming you have an ImageRepository
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
		employeeRepository.save(employeeMaster);

		List<WorkHistoryMaster> existingEducationList = workHistoryRepository.findByEmployee_id(employeeMaster.getId());

		WorkHistoryMaster whms = new WorkHistoryMaster();
		if (existingEducationList != null && !existingEducationList.isEmpty()) {
			int index = 0;
			for (WorkHistoryMaster whm : existingEducationList) {
				EducationDetalisForUpdate updatedWorkHistory = getUpdatedEducationHistory(whm.getId(),
						searchForUpdate.getEducationalDetails());
				PastEmployeerForUpdate pastEmployeerForUpdate = getUpdatedPastEmpHistory(whm.getId(),
						searchForUpdate.getPastEmployeer());
				ProjectExpForUpdate projectExpForUpdate = getUpdatedProjectWork(whm.getId(),
						searchForUpdate.getProjectExp());

				if (updatedWorkHistory != null) {
					whm.setInstituteName(updatedWorkHistory.getInstituteName());
					whm.setDegree(updatedWorkHistory.getDegree());
					whm.setMajor(updatedWorkHistory.getMajor());
					whm.setYearOfPassing(updatedWorkHistory.getYearOfPassing());
				} else {
					if (searchForUpdate.getEducationalDetails() != null
							&& !searchForUpdate.getEducationalDetails().isEmpty()
							&& !searchForUpdate.getEducationalDetails().get(0).getInstituteName().equals("")
							&& index == 0) {
						whm.setInstituteName(searchForUpdate.getEducationalDetails().get(0).getInstituteName());
						whm.setDegree(searchForUpdate.getEducationalDetails().get(0).getDegree());
						whm.setMajor(searchForUpdate.getEducationalDetails().get(0).getMajor());
						whm.setYearOfPassing(searchForUpdate.getEducationalDetails().get(0).getYearOfPassing());
					}
				}

				if (pastEmployeerForUpdate != null) {
					whm.setPastCompanyName(pastEmployeerForUpdate.getPastCompanyName());
					whm.setPastDepartment(pastEmployeerForUpdate.getPastDepartment());
					whm.setPastDesignation(pastEmployeerForUpdate.getPastDesignation());
					whm.setPastDateOfJoining(pastEmployeerForUpdate.getPastDateOfJoining());
					whm.setPastReleaseDate(pastEmployeerForUpdate.getPastReleaseDate());
				} else {
					if (searchForUpdate.getPastEmployeer() != null && !searchForUpdate.getPastEmployeer().isEmpty()
							&& !searchForUpdate.getPastEmployeer().get(0).getPastCompanyName().equals("")
							&& index == 0) {
						whm.setPastCompanyName(searchForUpdate.getPastEmployeer().get(0).getPastCompanyName());
						whm.setPastDesignation(searchForUpdate.getPastEmployeer().get(0).getPastDesignation());
						whm.setPastDepartment(searchForUpdate.getPastEmployeer().get(0).getPastDepartment());
						whm.setPastDateOfJoining(searchForUpdate.getPastEmployeer().get(0).getPastDateOfJoining());
						whm.setPastReleaseDate(searchForUpdate.getPastEmployeer().get(0).getPastReleaseDate());

					}

				}

				if (projectExpForUpdate != null) {
					whm.setProjectName(projectExpForUpdate.getProjectName() != null
							&& !projectExpForUpdate.getProjectName().isEmpty() ? projectExpForUpdate.getProjectName()
									: null);
//					ClientMaster m = null;
//					if (projectExpForUpdate.getClientName() != null && !projectExpForUpdate.getClientName().isEmpty()) {
//						m = clientMasterRepository.findByClientName(projectExpForUpdate.getClientName());
//						if (m != null) {
//							whm.setClientId(m.getId());
//						}
//					}
//						whm.setClientName(projectExpForUpdate.getClientName());
//						whm.setSalesManagerId(projectExpForUpdate.getSalesManager() != null
//								&& !projectExpForUpdate.getSalesManager().isEmpty() ? projectExpForUpdate.getSalesManager()
//										: null);
					if (projectExpForUpdate.getFlageCheck() == false) {
						whm.setClientName(null);
						whm.setClientId(projectExpForUpdate.getClientName() != null
								&& !projectExpForUpdate.getClientName().isEmpty()
										? Integer.parseInt(projectExpForUpdate.getClientName())
										: null);

					} else if (projectExpForUpdate.getFlageCheck() == true) {
						whm.setClientId(null);
						whm.setClientName(
								projectExpForUpdate.getClientName() != null ? projectExpForUpdate.getClientName()
										: null);

					}
					whm.setIndustry(
							projectExpForUpdate.getIndustry() != null && !projectExpForUpdate.getIndustry().isEmpty()
									? projectExpForUpdate.getIndustry()
									: null);
					whm.setProjectTimeFrom(
							projectExpForUpdate.getStartTimePeriod() != null ? projectExpForUpdate.getStartTimePeriod()
									: null);
					whm.setProjectTimeTo(
							projectExpForUpdate.getEndTimePeriod() != null ? projectExpForUpdate.getEndTimePeriod()
									: null);
					whm.setRole(projectExpForUpdate.getRole() != null && !projectExpForUpdate.getRole().isEmpty()
							? projectExpForUpdate.getRole()
							: null);
					whm.setNumberOfPeople(projectExpForUpdate.getNoOfPeople() != null
							&& !projectExpForUpdate.getNoOfPeople().isEmpty()
									? Integer.parseInt(projectExpForUpdate.getNoOfPeople())
									: null);
					whm.setWorkPlace(
							projectExpForUpdate.getWorkplace() != null && !projectExpForUpdate.getWorkplace().isEmpty()
									? projectExpForUpdate.getWorkplace()
									: null);
					whm.setProjectDetail(projectExpForUpdate.getProjectDetails() != null
							&& !projectExpForUpdate.getProjectDetails().isEmpty()
									? projectExpForUpdate.getProjectDetails()
									: null);
					whm.setTechnicalDescription(
							projectExpForUpdate.getTechDesc() != null && !projectExpForUpdate.getTechDesc().isEmpty()
									? projectExpForUpdate.getTechDesc()
									: null);
					whm.setSalesManagerId(projectExpForUpdate.getSalesManagerId() != null
							&& !projectExpForUpdate.getSalesManagerId().isEmpty()
									? Integer.parseInt(projectExpForUpdate.getSalesManagerId())
									: null);
				} else {
					if (searchForUpdate.getProjectExp() != null && !searchForUpdate.getProjectExp().isEmpty()
							&& !searchForUpdate.getProjectExp().get(0).getProjectName().equals("") && index == 0) {

						whm.setProjectName(searchForUpdate.getProjectExp().get(0).getProjectName());
						ClientMaster m = null;

						boolean checkFlag = searchForUpdate.getProjectExp().get(0).getFlageCheck();
						if (searchForUpdate.getProjectExp().get(0).getClientName() != null) {
							if (checkFlag == true) {
								whm.setClientName(searchForUpdate.getProjectExp().get(0).getClientName());
							} else if (checkFlag == false) {
								m = clientMasterRepository
										.findByClientName(searchForUpdate.getProjectExp().get(0).getClientName());
								if (m != null) {
									whm.setClientId(m.getId());
								}
							}
						}
//							whm.setClientName(searchForUpdate.getProjectExp().get(0).getClientName());
						whm.setIndustry(searchForUpdate.getProjectExp().get(0).getIndustry());
						whm.setProjectTimeFrom(searchForUpdate.getProjectExp().get(0).getStartTimePeriod());
						whm.setProjectTimeTo(searchForUpdate.getProjectExp().get(0).getEndTimePeriod());
						whm.setRole(searchForUpdate.getProjectExp().get(0).getRole());
						if (!searchForUpdate.getProjectExp().get(0).getNoOfPeople().equals("")
								&& searchForUpdate.getProjectExp().get(0).getNoOfPeople() != null)
							whm.setNumberOfPeople(
									Integer.parseInt(searchForUpdate.getProjectExp().get(0).getNoOfPeople()));
						whm.setWorkPlace(searchForUpdate.getProjectExp().get(0).getWorkplace());
						whm.setProjectDetail(searchForUpdate.getProjectExp().get(0).getProjectDetails());
						whm.setTechnicalDescription(searchForUpdate.getProjectExp().get(0).getTechDesc());

					}
				}
				index++;
				whm.setProfileSummery(searchForUpdate.getProfileSummary());
				workHistoryRepository.save(whm);
			}
		}

		else {
			if ((existingEducationList.isEmpty())) {
				whms.setInstituteName(!searchForUpdate.getEducationalDetails().get(0).getInstituteName().equals("")
						? searchForUpdate.getEducationalDetails().get(0).getInstituteName()
						: null);
				whms.setDegree(!searchForUpdate.getEducationalDetails().get(0).getDegree().equals("")
						? searchForUpdate.getEducationalDetails().get(0).getDegree()
						: null);
				whms.setMajor(!searchForUpdate.getEducationalDetails().get(0).getMajor().equals("")
						? searchForUpdate.getEducationalDetails().get(0).getMajor()
						: null);
				whms.setYearOfPassing(searchForUpdate.getEducationalDetails().get(0).getYearOfPassing() != null
						? searchForUpdate.getEducationalDetails().get(0).getYearOfPassing()
						: null);
				whms.setEmployeeId(!employeeMaster.getId().toString().equals("") ? employeeMaster.getId() : null);
				whms.setPastCompanyName(!searchForUpdate.getPastEmployeer().get(0).getPastCompanyName().equals("")
						? searchForUpdate.getPastEmployeer().get(0).getPastCompanyName()
						: null);
				whms.setPastDesignation(!searchForUpdate.getPastEmployeer().get(0).getPastDesignation().equals("")
						? searchForUpdate.getPastEmployeer().get(0).getPastDesignation()
						: null);
				whms.setPastDepartment(!searchForUpdate.getPastEmployeer().get(0).getPastDepartment().equals("")
						? searchForUpdate.getPastEmployeer().get(0).getPastDepartment()
						: null);
				whms.setPastDateOfJoining(searchForUpdate.getPastEmployeer().get(0).getPastDateOfJoining() != null
						? searchForUpdate.getPastEmployeer().get(0).getPastDateOfJoining()
						: null);
				whms.setPastReleaseDate(searchForUpdate.getPastEmployeer().get(0).getPastReleaseDate() != null
						? searchForUpdate.getPastEmployeer().get(0).getPastReleaseDate()
						: null);

				whms.setProjectName(!searchForUpdate.getProjectExp().get(0).getProjectName().equals("")
						? searchForUpdate.getProjectExp().get(0).getProjectName()
						: null);

				ClientMaster m = null;
				boolean checkFlag = searchForUpdate.getProjectExp().get(0).getFlageCheck();
				if (searchForUpdate.getProjectExp().get(0).getClientName() != null) {
					if (checkFlag == true) {
						whms.setClientName(searchForUpdate.getProjectExp().get(0).getClientName());
					} else if (checkFlag == false) {
						m = clientMasterRepository
								.findByClientName(searchForUpdate.getProjectExp().get(0).getClientName());
						if (m != null) {
							whms.setClientId(m.getId());
						}
					}
				}

				whms.setIndustry(!searchForUpdate.getProjectExp().get(0).getIndustry().equals("")
						? searchForUpdate.getProjectExp().get(0).getIndustry()
						: null);
				whms.setRole(!searchForUpdate.getProjectExp().get(0).getRole().equals("")
						? searchForUpdate.getProjectExp().get(0).getRole()
						: null);
				whms.setNumberOfPeople(!searchForUpdate.getProjectExp().get(0).getNoOfPeople().equals("")
						? Integer.parseInt(searchForUpdate.getProjectExp().get(0).getNoOfPeople())
						: null);
				whms.setWorkPlace(!searchForUpdate.getProjectExp().get(0).getWorkplace().equals("")
						? searchForUpdate.getProjectExp().get(0).getWorkplace()
						: null);
				whms.setProjectDetail(!searchForUpdate.getProjectExp().get(0).getProjectDetails().equals("")
						? searchForUpdate.getProjectExp().get(0).getProjectDetails()
						: null);
				whms.setTechnicalDescription(!searchForUpdate.getProjectExp().get(0).getTechDesc().equals("")
						? searchForUpdate.getProjectExp().get(0).getTechDesc()
						: null);
				whms.setSalesManagerId(searchForUpdate.getProjectExp().get(0).getSalesManagerId() != null
						&& !searchForUpdate.getProjectExp().get(0).getSalesManagerId().isEmpty()
								? Integer.parseInt(searchForUpdate.getProjectExp().get(0).getSalesManagerId())
								: null);
				whms.setProjectTimeFrom(searchForUpdate.getProjectExp().get(0).getStartTimePeriod());
				whms.setProjectTimeTo(searchForUpdate.getProjectExp().get(0).getEndTimePeriod());

				workHistoryRepository.save(whms);
			}

		}

		Map<String, Integer> levels = new HashMap<>();
		levels.put("NA", 0);
		levels.put("Beginner", 1);
		levels.put("Intermediate", 2);
		levels.put("Advanced", 3);
		List<SkillsMaster> existingSkill = skillsRepository.findByEmployeeId(employeeMaster.getId().toString());
		SkillsMaster skms = new SkillsMaster();
		if (existingSkill != null && !existingSkill.isEmpty()) {
			int index = 0;
			for (SkillsMaster skm : existingSkill) {
				LanguageSkillForUpdate languageSkillForUpdate = getUpdatedLanguageHistory(skm.getId(),
						searchForUpdate.getLanguageSkills());
				TechnicalSkillForUpdate technicalSkillForUpdate = getUpdatedtechHistory(skm.getId(),
						searchForUpdate.getTechnicalSkills());
				if (languageSkillForUpdate != null) {
					skm.setLanguageType(languageSkillForUpdate.getLanguage());
					skm.setSpeaking(levels.get(languageSkillForUpdate.getSpeaking()));
					skm.setReading(levels.get(languageSkillForUpdate.getReading()));
					skm.setWriting(levels.get(languageSkillForUpdate.getWriting()));
					skm.setDegreeCertification(languageSkillForUpdate.getCert());
					skm.setYearOfpassing(languageSkillForUpdate.getYearOfPassing());
				} else {
					if (searchForUpdate.getLanguageSkills() != null && !searchForUpdate.getLanguageSkills().isEmpty()
							&& index == 0)
						skm.setLanguageType(searchForUpdate.getLanguageSkills().get(0).getLanguage());
					skm.setSpeaking(levels.get(searchForUpdate.getLanguageSkills().get(0).getSpeaking()));
					skm.setReading(levels.get(searchForUpdate.getLanguageSkills().get(0).getReading()));
					skm.setWriting(levels.get(searchForUpdate.getLanguageSkills().get(0).getWriting()));
					skm.setDegreeCertification(searchForUpdate.getLanguageSkills().get(0).getCert());
					skm.setYearOfpassing(searchForUpdate.getLanguageSkills().get(0).getYearOfPassing());
				}

				if (technicalSkillForUpdate != null) {
					skm.setTechType(technicalSkillForUpdate.getType());
					skm.setTechSkillName(technicalSkillForUpdate.getSkillName());
					skm.setTechLevel(technicalSkillForUpdate.getLevel());
					skm.setTechExperienece(technicalSkillForUpdate.getExperience());
					skm.setTechDegree(technicalSkillForUpdate.getCert());
					skm.setTechYearOfpassing(technicalSkillForUpdate.getYearOfPassingTech());
				} else {
					if (searchForUpdate.getTechnicalSkills() != null && !searchForUpdate.getTechnicalSkills().isEmpty()
							&& index == 0) {
						skm.setTechType(searchForUpdate.getTechnicalSkills().get(0).getType());
						skm.setTechSkillName(searchForUpdate.getTechnicalSkills().get(0).getSkillName());
						skm.setTechDegree(searchForUpdate.getTechnicalSkills().get(0).getCert());
						skm.setTechLevel(searchForUpdate.getTechnicalSkills().get(0).getLevel());
						skm.setTechExperienece(searchForUpdate.getTechnicalSkills().get(0).getExperience());
						skm.setTechYearOfpassing(searchForUpdate.getTechnicalSkills().get(0).getYearOfPassingTech());
					}
				}
				index++;
				skillsMasterRepository.save(skm);
			}

		} else {
			if (existingSkill.isEmpty()) {
				skms.setEmployeeId(employeeMaster.getId());
				skms.setLanguageType(searchForUpdate.getLanguageSkills().get(0).getLanguage());
				skms.setSpeaking(levels.get(searchForUpdate.getLanguageSkills().get(0).getSpeaking()));
				skms.setReading(levels.get(searchForUpdate.getLanguageSkills().get(0).getReading()));
				skms.setWriting(levels.get(searchForUpdate.getLanguageSkills().get(0).getWriting()));
				skms.setDegreeCertification(searchForUpdate.getLanguageSkills().get(0).getCert());
				skms.setYearOfpassing(searchForUpdate.getLanguageSkills().get(0).getYearOfPassing());
				skms.setTechType(searchForUpdate.getTechnicalSkills().get(0).getType());
				skms.setTechSkillName(searchForUpdate.getTechnicalSkills().get(0).getSkillName());
				skms.setTechDegree(searchForUpdate.getTechnicalSkills().get(0).getCert());
				skms.setTechLevel(searchForUpdate.getTechnicalSkills().get(0).getLevel());
				skms.setTechExperienece(searchForUpdate.getTechnicalSkills().get(0).getExperience());

				skillsMasterRepository.save(skms);
			}
		}

//				int maxlen = Math.max(major.length, pastCompanyName.length);
		List<WorkHistoryMaster> newWorkHistoryList = new ArrayList<>();

//				for(int i=0;i<=maxlen; i++) {
		if (instituteName != null) {
			for (int i = 0; i < instituteName.length; i++) {
				if (!instituteName[i].isEmpty()) {
					WorkHistoryMaster newWorkHistory = new WorkHistoryMaster();
					if (i < major.length && major[i] != null) {
						newWorkHistory.setMajor(major[i]);
					}
					if (i < degree.length && degree[i] != null) {
						newWorkHistory.setDegree(degree[i]);
					}
					newWorkHistory.setInstituteName(instituteName[i]);
					if (i < yearOfPassing.length && yearOfPassing[i] != null) {
						newWorkHistory.setYearOfPassing(convertStringToDate(yearOfPassing[i]));
					}
					newWorkHistory.setEmployeeId(employeeMaster.getId());
					newWorkHistoryList.add(newWorkHistory);
				}
			}
		}

		if (pastCompanyName != null) {
			for (int i = 0; i < pastCompanyName.length; i++) {
				if (pastCompanyName[i] != null && !pastCompanyName[i].isEmpty()) {
					WorkHistoryMaster newWorkHistory = new WorkHistoryMaster();
					newWorkHistory.setEmployeeId(employeeMaster.getId());
					newWorkHistory.setPastCompanyName(pastCompanyName[i]);
					if (i < pastDepartment.length && pastDepartment[i] != null) {
						newWorkHistory.setPastDepartment(pastDepartment[i]);
					}
					if (i < pastDesignation.length && pastDesignation[i] != null) {
						newWorkHistory.setPastDesignation(pastDesignation[i]);
					}
					if (i < pastDateOfJoining.length && pastDateOfJoining[i] != null) {
						newWorkHistory.setPastDateOfJoining(convertStringToDate(pastDateOfJoining[i]));
					}
					if (i < pastReleaseDate.length && pastReleaseDate[i] != null) {
						newWorkHistory.setPastReleaseDate(convertStringToDate(pastReleaseDate[i]));
					}
					// newWorkHistory.setEmployee(employeeMaster);
					newWorkHistoryList.add(newWorkHistory);
				}
			}
		}

		if (projectName != null) {
			for (int i = 0; i < projectName.length; i++) {
				WorkHistoryMaster newWorkHistory = new WorkHistoryMaster();
				/*
				 * ClientMaster m = null; if (clientId != null && clientId.length > i &&
				 * clientId[i] != null) { m =
				 * clientMasterRepository.findByClientName(searchForUpdate.getProjectExp().get(0
				 * ).getClientName()); newWorkHistory.setClientId(m.getId()); }
				 */
				ClientMaster m = null;
				Integer checkedVal = Integer.parseInt(clientCheckBox[i]);
				if (clientId != null && clientId.length > 0 && clientId[i] != null) {

					if (checkedVal == 1) {
						newWorkHistory.setClientName(clientId[i]);
					} else if (checkedVal == 0) {
						m = clientMasterRepository.findByClientName(clientId[i]);
						if (m != null)
							newWorkHistory.setClientId(m.getId());
					}

				}

				if (salesManagerId != null && salesManagerId.length > i && salesManagerId[i] != null
						&& !salesManagerId[i].isEmpty()) {
					newWorkHistory.setSalesManagerId(Integer.parseInt(salesManagerId[i]));
				}
				if (projectName != null && i < projectName.length && projectName[i] != null)
					newWorkHistory.setProjectName(projectName[i]);
				if (industry != null && i < industry.length && industry[i] != null)
					newWorkHistory.setIndustry(industry[i]);
				if (role != null && i < role.length && role[i] != null)
					newWorkHistory.setRole(role[i]);
				if (numberOfPeople != null && i < numberOfPeople.length && numberOfPeople[i] != null)
					newWorkHistory.setNumberOfPeople(Integer.parseInt(numberOfPeople[i]));
				if (workPlace != null && i < workPlace.length && workPlace[i] != null)
					newWorkHistory.setWorkPlace(workPlace[i]);
				if (projectDetail != null && i < projectDetail.length && projectDetail[i] != null)
					newWorkHistory.setProjectDetail(projectDetail[i]);
				if (technicalDescription != null && i < technicalDescription.length && technicalDescription[i] != null)
					newWorkHistory.setTechnicalDescription(technicalDescription[i]);
				if (employeeMaster.getId() != null)
					newWorkHistory.setEmployeeId(employeeMaster.getId());
				if (projectTimeFrom != null && i < projectTimeFrom.length && projectTimeFrom[i] != null)
					newWorkHistory.setProjectTimeFrom(convertStringToDate(projectTimeFrom[i]));
				if (projectTimeTo != null && i < projectTimeTo.length && projectTimeTo[i] != null)
					newWorkHistory.setProjectTimeTo(convertStringToDate(projectTimeTo[i]));

				newWorkHistoryList.add(newWorkHistory);
			}

		}

		workHistoryRepository.saveAll(newWorkHistoryList);
//				}
		// Create new SkillsMaster for updatedEmployee
		List<SkillsMaster> newSkillsList = new ArrayList<>();
		if (languageType != null) {
			for (int i = 0; i < languageType.length; i++) {
				if (languageType[i] != null && !languageType[i].isEmpty()) {
					SkillsMaster newSkill = new SkillsMaster();
					newSkill.setLanguageType(languageType[i]);
					if (speaking != null && i < speaking.length && speaking[i] != null && !speaking[i].isEmpty())
						newSkill.setSpeaking(Integer.parseInt(speaking[i]));
					if (reading != null && i < reading.length && reading[i] != null && !reading[i].isEmpty())
						newSkill.setReading(Integer.parseInt(reading[i]));
					if (writing != null && i < writing.length && writing[i] != null && !writing[i].isEmpty())
						newSkill.setWriting(Integer.parseInt(writing[i]));
					if (certification != null && i < certification.length && certification[i] != null
							&& !certification[i].isEmpty())
						newSkill.setDegreeCertification(certification[i]);
					if (languageYearOfPassing != null && i < languageYearOfPassing.length
							&& languageYearOfPassing[i] != null && !languageYearOfPassing[i].isEmpty())
						newSkill.setYearOfpassing(convertStringToDate(languageYearOfPassing[i]));
					newSkill.setEmployeeId(employeeMaster.getId());
					newSkillsList.add(newSkill);
				}
			}
		}

		if (skillType != null) {
			for (int i = 0; i < skillType.length; i++) {
				if (skillType[i] != null && !skillType[i].isEmpty()) {
					SkillsMaster newSkill = new SkillsMaster();
					newSkill.setTechType(skillType[i]);
					if (skillName != null && i < skillName.length && skillName[i] != null && !skillName[i].isEmpty())
						newSkill.setTechSkillName(skillName[i]);
					if (skillLevel != null && i < skillLevel.length && skillLevel[i] != null
							&& !skillLevel[i].isEmpty())
						newSkill.setTechLevel(skillLevel[i]);
					if (experience != null && i < experience.length && experience[i] != null
							&& !experience[i].isEmpty())
						newSkill.setTechExperienece(experience[i]);
					if (degreeCert != null && i < degreeCert.length && degreeCert[i] != null
							&& !degreeCert[i].isEmpty())
						newSkill.setTechDegree(degreeCert[i]);
					if (techYop != null && i < techYop.length && techYop[i] != null && !techYop[i].isEmpty())
						newSkill.setTechYearOfpassing(convertStringToDate(techYop[i]));
					newSkill.setEmployeeId(employeeMaster.getId());

					newSkillsList.add(newSkill);
				}
			}
		}

		// Save all new SkillsMaster records
		skillsRepository.saveAll(newSkillsList);

		SearchForUpdate s = employeeMasterService.searchForUpdateEmployee(employeeId);
		return s;

	}

	@Override
	@Transactional
	public SearchForUpdate updateByEmployeeId(String employeeId, SearchForUpdate searchForUpdate,
			MultipartFile profilePic, String[] major, String[] degree, String[] instituteName, String[] yearOfPassing,
			String[] pastCompanyName, String[] pastDepartment, String[] pastDesignation, String[] pastDateOfJoining,
			String[] pastReleaseDate, String[] languageType, String[] speaking, String[] reading, String[] writing,
			String[] certification, String[] languageYearOfPassing, String[] skillType, String[] skillName,
			String[] skillLevel, String[] experience, String[] degreeCert, String[] techYop, String[] projectName,
			String[] clientId, String[] clientCheckBox, String[] industry, String[] salesManagerId,
			String[] projectTimeFrom, String[] projectTimeTo, String[] role, String[] numberOfPeople,
			String[] workPlace, String[] projectDetail, String[] technicalDescription) {
		EmployeeMaster employeeMaster = employeeRepository.findById(searchForUpdate.getId());
		if (employeeMaster == null) {
			throw new RuntimeException("Employee not found");
		}
		employeeMaster.setFirstName(searchForUpdate.getFirstName());
		employeeMaster.setMiddleName(searchForUpdate.getMiddleName());
		employeeMaster.setLastName(searchForUpdate.getLastName());
		employeeMaster.setPassword(searchForUpdate.getPassword());
		employeeMaster.setNationality(searchForUpdate.getNationality());
		employeeMaster.setMaritalStatus(searchForUpdate.getMaritalStatus());
		employeeMaster.setFullNameFurigana(searchForUpdate.getFullNameF());
		employeeMaster.setGender(searchForUpdate.getGender());
		employeeMaster.setIsWorking(employeeMaster.getIsWorking());
		employeeMaster.setEmailId(employeeMaster.getEmailId());
		employeeMaster.setMobileNumber(searchForUpdate.getMobileNumber());
		employeeMaster.setCity(searchForUpdate.getCity());
		employeeMaster.setAddress(searchForUpdate.getAddress());
		employeeMaster.setPostalCode(searchForUpdate.getPostalCode());
		employeeMaster.setNearestStation(searchForUpdate.getNearestStation());
		employeeMaster.setCountry(searchForUpdate.getCountry());
		employeeMaster.setCurrent_experience(searchForUpdate.getCurrent_experience());
		employeeMaster.setDepartment(searchForUpdate.getDepartment());
		employeeMaster.setDob(searchForUpdate.getDob());
		employeeMaster.setVisaType(searchForUpdate.getVisaType());
		employeeMaster.setEmployeeType(employeeMaster.getEmployeeType());
		employeeMaster.setEmployeeRole(employeeMaster.getEmployeeRole());
		employeeMaster.setVisaExpiry(searchForUpdate.getVisaExpiry());
		employeeMaster.setAddress(searchForUpdate.getAddress());
		employeeMaster.setState(searchForUpdate.getState());
		employeeMaster.setPersonalEmailId(searchForUpdate.getPersonalEmailId());
		employeeMaster.setPanCardNo(searchForUpdate.getPanCardNo());
		employeeMaster.setSkypeId(searchForUpdate.getSkypeId());
		if (!profilePic.isEmpty()) {
			employeeMaster.setFilename(profilePic.getOriginalFilename());
			employeeMaster.setContentType(profilePic.getContentType());
			try {
				employeeMaster.setProfilePicPath(profilePic.getBytes());
//							employeeRepository.save(employee); // Assuming you have an ImageRepository
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
		employeeRepository.save(employeeMaster);
//		employeeRepository.flush();
		List<WorkHistoryMaster> existingEducationList = employeeMaster.getWorkHistoryMaster();
		List<SkillsMaster> existingSkill = employeeMaster.getSkillsMaster();
		List<WorkHistoryMaster> newWorkHistoryList = new ArrayList<>();
		List<SkillsMaster> newSkillsList = new ArrayList<>();

		List<WorkHistoryMaster> deleteWorkList = new ArrayList<>();
		List<SkillsMaster> deleteSkillsList = new ArrayList<>();

		if (existingEducationList != null && !existingEducationList.isEmpty()) {
			int index = 0;
			for (WorkHistoryMaster whm : existingEducationList) {
				EducationDetalisForUpdate updatedWorkHistory = getUpdatedEducationHistory(whm.getId(),
						searchForUpdate.getEducationalDetails());
				PastEmployeerForUpdate pastEmployeerForUpdate = getUpdatedPastEmpHistory(whm.getId(),
						searchForUpdate.getPastEmployeer());
				ProjectExpForUpdate projectExpForUpdate = getUpdatedProjectWork(whm.getId(),
						searchForUpdate.getProjectExp());
				if (updatedWorkHistory == null && pastEmployeerForUpdate == null && projectExpForUpdate == null) {
					deleteWorkList.add(whm);
					WorkHistoryMaster w = new WorkHistoryMaster();
					Integer flag = 0;
					if (searchForUpdate.getEducationalDetails() != null
							&& !searchForUpdate.getEducationalDetails().isEmpty()
							&& searchForUpdate.getEducationalDetails().get(0).getInstituteName() != null
							&& !searchForUpdate.getEducationalDetails().get(0).getInstituteName().equals("")
							&& index == 0) {
						w.setInstituteName(searchForUpdate.getEducationalDetails().get(0).getInstituteName());
						w.setDegree(searchForUpdate.getEducationalDetails().get(0).getDegree());
						w.setMajor(searchForUpdate.getEducationalDetails().get(0).getMajor());
						w.setYearOfPassing(searchForUpdate.getEducationalDetails().get(0).getYearOfPassing());
						flag = 1;
					}
					if (searchForUpdate.getPastEmployeer() != null && !searchForUpdate.getPastEmployeer().isEmpty()
							&& !searchForUpdate.getPastEmployeer().get(0).getPastCompanyName().equals("")
							&& index == 0) {
						w.setPastCompanyName(searchForUpdate.getPastEmployeer().get(0).getPastCompanyName());
						w.setPastDesignation(searchForUpdate.getPastEmployeer().get(0).getPastDesignation());
						w.setPastDepartment(searchForUpdate.getPastEmployeer().get(0).getPastDepartment());
						w.setPastDateOfJoining(searchForUpdate.getPastEmployeer().get(0).getPastDateOfJoining());
						w.setPastReleaseDate(searchForUpdate.getPastEmployeer().get(0).getPastReleaseDate());
						flag = 1;

					}

					if (searchForUpdate.getProjectExp() != null && !searchForUpdate.getProjectExp().isEmpty()
							&& searchForUpdate.getProjectExp().get(0).getProjectName() != null
							&& !searchForUpdate.getProjectExp().get(0).getProjectName().equals("") && index == 0) {

						w.setProjectName(searchForUpdate.getProjectExp().get(0).getProjectName());
						ClientMaster m = null;
						boolean checkFlag = searchForUpdate.getProjectExp().get(0).getFlageCheck();
						if (searchForUpdate.getProjectExp().get(0).getClientName() != null) {
							if (checkFlag == true) {
								w.setClientName(searchForUpdate.getProjectExp().get(0).getClientName());
							} else if (checkFlag == false) {
								m = clientMasterRepository
										.findByClientName(searchForUpdate.getProjectExp().get(0).getClientName());
								if (m != null) {
									w.setClientId(m.getId());
								}
							}
						}
//							whm.setClientName(searchForUpdate.getProjectExp().get(0).getClientName());
						w.setIndustry(searchForUpdate.getProjectExp().get(0).getIndustry());
						w.setProjectTimeFrom(searchForUpdate.getProjectExp().get(0).getStartTimePeriod());
						w.setProjectTimeTo(searchForUpdate.getProjectExp().get(0).getEndTimePeriod());
						w.setRole(searchForUpdate.getProjectExp().get(0).getRole());
						w.setNumberOfPeople(searchForUpdate.getProjectExp().get(0).getNoOfPeople() != null
								&& !searchForUpdate.getProjectExp().get(0).getNoOfPeople().isEmpty()
										? Integer.parseInt(searchForUpdate.getProjectExp().get(0).getNoOfPeople())
										: 0);
						w.setWorkPlace(searchForUpdate.getProjectExp().get(0).getWorkplace());
						w.setProjectDetail(searchForUpdate.getProjectExp().get(0).getProjectDetails());
						w.setTechnicalDescription(searchForUpdate.getProjectExp().get(0).getTechDesc());
						flag = 1;

					}
					if (searchForUpdate.getProfileSummary() != null && !searchForUpdate.getProfileSummary().isEmpty()) {
						w.setProfileSummery(searchForUpdate.getProfileSummary());
						flag = 1;
					}
					if (flag == 1) {
						w.setEmployeeId(employeeMaster.getId());
						newWorkHistoryList.add(w);
					}
					continue;
				} else {
					if (updatedWorkHistory == null) {
						whm.setInstituteName(null);
						whm.setDegree(null);
						whm.setMajor(null);
						whm.setYearOfPassing(null);
					}
					if (pastEmployeerForUpdate == null) {
						whm.setPastCompanyName(null);
						whm.setPastDepartment(null);
						whm.setPastDesignation(null);
						whm.setPastDateOfJoining(null);
						whm.setPastReleaseDate(null);
					}
					if (projectExpForUpdate == null) {
						whm.setProjectName(null);
						whm.setClientId(null);
						whm.setIndustry(null);
						whm.setProjectTimeFrom(null);
						whm.setProjectTimeTo(null);
						whm.setRole(null);
						whm.setNumberOfPeople(null);
						whm.setWorkPlace(null);
						whm.setProjectDetail(null);
						whm.setTechnicalDescription(null);
						whm.setSalesManagerId(null);
					}
				}

				if (updatedWorkHistory != null) {
					whm.setInstituteName(updatedWorkHistory.getInstituteName());
					whm.setDegree(updatedWorkHistory.getDegree());
					whm.setMajor(updatedWorkHistory.getMajor());
					whm.setYearOfPassing(updatedWorkHistory.getYearOfPassing());
				} else {
					if (searchForUpdate.getEducationalDetails() != null
							&& !searchForUpdate.getEducationalDetails().isEmpty()
							&& searchForUpdate.getEducationalDetails().get(0).getInstituteName() != null
							&& !searchForUpdate.getEducationalDetails().get(0).getInstituteName().equals("")
							&& index == 0) {
						whm.setInstituteName(searchForUpdate.getEducationalDetails().get(0).getInstituteName());
						whm.setDegree(searchForUpdate.getEducationalDetails().get(0).getDegree());
						whm.setMajor(searchForUpdate.getEducationalDetails().get(0).getMajor());
						whm.setYearOfPassing(searchForUpdate.getEducationalDetails().get(0).getYearOfPassing());
					}
				}

				if (pastEmployeerForUpdate != null) {
					whm.setPastCompanyName(pastEmployeerForUpdate.getPastCompanyName());
					whm.setPastDepartment(pastEmployeerForUpdate.getPastDepartment());
					whm.setPastDesignation(pastEmployeerForUpdate.getPastDesignation());
					whm.setPastDateOfJoining(pastEmployeerForUpdate.getPastDateOfJoining());
					whm.setPastReleaseDate(pastEmployeerForUpdate.getPastReleaseDate());
				} else {
					if (searchForUpdate.getPastEmployeer() != null && !searchForUpdate.getPastEmployeer().isEmpty()
							&& !searchForUpdate.getPastEmployeer().get(0).getPastCompanyName().equals("")
							&& index == 0) {
						whm.setPastCompanyName(searchForUpdate.getPastEmployeer().get(0).getPastCompanyName());
						whm.setPastDesignation(searchForUpdate.getPastEmployeer().get(0).getPastDesignation());
						whm.setPastDepartment(searchForUpdate.getPastEmployeer().get(0).getPastDepartment());
						whm.setPastDateOfJoining(searchForUpdate.getPastEmployeer().get(0).getPastDateOfJoining());
						whm.setPastReleaseDate(searchForUpdate.getPastEmployeer().get(0).getPastReleaseDate());

					}

				}

				if (projectExpForUpdate != null) {
					whm.setProjectName(projectExpForUpdate.getProjectName() != null
							&& !projectExpForUpdate.getProjectName().isEmpty() ? projectExpForUpdate.getProjectName()
									: null);
					if (projectExpForUpdate.getFlageCheck() == false) {
						whm.setClientName(null);
						whm.setClientId(projectExpForUpdate.getClientName() != null
								&& !projectExpForUpdate.getClientName().isEmpty()
										? Integer.parseInt(projectExpForUpdate.getClientName())
										: null);

					} else if (projectExpForUpdate.getFlageCheck() == true) {
						whm.setClientId(null);
						whm.setClientName(
								projectExpForUpdate.getClientName() != null ? projectExpForUpdate.getClientName()
										: null);

					}
					whm.setIndustry(
							projectExpForUpdate.getIndustry() != null && !projectExpForUpdate.getIndustry().isEmpty()
									? projectExpForUpdate.getIndustry()
									: null);
					whm.setProjectTimeFrom(
							projectExpForUpdate.getStartTimePeriod() != null ? projectExpForUpdate.getStartTimePeriod()
									: null);
					whm.setProjectTimeTo(
							projectExpForUpdate.getEndTimePeriod() != null ? projectExpForUpdate.getEndTimePeriod()
									: null);
					whm.setRole(projectExpForUpdate.getRole() != null && !projectExpForUpdate.getRole().isEmpty()
							? projectExpForUpdate.getRole()
							: null);
					whm.setNumberOfPeople(projectExpForUpdate.getNoOfPeople() != null
							&& !projectExpForUpdate.getNoOfPeople().isEmpty()
									? Integer.parseInt(projectExpForUpdate.getNoOfPeople())
									: null);
					whm.setWorkPlace(
							projectExpForUpdate.getWorkplace() != null && !projectExpForUpdate.getWorkplace().isEmpty()
									? projectExpForUpdate.getWorkplace()
									: null);
					whm.setProjectDetail(projectExpForUpdate.getProjectDetails() != null
							&& !projectExpForUpdate.getProjectDetails().isEmpty()
									? projectExpForUpdate.getProjectDetails()
									: null);
					whm.setTechnicalDescription(
							projectExpForUpdate.getTechDesc() != null && !projectExpForUpdate.getTechDesc().isEmpty()
									? projectExpForUpdate.getTechDesc()
									: null);
					whm.setSalesManagerId(projectExpForUpdate.getSalesManagerId() != null
							&& !projectExpForUpdate.getSalesManagerId().isEmpty()
									? Integer.parseInt(projectExpForUpdate.getSalesManagerId())
									: null);
				} else {
					if (searchForUpdate.getProjectExp() != null && !searchForUpdate.getProjectExp().isEmpty()
							&& searchForUpdate.getProjectExp().get(0).getProjectName() != null
							&& !searchForUpdate.getProjectExp().get(0).getProjectName().equals("") && index == 0) {

						whm.setProjectName(searchForUpdate.getProjectExp().get(0).getProjectName());
						ClientMaster m = null;

						boolean checkFlag = searchForUpdate.getProjectExp().get(0).getFlageCheck();
						if (searchForUpdate.getProjectExp().get(0).getClientName() != null) {
							if (checkFlag == true) {
								whm.setClientName(searchForUpdate.getProjectExp().get(0).getClientName());
							} else if (checkFlag == false) {
								m = clientMasterRepository
										.findByClientName(searchForUpdate.getProjectExp().get(0).getClientName());
								if (m != null) {
									whm.setClientId(m.getId());
								}
							}
						}
//							whm.setClientName(searchForUpdate.getProjectExp().get(0).getClientName());
						whm.setIndustry(searchForUpdate.getProjectExp().get(0).getIndustry());
						whm.setProjectTimeFrom(searchForUpdate.getProjectExp().get(0).getStartTimePeriod());
						whm.setProjectTimeTo(searchForUpdate.getProjectExp().get(0).getEndTimePeriod());
						whm.setRole(searchForUpdate.getProjectExp().get(0).getRole());
						whm.setNumberOfPeople(searchForUpdate.getProjectExp().get(0).getNoOfPeople() != null
								&& !searchForUpdate.getProjectExp().get(0).getNoOfPeople().isEmpty()
										? Integer.parseInt(searchForUpdate.getProjectExp().get(0).getNoOfPeople())
										: 0);
						whm.setWorkPlace(searchForUpdate.getProjectExp().get(0).getWorkplace());
						whm.setProjectDetail(searchForUpdate.getProjectExp().get(0).getProjectDetails());
						whm.setTechnicalDescription(searchForUpdate.getProjectExp().get(0).getTechDesc());

					}
				}
				index++;
				whm.setProfileSummery(searchForUpdate.getProfileSummary());
				newWorkHistoryList.add(whm);
//				workHistoryRepository.saveAndFlush(whm);
			}
		}

		else {
			if (existingEducationList != null && existingEducationList.isEmpty()
					&& searchForUpdate.getEducationalDetails().get(0).getInstituteName() != null
					&& !searchForUpdate.getEducationalDetails().get(0).getInstituteName().isEmpty()) {
				WorkHistoryMaster whms = new WorkHistoryMaster();
				whms.setInstituteName(!searchForUpdate.getEducationalDetails().get(0).getInstituteName().equals("")
						? searchForUpdate.getEducationalDetails().get(0).getInstituteName()
						: null);
				whms.setDegree(!searchForUpdate.getEducationalDetails().get(0).getDegree().equals("")
						? searchForUpdate.getEducationalDetails().get(0).getDegree()
						: null);
				whms.setMajor(!searchForUpdate.getEducationalDetails().get(0).getMajor().equals("")
						? searchForUpdate.getEducationalDetails().get(0).getMajor()
						: null);
				whms.setYearOfPassing(searchForUpdate.getEducationalDetails().get(0).getYearOfPassing() != null
						? searchForUpdate.getEducationalDetails().get(0).getYearOfPassing()
						: null);
				whms.setEmployeeId(!employeeMaster.getId().toString().equals("") ? employeeMaster.getId() : null);
				whms.setPastCompanyName(!searchForUpdate.getPastEmployeer().get(0).getPastCompanyName().equals("")
						? searchForUpdate.getPastEmployeer().get(0).getPastCompanyName()
						: null);
				whms.setPastDesignation(!searchForUpdate.getPastEmployeer().get(0).getPastDesignation().equals("")
						? searchForUpdate.getPastEmployeer().get(0).getPastDesignation()
						: null);
				whms.setPastDepartment(!searchForUpdate.getPastEmployeer().get(0).getPastDepartment().equals("")
						? searchForUpdate.getPastEmployeer().get(0).getPastDepartment()
						: null);
				whms.setPastDateOfJoining(searchForUpdate.getPastEmployeer().get(0).getPastDateOfJoining() != null
						? searchForUpdate.getPastEmployeer().get(0).getPastDateOfJoining()
						: null);
				whms.setPastReleaseDate(searchForUpdate.getPastEmployeer().get(0).getPastReleaseDate() != null
						? searchForUpdate.getPastEmployeer().get(0).getPastReleaseDate()
						: null);
				newWorkHistoryList.add(whms);
//				workHistoryRepository.saveAndFlush(whms);
			}

		}

		Map<String, Integer> levels = new HashMap<>();
		levels.put("NA", 0);
		levels.put("Beginner", 1);
		levels.put("Intermediate", 2);
		levels.put("Advanced", 3);
		if (existingSkill != null && !existingSkill.isEmpty()) {
			int index = 0;
			for (SkillsMaster skm : existingSkill) {
				LanguageSkillForUpdate languageSkillForUpdate = getUpdatedLanguageHistory(skm.getId(),
						searchForUpdate.getLanguageSkills());
				TechnicalSkillForUpdate technicalSkillForUpdate = getUpdatedtechHistory(skm.getId(),
						searchForUpdate.getTechnicalSkills());
				if (languageSkillForUpdate == null && technicalSkillForUpdate == null) {
					deleteSkillsList.add(skm);
					SkillsMaster s = new SkillsMaster();
					Integer flag = 0;
					if (searchForUpdate.getLanguageSkills() != null && !searchForUpdate.getLanguageSkills().isEmpty()
							&& index == 0) {
						s.setLanguageType(searchForUpdate.getLanguageSkills().get(0).getLanguage());
						s.setSpeaking(levels.get(searchForUpdate.getLanguageSkills().get(0).getSpeaking()));
						s.setReading(levels.get(searchForUpdate.getLanguageSkills().get(0).getReading()));
						s.setWriting(levels.get(searchForUpdate.getLanguageSkills().get(0).getWriting()));
						s.setDegreeCertification(searchForUpdate.getLanguageSkills().get(0).getCert());
						s.setYearOfpassing(searchForUpdate.getLanguageSkills().get(0).getYearOfPassing());
						flag = 1;
					}
					if (searchForUpdate.getTechnicalSkills() != null && !searchForUpdate.getTechnicalSkills().isEmpty()
							&& index == 0) {
						s.setTechType(searchForUpdate.getTechnicalSkills().get(0).getType());
						s.setTechSkillName(searchForUpdate.getTechnicalSkills().get(0).getSkillName());
						s.setTechDegree(searchForUpdate.getTechnicalSkills().get(0).getCert());
						s.setTechLevel(searchForUpdate.getTechnicalSkills().get(0).getLevel());
						s.setTechExperienece(searchForUpdate.getTechnicalSkills().get(0).getExperience());
						s.setTechYearOfpassing(searchForUpdate.getTechnicalSkills().get(0).getYearOfPassingTech());
						flag = 1;
					}
					if (flag == 1) {
						s.setEmployeeId(employeeMaster.getId());
						newSkillsList.add(s);
					}
					continue;
				} else {
					if (languageSkillForUpdate == null) {
						skm.setLanguageType(null);
						skm.setSpeaking(null);
						skm.setReading(null);
						skm.setWriting(null);
						skm.setDegreeCertification(null);
						skm.setYearOfpassing(null);
					}
					if (technicalSkillForUpdate == null) {
						skm.setTechType(null);
						skm.setTechSkillName(null);
						skm.setTechLevel(null);
						skm.setTechExperienece(null);
						skm.setTechDegree(null);
						skm.setTechYearOfpassing(null);
					}
				}
				if (languageSkillForUpdate != null) {
					skm.setLanguageType(languageSkillForUpdate.getLanguage());
					skm.setSpeaking(levels.get(languageSkillForUpdate.getSpeaking()));
					skm.setReading(levels.get(languageSkillForUpdate.getReading()));
					skm.setWriting(levels.get(languageSkillForUpdate.getWriting()));
					skm.setDegreeCertification(languageSkillForUpdate.getCert());
					skm.setYearOfpassing(languageSkillForUpdate.getYearOfPassing());
				} else {
					if (searchForUpdate.getLanguageSkills() != null && !searchForUpdate.getLanguageSkills().isEmpty()
							&& index == 0) {
						skm.setLanguageType(searchForUpdate.getLanguageSkills().get(0).getLanguage());
						skm.setSpeaking(levels.get(searchForUpdate.getLanguageSkills().get(0).getSpeaking()));
						skm.setReading(levels.get(searchForUpdate.getLanguageSkills().get(0).getReading()));
						skm.setWriting(levels.get(searchForUpdate.getLanguageSkills().get(0).getWriting()));
						skm.setDegreeCertification(searchForUpdate.getLanguageSkills().get(0).getCert());
						skm.setYearOfpassing(searchForUpdate.getLanguageSkills().get(0).getYearOfPassing());
					}
				}

				if (technicalSkillForUpdate != null) {
					skm.setTechType(technicalSkillForUpdate.getType());
					skm.setTechSkillName(technicalSkillForUpdate.getSkillName());
					skm.setTechLevel(technicalSkillForUpdate.getLevel());
					skm.setTechExperienece(technicalSkillForUpdate.getExperience());
					skm.setTechDegree(technicalSkillForUpdate.getCert());
					skm.setTechYearOfpassing(technicalSkillForUpdate.getYearOfPassingTech());
				} else {
					if (searchForUpdate.getTechnicalSkills() != null && !searchForUpdate.getTechnicalSkills().isEmpty()
							&& index == 0) {
						skm.setTechType(searchForUpdate.getTechnicalSkills().get(0).getType());
						skm.setTechSkillName(searchForUpdate.getTechnicalSkills().get(0).getSkillName());
						skm.setTechDegree(searchForUpdate.getTechnicalSkills().get(0).getCert());
						skm.setTechLevel(searchForUpdate.getTechnicalSkills().get(0).getLevel());
						skm.setTechExperienece(searchForUpdate.getTechnicalSkills().get(0).getExperience());
						skm.setTechYearOfpassing(searchForUpdate.getTechnicalSkills().get(0).getYearOfPassingTech());
					}
				}
				index++;
				newSkillsList.add(skm);
//				skillsMasterRepository.saveAndFlush(skm);
			}

		} else {
			if (existingSkill != null && existingSkill.isEmpty() && searchForUpdate != null
					&& searchForUpdate.getLanguageSkills() != null && !searchForUpdate.getLanguageSkills().isEmpty()
					&& searchForUpdate.getLanguageSkills().get(0).getLanguage() != null
					&& !searchForUpdate.getLanguageSkills().get(0).getLanguage().isEmpty()) {
				SkillsMaster skms = new SkillsMaster();
				skms.setEmployeeId(employeeMaster.getId());
				skms.setLanguageType(searchForUpdate.getLanguageSkills().get(0).getLanguage());
				skms.setSpeaking(levels.get(searchForUpdate.getLanguageSkills().get(0).getSpeaking()));
				skms.setReading(levels.get(searchForUpdate.getLanguageSkills().get(0).getReading()));
				skms.setWriting(levels.get(searchForUpdate.getLanguageSkills().get(0).getWriting()));
				skms.setDegreeCertification(searchForUpdate.getLanguageSkills().get(0).getCert());
				skms.setYearOfpassing(searchForUpdate.getLanguageSkills().get(0).getYearOfPassing());
				skms.setTechType(searchForUpdate.getTechnicalSkills().get(0).getType());
				skms.setTechSkillName(searchForUpdate.getTechnicalSkills().get(0).getSkillName());
				skms.setTechDegree(searchForUpdate.getTechnicalSkills().get(0).getCert());
				skms.setTechLevel(searchForUpdate.getTechnicalSkills().get(0).getLevel());
				skms.setTechExperienece(searchForUpdate.getTechnicalSkills().get(0).getExperience());

				newSkillsList.add(skms);
//				skillsMasterRepository.saveAndFlush(skms);
			}
		}

//				int maxlen = Math.max(major.length, pastCompanyName.length);

//				for(int i=0;i<=maxlen; i++) {
		if (instituteName != null) {
			for (int i = 0; i < instituteName.length; i++) {
				if (instituteName[i] != null && !instituteName[i].isEmpty()) {
					WorkHistoryMaster newWorkHistory = new WorkHistoryMaster();
					if (i < major.length && major[i] != null) {
						newWorkHistory.setMajor(major[i]);
					}
					if (i < degree.length && degree[i] != null) {
						newWorkHistory.setDegree(degree[i]);
					}
					newWorkHistory.setInstituteName(instituteName[i]);
					if (i < yearOfPassing.length && yearOfPassing[i] != null) {
						newWorkHistory.setYearOfPassing(yearOfPassing[i] != null && !yearOfPassing[i].isEmpty()
								? convertStringToDate(yearOfPassing[i])
								: null);
					}
					newWorkHistory.setEmployeeId(employeeMaster.getId());
					newWorkHistoryList.add(newWorkHistory);
				}
			}
		}

		if (pastCompanyName != null) {
			for (int i = 0; i < pastCompanyName.length; i++) {
				if (pastCompanyName[i] != null && !pastCompanyName[i].isEmpty()) {
					WorkHistoryMaster newWorkHistory = new WorkHistoryMaster();
					newWorkHistory.setEmployeeId(employeeMaster.getId());
					newWorkHistory.setPastCompanyName(pastCompanyName[i]);
					if (i < pastDepartment.length && pastDepartment[i] != null) {
						newWorkHistory.setPastDepartment(pastDepartment[i]);
					}
					if (i < pastDesignation.length && pastDesignation[i] != null) {
						newWorkHistory.setPastDesignation(pastDesignation[i]);
					}
					if (i < pastDateOfJoining.length && pastDateOfJoining[i] != null) {
						newWorkHistory
								.setPastDateOfJoining(pastDateOfJoining[i] != null && !pastDateOfJoining[i].isEmpty()
										? convertStringToDate(pastDateOfJoining[i])
										: null);
					}
					if (i < pastReleaseDate.length && pastReleaseDate[i] != null) {
						newWorkHistory.setPastReleaseDate(pastReleaseDate[i] != null && !pastReleaseDate[i].isEmpty()
								? convertStringToDate(pastReleaseDate[i])
								: null);
					}
					// newWorkHistory.setEmployee(employeeMaster);
					newWorkHistoryList.add(newWorkHistory);
				}
			}
		}

		if (projectName != null) {
			for (int i = 0; i < projectName.length; i++) {
				if (projectName != null && i < projectName.length && projectName[i] != null
						&& !projectName[i].isEmpty()) {
					WorkHistoryMaster newWorkHistory = new WorkHistoryMaster();
					ClientMaster m = null;
					int checkValue = Integer.parseInt(clientCheckBox[i]);

					if (checkValue == 1) {
						if (clientId != null && clientId.length > 0 && clientId[i] != null && !clientId[i].isEmpty()) {
							newWorkHistory.setClientName(clientId[i]);
						}
					} else if (checkValue == 0) {
						if (clientId != null && clientId.length > 0 && clientId[i] != null && !clientId[i].isEmpty()) {
							m = clientMasterRepository.findByClientName(clientId[i]);
							if (m != null)
								newWorkHistory.setClientId(m.getId());
						}
					}

					if (salesManagerId != null && salesManagerId.length > i && salesManagerId[i] != null
							&& !salesManagerId[i].isEmpty()) {
						newWorkHistory.setSalesManagerId(Integer.parseInt(salesManagerId[i]));
					}
					if (projectName != null && i < projectName.length && projectName[i] != null
							&& !projectName[i].isEmpty())
						newWorkHistory.setProjectName(projectName[i]);
					if (industry != null && i < industry.length && industry[i] != null && !industry[i].isEmpty())
						newWorkHistory.setIndustry(industry[i]);
					if (role != null && i < role.length && role[i] != null)
						newWorkHistory.setRole(role[i]);
					if (numberOfPeople != null && i < numberOfPeople.length && numberOfPeople[i] != null)
						newWorkHistory.setNumberOfPeople(
								!numberOfPeople[i].isEmpty() ? Integer.parseInt(numberOfPeople[i]) : null);
					if (workPlace != null && i < workPlace.length && workPlace[i] != null && !workPlace[i].isEmpty())
						newWorkHistory.setWorkPlace(workPlace[i]);
					if (projectDetail != null && i < projectDetail.length && projectDetail[i] != null
							&& !projectDetail[i].isEmpty())
						newWorkHistory.setProjectDetail(projectDetail[i]);
					if (technicalDescription != null && i < technicalDescription.length
							&& technicalDescription[i] != null && !technicalDescription[i].isEmpty())
						newWorkHistory.setTechnicalDescription(technicalDescription[i]);
					if (employeeMaster.getId() != null)
						newWorkHistory.setEmployeeId(employeeMaster.getId());
					if (projectTimeFrom != null && i < projectTimeFrom.length && projectTimeFrom[i] != null
							&& !projectTimeFrom[i].isEmpty())
						newWorkHistory.setProjectTimeFrom(convertStringToDate(projectTimeFrom[i]));
					if (projectTimeTo != null && i < projectTimeTo.length && projectTimeTo[i] != null
							&& !projectTimeTo[i].isEmpty())
						newWorkHistory.setProjectTimeTo(convertStringToDate(projectTimeTo[i]));

					newWorkHistoryList.add(newWorkHistory);
				}
			}

		}

//				}
		// Create new SkillsMaster for updatedEmployee
		if (languageType != null) {
			for (int i = 0; i < languageType.length; i++) {
				if (languageType[i] != null && !languageType[i].isEmpty()) {
					SkillsMaster newSkill = new SkillsMaster();
					newSkill.setLanguageType(languageType[i]);
					if (speaking != null && i < speaking.length && speaking[i] != null && !speaking[i].isEmpty())
						newSkill.setSpeaking(Integer.parseInt(speaking[i]));
					if (reading != null && i < reading.length && reading[i] != null && !reading[i].isEmpty())
						newSkill.setReading(Integer.parseInt(reading[i]));
					if (writing != null && i < writing.length && writing[i] != null && !writing[i].isEmpty())
						newSkill.setWriting(Integer.parseInt(writing[i]));
					if (certification != null && i < certification.length && certification[i] != null
							&& !certification[i].isEmpty())
						newSkill.setDegreeCertification(certification[i]);
					if (languageYearOfPassing != null && i < languageYearOfPassing.length
							&& languageYearOfPassing[i] != null && !languageYearOfPassing[i].isEmpty())
						newSkill.setYearOfpassing(convertStringToDate(languageYearOfPassing[i]));
					newSkill.setEmployeeId(employeeMaster.getId());
					newSkillsList.add(newSkill);
				}
			}
		}

		if (skillType != null) {
			for (int i = 0; i < skillType.length; i++) {
				if (skillType[i] != null && !skillType[i].isEmpty()) {
					SkillsMaster newSkill = new SkillsMaster();
					newSkill.setTechType(skillType[i]);
					if (skillName != null && i < skillName.length && skillName[i] != null && !skillName[i].isEmpty())
						newSkill.setTechSkillName(skillName[i]);
					if (skillLevel != null && i < skillLevel.length && skillLevel[i] != null
							&& !skillLevel[i].isEmpty())
						newSkill.setTechLevel(skillLevel[i]);
					if (experience != null && i < experience.length && experience[i] != null
							&& !experience[i].isEmpty())
						newSkill.setTechExperienece(experience[i]);
					if (degreeCert != null && i < degreeCert.length && degreeCert[i] != null
							&& !degreeCert[i].isEmpty())
						newSkill.setTechDegree(degreeCert[i]);
					if (techYop != null && i < techYop.length && techYop[i] != null && !techYop[i].isEmpty())
						newSkill.setTechYearOfpassing(convertStringToDate(techYop[i]));
					newSkill.setEmployeeId(employeeMaster.getId());

					newSkillsList.add(newSkill);
				}
			}
		}
		if (newWorkHistoryList != null && !newWorkHistoryList.isEmpty()) {
			workHistoryRepository.saveAll(newWorkHistoryList);
		}
		if (newSkillsList != null && !newSkillsList.isEmpty()) {
			skillsRepository.saveAll(newSkillsList);
		}
		if (deleteWorkList != null && !deleteWorkList.isEmpty()) {
			deleteWorkList.forEach(i -> {
				workHistoryRepository.deleteBywId(i.getId());
			});
		}
		if (deleteSkillsList != null && !deleteSkillsList.isEmpty()) {
			deleteSkillsList.forEach(i -> {
				skillsRepository.deletebywid(i.getId());
			});
		}

		SearchForUpdate s = employeeMasterService.searchForUpdateEmployee(employeeId);
		return s;

	}

	// method to Check the all data from SkillsMaster
	private SkillsMaster getUpdatedSkills(Long skillsId, List<SkillsMaster> updatedSkillsList) {
		if (updatedSkillsList != null) {
			for (SkillsMaster updatedSkills : updatedSkillsList) {
				Long updatedSkillsId = updatedSkills.getId();
				if (updatedSkillsId != null && updatedSkillsId.equals(skillsId)) {
					return updatedSkills;
				}
			}
		}
		return null;
	}

	// method to Check the all data from WorkHistory Master
	private WorkHistoryMaster getUpdatedWorkHistory(Long workId, List<WorkHistoryMaster> updatedWorkHistoryList) {
		if (updatedWorkHistoryList != null) {
			for (WorkHistoryMaster updatedHistory : updatedWorkHistoryList) {
				Long updatedHistoryId = updatedHistory.getId();
				if (updatedHistoryId != null && updatedHistoryId.equals(workId)) {
					return updatedHistory;
				}
			}
		}
		return null;
	}

	// method to convert String to Date
	private Date convertStringToDate(String dateStr) {
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy/MM/dd");
		try {
			return sdf.parse(dateStr);
		} catch (ParseException e) {
			e.printStackTrace();
			return null;
		}

	}

	// ADDED[E] Amulya For Employee Update
	// ADDED[s] Amulya For Employee Registration
	@Override
	@Transactional
	public EmployeeMaster saveEmployee(EmployeeMaster employee, MultipartFile profilePic, String[] major,
			String[] degree, String[] instituteName, String[] yearOfPassing, String[] pastCompanyName,
			String[] pastDepartment, String[] pastDesignation, String[] pastDateOfJoining, String[] pastReleaseDate,
			String[] projectName, String[] clientId, String[] clientCheckBox, String[] industry,
			String[] salesManagerId, String[] projectTimeFrom, String[] projectTimeTo, String[] role,
			Integer[] numberOfPeople, String[] workPlace, String[] projectDetail, String[] technicalDescription,
			String[] skillsType, String[] skillsName, String[] skillsLevel, String[] skillsExperience,
			String[] skillsDegree, String[] langaugeType, int[] speaking, int[] reading, int[] writing,
			String[] degreeCertification, String[] langYearOfpassing, String[] techYearOfpassing) {

		EmployeeMaster employeeMas = employee;
		List<WorkHistoryMaster> w = employee.getWorkHistoryMaster();
		List<SkillsMaster> z = employee.getSkillsMaster();
		employeeMas.setWorkHistoryMaster(new ArrayList<WorkHistoryMaster>());
		employeeMas.setSkillsMaster(new ArrayList<SkillsMaster>());
		Long empId = employeeRepository.count();
		employee.setId(null);
		employee.setIsOuterEmployee("0");
		List<CompareDatesForOutEmp> o = new ArrayList<>();
		List<Date> dates = employee.getWorkHistoryMaster().stream().map(i -> i.getPastDateOfJoining())
				.collect(Collectors.toList());
		if (pastDateOfJoining != null && pastDateOfJoining.length > 0)
			Arrays.asList(pastDateOfJoining).forEach(i -> {
				dates.add(convertStringToDate(i));
			});
		if (dates != null && !dates.isEmpty())
			dates.sort(Comparator.nullsFirst(Comparator.naturalOrder()));
		if (!dates.isEmpty() && dates.get(dates.size() - 1) != null) {
			employeeMas.setJoiningDate(dates.get(dates.size() - 1));
		}
		LocalDate currentDate = LocalDate.now();
		LocalDate dobLocalDate = employee.getDob().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
		Period agePeriod = Period.between(dobLocalDate, currentDate);
		employeeMas.setAge(agePeriod.getYears());
		EmployeeMaster e = employeeRepository.save(employeeMas);
		// Set SkillsMaster data for Technical Skills
		List<SkillsMaster> skillsList = new ArrayList<>();
		if (z != null && !z.isEmpty()) {
			for (SkillsMaster skillsMasters : z) {
				if ((skillsMasters.getLanguageType() != null && !skillsMasters.getLanguageType().isEmpty())
						|| (skillsMasters.getTechType() != null && !skillsMasters.getTechType().isEmpty())) {
					SkillsMaster skill = new SkillsMaster();
					if (skillsMasters.getLanguageType() != null && !skillsMasters.getLanguageType().isEmpty()) {
						skill.setLanguageType(skillsMasters.getLanguageType());
						skill.setSpeaking(skillsMasters.getSpeaking() != 5 ? skillsMasters.getSpeaking() : null);
						skill.setReading(skillsMasters.getReading() != 5 ? skillsMasters.getReading() : null);
						skill.setWriting(skillsMasters.getWriting() != 5 ? skillsMasters.getWriting() : null);
						skill.setDegreeCertification(skillsMasters.getDegreeCertification());
						skill.setYearOfpassing(skillsMasters.getYearOfpassing());
					}
					if (skillsMasters.getTechType() != null && !skillsMasters.getTechType().isEmpty()) {
						skill.setTechType(skillsMasters.getTechType());
						skill.setTechSkillName(skillsMasters.getTechSkillName());
						skill.setTechLevel(skillsMasters.getTechLevel());
						skill.setTechExperienece(skillsMasters.getTechExperienece());
						skill.setTechDegree(skillsMasters.getTechDegree());
						skill.setTechYearOfpassing(skillsMasters.getTechYearOfpassing());
					}
					skill.setEmployeeId(e.getId());
					skillsList.add(skill);

				}
			}

		}

		List<WorkHistoryMaster> workHistoryList = new ArrayList<>();
		if (w != null && !w.isEmpty()) {
			for (WorkHistoryMaster workMaster : w) {
				if ((workMaster.getMajor() != null && !workMaster.getMajor().isEmpty())
						|| (workMaster.getPastCompanyName() != null && !workMaster.getPastCompanyName().isEmpty())
						|| (workMaster.getProjectName() != null && !workMaster.getProjectName().isEmpty())
						|| (workMaster.getProfileSummery() != null && !workMaster.getProfileSummery().isEmpty())) {
					WorkHistoryMaster work = new WorkHistoryMaster();
					if (workMaster.getMajor() != null && !workMaster.getMajor().isEmpty()) {
						work.setMajor(workMaster.getMajor());
						work.setInstituteName(workMaster.getInstituteName());
						work.setDegree(workMaster.getDegree());
						work.setYearOfPassing(workMaster.getYearOfPassing());

					}
					if (workMaster.getPastCompanyName() != null && !workMaster.getPastCompanyName().isEmpty()) {
						work.setPastCompanyName(workMaster.getPastCompanyName());
						work.setPastDepartment(workMaster.getPastDepartment());
						work.setPastDesignation(workMaster.getPastDesignation());
						work.setPastDateOfJoining(workMaster.getPastDateOfJoining());
						work.setPastReleaseDate(workMaster.getPastReleaseDate());

					}

					if (workMaster.getProjectName() != null && !workMaster.getProjectName().isEmpty()) {
						work.setProfileSummery(workMaster.getProfileSummery());
						work.setProjectName(workMaster.getProjectName());
//								ClientMaster c = clientMasterRepository.findByClientName(workMaster.getClientName());
						Integer x = 0;
						if (workMaster.getCheckForClient() != null && !workMaster.getCheckForClient().equals("")) {
							x = Integer.parseInt(workMaster.getCheckForClient());
						}

						if (x == 0) {
							if (workMaster.getClientId() != null) {
								work.setClientId(workMaster.getClientId());
							}
						} else if (x == 1) {
							if (workMaster.getClientName() != null) {
								work.setClientName(workMaster.getClientName());
							}
						}
						work.setClientId(workMaster.getClientId());

//							if (workMaster.getSalesManagerId() != null)
//								workMaster.setSalesManagerId(workMaster.getSalesManagerId());
						work.setSalesManagerId(workMaster.getSalesManagerId());
						work.setIndustry(workMaster.getIndustry());
						work.setProjectTimeFrom(workMaster.getProjectTimeFrom());
						work.setProjectTimeTo(workMaster.getProjectTimeTo());
						work.setRole(workMaster.getRole());
						work.setNumberOfPeople(workMaster.getNumberOfPeople());
						work.setWorkPlace(workMaster.getWorkPlace());
						work.setProjectDetail(workMaster.getProjectDetail());
						work.setTechnicalDescription(workMaster.getTechnicalDescription());

					}
					work.setProfileSummery(workMaster.getProfileSummery());
					work.setEmployeeId(e.getId());
					workHistoryList.add(work);

				}
			}

		}

		// Set SkillsMaster data for Technical Skills
		Integer k = Math.max(skillsType != null ? skillsType.length : 0,
				langaugeType != null ? langaugeType.length : 0);
//				k = Math.max(z, projectName!=null?projectName.length:0);
		for (int i = 0; i < k; i++) {
			SkillsMaster skillsMaster = new SkillsMaster();
			if (skillsType != null && skillsType.length > i) {
				if (skillsType.length > 0) {
					skillsMaster.setTechType(skillsType[i] != null && !skillsType[i].isEmpty() ? skillsType[i] : null);
				}
				if (skillsName.length > 0) {
					skillsMaster
							.setTechSkillName(skillsName[i] != null && !skillsName[i].isEmpty() ? skillsName[i] : null);
				}
				if (skillsLevel.length > 0) {
					skillsMaster
							.setTechLevel(skillsLevel[i] != null && !skillsLevel[i].isEmpty() ? skillsLevel[i] : null);
				}
				if (skillsExperience.length > 0) {
					skillsMaster.setTechExperienece(
							skillsExperience[i] != null && !skillsExperience[i].isEmpty() ? skillsExperience[i] : null);
				}
				if (skillsDegree.length > 0) {
					skillsMaster.setTechDegree(
							skillsDegree[i] != null && !skillsDegree[i].isEmpty() ? skillsDegree[i] : null);
				}
				if (skillsDegree.length > 0) {
					skillsMaster.setTechDegree(
							skillsDegree[i] != null && !skillsDegree[i].isEmpty() ? skillsDegree[i] : null);
				}
				if (techYearOfpassing.length > 0) {
					skillsMaster.setTechYearOfpassing(techYearOfpassing[i] != null && !techYearOfpassing[i].isEmpty()
							? convertStringToDate(techYearOfpassing[i])
							: null);
				}

			}
			// Set SkillsMaster data for Language Skills
			if (langaugeType != null && langaugeType.length > i) {
				if (langaugeType.length > 0) {
					skillsMaster.setLanguageType(langaugeType[i] != null ? langaugeType[i] : null);
				}

				if (speaking.length > 0) {
					skillsMaster.setSpeaking(speaking[i] != 5 ? speaking[i] : null);
				}

				if (reading.length > 0) {
					skillsMaster.setReading(reading[i] != 5 ? reading[i] : null);
				}

				if (writing.length > 0) {
					skillsMaster.setWriting(writing[i] != 5 ? writing[i] : null);
				}

				if (degreeCertification.length > 0) {
					skillsMaster.setDegreeCertification(
							degreeCertification[i] != null && !degreeCertification[i].isEmpty() ? degreeCertification[i]
									: null);
				}

				if (langYearOfpassing.length > 0) {
					skillsMaster.setYearOfpassing(langYearOfpassing[i] != null && !langYearOfpassing[i].isEmpty()
							? convertStringToDate(langYearOfpassing[i])
							: null);
				}
			}
			skillsMaster.setEmployeeId(e.getId());
			skillsList.add(skillsMaster);
		}

		// Set WorkHistoryMaster

		Integer k1 = Math.max(major != null ? major.length : 0, pastCompanyName != null ? pastCompanyName.length : 0);
		k1 = Math.max(k1, projectName != null ? projectName.length : 0);
		// Set WorkHistoryMaster for Education Details
		for (int i = 0; i < k1; i++) {
			WorkHistoryMaster workHistoryMaster = new WorkHistoryMaster();
			if (major != null && major.length > i) {

				if (major.length > 0) {
					workHistoryMaster.setMajor(major[i] != null && !major[i].isEmpty() ? major[i] : null);
				}
				if (degree.length > 0) {
					workHistoryMaster.setDegree(degree[i] != null && !degree[i].isEmpty() ? degree[i] : null);
				}
				if (instituteName.length > 0) {
					workHistoryMaster.setInstituteName(
							instituteName[i] != null && !instituteName[i].isEmpty() ? instituteName[i] : null);
				}
				if (yearOfPassing.length > 0) {
					workHistoryMaster.setYearOfPassing(
							convertStringToDate(yearOfPassing[i]) != null && !yearOfPassing[i].isEmpty()
									? convertStringToDate(yearOfPassing[i])
									: null);
				}

			}

			// Set WorkHistoryMaster for past company Details
			if (pastCompanyName != null && pastCompanyName.length > i) {
				if (pastCompanyName.length > 0) {
					workHistoryMaster.setPastCompanyName(
							pastCompanyName[i] != null && !pastCompanyName[i].isEmpty() ? pastCompanyName[i] : null);
				}
				if (pastDepartment.length > 0) {
					workHistoryMaster.setPastDepartment(
							pastDepartment[i] != null && !pastDepartment[i].isEmpty() ? pastDepartment[i] : null);
				}
				if (pastDesignation.length > 0) {
					workHistoryMaster.setPastDesignation(
							pastDesignation[i] != null && !pastDesignation[i].isEmpty() ? pastDesignation[i] : null);
				}

				if (pastDateOfJoining.length > 0) {
					workHistoryMaster.setPastDateOfJoining(
							pastDateOfJoining[i] != null ? convertStringToDate(pastDateOfJoining[i]) : null);
				}

//					if (pastDateOfJoining.length > 0) {
//						workHistoryMaster.setPastDateOfJoining(
//								convertStringToDate(pastDateOfJoining[i]) != null && !pastDateOfJoining[i].isEmpty()
//										? convertStringToDate(pastDateOfJoining[i])
//										: null);
//					}

				if (pastReleaseDate.length > 0) {
					workHistoryMaster.setPastReleaseDate(
							pastReleaseDate[i] != null ? convertStringToDate(pastReleaseDate[i]) : null);
				}

//					if (pastReleaseDate.length > 0) {
//						workHistoryMaster.setPastReleaseDate(
//								convertStringToDate(pastReleaseDate[i]) != null && !pastReleaseDate[i].isEmpty()
//										? convertStringToDate(pastReleaseDate[i])
//										: null);
//					}
			}
			// Set WorkHistoryMaster for project Details
			if (projectName != null && projectName.length > i) {
				if (projectName.length > 0) {
					workHistoryMaster.setProjectName(
							projectName[i] != null && !projectName[i].isEmpty() ? projectName[i] : null);
				}
				if (industry.length > 0) {
					workHistoryMaster.setIndustry(industry[i] != null && !industry[i].isEmpty() ? industry[i] : null);
				}
				Integer clientCheck = 0;
				if (clientCheckBox.length > 0 && clientCheckBox[i] != null && !clientCheckBox[i].equals("")) {
					clientCheck = Integer.parseInt(clientCheckBox[i]);
				}

				if (clientCheck == 1) {
					if (clientId != null && clientId.length > 0 && clientId[i] != null && !clientId[i].isEmpty()) {
						workHistoryMaster.setClientName(clientId[i]);
					}
				} else if (clientCheck == 0) {
					if (clientId != null && clientId.length > 0 && clientId[i] != null && !clientId[i].isEmpty()) {
						workHistoryMaster.setClientId(Integer.parseInt(clientId[i]));
					}
				}

				if (projectTimeFrom.length > 0) {
					workHistoryMaster.setProjectTimeFrom(
							projectTimeFrom[i] != null ? convertStringToDate(projectTimeFrom[i]) : null);
				}

				if (projectTimeTo.length > 0) {
					workHistoryMaster
							.setProjectTimeTo(projectTimeTo[i] != null ? convertStringToDate(projectTimeTo[i]) : null);
				}
				if (salesManagerId != null && salesManagerId.length > 0 && !Arrays.asList(salesManagerId).isEmpty()
						&& salesManagerId[i] != null && !salesManagerId[i].isEmpty())
					workHistoryMaster.setSalesManagerId(Integer.parseInt(salesManagerId[i]));
				if (role.length > 0) {
					workHistoryMaster.setRole(role[i] != null && !role[i].isEmpty() ? role[i] : null);
				}
				if (numberOfPeople.length > 0) {
					if (numberOfPeople[i] != null && numberOfPeople[i] != 0) {
						workHistoryMaster.setNumberOfPeople(numberOfPeople[i]);
					} else {
						workHistoryMaster.setNumberOfPeople(null);
					}
				}

				if (workPlace.length > 0) {
					workHistoryMaster
							.setWorkPlace(workPlace[i] != null && !workPlace[i].isEmpty() ? workPlace[i] : null);
				}
				if (projectDetail.length > 0) {
					workHistoryMaster.setProjectDetail(
							projectDetail[i] != null && !projectDetail[i].isEmpty() ? projectDetail[i] : null);
				}
				if (technicalDescription.length > 0) {
					workHistoryMaster.setTechnicalDescription(
							technicalDescription[i] != null && !technicalDescription[i].isEmpty()
									? technicalDescription[i]
									: null);
				}

			}
			workHistoryMaster.setEmployeeId(e.getId());
			workHistoryList.add(workHistoryMaster);
		}

		// Save SkillsMaster and WorkHistoryMaster entities
		skillsRepository.saveAll(skillsList);
		workHistoryRepository.saveAll(workHistoryList);

		// Save the EmployeeMaster entity and return the saved instance
		return e;
	}

	@Override
	public SearchForUpdate searchForUpdateEmployee(String id) {

		EmployeeMaster employeeMaster = employeeRepository.findEmpById(id);

		SearchForUpdate s = null;

		if (employeeMaster != null) {

			s = new SearchForUpdate();

			s.setId(employeeMaster.getId());
			s.setEmp_id(employeeMaster.getEmp_id() != null ? employeeMaster.getEmp_id() : "");
			s.setFirstName(employeeMaster.getFirstName() != null ? employeeMaster.getFirstName() : "");
			s.setMiddleName(employeeMaster.getMiddleName() != null ? employeeMaster.getMiddleName() : "");
			s.setLastName(employeeMaster.getLastName() != null ? employeeMaster.getLastName() : "ntg");
			s.setFullNameF(employeeMaster.getFullNameFurigana() != null ? employeeMaster.getFullNameFurigana() : "");
			s.setMaritalStatus(employeeMaster.getMaritalStatus() != null ? employeeMaster.getMaritalStatus() : "");
			s.setIsWorking(employeeMaster.getIsWorking());
			s.setAddress(employeeMaster.getAddress() != null ? employeeMaster.getAddress() : "");
			s.setGender(employeeMaster.getGender() != null ? employeeMaster.getGender() : "");
			s.setPassword(employeeMaster.getPassword() != null ? employeeMaster.getPassword() : "");
			s.setNationality(employeeMaster.getNationality() != null ? employeeMaster.getNationality() : "");
//							s.setAge(calculateAge(employeeMaster.getDob().toString().substring(0, 10)));
			/* s.setAge(employeeMaster.getAge() != null ? employeeMaster.getAge() : 0); */
			s.setDob(employeeMaster.getDob());
			s.setPanCardNo(employeeMaster.getPanCardNo() != null ? employeeMaster.getPanCardNo() : "");
			s.setPersonalEmailId(
					employeeMaster.getPersonalEmailId() != null ? employeeMaster.getPersonalEmailId() : "");
			/*
			 * s.setAvailableFrom(employeeMaster.getAvailableFrom() != null ?
			 * formatDate(employeeMaster.getAvailableFrom().toString()) : "yyyy/mm/dd");
			 */
			s.setEmailId(employeeMaster.getEmailId() != null ? employeeMaster.getEmailId() : "");
//							s.setProfilePicPath(employeeMaster.getProfilePicPath() != null ? employeeMaster.getProfilePicPath() : "");
			s.setMobileNumber(employeeMaster.getMobileNumber() != null ? employeeMaster.getMobileNumber() : "");
			s.setCity(employeeMaster.getCity() != null ? employeeMaster.getCity() : "");
			s.setAddress(employeeMaster.getAddress() != null ? employeeMaster.getAddress() : "");
			s.setPostalCode(employeeMaster.getPostalCode() != null ? employeeMaster.getPostalCode() : null);
			s.setNearestStation(employeeMaster.getNearestStation() != null ? employeeMaster.getNearestStation() : "");
			s.setCountry(employeeMaster.getCountry() != null ? employeeMaster.getCountry() : "");
			s.setVisaType(employeeMaster.getVisaType() != null ? employeeMaster.getVisaType() : "");
			s.setDepartment(employeeMaster.getDepartment() != null ? employeeMaster.getDepartment() : "");
			s.setCurrent_experience(
					employeeMaster.getCurrent_experience() != null ? employeeMaster.getCurrent_experience() : "");
			s.setVisaExpiry(employeeMaster.getVisaExpiry());
			s.setEmployeeRole(employeeMaster.getEmployeeRole() != null ? employeeMaster.getEmployeeRole() : "");
			s.setEmployeeType(employeeMaster.getEmployeeType() != null ? employeeMaster.getEmployeeType() : "");
			s.setAddress(employeeMaster.getAddress() != null ? employeeMaster.getAddress() : "");
			s.setState(employeeMaster.getState() != null ? employeeMaster.getState() : "");
			s.setSkypeId(employeeMaster.getSkypeId() != null ? employeeMaster.getSkypeId() : "");
			List<String> profileSummary = new ArrayList<>();
			List<EducationDetalisForUpdate> eduationalDetailsForUpdate = new ArrayList<>();
			List<PastEmployeerForUpdate> pastEmployeerForUpdates = new ArrayList<>();
			List<ProjectExpForUpdate> projectExpForUpdates = new ArrayList<>();
			employeeMaster.getWorkHistoryMaster().forEach(i -> {
				if (i.getProfileSummery() != null && !i.getProfileSummery().isEmpty()) {
					profileSummary.add(i.getProfileSummery());
				}

				if (i.getInstituteName() != null && !i.getInstituteName().equals("")) {
					EducationDetalisForUpdate e = new EducationDetalisForUpdate();
					e.setId(i.getId());
					e.setDegree(i.getDegree() != null ? i.getDegree() : "");
					e.setInstituteName(i.getInstituteName() != null ? i.getInstituteName() : "");
					e.setMajor(i.getMajor() != null ? i.getMajor() : "");
					e.setYearOfPassing(i.getYearOfPassing());
					eduationalDetailsForUpdate.add(e);
				}

				if (i.getPastCompanyName() != null && !i.getPastCompanyName().equals("")) {
					PastEmployeerForUpdate p = new PastEmployeerForUpdate();

					p.setId(i.getId());
					p.setPastCompanyName(i.getPastCompanyName() != null ? i.getPastCompanyName() : "");
					p.setPastDepartment(i.getPastDepartment() != null ? i.getPastDepartment() : "");
					p.setPastDesignation(i.getPastDesignation() != null ? i.getPastDesignation() : "");
					p.setPastDateOfJoining(i.getPastDateOfJoining());
					p.setPastReleaseDate(i.getPastReleaseDate());
					pastEmployeerForUpdates.add(p);
				}

				if (i.getProjectName() != null && !i.getProjectName().equals("")) {
					ProjectExpForUpdate pr = new ProjectExpForUpdate();

					pr.setId(i.getId());
					pr.setProjectName(i.getProjectName() != null ? i.getProjectName() : "");
					pr.setIndustry(i.getIndustry() != null ? i.getIndustry() : "");
					Boolean checkFlag = false;
					String clientName = workHistoryMasterRepo.selectClientName(i.getId());
					String clientNames = "";
					if (clientName != null && !clientName.isEmpty()) {
						clientNames = clientName;
						checkFlag = true;
					} else {
						clientNames = i.getClientId() != null ? i.getClientId().toString() : "";
						checkFlag = false;
					}
					pr.setFlageCheck(checkFlag);
					pr.setClientName(clientNames);
					// pr.setClientName(i.getClientId() != null ? i.getClientId().toString() : "");
					pr.setSalesManagerId(i.getSalesManagerId() != null ? i.getSalesManagerId().toString() : "");
					pr.setRole(i.getRole() != null ? i.getRole() : "");
					pr.setProjectDetails(i.getProjectDetail() != null ? i.getProjectDetail() : "");
					pr.setNoOfPeople(i.getNumberOfPeople() != null ? i.getNumberOfPeople().toString() : "");
					pr.setWorkplace(i.getWorkPlace() != null ? i.getWorkPlace() : "");
					pr.setTechDesc(i.getTechnicalDescription() != null ? i.getTechnicalDescription() : "");
					pr.setProjectDetails(i.getProjectDetail() != null ? i.getProjectDetail() : "");
					pr.setStartTimePeriod(i.getProjectTimeFrom() != null ? i.getProjectTimeFrom() : null);
					pr.setEndTimePeriod(i.getProjectTimeTo() != null ? i.getProjectTimeTo() : null);
					pr.setStartTimePeriod(i.getProjectTimeFrom() != null ? i.getProjectTimeFrom() : null);
					pr.setEndTimePeriod(i.getProjectTimeTo() != null ? i.getProjectTimeTo() : null);

					if (i.getSalesManagerId() != null) {
						EmployeeMaster e = employeeRepository
								.findById(Long.parseLong(i.getSalesManagerId().toString()));
						if (e != null) {
							String firstName = e.getFirstName();
							String middleName = e.getMiddleName() != null ? e.getMiddleName() : "";
							String lastName = e.getLastName() != null ? e.getLastName() : "";

							pr.setSalesManager(firstName + " " + middleName + " " + lastName);
						}
					}

					projectExpForUpdates.add(pr);
				}

			});
			s.setProfileSummary(profileSummary != null && !profileSummary.isEmpty() ? profileSummary.get(0) : "");

//							Collections.sort(pastEmployeerForUpdates, new Comparator<PastEmployeerForUpdate>() {
//					            @Override
//					            public int compare(PastEmployeerForUpdate o1, PastEmployeerForUpdate o2) {
//					                Date date1 = o1.getPastReleaseDate();
//					                Date date2 = o2.getPastReleaseDate();
//					                if (date1 == null && date2 == null) {
//					                    return 0; // Both are equal
//					                } else if (date1 == null) {
//					                    return -1; // o1 comes before o2
//					                } else if (date2 == null) {
//					                    return 1; // o2 comes before o1
//					                } else {
//					                    // Compare the release dates
//					                    return date2.compareTo(date1);
//					                }
//					                
//					            }
//					        });

			// Calculate the total years of experience
			String yearOfExp = calculateTotalExperience(pastEmployeerForUpdates);
			s.setTotalyearOfExp(yearOfExp + " years");
			// for (PastEmployeerForUpdate project : pastEmployeerForUpdates) {
			// System.out.println(project.getPastReleaseDate());
			// }

			Map<Integer, String> levels = new HashMap<>();
			levels.put(0, "NA");
			levels.put(1, "Beginner");
			levels.put(2, "Intermediate");
			levels.put(3, "Advanced");
			List<LanguageSkillForUpdate> languageSkillForUpdate = new ArrayList<>();
			List<TechnicalSkillForUpdate> technicalSkillForUpdates = new ArrayList<>();

			employeeMaster.getSkillsMaster().forEach(j -> {

				if (j.getLanguageType() != null && !j.getLanguageType().equals("")) {
					LanguageSkillForUpdate l = new LanguageSkillForUpdate();
					l.setId(j.getId());
					l.setLanguage(j.getLanguageType() != null ? j.getLanguageType() : "");
					l.setReading(j.getReading() != null ? levels.get(j.getReading()) + "" : "");
					l.setSpeaking(j.getSpeaking() != null ? levels.get(j.getSpeaking()) + "" : "");
					l.setWriting(j.getWriting() != null ? levels.get(j.getWriting()) + "" : "");
					l.setCert(j.getDegreeCertification() != null ? j.getDegreeCertification() : "");
					l.setYearOfPassing(j.getYearOfpassing());
					languageSkillForUpdate.add(l);

				}
				if (j.getTechType() != null && !j.getTechType().equals("")) {
					TechnicalSkillForUpdate t = new TechnicalSkillForUpdate();
					t.setId(j.getId());
					t.setType(j.getTechType() != null ? j.getTechType() : "");
					t.setSkillName(j.getTechSkillName() != null ? j.getTechSkillName() : "");
					t.setExperience(j.getTechExperienece() != null ? j.getTechExperienece() : "");
					t.setCert(j.getTechDegree() != null ? j.getTechDegree() : "");
					t.setLevel(j.getTechLevel() != null ? j.getTechLevel() : "");
					t.setYearOfPassingTech(j.getTechYearOfpassing());
					technicalSkillForUpdates.add(t);
				}

			});

			if (eduationalDetailsForUpdate.isEmpty()) {
				eduationalDetailsForUpdate.add(new EducationDetalisForUpdate());
			}
			if (languageSkillForUpdate.isEmpty()) {
				languageSkillForUpdate.add(new LanguageSkillForUpdate());
			}
			if (technicalSkillForUpdates.isEmpty()) {
				technicalSkillForUpdates.add(new TechnicalSkillForUpdate());
			}
			if (pastEmployeerForUpdates.isEmpty()) {
				pastEmployeerForUpdates.add(new PastEmployeerForUpdate());
			}
			if (projectExpForUpdates.isEmpty()) {
				ProjectExpForUpdate p = new ProjectExpForUpdate();
				p.setFlageCheck(false);
				projectExpForUpdates.add(p);
			}

			s.setEducationalDetails(eduationalDetailsForUpdate);
			s.setLanguageSkills(languageSkillForUpdate);
			s.setTechnicalSkills(technicalSkillForUpdates);
			s.setPastEmployeer(pastEmployeerForUpdates);
			s.setProjectExp(projectExpForUpdates);
		}
		return s;

	}

	@Override
	public SearchForUpdate searchForProfileEmployee(String id) {

		EmployeeMaster employeeMaster = employeeRepository.findEmpById(id);

		SearchForUpdate s = null;

		if (employeeMaster != null) {

			s = new SearchForUpdate();

			s.setId(employeeMaster.getId());
			s.setEmp_id(employeeMaster.getEmp_id() != null ? employeeMaster.getEmp_id() : "");
			s.setFirstName(employeeMaster.getFirstName() != null ? employeeMaster.getFirstName() : "");
			s.setMiddleName(employeeMaster.getMiddleName() != null ? employeeMaster.getMiddleName() : "");
			s.setPassword(employeeMaster.getPassword() != null ? employeeMaster.getPassword() : "");
			s.setLastName(employeeMaster.getLastName() != null ? employeeMaster.getLastName() : "");
			s.setFullNameF(employeeMaster.getFullNameFurigana() != null ? employeeMaster.getFullNameFurigana() : "");
			s.setMaritalStatus(employeeMaster.getMaritalStatus() != null ? employeeMaster.getMaritalStatus() : "");
			s.setIsWorking(employeeMaster.getIsWorking());
			s.setAddress(employeeMaster.getAddress() != null ? employeeMaster.getAddress() : "");
			s.setGender(employeeMaster.getGender() != null ? employeeMaster.getGender() : "");
			s.setNationality(employeeMaster.getNationality() != null ? employeeMaster.getNationality() : "");
//							s.setAge(calculateAge(employeeMaster.getDob().toString().substring(0, 10)));
			/* s.setAge(employeeMaster.getAge() != null ? employeeMaster.getAge() : 0); */
			s.setDob(employeeMaster.getDob());

			s.setPanCardNo(employeeMaster.getPanCardNo() != null ? employeeMaster.getPanCardNo() : "");
			s.setPersonalEmailId(
					employeeMaster.getPersonalEmailId() != null ? employeeMaster.getPersonalEmailId() : "");
			s.setSkypeId(employeeMaster.getSkypeId() != null ? employeeMaster.getSkypeId() : "");
			/*
			 * s.setAvailableFrom(employeeMaster.getAvailableFrom() != null ?
			 * formatDate(employeeMaster.getAvailableFrom().toString()) : "yyyy/mm/dd");
			 */
			s.setEmailId(employeeMaster.getEmailId() != null ? employeeMaster.getEmailId() : "");
//							s.setProfilePicPath(employeeMaster.getProfilePicPath() != null ? employeeMaster.getProfilePicPath() : "");
			s.setMobileNumber(employeeMaster.getMobileNumber() != null ? employeeMaster.getMobileNumber() : "");
			s.setCity(employeeMaster.getCity() != null ? employeeMaster.getCity() : "");
			s.setAddress(employeeMaster.getAddress() != null ? employeeMaster.getAddress() : "");
			s.setPostalCode(employeeMaster.getPostalCode() != null ? employeeMaster.getPostalCode() : null);
			s.setNearestStation(employeeMaster.getNearestStation() != null ? employeeMaster.getNearestStation() : "");
			s.setCountry(employeeMaster.getCountry() != null ? employeeMaster.getCountry() : "");
			s.setVisaType(employeeMaster.getVisaType() != null ? employeeMaster.getVisaType() : "");
			s.setDepartment(employeeMaster.getDepartment() != null ? employeeMaster.getDepartment() : "");
			s.setCurrent_experience(
					employeeMaster.getCurrent_experience() != null ? employeeMaster.getCurrent_experience() : "");
			s.setVisaExpiry(employeeMaster.getVisaExpiry());
			s.setEmployeeRole(employeeMaster.getEmployeeRole() != null ? employeeMaster.getEmployeeRole() : "");
			s.setEmployeeType(employeeMaster.getEmployeeType() != null ? employeeMaster.getEmployeeType() : "");
			s.setAddress(employeeMaster.getAddress() != null ? employeeMaster.getAddress() : "");
			s.setState(employeeMaster.getState() != null ? employeeMaster.getState() : "");
			List<String> profileSummary = new ArrayList<>();
			List<EducationDetalisForUpdate> eduationalDetailsForUpdate = new ArrayList<>();
			List<PastEmployeerForUpdate> pastEmployeerForUpdates = new ArrayList<>();
			List<ProjectExpForUpdate> projectExpForUpdates = new ArrayList<>();
			employeeMaster.getWorkHistoryMaster().forEach(i -> {
				if (i.getProfileSummery() != null && !i.getProfileSummery().isEmpty()) {
					profileSummary.add(i.getProfileSummery());
				}

				if (i.getInstituteName() != null && !i.getInstituteName().equals("")) {
					EducationDetalisForUpdate e = new EducationDetalisForUpdate();
					e.setId(i.getId());
					e.setDegree(i.getDegree() != null ? i.getDegree() : "");
					e.setInstituteName(i.getInstituteName() != null ? i.getInstituteName() : "");
					e.setMajor(i.getMajor() != null ? i.getMajor() : "");
					e.setYearOfPassing(i.getYearOfPassing());
					eduationalDetailsForUpdate.add(e);
				}

				if (i.getPastCompanyName() != null && !i.getPastCompanyName().equals("")) {
					PastEmployeerForUpdate p = new PastEmployeerForUpdate();

					p.setId(i.getId());
					p.setPastCompanyName(i.getPastCompanyName() != null ? i.getPastCompanyName() : "");
					p.setPastDepartment(i.getPastDepartment() != null ? i.getPastDepartment() : "");
					p.setPastDesignation(i.getPastDesignation() != null ? i.getPastDesignation() : "");
					p.setPastDateOfJoining(i.getPastDateOfJoining());
					p.setPastReleaseDate(i.getPastReleaseDate());
					pastEmployeerForUpdates.add(p);
				}

				if (i.getProjectName() != null && !i.getProjectName().equals("")) {
					ProjectExpForUpdate pr = new ProjectExpForUpdate();

					pr.setId(i.getId());
					pr.setProjectName(i.getProjectName() != null ? i.getProjectName() : "");
					pr.setIndustry(i.getIndustry() != null ? i.getIndustry() : "");
					Boolean checkFlag = false;
					String clientName = workHistoryMasterRepo.selectClientName(i.getId());
					String clientNames = "";
					if (clientName != null && !clientName.isEmpty()) {
						clientNames = clientName;
						checkFlag = true;
					} else {
						clientNames = i.getClientId() != null ? i.getClientId().toString() : "";
						checkFlag = false;
					}
					pr.setFlageCheck(checkFlag);
					pr.setClientName(clientNames);
					pr.setSalesManagerId(i.getSalesManagerId() != null ? i.getSalesManagerId().toString() : "");
					pr.setRole(i.getRole() != null ? i.getRole() : "");
					pr.setProjectDetails(i.getProjectDetail() != null ? i.getProjectDetail() : "");
					pr.setNoOfPeople(i.getNumberOfPeople() != null ? i.getNumberOfPeople().toString() : "");
					pr.setWorkplace(i.getWorkPlace() != null ? i.getWorkPlace() : "");
					pr.setTechDesc(i.getTechnicalDescription() != null ? i.getTechnicalDescription() : "");
					pr.setProjectDetails(i.getProjectDetail() != null ? i.getProjectDetail() : "");
					pr.setStartTimePeriod(i.getProjectTimeFrom() != null ? i.getProjectTimeFrom() : null);
					pr.setEndTimePeriod(i.getProjectTimeTo() != null ? i.getProjectTimeTo() : null);
					pr.setStartTimePeriod(i.getProjectTimeFrom() != null ? i.getProjectTimeFrom() : null);
					pr.setEndTimePeriod(i.getProjectTimeTo() != null ? i.getProjectTimeTo() : null);

					if (i.getSalesManagerId() != null) {
						EmployeeMaster e = employeeRepository
								.findById(Long.parseLong(i.getSalesManagerId().toString()));
						if (e != null) {
							String firstName = e.getFirstName();
							String middleName = e.getMiddleName() != null ? e.getMiddleName() : "";
							String lastName = e.getLastName() != null ? e.getLastName() : "";

							pr.setSalesManager(firstName + " " + middleName + " " + lastName);
						}
					}

					projectExpForUpdates.add(pr);
				}

			});
			s.setProfileSummary(profileSummary != null && !profileSummary.isEmpty() ? profileSummary.get(0) : "");

//							Collections.sort(pastEmployeerForUpdates, new Comparator<PastEmployeerForUpdate>() {
//					            @Override
//					            public int compare(PastEmployeerForUpdate o1, PastEmployeerForUpdate o2) {
//					                Date date1 = o1.getPastReleaseDate();
//					                Date date2 = o2.getPastReleaseDate();
//					                if (date1 == null && date2 == null) {
//					                    return 0; // Both are equal
//					                } else if (date1 == null) {
//					                    return -1; // o1 comes before o2
//					                } else if (date2 == null) {
//					                    return 1; // o2 comes before o1
//					                } else {
//					                    // Compare the release dates
//					                    return date2.compareTo(date1);
//					                }
//					                
//					            }
//					        });

			// Calculate the total years of experience
			String yearOfExp = calculateTotalExperience(pastEmployeerForUpdates);
			s.setTotalyearOfExp(yearOfExp + " years");
			// for (PastEmployeerForUpdate project : pastEmployeerForUpdates) {
			// System.out.println(project.getPastReleaseDate());
			// }

			Map<Integer, String> levels = new HashMap<>();
			levels.put(0, "NA");
			levels.put(1, "Beginner");
			levels.put(2, "Intermediate");
			levels.put(3, "Advanced");
			List<LanguageSkillForUpdate> languageSkillForUpdate = new ArrayList<>();
			List<TechnicalSkillForUpdate> technicalSkillForUpdates = new ArrayList<>();

			employeeMaster.getSkillsMaster().forEach(j -> {

				if (j.getLanguageType() != null && !j.getLanguageType().equals("")) {
					LanguageSkillForUpdate l = new LanguageSkillForUpdate();
					l.setId(j.getId());
					l.setLanguage(j.getLanguageType() != null ? j.getLanguageType() : "");
					l.setReading(j.getReading() != null ? levels.get(j.getReading()) + "" : "");
					l.setSpeaking(j.getSpeaking() != null ? levels.get(j.getSpeaking()) + "" : "");
					l.setWriting(j.getWriting() != null ? levels.get(j.getWriting()) + "" : "");
					l.setCert(j.getDegreeCertification() != null ? j.getDegreeCertification() : "");
					l.setYearOfPassing(j.getYearOfpassing());
					languageSkillForUpdate.add(l);

				}
				if (j.getTechType() != null && !j.getTechType().equals("")) {
					TechnicalSkillForUpdate t = new TechnicalSkillForUpdate();
					t.setId(j.getId());
					t.setType(j.getTechType() != null ? j.getTechType() : "");
					t.setSkillName(j.getTechSkillName() != null ? j.getTechSkillName() : "");
					t.setExperience(j.getTechExperienece() != null ? j.getTechExperienece() : "");
					t.setCert(j.getTechDegree() != null ? j.getTechDegree() : "");
					t.setLevel(j.getTechLevel() != null ? j.getTechLevel() : "");
					t.setYearOfPassingTech(j.getTechYearOfpassing());
					technicalSkillForUpdates.add(t);
				}

			});

			if (eduationalDetailsForUpdate.isEmpty()) {
				eduationalDetailsForUpdate.add(new EducationDetalisForUpdate());
			}
			if (languageSkillForUpdate.isEmpty()) {
				languageSkillForUpdate.add(new LanguageSkillForUpdate());
			}
			if (technicalSkillForUpdates.isEmpty()) {
				technicalSkillForUpdates.add(new TechnicalSkillForUpdate());
			}
			if (pastEmployeerForUpdates.isEmpty()) {
				pastEmployeerForUpdates.add(new PastEmployeerForUpdate());
			}
			if (projectExpForUpdates.isEmpty()) {
				ProjectExpForUpdate p = new ProjectExpForUpdate();
				p.setFlageCheck(false);
				projectExpForUpdates.add(p);
			}

			s.setEducationalDetails(eduationalDetailsForUpdate);
			s.setLanguageSkills(languageSkillForUpdate);
			s.setTechnicalSkills(technicalSkillForUpdates);
			s.setPastEmployeer(pastEmployeerForUpdates);
			s.setProjectExp(projectExpForUpdates);
		}
		return s;

	}

	// ADDED[E] Amulya For Employee Registration
	@Autowired
	OuterEmployeeMasterRepository outerEmployeeMasterRepository;

	@Override
	public OuterEmpViewData outerEmpView(String empid, String id) throws Exception {
		if (empid == null || id == null)
			throw new Exception("id or empId is not present");
		Optional<OuterEmployeeMaster> outerEmp = Optional.of(outerEmployeeMasterRepository.findById(empid))
				.orElseThrow(() -> new Exception("Outer emp not present"));

		OuterEmpViewData outerEmpViewData = new OuterEmpViewData();
		if (outerEmp.get().getEmployeeMaster() != null) {
			outerEmpViewData.setName(outerEmp.get().getEmployeeMaster().getFirstName() != null
					? outerEmp.get().getEmployeeMaster().getFirstName()
					: "" + " " + outerEmp.get().getEmployeeMaster().getMiddleName() != null
							? outerEmp.get().getEmployeeMaster().getMiddleName()
							: "" + " " + outerEmp.get().getEmployeeMaster().getLastName() != null
									? outerEmp.get().getEmployeeMaster().getLastName()
									: "");
			outerEmpViewData.setGender(outerEmp.get().getEmployeeMaster().getGender() != null
					? outerEmp.get().getEmployeeMaster().getGender()
					: "");
			outerEmpViewData.setId(outerEmp.get().getEmployeeMaster().getId());
			outerEmpViewData.setAge(outerEmp.get().getEmployeeMaster().getAge() != null
					? outerEmp.get().getEmployeeMaster().getAge().toString()
					: "");
			outerEmpViewData.setEctcInd(
					outerEmp.get().getExpectedCtcInIndia() != null ? outerEmp.get().getExpectedCtcInIndia() : "");
			outerEmpViewData.setDob(outerEmp.get().getEmployeeMaster().getDob() != null
					? outerEmp.get().getEmployeeMaster().getDob().toString().replace('-', '/')
					: "");
			outerEmpViewData.setMaritalStatus(outerEmp.get().getEmployeeMaster().getMaritalStatus() != null
					? outerEmp.get().getEmployeeMaster().getMaritalStatus()
					: "");
			outerEmpViewData.setVisaType(outerEmp.get().getEmployeeMaster().getVisaType() != null
					? outerEmp.get().getEmployeeMaster().getVisaType()
					: "");
			outerEmpViewData.setTotalExp(outerEmp.get().getEmployeeMaster().getCurrent_experience() != null
					? outerEmp.get().getEmployeeMaster().getCurrent_experience()
					: "");
			outerEmpViewData.setMobileNo(outerEmp.get().getEmployeeMaster().getMobileNumber() != null
					? outerEmp.get().getEmployeeMaster().getMobileNumber()
					: "");
			outerEmpViewData.setEmailId(outerEmp.get().getEmployeeMaster().getEmailId() != null
					? outerEmp.get().getEmployeeMaster().getEmailId()
					: "");
			outerEmpViewData.setCurrentVisa(outerEmp.get().getEmployeeMaster().getCurrentVisaStatus() != null
					? outerEmp.get().getEmployeeMaster().getCurrentVisaStatus()
					: "");
			outerEmpViewData.setValidFrom(outerEmp.get().getEmployeeMaster().getVisaValidFrom() != null
					? outerEmp.get().getEmployeeMaster().getVisaValidFrom().toString().replace("-", "/")
					: "");
			outerEmpViewData.setValidUpto(outerEmp.get().getEmployeeMaster().getVisaValidTo() != null
					? outerEmp.get().getEmployeeMaster().getVisaValidTo().toString().replace("-", "/")
					: "");
			outerEmpViewData.setEducation(outerEmp.get().getEmployeeMaster().getQualification() != null
					? outerEmp.get().getEmployeeMaster().getQualification()
					: "");
			outerEmpViewData.setNationality(outerEmp.get().getEmployeeMaster().getNationality() != null
					? outerEmp.get().getEmployeeMaster().getNationality()
					: "");
			outerEmpViewData.setEducation(outerEmp.get().getEmployeeMaster().getQualification() != null
					? outerEmp.get().getEmployeeMaster().getQualification()
					: "");
			String inJpn = outerEmp.get().getEmployeeMaster().getInJapan() != null
					&& outerEmp.get().getEmployeeMaster().getInJapan().equals("1") ? "Yes" : "No";
			outerEmpViewData.setInJpn(inJpn);
			outerEmpViewData.setAddress(outerEmp.get().getEmployeeMaster().getAddress() != null
					? outerEmp.get().getEmployeeMaster().getAddress()
					: "");
			outerEmpViewData.setAvailableFrom(outerEmp.get().getEmployeeMaster().getAvailableFrom() != null
					? outerEmp.get().getEmployeeMaster().getAvailableFrom().toString().replace("-", "/")
					: "");
			outerEmpViewData.setNearestStn(outerEmp.get().getEmployeeMaster().getNearestStation() != null
					? outerEmp.get().getEmployeeMaster().getNearestStation().toString()
					: "");
		}
		outerEmpViewData
				.setReferredBy(outerEmp.get().getReferredBy() != null && !outerEmp.get().getReferredBy().isEmpty()
						? outerEmp.get().getReferredBy()
						: "");
		outerEmpViewData.setCurrentLocation(outerEmp.get().getLocation() != null ? outerEmp.get().getLocation() : "");
		outerEmpViewData.setEmailId(outerEmp.get().getPersonalEmail() != null ? outerEmp.get().getPersonalEmail() : "");
		outerEmpViewData.setCurrentCtcJpn(
				outerEmp.get().getCurrentCtcInJapan() != null ? outerEmp.get().getCurrentCtcInJapan() : "");

		outerEmpViewData.setReferredBy(outerEmp.get().getReferredBy() != null ? outerEmp.get().getReferredBy() : "");
		outerEmpViewData
				.setAgeOfKids(outerEmp.get().getAgeOfKids() != null ? outerEmp.get().getAgeOfKids().toString() : "");
		outerEmpViewData.setExpJapan(
				outerEmp.get().getExperienceInJapan() != null ? outerEmp.get().getExperienceInJapan() : "");
		outerEmpViewData.setEducation(outerEmp.get().getEmployeeMaster().getQualification() != null
				? outerEmp.get().getEmployeeMaster().getQualification()
				: "");
		outerEmpViewData.setPrefWorkLoc(
				outerEmp.get().getPrefWorkLocation() != null ? outerEmp.get().getPrefWorkLocation() : "");
		outerEmpViewData.setSpecialization(
				outerEmp.get().getSpecialization() != null ? outerEmp.get().getSpecialization().toString() : "");
		outerEmpViewData.setSkypeId(outerEmp.get().getSkypeId() != null ? outerEmp.get().getSkypeId() : "");

		outerEmpViewData.setCurrentEmployer(
				outerEmp.get().getCurrentEmployerName() != null ? outerEmp.get().getCurrentEmployerName() : "");
		outerEmpViewData.setLikesCurrentJob(
				outerEmp.get().getLikeInCurrentJob() != null ? outerEmp.get().getLikeInCurrentJob() : "");
		outerEmpViewData.setEctcJpn(
				outerEmp.get().getExpectedCtcInJapan() != null ? outerEmp.get().getExpectedCtcInJapan() : "");
		outerEmpViewData.setCurrentAspiration(
				outerEmp.get().getCareerAspiration() != null ? outerEmp.get().getCareerAspiration() : "");
		outerEmpViewData.setDislikesCurrentJob(
				outerEmp.get().getDislikeInCurrentJob() != null ? outerEmp.get().getDislikeInCurrentJob() : "");
		outerEmpViewData
				.setNoticePeriod(outerEmp.get().getNoticePeriod() != null ? outerEmp.get().getNoticePeriod() : "");
		outerEmpViewData.setFutureJobProfile(
				outerEmp.get().getFutureJobProfile() != null ? outerEmp.get().getFutureJobProfile() : "");
		outerEmpViewData
				.setBuyoutOption(outerEmp.get().getBuyoutOption() != null ? outerEmp.get().getBuyoutOption() : "");
		outerEmpViewData.setCurrentCtcIndia(
				outerEmp.get().getCurrentCtcInIndia() != null ? outerEmp.get().getCurrentCtcInIndia() : "");
		outerEmpViewData.setEctcJpn(
				outerEmp.get().getExpectedCtcInJapan() != null ? outerEmp.get().getExpectedCtcInJapan() : "");
		outerEmpViewData
				.setOfferInHand(outerEmp.get().getOffersInHand() != null ? outerEmp.get().getOffersInHand() : "");
		outerEmpViewData.setProfileStatus(
				outerEmp.get().getProfileStatus() != null ? outerEmp.get().getProfileStatus().toString() : "");
		outerEmpViewData.setSelectionStatus(
				outerEmp.get().getSelectionStatus() != null ? outerEmp.get().getSelectionStatus().toString() : "");
		outerEmpViewData.setClientInterviewStatus(outerEmp.get().getClient_interview_status() != null
				? outerEmp.get().getClient_interview_status().toString()
				: "");
		outerEmpViewData.setOnboardingStatus(
				outerEmp.get().getOnboardStatus() != null ? outerEmp.get().getOnboardStatus().toString() : "");
		List<EduationalDetailsForView> eduationalDetailsForViews = new ArrayList<>();
		List<TechnicalSkillsForView> techicalSkillsForView = new ArrayList<>();
		List<LanguageSkillsForView> languageSkillsForViews = new ArrayList<>();
		List<ProjectExpForView> projectEcpoForView = new ArrayList<>();
		List<String> profileSummary = new ArrayList<>();
		if (outerEmp.get().getWorkHistoryMaster() != null) {
			outerEmp.get().getWorkHistoryMaster().forEach(i -> {
				if (i.getProfileSummery() != null) {
					profileSummary.add(i.getProfileSummery());
				}
				if (i.getInstituteName() != null) {
					EduationalDetailsForView e = new EduationalDetailsForView();
					e.setDegree(i.getDegree() != null ? i.getDegree() : "");
					e.setInstituteName(i.getInstituteName() != null ? i.getInstituteName() : "");
					e.setMajor(i.getMajor() != null ? i.getMajor() : "");
					e.setYearOfPassing(
							i.getYearOfPassing() != null ? i.getYearOfPassing().toString().replace("-", "/") : "");
					eduationalDetailsForViews.add(e);
				}
				if (i.getProjectName() != null) {
					ProjectExpForView p = new ProjectExpForView();
					p.setProjectName(i.getProjectName() != null ? i.getProjectName() : "");
					if (i.getSalesManagerId() != null) {
						EmployeeMaster e = employeeRepository
								.findById(Long.parseLong(i.getSalesManagerId().toString()));
						if (e != null) {
							String firstName = e.getFirstName();
							String middleName = e.getMiddleName() != null ? e.getMiddleName() : "";
							String lastName = e.getLastName() != null ? e.getLastName() : "";

							p.setSalesManager(firstName + " " + middleName + " " + lastName);
						}
					}
					p.setClientName(i.getClientName());

					p.setIndustry(i.getIndustry() != null ? i.getIndustry() : "");
//					if(i.getRole() != null)
					p.setRole(i.getRole() != null ? i.getRole() : "");
//					if(i.getProjectDetail() != null)
					p.setProjectDetails(i.getProjectDetail() != null ? i.getProjectDetail() : "");
//					if(i.getNumberOfPeople() != null )
					p.setNoOfPeople(i.getNumberOfPeople() != null ? i.getNumberOfPeople().toString() : "");
//					if(i.getWorkPlace() != null)
					p.setWorkplace(i.getWorkPlace() != null ? i.getWorkPlace() : "");
//					if(i.getTechnicalDescription() != null)
					p.setTechDesc(i.getTechnicalDescription() != null ? i.getTechnicalDescription() : "");
					p.setStartTimePeriodString1(
							i.getProjectTimeFrom() != null ? i.getProjectTimeFrom().toString().replace('-', '/')
									: null);
					p.setEndTimePeriodString1(
							i.getProjectTimeTo() != null ? i.getProjectTimeTo().toString().replace('-', '/') : null);
					projectEcpoForView.add(p);
				}
			});
		}
		if (!profileSummary.isEmpty()) {
			outerEmpViewData.setProfileSummary(profileSummary.get(0));
		}
		if (eduationalDetailsForViews.isEmpty()) {
			eduationalDetailsForViews.add(new EduationalDetailsForView());
		}
		if (projectEcpoForView.isEmpty()) {
			projectEcpoForView.add(new ProjectExpForView());
		}
		outerEmpViewData.setEducationalDetails(eduationalDetailsForViews);
		outerEmpViewData.setProjectViewExp(projectEcpoForView);
		if (outerEmp.get().getSkillsMaster() != null) {
			outerEmp.get().getSkillsMaster().forEach(j -> {
				Map<Integer, String> techlevels = new HashMap<>();
				techlevels.put(0, "NA");
				techlevels.put(1, "No Work Exp");
				techlevels.put(2, "Beginner");
				techlevels.put(3, "Intermediate");
				techlevels.put(4, "Advanced");

				Map<Integer, String> langLevels = new HashMap<>();
				langLevels.put(0, "NA");
				langLevels.put(1, "Beginner");
				langLevels.put(2, "Intermediate");
				langLevels.put(3, "Advanced");
				langLevels.put(5, "NA");
				if (j.getLanguageType() != null) {
					LanguageSkillsForView l = new LanguageSkillsForView();
					l.setLanguage(j.getLanguageType() != null ? j.getLanguageType() : "");
					l.setReading(j.getReading() != null ? langLevels.get(j.getReading()) + "" : "");
					l.setSpeaking(j.getSpeaking() != null ? langLevels.get(j.getSpeaking()) + "" : "");
					l.setWriting(j.getWriting() != null ? langLevels.get(j.getWriting()) + "" : "");
					l.setCert(j.getDegreeCertification() != null ? j.getDegreeCertification() : "");
					l.setYearOfPassing(
							j.getYearOfpassing() != null ? j.getYearOfpassing().toString().replace("-", "/") : "");
					languageSkillsForViews.add(l);
				}

				if (j.getTechSkillName() != null) {
					TechnicalSkillsForView v = new TechnicalSkillsForView();
					v.setType(j.getTechType() != null ? j.getTechType() : "");
					v.setSkillName(j.getTechSkillName() != null ? j.getTechSkillName() : "");
					v.setExperience(j.getTechExperienece() != null ? j.getTechExperienece() : "");
					v.setCert(j.getTechDegree() != null ? j.getTechDegree() : "");
					if (j.getTechLevel() != null && !j.getTechLevel().equals("")) {
						v.setLevel(j.getTechLevel() != null ? techlevels.get(Integer.parseInt(j.getTechLevel()))
								: "No Work Exp");
					}
					v.setTechYearOfPassing(
							j.getTechYearOfpassing() != null ? j.getTechYearOfpassing().toString().replace("-", "/")
									: "");
					techicalSkillsForView.add(v);
				}
			});
		}
		if (languageSkillsForViews.isEmpty()) {
			languageSkillsForViews.add(new LanguageSkillsForView());
		}
		if (techicalSkillsForView.isEmpty()) {
			techicalSkillsForView.add(new TechnicalSkillsForView());
		}
		outerEmpViewData.setTechnicalSkills(techicalSkillsForView);
		outerEmpViewData.setLanguageSkills(languageSkillsForViews);
		return outerEmpViewData;
	}

	@Autowired
	public EmployeeMasterService employeeMasterService;

	@Override
	public Model updateOutEmpProfileStatus(Model model, String empId, String id,
			SelectionStatusForOutEmp selectionStatus) throws Exception {
		if (selectionStatus.getProfileStatus() == null || selectionStatus.getSelectionStatus() == null) {
			model.addAttribute("data", employeeMasterService.outerEmpView(empId, id));
			model.addAttribute("errorMessage", "Please select Profile Status and selection status");
			return model;
		}
		Optional<OuterEmployeeMaster> outEmp = outerEmployeeMasterRepository.findById(empId);
		if (outEmp == null) {
			model.addAttribute("data", employeeMasterService.outerEmpView(empId, id));
			model.addAttribute("errorMessage", "Please check EmpID");
			return model;
		}
		outEmp.get().setOuter_emp_id(empId);
		if (selectionStatus.getProfileStatus().equals("Rejected")) {
			outEmp.get().setProfileStatus(0);
			outEmp.get().setSelectionStatus(0);
			outEmp.get().setClient_interview_status(0);
			outEmp.get().setOnboardStatus(0);
		} else {
			outEmp.get().setProfileStatus(1);
			if (selectionStatus.getSelectionStatus().equals("Not Selected")) {
				outEmp.get().setSelectionStatus(0);
				outEmp.get().setClient_interview_status(0);
				outEmp.get().setOnboardStatus(0);
			} else {
				outEmp.get().setSelectionStatus(1);
			}
		}

		OuterEmployeeMaster savedOutEmp = outerEmployeeMasterRepository.save(outEmp.get());
		OuterEmpViewData data = employeeMasterService.outerEmpView(savedOutEmp.getOuter_emp_id(), id);
		model.addAttribute("data", data);
		model.addAttribute("selectionStatus", new SelectionStatusForOutEmp());
		return model;
	}

	@Override
	public Model updateOnboardingStatus(Model model, String empId, String id, SelectionStatusForOutEmp selectionStatus)
			throws Exception {
		if (selectionStatus.getOnBoardStatus() == null || selectionStatus.getClientIntStatus() == null) {
			model.addAttribute("data", employeeMasterService.outerEmpView(empId, id));
			model.addAttribute("errorMessage", "Please select Profile Status and selection status");
			return model;
		}
		Optional<OuterEmployeeMaster> outEmp = outerEmployeeMasterRepository.findById(empId);
		if (outEmp == null) {
			model.addAttribute("data", employeeMasterService.outerEmpView(empId, id));
			model.addAttribute("errorMessage", "Please check EmpID");
			return model;
		}
		outEmp.get().setOuter_emp_id(empId);
		outEmp.get().setClient_interview_status(selectionStatus.getClientIntStatus().equals("Selected") ? 1 : 0);
		outEmp.get().setOnboardStatus(selectionStatus.getOnBoardStatus().equals("Joined") ? 1 : 0);
		OuterEmployeeMaster savedOutEmp = outerEmployeeMasterRepository.save(outEmp.get());
		OuterEmpViewData data = employeeMasterService.outerEmpView(savedOutEmp.getOuter_emp_id(), id);
		model.addAttribute("data", data);
		model.addAttribute("selectionStatus", new SelectionStatusForOutEmp());
		return model;
	}

	public EmployeeMaster getDetailsForUpdate(String emp_id) {

		EmployeeMaster empMaster = employeeRepository.findByEmpId(emp_id);

		if (empMaster.getSkillsMaster().isEmpty()) {
			empMaster.setSkillsMaster(new ArrayList<SkillsMaster>(List.of(new SkillsMaster())));
		}
		if (empMaster.getWorkHistoryMaster().isEmpty()) {
			empMaster.setWorkHistoryMaster(new ArrayList<WorkHistoryMaster>(List.of(new WorkHistoryMaster())));
		}
		return empMaster;
	}

	@Override
	public EmployeeMaster updateEmployeeByHr(Long employeeId, EmployeeMaster updatedEmployee, String[] major,
			String[] degree, String[] instituteName, String[] yearOfPassing, String[] pastCompanyName,
			String[] pastDepartment, String[] pastDesignation, String[] pastDateOfJoining, String[] pastReleaseDate,
			String[] projectName, int[] clientId, String[] industry, int[] salesManagerId, String[] projectTimeFrom,
			String[] projectTimeTo, String[] role, int[] numberOfPeople, String[] workPlace, String[] projectDetail,
			String[] technicalDescription, String[] skillsType, String[] skillsName, String[] skillsLevel,
			String[] skillsExperience, String[] skillsDegree) {
		EmployeeMaster existingEmployee = employeeRepository.findById(updatedEmployee.getId());
		if (existingEmployee == null) {
			throw new RuntimeException("Employee not found");
		}

		existingEmployee.setFirstName(updatedEmployee.getFirstName());
		existingEmployee.setLastName(updatedEmployee.getLastName());
		existingEmployee.setMiddleName(updatedEmployee.getMiddleName());
		existingEmployee.setMaritalStatus(updatedEmployee.getMaritalStatus());
		existingEmployee.setGender(updatedEmployee.getGender());
		existingEmployee.setIsWorking(updatedEmployee.getIsWorking());
		existingEmployee.setDob(updatedEmployee.getDob());
		existingEmployee.setMobileNumber(updatedEmployee.getMobileNumber());
		existingEmployee.setCity(updatedEmployee.getCity());
		existingEmployee.setAddress(updatedEmployee.getAddress());
		existingEmployee.setPostalCode(updatedEmployee.getPostalCode());
		existingEmployee.setNearestStation(updatedEmployee.getNearestStation());
		existingEmployee.setCountry(updatedEmployee.getCountry());
		existingEmployee.setNationality(updatedEmployee.getNationality());
		existingEmployee.setEmailId(updatedEmployee.getEmailId());

		List<SkillsMaster> existingSkillsList = skillsRepository.findByEmployeeId(existingEmployee.getId().toString());
		System.out.println(existingSkillsList);
		if (existingSkillsList != null && !existingSkillsList.isEmpty()) {
			for (SkillsMaster existingSkills : existingSkillsList) {
				SkillsMaster updatedSkills = getUpdatedSkills(existingSkills.getId(),
						updatedEmployee.getSkillsMaster());
				if (updatedSkills != null) {
					existingSkills.setLanguageType(updatedSkills.getLanguageType());
					existingSkills.setSpeaking(updatedSkills.getSpeaking());
					existingSkills.setReading(updatedSkills.getReading());
					existingSkills.setWriting(updatedSkills.getWriting());
					existingSkills.setDegreeCertification(updatedSkills.getDegreeCertification());
					existingSkills.setYearOfpassing(updatedSkills.getYearOfpassing());
					existingSkills.setTechType(updatedSkills.getTechType());
					existingSkills.setTechSkillName(updatedSkills.getTechSkillName());
					existingSkills.setTechLevel(updatedSkills.getTechLevel());
					existingSkills.setTechExperienece(updatedSkills.getTechExperienece());
					existingSkills.setTechDegree(updatedSkills.getTechDegree());
					existingSkills.setTechYearOfpassing(updatedSkills.getTechYearOfpassing());

					skillsRepository.save(existingSkills);
				}
			}
		} else {
			if (updatedEmployee.getSkillsMaster() != null && !updatedEmployee.getSkillsMaster().isEmpty()) {
				for (SkillsMaster i : updatedEmployee.getSkillsMaster()) {
					i.setEmployeeId(updatedEmployee.getId());
					skillsRepository.save(i);
				}
			}
		}

		// Create new SkillsMaster for updatedEmployee
		List<SkillsMaster> newSkillsList = new ArrayList<>();

		if (skillsType != null) {
			for (int i = 0; i < skillsType.length; i++) {
				if (!skillsType[i].isEmpty() && !skillsName[i].isEmpty() && !skillsLevel[i].isEmpty()
						&& !skillsExperience[i].isEmpty() && !skillsDegree[i].isEmpty()) {
					SkillsMaster newSkill = new SkillsMaster();
					newSkill.setTechType(skillsType[i]);
					newSkill.setTechSkillName(skillsName[i]);
					newSkill.setTechLevel(skillsLevel[i]);
					newSkill.setTechExperienece(skillsExperience[i]);
					newSkill.setTechDegree(skillsDegree[i]);

					// Associate the newSkill with the existingEmployee
					newSkill.setEmployeeId(existingEmployee.getId());
					newSkillsList.add(newSkill);
				}
			}
		}

		// Save all new SkillsMaster records
		skillsRepository.saveAll(newSkillsList);

		// Add all newly created skill records to the existingEmployee
		existingEmployee.getSkillsMaster().addAll(newSkillsList);

		// Update WorkHistoryMaster based on employeeId
		List<WorkHistoryMaster> existingWorkHistoryList = workHistoryRepository
				.findByEmployee_id(existingEmployee.getId());
		if (existingWorkHistoryList != null && !existingWorkHistoryList.isEmpty()) {
			for (WorkHistoryMaster existingWorkHistory : existingWorkHistoryList) {
				WorkHistoryMaster updatedWorkHistory = getUpdatedWorkHistory(existingWorkHistory.getId(),
						updatedEmployee.getWorkHistoryMaster());
				if (updatedWorkHistory != null) {
					existingWorkHistory.setInstituteName(updatedWorkHistory.getInstituteName());
					existingWorkHistory.setDegree(updatedWorkHistory.getDegree());
					existingWorkHistory.setMajor(updatedWorkHistory.getMajor());
					existingWorkHistory.setYearOfPassing(updatedWorkHistory.getYearOfPassing());
					existingWorkHistory.setPastDepartment(updatedWorkHistory.getPastDepartment());
					existingWorkHistory.setPastDesignation(updatedWorkHistory.getPastDesignation());
					existingWorkHistory.setPastDateOfJoining(updatedWorkHistory.getPastDateOfJoining());
					existingWorkHistory.setCompanyName(updatedWorkHistory.getCompanyName());
					existingWorkHistory.setPastReleaseDate(updatedWorkHistory.getPastReleaseDate());
					// existingWorkHistory.setVisatype(updatedWorkHistory.getVisatype());
					// existingWorkHistory.setVisaExpiry(updatedWorkHistory.getVisaExpiry());
					existingWorkHistory.setProfileSummery(updatedWorkHistory.getProfileSummery());
					existingWorkHistory.setProjectName(updatedWorkHistory.getProjectName());
					existingWorkHistory.setWorkPlace(updatedWorkHistory.getWorkPlace());
					existingWorkHistory.setIndustry(updatedWorkHistory.getIndustry());
					existingWorkHistory.setClientId(updatedWorkHistory.getClientId());
					existingWorkHistory.setSalesManagerId(updatedWorkHistory.getSalesManagerId());
					existingWorkHistory.setProjectTimeTo(updatedWorkHistory.getProjectTimeTo());
					existingWorkHistory.setProjectTimeFrom(updatedWorkHistory.getProjectTimeFrom());
					existingWorkHistory.setRole(updatedWorkHistory.getRole());
					existingWorkHistory.setNumberOfPeople(updatedWorkHistory.getNumberOfPeople());
					existingWorkHistory.setProjectDetail(updatedWorkHistory.getProjectDetail());
					existingWorkHistory.setTechnicalDescription(updatedWorkHistory.getTechnicalDescription());

					workHistoryRepository.save(existingWorkHistory);
				}

			}
		} else if (updatedEmployee.getWorkHistoryMaster() != null
				&& !updatedEmployee.getWorkHistoryMaster().isEmpty()) {
			for (WorkHistoryMaster w : updatedEmployee.getWorkHistoryMaster()) {
				w.setEmployeeId(updatedEmployee.getId());
				workHistoryRepository.save(w);
			}
		}

		// Insert new WorkHistoryMaster records for Education
		List<WorkHistoryMaster> newWorkHistoryList = new ArrayList<>();
		WorkHistoryMaster newWorkHistory = new WorkHistoryMaster();
		if (major != null) {
			for (int i = 0; i < major.length; i++) {
				if (!major[i].isEmpty() && !degree[i].isEmpty() && !instituteName[i].isEmpty()
						&& !yearOfPassing[i].isEmpty()) {
					newWorkHistory.setMajor(major[i]);
					newWorkHistory.setDegree(degree[i]);
					newWorkHistory.setInstituteName(instituteName[i]);
					newWorkHistory.setYearOfPassing(convertStringToDate(yearOfPassing[i]));
					newWorkHistory.setEmployeeId(existingEmployee.getId());
					newWorkHistoryList.add(newWorkHistory);
				}
			}
		}

		// Insert new WorkHistoryMaster records for Past Employers
		if (pastCompanyName != null) {
			for (int i = 0; i < pastCompanyName.length; i++) {
				if (!pastCompanyName[i].isEmpty() && !pastDepartment[i].isEmpty() && !pastDesignation[i].isEmpty()
						&& !pastDateOfJoining[i].isEmpty() && !pastReleaseDate[i].isEmpty()) {

					newWorkHistory.setPastCompanyName(pastCompanyName[i]);
					newWorkHistory.setPastDepartment(pastDepartment[i]);
					newWorkHistory.setPastDesignation(pastDesignation[i]);
					newWorkHistory.setPastDateOfJoining(convertStringToDate(pastDateOfJoining[i]));
					newWorkHistory.setPastReleaseDate(convertStringToDate(pastReleaseDate[i]));
					newWorkHistory.setEmployee(existingEmployee);
					newWorkHistoryList.add(newWorkHistory);
				}
			}
		}

		// Insert new WorkHistoryMaster records for Work Experiences
		if (projectName != null) {
			for (int i = 0; i < projectName.length; i++) {
				if (!projectName[i].isEmpty() && clientId[i] != 0 && !industry[i].isEmpty() && salesManagerId[i] != 0
						&& !projectTimeFrom[i].isEmpty() && !projectTimeTo[i].isEmpty() && !role[i].isEmpty()
						&& numberOfPeople[i] != 0 && !workPlace[i].isEmpty() && !projectDetail[i].isEmpty()
						&& !technicalDescription[i].isEmpty()) {
					newWorkHistory.setProjectName(projectName[i]);
					newWorkHistory.setClientId(clientId[i]);
					newWorkHistory.setIndustry(industry[i]);
					newWorkHistory.setSalesManagerId(salesManagerId[i]);
					newWorkHistory.setProjectTimeFrom(convertStringToDate(projectTimeFrom[i]));
					newWorkHistory.setProjectTimeTo(convertStringToDate(projectTimeTo[i]));
					newWorkHistory.setRole(role[i]);
					newWorkHistory.setNumberOfPeople(numberOfPeople[i]);
					newWorkHistory.setWorkPlace(workPlace[i]);
					newWorkHistory.setProjectDetail(projectDetail[i]);
					newWorkHistory.setTechnicalDescription(technicalDescription[i]);
					newWorkHistory.setEmployee(existingEmployee);
					newWorkHistoryList.add(newWorkHistory);
				}
			}
		}

		// Save all new WorkHistoryMaster records
		workHistoryRepository.saveAll(newWorkHistoryList);

		// Add all newly created work history records to the existingEmployee
		existingEmployee.getWorkHistoryMaster().addAll(newWorkHistoryList);

		return employeeRepository.save(existingEmployee);
	}

	@Override
	@Transactional
	public ProfileView updateEmployeeDetailsByHr(String empId, String id, ProfileView profileView, String[] projectName,
			String[] clientId, String[] clientCheckBox, String[] industry, String[] salesManagerId,
			String[] projectTimeFrom, String[] projectTimeTo, String[] role, Integer[] numberOfPeople,
			String[] workPlace, String[] projectDetail, String[] technicalDescription, Model model) throws Exception {
		if (empId == null || id == null) {
			throw new Exception("empId or id is null");
		}
		EmployeeMaster employeeMaster = employeeRepository.findByemployee_ID(empId);
		if (employeeMaster == null) {
			throw new Exception("Employee Not Available");
		}
		List<WorkHistoryMaster> workHistoryMasters = new ArrayList<WorkHistoryMaster>();
		if (profileView.getProjectViewExp() != null && !profileView.getProjectViewExp().isEmpty()) {
			for (ProjectExpForView project : profileView.getProjectViewExp()) {
				if (project.getProjectName() != null && !project.getProjectName().trim().isEmpty()) {
					if (ObjectUtils.allNull(project.getClientName(), project.getEndTimePeriodString(),
							project.getSalesManager(), project.getIndustry(), project.getNoOfPeople(),
							project.getProjectDetails(), project.getProjectName(), project.getRole(),
							project.getStartTimePeriodString(), project.getTechDesc(), project.getWorkplace())) {
						continue;
					}
					WorkHistoryMaster workHistoryMaster1 = null;
					if (project.getId() != null && !project.getId().isEmpty()) {
						Optional<WorkHistoryMaster> workHistoryMaster = workHistoryMasterRepo
								.findById(Long.parseLong(project.getId()));
						workHistoryMaster1 = workHistoryMaster.get();
						workHistoryMaster1.setId(Long.parseLong(project.getId()));
					} else {
						workHistoryMaster1 = new WorkHistoryMaster();
					}
					workHistoryMaster1.setProjectName(
							project.getProjectName() != null && !project.getProjectName().trim().isEmpty()
									? project.getProjectName()
									: workHistoryMaster1 != null ? workHistoryMaster1.getProjectName() : "");
					EmployeeMaster e = employeeRepository.findByemployee_ID(empId);
					if (e == null) {
						throw new Exception("employee not available");
					}
					workHistoryMaster1.setEmployeeId(e.getId());

					System.out.println("flag check === " + project.getFlageCheck());
					Boolean checkClientFlag = project.getFlageCheck() != null ? project.getFlageCheck() : null;
					if (checkClientFlag != null && checkClientFlag == false) {

						ClientMaster c = clientMasterRepository.findByClientName(project.getClientId());
						if (c != null) {
							workHistoryMaster1.setClientId(c.getId());
						}
					} else if (checkClientFlag != null && checkClientFlag == true) {
						if (project.getClientName() != null && !project.getClientName().isEmpty()) {

							workHistoryMaster1.setClientName(project.getClientName());

						}
					}

					/*
					 * if (project.getClientName() != null && !project.getClientName().isEmpty()) {
					 * // ClientMaster clientMaster =
					 * clientMasterRepository.findByClientName(project.getClientName()); // if
					 * (clientMaster != null)
					 * 
					 * ClientMaster c =
					 * clientMasterRepository.findByClientName(project.getClientName());
					 * workHistoryMaster1.setClientId(c.getId()); // else { ////
					 * model.addAttribute("employee", profileView); // model.addAttribute("message",
					 * "Client Not Found"); // return
					 * employeeMasterService.getProfileDetails(empId); // } } else if
					 * (project.getClientId() != null && !project.getClientId().isEmpty()) { //
					 * model.addAttribute("employee", profileView); // model.addAttribute("message",
					 * "Client Not Found"); // return
					 * employeeMasterService.getProfileDetails(empId);
					 * workHistoryMaster1.setClientId(Integer.parseInt(project.getClientId())); }
					 * else { // model.addAttribute("employee", profileView); //
					 * model.addAttribute("message", "Client Not Found"); // return
					 * employeeMasterService.getProfileDetails(empId);
					 * workHistoryMaster1.setClientId(workHistoryMaster1.getClientId()); }
					 */
					if (project.getSalesManager() != null && !project.getSalesManager().isEmpty()) {
						List<EmployeeMaster> x = employeeRepository.findEligibleSalesManagers();
						List<EmployeeMaster> z = new ArrayList<EmployeeMaster>();
						x.forEach(i -> {
							String firstName = i.getFirstName();
							String middleName = i.getMiddleName() != null ? i.getMiddleName() : "";
							String lastName = i.getLastName() != null ? i.getLastName() : "";
							System.out.println(firstName + " " + middleName + " " + lastName);
							if (project.getSalesManager().equals(firstName + " " + middleName + " " + lastName)) {
								z.add(i);
							}
						});
						if (z == null || z.isEmpty()) {
							model.addAttribute("employee", profileView);
							model.addAttribute("message", "Sales Manager Not Found");
							return employeeMasterService.getProfileDetails(empId, "view");
						}
						workHistoryMaster1.setSalesManagerId(z.get(0).getId().intValue());
					} else if (project.getSalesManagerId() != null && !project.getSalesManagerId().isEmpty()) {
						workHistoryMaster1.setSalesManagerId(Integer.parseInt(project.getSalesManagerId()));
					}
					workHistoryMaster1.setIndustry(project.getIndustry() != null ? project.getIndustry()
							: workHistoryMaster1 != null ? workHistoryMaster1.getIndustry() : null);
					workHistoryMaster1.setProjectTimeFrom(
							project.getStartTimePeriodString() != null ? project.getStartTimePeriodString()
									: workHistoryMaster1 != null ? workHistoryMaster1.getProjectTimeFrom() : null);
					workHistoryMaster1.setProjectTimeTo(
							project.getEndTimePeriodString() != null ? project.getEndTimePeriodString()
									: workHistoryMaster1 != null ? workHistoryMaster1.getProjectTimeTo() : null);
					workHistoryMaster1.setRole(project.getRole() != null ? project.getRole()
							: workHistoryMaster1 != null ? workHistoryMaster1.getRole() : null);
					workHistoryMaster1
							.setNumberOfPeople(project.getNoOfPeople() != null && !project.getNoOfPeople().isEmpty()
									? Integer.parseInt(project.getNoOfPeople())
									: workHistoryMaster1 != null && workHistoryMaster1.getNumberOfPeople() != null
											? workHistoryMaster1.getNumberOfPeople()
											: 0);
					workHistoryMaster1.setWorkPlace(project.getWorkplace() != null ? project.getWorkplace() : null);
					workHistoryMaster1.setProjectDetail(
							project.getProjectDetails() != null && !project.getProjectDetails().isEmpty()
									? project.getProjectDetails()
									: workHistoryMaster1 != null ? workHistoryMaster1.getProjectDetail() : null);
					workHistoryMaster1.setTechnicalDescription(
							project.getTechDesc() != null && !project.getTechDesc().isEmpty() ? project.getTechDesc()
									: workHistoryMaster1 != null ? workHistoryMaster1.getTechnicalDescription() : null);
					workHistoryMasters.add(workHistoryMaster1);
				}
			}
		}
		workHistoryMasterRepo.saveAll(workHistoryMasters);
		if ((clientId == null || Arrays.asList(clientId).isEmpty())
				&& (projectTimeFrom == null || Arrays.asList(projectTimeFrom).isEmpty())
				&& (projectTimeTo == null || Arrays.asList(projectTimeTo).isEmpty())
				&& (projectName == null || Arrays.asList(projectName).isEmpty())
				&& (industry == null || Arrays.asList(industry).isEmpty())
				&& (salesManagerId == null || Arrays.asList(salesManagerId).isEmpty())
				&& (role == null || Arrays.asList(role).isEmpty())
				&& (numberOfPeople == null || Arrays.asList(numberOfPeople).isEmpty())
				&& (workPlace == null || Arrays.asList(workPlace).isEmpty())
				&& (projectDetail == null || Arrays.asList(projectDetail).isEmpty())
				&& (technicalDescription == null || Arrays.asList(technicalDescription).isEmpty())) {
			ProfileView p = employeeMasterService.getProfileDetails(empId, "update");
			return p;
		} else {
			Integer max = 0;
			List<List<Object>> x = new ArrayList<>();
			x.add(Arrays.asList((Object) clientId));
			x.add(Arrays.asList((Object) clientCheckBox));
			x.add(Arrays.asList((Object) projectTimeFrom));
			x.add(Arrays.asList((Object) projectTimeTo));
			x.add(Arrays.asList((Object) projectName));
			x.add(Arrays.asList((Object) industry));
			x.add(Arrays.asList((Object) role));
			x.add(Arrays.asList((Object) salesManagerId));
			x.add(Arrays.asList((Object) numberOfPeople));
			x.add(Arrays.asList((Object) workPlace));
			x.add(Arrays.asList((Object) projectDetail));
			x.add(Arrays.asList((Object) technicalDescription));
			for (List<Object> i : x) {
				if (i != null && i.size() > max) {
					max = i.size();
				}
			}
			for (int j = 0; j <= max; j++) {
				if (projectName != null && projectName.length > j && projectName[j] != null
						&& !projectName[j].trim().isEmpty()) {
					WorkHistoryMaster w = new WorkHistoryMaster();

					if (clientCheckBox[j].equals("0")) {
						if (clientId != null && clientId.length > j && !List.of(clientId).isEmpty()
								&& clientId[j] != null && !clientId[j].isEmpty()) {
							w.setClientId(Integer.parseInt(clientId[j]));
						}
					} else if (clientCheckBox[j].equals("1")) {
						if (clientId != null && clientId.length > j && !List.of(clientId).isEmpty()
								&& clientId[j] != null && !clientId[j].isEmpty()) {
							w.setClientName(clientId[j]);
						}

					}
					/*
					 * if (clientId != null && clientId.length > j && !List.of(clientId).isEmpty()
					 * && clientId[j] != null && !clientId[j].isEmpty()) { // ClientMaster
					 * clientMaster = clientMasterRepository.findByClientName(clientId[j]); // if
					 * (clientMaster != null) w.setClientId(Integer.parseInt(clientId[j])); }
					 */
					DateFormat d = new SimpleDateFormat("yyyy/MM/dd");
					d.setTimeZone(TimeZone.getTimeZone("JST"));
					try {
						w.setProjectTimeFrom(
								projectTimeFrom != null && projectTimeFrom.length > j && projectTimeFrom[j] != null
										? d.parse(projectTimeFrom[j])
										: null);
					} catch (ParseException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
					try {
						w.setProjectTimeTo(projectTimeTo != null && projectTimeTo.length > j && projectTimeTo[j] != null
								? d.parse(projectTimeTo[j])
								: null);
					} catch (ParseException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
					w.setProjectName(projectName != null && projectName.length > j && projectName[j] != null
							&& !projectName[j].trim().isEmpty() ? projectName[j] : null);
					if (salesManagerId != null && salesManagerId.length > j && salesManagerId[j] != null
							&& !salesManagerId[j].isEmpty()) {
						w.setSalesManagerId(Integer.parseInt(salesManagerId[j]));
					}
					w.setIndustry(
							industry != null && industry.length > j && industry[j] != null && !industry[j].isEmpty()
									? industry[j]
									: null);
					EmployeeMaster e = employeeRepository.findByemployee_ID(empId);
					w.setEmployeeId(e.getId());
					w.setRole(
							role != null && role.length > j && role[j] != null && !role[j].isEmpty() ? role[j] : null);
					w.setNumberOfPeople(numberOfPeople != null && numberOfPeople.length > j && numberOfPeople[j] != null
							? numberOfPeople[j]
							: null);

					w.setWorkPlace(
							workPlace != null && workPlace.length > j && workPlace[j] != null && !workPlace[j].isEmpty()
									? workPlace[j]
									: null);
					w.setProjectDetail(projectDetail != null && projectDetail.length > j && projectDetail[j] != null
							&& !projectDetail[j].isEmpty() ? projectDetail[j] : null);
					w.setTechnicalDescription(technicalDescription != null && technicalDescription.length > j
							&& technicalDescription[j] != null ? technicalDescription[j] : null);
					workHistoryMasters.add(w);
//				j.addAndGet(1);
				}
			}
			workHistoryMasterRepo.saveAll(workHistoryMasters);
			model.addAttribute("message", "Employee successfully updated.");
			ProfileView p = employeeMasterService.getProfileDetails(empId, "update");
			return p;
		}

	}

	@Override
	public EmployeeMaster updateEmployeeByHr(Long employeeId, EmployeeMaster updatedEmployee, String[] major,
			String[] degree, String[] instituteName, String[] yearOfPassing, String[] pastCompanyName,
			String[] pastDepartment, String[] pastDesignation, String[] pastDateOfJoining, String[] pastReleaseDate,
			String[] projectName, String[] clientId, String[] industry, int[] salesManagerId, String[] projectTimeFrom,
			String[] projectTimeTo, String[] role, int[] numberOfPeople, String[] workPlace, String[] projectDetail,
			String[] technicalDescription, String[] skillsType, String[] skillsName, String[] skillsLevel,
			String[] skillsExperience, String[] skillsDegree) {
		EmployeeMaster existingEmployee = employeeRepository.findById(updatedEmployee.getId());
		if (existingEmployee == null) {
			throw new RuntimeException("Employee not found");
		}

		existingEmployee.setFirstName(updatedEmployee.getFirstName());
		existingEmployee.setLastName(updatedEmployee.getLastName());
		existingEmployee.setMiddleName(updatedEmployee.getMiddleName());
		existingEmployee.setMaritalStatus(updatedEmployee.getMaritalStatus());
		existingEmployee.setGender(updatedEmployee.getGender());
		existingEmployee.setIsWorking(updatedEmployee.getIsWorking());
		existingEmployee.setDob(updatedEmployee.getDob());
		existingEmployee.setMobileNumber(updatedEmployee.getMobileNumber());
		existingEmployee.setCity(updatedEmployee.getCity());
		existingEmployee.setAddress(updatedEmployee.getAddress());
		existingEmployee.setPostalCode(updatedEmployee.getPostalCode());
		existingEmployee.setNearestStation(updatedEmployee.getNearestStation());
		existingEmployee.setVisaExpiry(updatedEmployee.getVisaExpiry());
		existingEmployee.setVisaType(updatedEmployee.getVisaType());
		existingEmployee.setCountry(updatedEmployee.getCountry());
		existingEmployee.setNationality(updatedEmployee.getNationality());
		existingEmployee.setEmailId(updatedEmployee.getEmailId());
		existingEmployee.setEmployeeType(updatedEmployee.getEmployeeType());
		existingEmployee.setEmployeeRole(updatedEmployee.getEmployeeRole());
		existingEmployee.setJoiningDate(updatedEmployee.getJoiningDate());
		existingEmployee.setReleaseDate(updatedEmployee.getReleaseDate());

		List<SkillsMaster> existingSkillsList = skillsRepository.findByEmployeeId(existingEmployee.getId().toString());
		System.out.println(existingSkillsList);
		if (existingSkillsList != null && !existingSkillsList.isEmpty()) {
			for (SkillsMaster existingSkills : existingSkillsList) {
				SkillsMaster updatedSkills = getUpdatedSkills(existingSkills.getId(),
						updatedEmployee.getSkillsMaster());
				if (updatedSkills != null) {
					existingSkills.setLanguageType(updatedSkills.getLanguageType());
					existingSkills.setSpeaking(updatedSkills.getSpeaking());
					existingSkills.setReading(updatedSkills.getReading());
					existingSkills.setWriting(updatedSkills.getWriting());
					existingSkills.setDegreeCertification(updatedSkills.getDegreeCertification());
					existingSkills.setYearOfpassing(updatedSkills.getYearOfpassing());
					existingSkills.setTechType(updatedSkills.getTechType());
					existingSkills.setTechSkillName(updatedSkills.getTechSkillName());
					existingSkills.setTechLevel(updatedSkills.getTechLevel());
					existingSkills.setTechExperienece(updatedSkills.getTechExperienece());
					existingSkills.setTechDegree(updatedSkills.getTechDegree());
					existingSkills.setTechYearOfpassing(updatedSkills.getTechYearOfpassing());

					skillsRepository.save(existingSkills);
				}
			}
		} else {
			if (updatedEmployee.getSkillsMaster() != null && !updatedEmployee.getSkillsMaster().isEmpty()) {
				for (SkillsMaster i : updatedEmployee.getSkillsMaster()) {
					i.setEmployeeId(updatedEmployee.getId());
					skillsRepository.save(i);
				}
			}
		}

		// Create new SkillsMaster for updatedEmployee
		List<SkillsMaster> newSkillsList = new ArrayList<>();

		if (skillsType != null) {
			for (int i = 0; i < skillsType.length; i++) {
				if (!skillsType[i].isEmpty() && !skillsName[i].isEmpty() && !skillsLevel[i].isEmpty()
						&& !skillsExperience[i].isEmpty() && !skillsDegree[i].isEmpty()) {
					SkillsMaster newSkill = new SkillsMaster();
					newSkill.setTechType(skillsType[i]);
					newSkill.setTechSkillName(skillsName[i]);
					newSkill.setEmployeeId(existingEmployee.getId());
					newSkill.setTechLevel(skillsLevel[i]);
					newSkill.setTechExperienece(skillsExperience[i]);
					newSkill.setTechDegree(skillsDegree[i]);

					// Associate the newSkill with the existingEmployee
					newSkill.setEmployeeId(existingEmployee.getId());
					newSkillsList.add(newSkill);
				}
			}
		}

		// Save all new SkillsMaster records
		skillsRepository.saveAll(newSkillsList);

		// Add all newly created skill records to the existingEmployee
		existingEmployee.getSkillsMaster().addAll(newSkillsList);

		// Update WorkHistoryMaster based on employeeId
		List<WorkHistoryMaster> existingWorkHistoryList = workHistoryRepository
				.findByEmployee_id(existingEmployee.getId());
		if (existingWorkHistoryList != null && !existingWorkHistoryList.isEmpty()) {
			for (WorkHistoryMaster existingWorkHistory : existingWorkHistoryList) {
				WorkHistoryMaster updatedWorkHistory = getUpdatedWorkHistory(existingWorkHistory.getId(),
						updatedEmployee.getWorkHistoryMaster());
				if (updatedWorkHistory != null) {
					existingWorkHistory.setInstituteName(updatedWorkHistory.getInstituteName());
					existingWorkHistory.setDegree(updatedWorkHistory.getDegree());
					existingWorkHistory.setMajor(updatedWorkHistory.getMajor());
					existingWorkHistory.setYearOfPassing(updatedWorkHistory.getYearOfPassing());
					existingWorkHistory.setPastDepartment(updatedWorkHistory.getPastDepartment());
					existingWorkHistory.setPastDesignation(updatedWorkHistory.getPastDesignation());
					existingWorkHistory.setPastDateOfJoining(updatedWorkHistory.getPastDateOfJoining());
					existingWorkHistory.setCompanyName(updatedWorkHistory.getCompanyName());
					existingWorkHistory.setPastReleaseDate(updatedWorkHistory.getPastReleaseDate());
//					existingWorkHistory.setVisatype(updatedWorkHistory.getVisatype());
//					existingWorkHistory.setVisaExpiry(updatedWorkHistory.getVisaExpiry());
					existingWorkHistory.setProfileSummery(updatedWorkHistory.getProfileSummery());
					existingWorkHistory.setProjectName(updatedWorkHistory.getProjectName());
					existingWorkHistory.setWorkPlace(updatedWorkHistory.getWorkPlace());
					existingWorkHistory.setIndustry(updatedWorkHistory.getIndustry());
					existingWorkHistory.setClientName(updatedWorkHistory.getClientName());
					existingWorkHistory.setSalesManagerId(updatedWorkHistory.getSalesManagerId());
					existingWorkHistory.setProjectTimeTo(updatedWorkHistory.getProjectTimeTo());
					existingWorkHistory.setProjectTimeFrom(updatedWorkHistory.getProjectTimeFrom());
					existingWorkHistory.setRole(updatedWorkHistory.getRole());
					existingWorkHistory.setNumberOfPeople(updatedWorkHistory.getNumberOfPeople());
					existingWorkHistory.setProjectDetail(updatedWorkHistory.getProjectDetail());
					existingWorkHistory.setTechnicalDescription(updatedWorkHistory.getTechnicalDescription());

					workHistoryRepository.save(existingWorkHistory);
				}

			}
		} else if (updatedEmployee.getWorkHistoryMaster() != null
				&& !updatedEmployee.getWorkHistoryMaster().isEmpty()) {
			for (WorkHistoryMaster w : updatedEmployee.getWorkHistoryMaster()) {
				w.setEmployeeId(updatedEmployee.getId());
				workHistoryRepository.save(w);
			}
		}

		// Insert new WorkHistoryMaster records for Education
		List<WorkHistoryMaster> newWorkHistoryList = new ArrayList<>();
		WorkHistoryMaster newWorkHistory = new WorkHistoryMaster();
		if (major != null) {
			for (int i = 0; i < major.length; i++) {
				if (!major[i].isEmpty() && !degree[i].isEmpty() && !instituteName[i].isEmpty()
						&& !yearOfPassing[i].isEmpty()) {
					newWorkHistory.setMajor(major[i]);
					newWorkHistory.setDegree(degree[i]);
					newWorkHistory.setInstituteName(instituteName[i]);
					newWorkHistory.setYearOfPassing(convertStringToDate(yearOfPassing[i]));
					newWorkHistory.setEmployeeId(existingEmployee.getId());
					newWorkHistoryList.add(newWorkHistory);
				}
			}
		}

		// Insert new WorkHistoryMaster records for Past Employers
		if (pastCompanyName != null) {
			for (int i = 0; i < pastCompanyName.length; i++) {
				if (!pastCompanyName[i].isEmpty() && !pastDepartment[i].isEmpty() && !pastDesignation[i].isEmpty()
						&& !pastDateOfJoining[i].isEmpty() && !pastReleaseDate[i].isEmpty()) {

					newWorkHistory.setEmployeeId(existingEmployee.getId());
					newWorkHistory.setPastCompanyName(pastCompanyName[i]);
					newWorkHistory.setPastDepartment(pastDepartment[i]);
					newWorkHistory.setPastDesignation(pastDesignation[i]);
					newWorkHistory.setPastDateOfJoining(convertStringToDate(pastDateOfJoining[i]));
					newWorkHistory.setPastReleaseDate(convertStringToDate(pastReleaseDate[i]));
					newWorkHistory.setEmployee(existingEmployee);
					newWorkHistoryList.add(newWorkHistory);
				}
			}
		}

		// Insert new WorkHistoryMaster records for Work Experiences
		if (projectName != null) {
			for (int i = 0; i < projectName.length; i++) {
				if (!projectName[i].isEmpty() && !industry[i].isEmpty() && !projectTimeTo[i].isEmpty()
						&& !role[i].isEmpty()) {
					newWorkHistory.setProjectName(projectName[i]);
					newWorkHistory.setClientName(clientId[i]);
					newWorkHistory.setEmployeeId(existingEmployee.getId());
					newWorkHistory.setIndustry(industry[i]);
					newWorkHistory.setSalesManagerId(salesManagerId[i]);
					newWorkHistory.setProjectTimeFrom(convertStringToDate(projectTimeFrom[i]));
					newWorkHistory.setProjectTimeTo(convertStringToDate(projectTimeTo[i]));
					newWorkHistory.setRole(role[i]);
					newWorkHistory.setNumberOfPeople(numberOfPeople[i]);
					newWorkHistory.setWorkPlace(workPlace[i]);
					newWorkHistory.setProjectDetail(projectDetail[i]);
					newWorkHistory.setTechnicalDescription(technicalDescription[i]);
					newWorkHistory.setEmployee(existingEmployee);
					newWorkHistoryList.add(newWorkHistory);
				}
			}
		}

		// Save all new WorkHistoryMaster records
		workHistoryRepository.saveAll(newWorkHistoryList);

		// Add all newly created work history records to the existingEmployee
		existingEmployee.getWorkHistoryMaster().addAll(newWorkHistoryList);

		return employeeRepository.save(existingEmployee);
	}

	// ADD[S] @PAVAN for employee update by HR/Admin
	@Override
	public SearchForUpdate searchForUpdate(String id) {

		EmployeeMaster employeeMaster = employeeRepository.findByEmpId(id);

		SearchForUpdate s = null;

		if (employeeMaster != null) {

			s = new SearchForUpdate();

			s.setId(employeeMaster.getId());
			s.setEmp_id(employeeMaster.getEmp_id() != null ? employeeMaster.getEmp_id() : "");
			s.setFirstName(employeeMaster.getFirstName() != null ? employeeMaster.getFirstName() : "");
			s.setMiddleName(employeeMaster.getMiddleName() != null ? employeeMaster.getMiddleName() : "");
			s.setLastName(employeeMaster.getLastName() != null ? employeeMaster.getLastName() : "");
			s.setFullNameF(employeeMaster.getFullNameFurigana() != null ? employeeMaster.getFullNameFurigana() : "");
			s.setMaritalStatus(employeeMaster.getMaritalStatus() != null ? employeeMaster.getMaritalStatus() : "");
			s.setIsWorking(employeeMaster.getIsWorking());
			s.setAddress(employeeMaster.getAddress() != null ? employeeMaster.getAddress() : "");
			s.setGender(employeeMaster.getGender() != null ? employeeMaster.getGender() : "");
			s.setNationality(employeeMaster.getNationality() != null ? employeeMaster.getNationality() : "");
//				s.setAge(calculateAge(employeeMaster.getDob().toString().substring(0, 10)));
			/* s.setAge(employeeMaster.getAge() != null ? employeeMaster.getAge() : 0); */
			s.setDob(employeeMaster.getDob());
			/*
			 * s.setAvailableFrom(employeeMaster.getAvailableFrom() != null ?
			 * formatDate(employeeMaster.getAvailableFrom().toString()) : "yyyy/mm/dd");
			 */
			s.setEmailId(employeeMaster.getEmailId() != null ? employeeMaster.getEmailId() : "");
//				s.setProfilePicPath(employeeMaster.getProfilePicPath() != null ? employeeMaster.getProfilePicPath() : "");
			s.setMobileNumber(employeeMaster.getMobileNumber() != null ? employeeMaster.getMobileNumber() : "");
			s.setCity(employeeMaster.getCity() != null ? employeeMaster.getCity() : "");
			s.setAddress(employeeMaster.getAddress() != null ? employeeMaster.getAddress() : "");
			s.setPostalCode(employeeMaster.getPostalCode() != null ? employeeMaster.getPostalCode() : null);
			s.setNearestStation(employeeMaster.getNearestStation() != null ? employeeMaster.getNearestStation() : "");
			s.setCountry(employeeMaster.getCountry() != null ? employeeMaster.getCountry() : "");
			s.setVisaType(employeeMaster.getVisaType() != null ? employeeMaster.getVisaType() : "");
			s.setDepartment(employeeMaster.getDepartment() != null ? employeeMaster.getDepartment() : "");
			s.setCurrent_experience(
					employeeMaster.getCurrent_experience() != null ? employeeMaster.getCurrent_experience() : "");
			s.setVisaExpiry(employeeMaster.getVisaExpiry());
			s.setEmployeeRole(employeeMaster.getEmployeeRole() != null ? employeeMaster.getEmployeeRole() : "");
			s.setEmployeeType(employeeMaster.getEmployeeType() != null ? employeeMaster.getEmployeeType() : "");
			s.setAddress(employeeMaster.getAddress() != null ? employeeMaster.getAddress() : "");
			s.setState(employeeMaster.getState() != null ? employeeMaster.getState() : "");
			s.setSkypeId(employeeMaster.getSkypeId() != null ? employeeMaster.getSkypeId() : "");
			s.setPanCardNo(employeeMaster.getPanCardNo() != null ? employeeMaster.getPanCardNo() : "");
			s.setPersonalEmailId(
					employeeMaster.getPersonalEmailId() != null ? employeeMaster.getPersonalEmailId() : "");
			s.setInJapan(employeeMaster.getInJapan() != null ? employeeMaster.getInJapan() : "");
			List<String> profileSummary = new ArrayList<>();
			// List<WorkHistoryMaster> work =
			// workHistoryRepository.findByEmployee_id(employeeMaster.getId());
			List<EducationDetalisForUpdate> eduationalDetailsForUpdate = new ArrayList<>();
			List<PastEmployeerForUpdate> pastEmployeerForUpdates = new ArrayList<>();
			List<ProjectExpForUpdate> projectExpForUpdates = new ArrayList<>();
			employeeMaster.getWorkHistoryMaster().forEach(i -> {

				if (i.getProfileSummery() != null && !i.getProfileSummery().isEmpty()) {
					profileSummary.add(i.getProfileSummery());
				}

				if (i.getInstituteName() != null && !i.getInstituteName().equals("")) {
					EducationDetalisForUpdate e = new EducationDetalisForUpdate();
					e.setId(i.getId());
					e.setDegree(i.getDegree() != null ? i.getDegree() : "");
					e.setInstituteName(i.getInstituteName() != null ? i.getInstituteName() : "");
					e.setMajor(i.getMajor() != null ? i.getMajor() : "");
					e.setYearOfPassing(i.getYearOfPassing());
					eduationalDetailsForUpdate.add(e);
				}

				if (i.getPastCompanyName() != null && !i.getPastCompanyName().equals("")) {
					PastEmployeerForUpdate p = new PastEmployeerForUpdate();

					p.setId(i.getId());
					p.setPastCompanyName(i.getPastCompanyName() != null ? i.getPastCompanyName() : "");
					p.setPastDepartment(i.getPastDepartment() != null ? i.getPastDepartment() : "");
					p.setPastDesignation(i.getPastDesignation() != null ? i.getPastDesignation() : "");
					p.setPastDateOfJoining(i.getPastDateOfJoining());
					p.setPastReleaseDate(i.getPastReleaseDate());
					pastEmployeerForUpdates.add(p);
				}
//				pastEmployeerForUpdates.removeIf(employee -> Objects.isNull(employee.getPastDateOfJoining()));
//				Collections.sort(pastEmployeerForUpdates,
//						Comparator.comparing(PastEmployeerForUpdate::getPastDateOfJoining).reversed());

				Collections.sort(pastEmployeerForUpdates,
						Comparator.comparing(PastEmployeerForUpdate::getPastDateOfJoining,
								Comparator.nullsFirst(Comparator.reverseOrder())));
				if (i.getProjectName() != null && !i.getProjectName().equals("")) {
					ProjectExpForUpdate pr = new ProjectExpForUpdate();

					pr.setId(i.getId());
					pr.setProjectName(i.getProjectName() != null ? i.getProjectName() : "");
					Boolean checkFlag = false;
					String clientName = workHistoryMasterRepo.selectClientName(i.getId());
					String clientNames = "";
					if (clientName != null && !clientName.isEmpty()) {
						clientNames = clientName;
						checkFlag = true;
					} else {
						clientNames = i.getClientId() != null ? i.getClientId().toString() : "";
						checkFlag = false;
					}
					pr.setFlageCheck(checkFlag);
					pr.setClientName(clientNames);
					pr.setIndustry(i.getIndustry() != null ? i.getIndustry() : "");
					pr.setSalesManagerId(i.getSalesManagerId() != null ? i.getSalesManagerId().toString() : "");
					pr.setRole(i.getRole() != null ? i.getRole() : "");
					pr.setProjectDetails(i.getProjectDetail() != null ? i.getProjectDetail() : "");
					pr.setNoOfPeople(i.getNumberOfPeople() != null ? i.getNumberOfPeople().toString() : "");
					pr.setWorkplace(i.getWorkPlace() != null ? i.getWorkPlace() : "");
					pr.setTechDesc(i.getTechnicalDescription() != null ? i.getTechnicalDescription() : "");
					pr.setProjectDetails(i.getProjectDetail() != null ? i.getProjectDetail() : "");
					pr.setStartTimePeriod(i.getProjectTimeFrom() != null ? i.getProjectTimeFrom() : null);
					pr.setEndTimePeriod(i.getProjectTimeTo() != null ? i.getProjectTimeTo() : null);
					pr.setStartTimePeriod(i.getProjectTimeFrom() != null ? i.getProjectTimeFrom() : null);
					pr.setEndTimePeriod(i.getProjectTimeTo() != null ? i.getProjectTimeTo() : null);

					if (i.getSalesManagerId() != null) {
						EmployeeMaster e = employeeRepository
								.findById(Long.parseLong(i.getSalesManagerId().toString()));
						if (e != null) {
							String firstName = e.getFirstName();
							String middleName = e.getMiddleName() != null ? e.getMiddleName() : "";
							String lastName = e.getLastName() != null ? e.getLastName() : "";

							pr.setSalesManager(firstName + " " + middleName + " " + lastName);
						}
					}

					projectExpForUpdates.add(pr);
				}

			});

			s.setProfileSummary(profileSummary != null && !profileSummary.isEmpty() ? profileSummary.get(0) : "");

			// String yearOfExp = calculateTotalExperience(pastEmployeerForUpdates);
			// s.setTotalyearOfExp(yearOfExp + " years");
//			for (PastEmployeerForUpdate project : pastEmployeerForUpdates) {
//				System.out.println(project.getPastReleaseDate());
//			}

			Map<Integer, String> levels = new HashMap<>();
			levels.put(0, "NA");
			levels.put(1, "Beginner");
			levels.put(2, "Intermediate");
			levels.put(3, "Advanced");
			List<LanguageSkillForUpdate> languageSkillForUpdate = new ArrayList<>();
			List<TechnicalSkillForUpdate> technicalSkillForUpdates = new ArrayList<>();

			employeeMaster.getSkillsMaster().forEach(j -> {

				if (j.getLanguageType() != null && !j.getLanguageType().equals("")) {
					LanguageSkillForUpdate l = new LanguageSkillForUpdate();
					l.setId(j.getId());
					l.setLanguage(j.getLanguageType() != null ? j.getLanguageType() : "");
					l.setReading(j.getReading() != null ? levels.get(j.getReading()) + "" : "");
					l.setSpeaking(j.getSpeaking() != null ? levels.get(j.getSpeaking()) + "" : "");
					l.setWriting(j.getWriting() != null ? levels.get(j.getWriting()) + "" : "");
					l.setCert(j.getDegreeCertification() != null ? j.getDegreeCertification() : "");
					l.setYearOfPassing(j.getYearOfpassing());
					languageSkillForUpdate.add(l);

				}
				if (j.getTechType() != null && !j.getTechType().equals("")) {
					TechnicalSkillForUpdate t = new TechnicalSkillForUpdate();
					t.setId(j.getId());
					t.setType(j.getTechType() != null ? j.getTechType() : "");
					t.setSkillName(j.getTechSkillName() != null ? j.getTechSkillName() : "");
					t.setExperience(j.getTechExperienece() != null ? j.getTechExperienece() : "");
					t.setCert(j.getTechDegree() != null ? j.getTechDegree() : "");
					t.setLevel(j.getTechLevel() != null ? j.getTechLevel() : "");
					t.setYearOfPassingTech(j.getTechYearOfpassing());

					technicalSkillForUpdates.add(t);

				}

			});

			if (eduationalDetailsForUpdate.isEmpty()) {
				eduationalDetailsForUpdate.add(new EducationDetalisForUpdate());
			}
			if (languageSkillForUpdate.isEmpty()) {
				languageSkillForUpdate.add(new LanguageSkillForUpdate());
			}
			if (technicalSkillForUpdates.isEmpty()) {
				technicalSkillForUpdates.add(new TechnicalSkillForUpdate());
			}
			if (pastEmployeerForUpdates.isEmpty()) {
				pastEmployeerForUpdates.add(new PastEmployeerForUpdate());
			}
			if (projectExpForUpdates.isEmpty()) {
				ProjectExpForUpdate p = new ProjectExpForUpdate();
				p.setFlageCheck(false);
				projectExpForUpdates.add(p);
			}

			s.setEducationalDetails(eduationalDetailsForUpdate);
			s.setLanguageSkills(languageSkillForUpdate);
			s.setTechnicalSkills(technicalSkillForUpdates);
			s.setPastEmployeer(pastEmployeerForUpdates);
			s.setProjectExp(projectExpForUpdates);
		}
		return s;

	}

	private String calculateTotalExperience(List<PastEmployeerForUpdate> sortedData) {
		// Calculate the total experience
		double totalExperienceInMonths = 0.0;
		System.out.println("Method started =================================");

		for (PastEmployeerForUpdate pastEmployeer : sortedData) {
			if (pastEmployeer.getPastDateOfJoining() != null) {
				String joiningDate = pastEmployeer.getPastDateOfJoining().toString();
				String releaseDate = null;
				if (pastEmployeer.getPastReleaseDate() != null) {
					releaseDate = pastEmployeer.getPastReleaseDate().toString();
				} else {
					releaseDate = LocalDate.now().toString();
				}
				// Create a DateTimeFormatter for your date format
				DateTimeFormatter formatter = DateTimeFormatter
						.ofPattern("[yyyy-MM-dd]" + "[E MMM dd HH:mm:ss z yyyy]");

				LocalDate localDateJoining = LocalDate.parse(joiningDate, formatter);
				LocalDate localDateRelease = LocalDate.parse(releaseDate, formatter);

				if (localDateJoining != null && localDateRelease != null) {
					Period period = Period.between(localDateJoining, localDateRelease);
					System.out.println(period);
					double months = period.toTotalMonths();
					totalExperienceInMonths += months;
				}
			}
		}
		System.out.println(totalExperienceInMonths);
		// Extract years and months from the total
		int totalYears = (int) totalExperienceInMonths / 12;
		int remainingMonths = (int) totalExperienceInMonths % 12;

		String formattedExperience = String.format(totalYears + "." + remainingMonths);

		System.out.println(formattedExperience);
		return formattedExperience;
	}

	@Override
	public SearchForUpdate updateEmpProfileByHr(String employeeId, SearchForUpdate searchForUpdate,
			MultipartFile profilePic, String[] major, String[] degree, String[] instituteName, String[] yearOfPassing,
			String[] pastCompanyName, String[] pastDepartment, String[] pastDesignation, String[] pastDateOfJoining,
			String[] pastReleaseDate, String[] languageType, String[] speaking, String[] reading, String[] writing,
			String[] certification, String[] languageYearOfPassing, String[] skillType, String[] skillName,
			String[] skillLevel, String[] experience, String[] degreeCert, String[] techYearOfPassing,
			String[] projectName, String[] clientId, String[] clientCheckBox, String[] industry,
			String[] salesManagerId, String[] projectTimeFrom, String[] projectTimeTo, String[] role,
			String[] numberOfPeople, String[] workPlace, String[] projectDetail, String[] technicalDescription) {

		EmployeeMaster employeeMaster = employeeRepository.findByemployee_ID(employeeId);

		if (employeeMaster == null) {
			throw new RuntimeException("Employee not found");
		}
		List<Date> dates = searchForUpdate.getPastEmployeer().stream().map(i -> i.getPastDateOfJoining())
				.collect(Collectors.toList());
		if (pastDateOfJoining != null && pastDateOfJoining.length > 0)
			Arrays.asList(pastDateOfJoining).forEach(i -> {
				dates.add(convertStringToDate(i));
			});
		if (dates != null && !dates.isEmpty())
			dates.sort(Comparator.nullsFirst(Comparator.naturalOrder()));
		if (dates.get(dates.size() - 1) != null) {
			employeeMaster.setJoiningDate(dates.get(dates.size() - 1));
		}
		employeeMaster.setPassword(searchForUpdate.getPassword() != null && !searchForUpdate.getPassword().isEmpty()
				? searchForUpdate.getPassword()
				: employeeMaster.getPassword());
		employeeMaster.setFirstName(searchForUpdate.getFirstName());
		employeeMaster.setMiddleName(searchForUpdate.getMiddleName());
		employeeMaster.setLastName(searchForUpdate.getLastName());
		employeeMaster.setNationality(searchForUpdate.getNationality());
		employeeMaster.setMaritalStatus(searchForUpdate.getMaritalStatus());
		employeeMaster.setFullNameFurigana(searchForUpdate.getFullNameF());
		employeeMaster.setGender(searchForUpdate.getGender());
		employeeMaster.setIsWorking(searchForUpdate.getIsWorking());
		employeeMaster.setEmailId(searchForUpdate.getEmailId());
		employeeMaster.setMobileNumber(searchForUpdate.getMobileNumber());
		employeeMaster.setCity(searchForUpdate.getCity());
		employeeMaster.setAddress(searchForUpdate.getAddress());
		employeeMaster.setPostalCode(searchForUpdate.getPostalCode());
		employeeMaster.setNearestStation(searchForUpdate.getNearestStation());
		employeeMaster.setCountry(searchForUpdate.getCountry());
		employeeMaster.setCurrent_experience(searchForUpdate.getCurrent_experience());
		employeeMaster.setDepartment(searchForUpdate.getDepartment());
		employeeMaster.setDob(searchForUpdate.getDob());
		employeeMaster.setVisaType(searchForUpdate.getVisaType());
		employeeMaster.setEmployeeType(searchForUpdate.getEmployeeType());
		employeeMaster.setEmployeeRole(searchForUpdate.getEmployeeRole());
		employeeMaster.setVisaExpiry(searchForUpdate.getVisaExpiry());
		employeeMaster.setAddress(searchForUpdate.getAddress());
		employeeMaster.setState(searchForUpdate.getState());
		employeeMaster.setPersonalEmailId(searchForUpdate.getPersonalEmailId());
		employeeMaster.setPanCardNo(searchForUpdate.getPanCardNo());
		employeeMaster.setSkypeId(searchForUpdate.getSkypeId());
		employeeMaster.setInJapan(searchForUpdate.getInJapan());

		if (!profilePic.isEmpty()) {
			employeeMaster.setFilename(profilePic.getOriginalFilename());
			employeeMaster.setContentType(profilePic.getContentType());
			try {
				employeeMaster.setProfilePicPath(profilePic.getBytes());
//						employeeRepository.save(employee); // Assuming you have an ImageRepository
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
		employeeRepository.save(employeeMaster);

		List<WorkHistoryMaster> existingEducationList = workHistoryRepository.findByEmployee_id(employeeMaster.getId());

		WorkHistoryMaster whms = new WorkHistoryMaster();
		if (existingEducationList != null && !existingEducationList.isEmpty()) {
			int index = 0;
			for (WorkHistoryMaster whm : existingEducationList) {
				EducationDetalisForUpdate updatedWorkHistory = getUpdatedEducationHistory(whm.getId(),
						searchForUpdate.getEducationalDetails());
				PastEmployeerForUpdate pastEmployeerForUpdate = getUpdatedPastEmpHistory(whm.getId(),
						searchForUpdate.getPastEmployeer());
				ProjectExpForUpdate projectExpForUpdate = getUpdatedProjectWork(whm.getId(),
						searchForUpdate.getProjectExp());

				if (updatedWorkHistory != null && updatedWorkHistory.getInstituteName() != null
						&& !updatedWorkHistory.getInstituteName().equals("")) {
					whm.setInstituteName(updatedWorkHistory.getInstituteName());
					whm.setDegree(updatedWorkHistory.getDegree());
					whm.setMajor(updatedWorkHistory.getMajor());
					whm.setYearOfPassing(updatedWorkHistory.getYearOfPassing());
				} else {
					if (searchForUpdate.getEducationalDetails() != null
							&& !searchForUpdate.getEducationalDetails().isEmpty()
							&& !searchForUpdate.getEducationalDetails().get(0).getInstituteName().equals("")
							&& index == 0) {
						whm.setInstituteName(searchForUpdate.getEducationalDetails().get(0).getInstituteName());
						whm.setDegree(searchForUpdate.getEducationalDetails().get(0).getDegree());
						whm.setMajor(searchForUpdate.getEducationalDetails().get(0).getMajor());
						whm.setYearOfPassing(searchForUpdate.getEducationalDetails().get(0).getYearOfPassing());
					}
				}

				if (pastEmployeerForUpdate != null && pastEmployeerForUpdate.getPastCompanyName() != null
						&& !pastEmployeerForUpdate.getPastCompanyName().equals("")) {
					whm.setPastCompanyName(pastEmployeerForUpdate.getPastCompanyName());
					whm.setPastDepartment(pastEmployeerForUpdate.getPastDepartment());
					whm.setPastDesignation(pastEmployeerForUpdate.getPastDesignation());
					whm.setPastDateOfJoining(pastEmployeerForUpdate.getPastDateOfJoining());
					whm.setPastReleaseDate(pastEmployeerForUpdate.getPastReleaseDate());
				} else {
					if (searchForUpdate.getPastEmployeer() != null && !searchForUpdate.getPastEmployeer().isEmpty()
							&& !searchForUpdate.getPastEmployeer().get(0).getPastCompanyName().equals("")
							&& index == 0) {
						whm.setPastCompanyName(searchForUpdate.getPastEmployeer().get(0).getPastCompanyName());
						whm.setPastDesignation(searchForUpdate.getPastEmployeer().get(0).getPastDesignation());
						whm.setPastDepartment(searchForUpdate.getPastEmployeer().get(0).getPastDepartment());
						whm.setPastDateOfJoining(searchForUpdate.getPastEmployeer().get(0).getPastDateOfJoining());
						whm.setPastReleaseDate(searchForUpdate.getPastEmployeer().get(0).getPastReleaseDate());

					}

				}

				if (projectExpForUpdate != null && projectExpForUpdate.getProjectName() != null
						&& !projectExpForUpdate.getProjectName().equals("")) {
					whm.setProjectName(projectExpForUpdate.getProjectName() != null
							&& !projectExpForUpdate.getProjectName().isEmpty() ? projectExpForUpdate.getProjectName()
									: null);
//					ClientMaster m = null;
//					if (projectExpForUpdate.getClientName() != null && !projectExpForUpdate.getClientName().isEmpty()) {
//						m = clientMasterRepository.findByClientName(projectExpForUpdate.getClientName());
//						if (m != null) {
//							whm.setClientId(m.getId());
//						}
//					}
					System.out.println("true or false === " + projectExpForUpdate.getFlageCheck());
					System.out.println("id of row === " + projectExpForUpdate.getId());
					long idValue = projectExpForUpdate.getId();
					System.out.println("client name === " + projectExpForUpdate.getClientName());
					if (projectExpForUpdate.getFlageCheck() == false) {
						whm.setClientName(null);
						whm.setClientId(projectExpForUpdate.getClientName() != null
								&& !projectExpForUpdate.getClientName().isEmpty()
										? Integer.parseInt(projectExpForUpdate.getClientName())
										: null);

					} else if (projectExpForUpdate.getFlageCheck() == true) {
						whm.setClientId(null);
						whm.setClientName(
								projectExpForUpdate.getClientName() != null ? projectExpForUpdate.getClientName()
										: null);

					}

//					whm.setClientName(projectExpForUpdate.getClientName());
//					whm.setSalesManagerId(projectExpForUpdate.getSalesManager() != null
//							&& !projectExpForUpdate.getSalesManager().isEmpty() ? projectExpForUpdate.getSalesManager()
//									: null);
					whm.setIndustry(
							projectExpForUpdate.getIndustry() != null && !projectExpForUpdate.getIndustry().isEmpty()
									? projectExpForUpdate.getIndustry()
									: null);
					whm.setProjectTimeFrom(
							projectExpForUpdate.getStartTimePeriod() != null ? projectExpForUpdate.getStartTimePeriod()
									: null);
					whm.setProjectTimeTo(
							projectExpForUpdate.getEndTimePeriod() != null ? projectExpForUpdate.getEndTimePeriod()
									: null);
					whm.setRole(projectExpForUpdate.getRole() != null && !projectExpForUpdate.getRole().isEmpty()
							? projectExpForUpdate.getRole()
							: null);
					whm.setNumberOfPeople(projectExpForUpdate.getNoOfPeople() != null
							&& !projectExpForUpdate.getNoOfPeople().isEmpty()
									? Integer.parseInt(projectExpForUpdate.getNoOfPeople())
									: null);
					whm.setWorkPlace(
							projectExpForUpdate.getWorkplace() != null && !projectExpForUpdate.getWorkplace().isEmpty()
									? projectExpForUpdate.getWorkplace()
									: null);
					whm.setProjectDetail(projectExpForUpdate.getProjectDetails() != null
							&& !projectExpForUpdate.getProjectDetails().isEmpty()
									? projectExpForUpdate.getProjectDetails()
									: null);
					whm.setTechnicalDescription(
							projectExpForUpdate.getTechDesc() != null && !projectExpForUpdate.getTechDesc().isEmpty()
									? projectExpForUpdate.getTechDesc()
									: null);
					whm.setSalesManagerId(projectExpForUpdate.getSalesManagerId() != null
							&& !projectExpForUpdate.getSalesManagerId().isEmpty()
									? Integer.parseInt(projectExpForUpdate.getSalesManagerId())
									: null);
				} else {
					if (searchForUpdate.getProjectExp() != null && !searchForUpdate.getProjectExp().isEmpty()
							&& !searchForUpdate.getProjectExp().get(0).getProjectName().equals("") && index == 0) {

						whm.setProjectName(searchForUpdate.getProjectExp().get(0).getProjectName());
						ClientMaster m = null;

						boolean checkFlag = searchForUpdate.getProjectExp().get(0).getFlageCheck();
						if (searchForUpdate.getProjectExp().get(0).getClientName() != null) {
							if (checkFlag == true) {
								whm.setClientName(searchForUpdate.getProjectExp().get(0).getClientName());
							} else if (checkFlag == false) {
								m = clientMasterRepository
										.findByClientName(searchForUpdate.getProjectExp().get(0).getClientName());
								if (m != null) {
									whm.setClientId(m.getId());
								}
							}
						}
//						whm.setClientName(searchForUpdate.getProjectExp().get(0).getClientName());
						whm.setIndustry(searchForUpdate.getProjectExp().get(0).getIndustry());
						whm.setProjectTimeFrom(searchForUpdate.getProjectExp().get(0).getStartTimePeriod());
						whm.setProjectTimeTo(searchForUpdate.getProjectExp().get(0).getEndTimePeriod());
						whm.setRole(searchForUpdate.getProjectExp().get(0).getRole());
						if (searchForUpdate.getProjectExp().get(0).getNoOfPeople() != null
								&& !searchForUpdate.getProjectExp().get(0).getNoOfPeople().isEmpty()) {
							whm.setNumberOfPeople(
									Integer.parseInt(searchForUpdate.getProjectExp().get(0).getNoOfPeople()));
						}
						whm.setWorkPlace(searchForUpdate.getProjectExp().get(0).getWorkplace());
						whm.setProjectDetail(searchForUpdate.getProjectExp().get(0).getProjectDetails());
						whm.setTechnicalDescription(searchForUpdate.getProjectExp().get(0).getTechDesc());
						whm.setSalesManagerId(searchForUpdate.getProjectExp().get(0).getSalesManagerId() != null
								&& !searchForUpdate.getProjectExp().get(0).getSalesManagerId().isEmpty()
										? Integer.parseInt(searchForUpdate.getProjectExp().get(0).getSalesManagerId())
										: null);
					}
				}
				index++;
				whm.setProfileSummery(searchForUpdate.getProfileSummary());
				workHistoryRepository.save(whm);
			}
		}

		else {
			if ((existingEducationList.isEmpty())) {
				whms.setInstituteName(!searchForUpdate.getEducationalDetails().get(0).getInstituteName().equals("")
						? searchForUpdate.getEducationalDetails().get(0).getInstituteName()
						: null);
				whms.setDegree(!searchForUpdate.getEducationalDetails().get(0).getDegree().equals("")
						? searchForUpdate.getEducationalDetails().get(0).getDegree()
						: null);
				whms.setMajor(!searchForUpdate.getEducationalDetails().get(0).getMajor().equals("")
						? searchForUpdate.getEducationalDetails().get(0).getMajor()
						: null);
				whms.setYearOfPassing(searchForUpdate.getEducationalDetails().get(0).getYearOfPassing() != null
						? searchForUpdate.getEducationalDetails().get(0).getYearOfPassing()
						: null);
				whms.setEmployeeId(!employeeMaster.getId().toString().equals("") ? employeeMaster.getId() : null);
				whms.setPastCompanyName(!searchForUpdate.getPastEmployeer().get(0).getPastCompanyName().equals("")
						? searchForUpdate.getPastEmployeer().get(0).getPastCompanyName()
						: null);
				whms.setPastDesignation(!searchForUpdate.getPastEmployeer().get(0).getPastDesignation().equals("")
						? searchForUpdate.getPastEmployeer().get(0).getPastDesignation()
						: null);
				whms.setPastDepartment(!searchForUpdate.getPastEmployeer().get(0).getPastDepartment().equals("")
						? searchForUpdate.getPastEmployeer().get(0).getPastDepartment()
						: null);
				whms.setPastDateOfJoining(searchForUpdate.getPastEmployeer().get(0).getPastDateOfJoining() != null
						? searchForUpdate.getPastEmployeer().get(0).getPastDateOfJoining()
						: null);
				whms.setPastReleaseDate(searchForUpdate.getPastEmployeer().get(0).getPastReleaseDate() != null
						? searchForUpdate.getPastEmployeer().get(0).getPastReleaseDate()
						: null);
				whms.setProjectName(!searchForUpdate.getProjectExp().get(0).getProjectName().equals("")
						? searchForUpdate.getProjectExp().get(0).getProjectName()
						: null);

				ClientMaster m = null;
				boolean checkFlag = searchForUpdate.getProjectExp().get(0).getFlageCheck();
				if (searchForUpdate.getProjectExp().get(0).getClientName() != null) {
					if (checkFlag == true) {
						whms.setClientName(searchForUpdate.getProjectExp().get(0).getClientName());
					} else if (checkFlag == false) {
						m = clientMasterRepository
								.findByClientName(searchForUpdate.getProjectExp().get(0).getClientName());
						if (m != null) {
							whms.setClientId(m.getId());
						}
					}
				}

				whms.setIndustry(!searchForUpdate.getProjectExp().get(0).getIndustry().equals("")
						? searchForUpdate.getProjectExp().get(0).getIndustry()
						: null);
				whms.setRole(!searchForUpdate.getProjectExp().get(0).getRole().equals("")
						? searchForUpdate.getProjectExp().get(0).getRole()
						: null);
				whms.setNumberOfPeople(!searchForUpdate.getProjectExp().get(0).getNoOfPeople().equals("")
						? Integer.parseInt(searchForUpdate.getProjectExp().get(0).getNoOfPeople())
						: null);
				whms.setWorkPlace(!searchForUpdate.getProjectExp().get(0).getWorkplace().equals("")
						? searchForUpdate.getProjectExp().get(0).getWorkplace()
						: null);
				whms.setProjectDetail(!searchForUpdate.getProjectExp().get(0).getProjectDetails().equals("")
						? searchForUpdate.getProjectExp().get(0).getProjectDetails()
						: null);
				whms.setTechnicalDescription(!searchForUpdate.getProjectExp().get(0).getTechDesc().equals("")
						? searchForUpdate.getProjectExp().get(0).getTechDesc()
						: null);
				whms.setSalesManagerId(searchForUpdate.getProjectExp().get(0).getSalesManagerId() != null
						&& !searchForUpdate.getProjectExp().get(0).getSalesManagerId().isEmpty()
								? Integer.parseInt(searchForUpdate.getProjectExp().get(0).getSalesManagerId())
								: null);
				whms.setProjectTimeFrom(searchForUpdate.getProjectExp().get(0).getStartTimePeriod());
				whms.setProjectTimeTo(searchForUpdate.getProjectExp().get(0).getEndTimePeriod());
				workHistoryRepository.save(whms);
			}

		}

		Map<String, Integer> levels = new HashMap<>();
		levels.put("NA", 0);
		levels.put("Beginner", 1);
		levels.put("Intermediate", 2);
		levels.put("Advanced", 3);
		List<SkillsMaster> existingSkill = skillsRepository.findByEmployeeId(employeeMaster.getId().toString());
		SkillsMaster skms = new SkillsMaster();
		if (existingSkill != null && !existingSkill.isEmpty()) {
			int index = 0;
			for (SkillsMaster skm : existingSkill) {
				LanguageSkillForUpdate languageSkillForUpdate = getUpdatedLanguageHistory(skm.getId(),
						searchForUpdate.getLanguageSkills());
				TechnicalSkillForUpdate technicalSkillForUpdate = getUpdatedtechHistory(skm.getId(),
						searchForUpdate.getTechnicalSkills());
				if (languageSkillForUpdate != null && languageSkillForUpdate.getLanguage() != null
						&& !languageSkillForUpdate.getLanguage().equals("")) {
					skm.setLanguageType(languageSkillForUpdate.getLanguage());
					skm.setSpeaking(levels.get(languageSkillForUpdate.getSpeaking()));
					skm.setReading(levels.get(languageSkillForUpdate.getReading()));
					skm.setWriting(levels.get(languageSkillForUpdate.getWriting()));
					skm.setDegreeCertification(languageSkillForUpdate.getCert());
					skm.setYearOfpassing(languageSkillForUpdate.getYearOfPassing());
				} else {
					if (searchForUpdate.getLanguageSkills() != null && !searchForUpdate.getLanguageSkills().isEmpty()
							&& !searchForUpdate.getLanguageSkills().get(0).getLanguage().equals("") && index == 0) {
						skm.setLanguageType(searchForUpdate.getLanguageSkills().get(0).getLanguage());
						if (searchForUpdate.getLanguageSkills().get(0).getSpeaking() != null) {
							skm.setSpeaking(levels.get(searchForUpdate.getLanguageSkills().get(0).getSpeaking()));
						}
						if (searchForUpdate.getLanguageSkills().get(0).getReading() != null) {
							skm.setReading(levels.get(searchForUpdate.getLanguageSkills().get(0).getReading()));
						}
						if (searchForUpdate.getLanguageSkills().get(0).getWriting() != null) {
							skm.setWriting(levels.get(searchForUpdate.getLanguageSkills().get(0).getWriting()));
						}
						skm.setDegreeCertification(searchForUpdate.getLanguageSkills().get(0).getCert());
						skm.setYearOfpassing(searchForUpdate.getLanguageSkills().get(0).getYearOfPassing());
					}
				}
				if (technicalSkillForUpdate != null && technicalSkillForUpdate.getType() != null
						&& technicalSkillForUpdate.getType() != null && !technicalSkillForUpdate.getType().equals("")) {
					skm.setTechType(technicalSkillForUpdate.getType());
					skm.setTechSkillName(technicalSkillForUpdate.getSkillName());
					skm.setTechLevel(technicalSkillForUpdate.getLevel());
					skm.setTechExperienece(technicalSkillForUpdate.getExperience());
					skm.setTechDegree(technicalSkillForUpdate.getCert());
					skm.setTechYearOfpassing(technicalSkillForUpdate.getYearOfPassingTech());
				} else {
					if (searchForUpdate.getTechnicalSkills() != null && !searchForUpdate.getTechnicalSkills().isEmpty()
							&& !searchForUpdate.getTechnicalSkills().get(0).getType().equals("") && index == 0) {
						skm.setTechType(searchForUpdate.getTechnicalSkills().get(0).getType());
						skm.setTechSkillName(searchForUpdate.getTechnicalSkills().get(0).getSkillName());
						skm.setTechDegree(searchForUpdate.getTechnicalSkills().get(0).getCert());
						skm.setTechLevel(searchForUpdate.getTechnicalSkills().get(0).getLevel());
						skm.setTechExperienece(searchForUpdate.getTechnicalSkills().get(0).getExperience());
						skm.setTechYearOfpassing(searchForUpdate.getTechnicalSkills().get(0).getYearOfPassingTech());
					}
				}
				index++;
				skillsMasterRepository.save(skm);
			}

		} else {
			if (existingSkill.isEmpty()) {
				skms.setEmployeeId(employeeMaster.getId());
				skms.setLanguageType(searchForUpdate.getLanguageSkills().get(0).getLanguage());
				skms.setSpeaking(levels.get(searchForUpdate.getLanguageSkills().get(0).getSpeaking()));
				skms.setReading(levels.get(searchForUpdate.getLanguageSkills().get(0).getReading()));
				skms.setWriting(levels.get(searchForUpdate.getLanguageSkills().get(0).getWriting()));
				skms.setDegreeCertification(searchForUpdate.getLanguageSkills().get(0).getCert());
				skms.setYearOfpassing(searchForUpdate.getLanguageSkills().get(0).getYearOfPassing());
				skms.setTechType(searchForUpdate.getTechnicalSkills().get(0).getType());
				skms.setTechSkillName(searchForUpdate.getTechnicalSkills().get(0).getSkillName());
				skms.setTechDegree(searchForUpdate.getTechnicalSkills().get(0).getCert());
				skms.setTechLevel(searchForUpdate.getTechnicalSkills().get(0).getLevel());
				skms.setTechExperienece(searchForUpdate.getTechnicalSkills().get(0).getExperience());
				skms.setTechYearOfpassing(searchForUpdate.getTechnicalSkills().get(0).getYearOfPassingTech());

				skillsMasterRepository.save(skms);
			}
		}

//			int maxlen = Math.max(major.length, pastCompanyName.length);
		List<WorkHistoryMaster> newWorkHistoryList = new ArrayList<>();

//			for(int i=0;i<=maxlen; i++) {
		if (instituteName != null) {
			for (int i = 0; i < instituteName.length; i++) {
				if (!instituteName[i].isEmpty()) {
					WorkHistoryMaster newWorkHistory = new WorkHistoryMaster();
					if (i < major.length && major[i] != null) {
						newWorkHistory.setMajor(major[i]);
					}
					if (i < degree.length && degree[i] != null) {
						newWorkHistory.setDegree(degree[i]);
					}
					newWorkHistory.setInstituteName(instituteName[i]);
					if (i < yearOfPassing.length && yearOfPassing[i] != null) {
						newWorkHistory.setYearOfPassing(convertStringToDate(yearOfPassing[i]));
					}
					newWorkHistory.setEmployeeId(employeeMaster.getId());
					newWorkHistoryList.add(newWorkHistory);
				}
			}
		}

		if (pastCompanyName != null) {
			for (int i = 0; i < pastCompanyName.length; i++) {
				if (pastCompanyName[i] != null && !pastCompanyName[i].isEmpty()) {
					WorkHistoryMaster newWorkHistory = new WorkHistoryMaster();
					newWorkHistory.setEmployeeId(employeeMaster.getId());
					newWorkHistory.setPastCompanyName(pastCompanyName[i]);
					if (i < pastDepartment.length && pastDepartment[i] != null) {
						newWorkHistory.setPastDepartment(pastDepartment[i]);
					}
					if (i < pastDesignation.length && pastDesignation[i] != null) {
						newWorkHistory.setPastDesignation(pastDesignation[i]);
					}
					if (i < pastDateOfJoining.length && pastDateOfJoining[i] != null) {
						newWorkHistory.setPastDateOfJoining(convertStringToDate(pastDateOfJoining[i]));
					}
					if (i < pastReleaseDate.length && pastReleaseDate[i] != null) {
						newWorkHistory.setPastReleaseDate(convertStringToDate(pastReleaseDate[i]));
					}
					// newWorkHistory.setEmployee(employeeMaster);
					newWorkHistoryList.add(newWorkHistory);
				}
			}
		}

		if (projectName != null) {
			for (int i = 0; i < projectName.length; i++) {
				if (projectName[i] != null && !projectName[i].isEmpty()) {
					WorkHistoryMaster newWorkHistory = new WorkHistoryMaster();
					ClientMaster m = null;
					Integer checkedVal = Integer.parseInt(clientCheckBox[i]);
					if (clientId != null && clientId.length > 0 && clientId[i] != null) {

						if (checkedVal == 1) {
							newWorkHistory.setClientName(clientId[i]);
						} else if (checkedVal == 0) {
							m = clientMasterRepository
									.findByClientName(searchForUpdate.getProjectExp().get(0).getClientName());
							if (m != null)
								newWorkHistory.setClientId(m.getId());
						}

					}
					if (projectName != null && i < projectName.length && projectName[i] != null)
						newWorkHistory.setProjectName(projectName[i]);
					if (industry != null && i < industry.length && industry[i] != null)
						newWorkHistory.setIndustry(industry[i]);
					if (salesManagerId != null && i < salesManagerId.length && salesManagerId[i] != null)
						newWorkHistory.setSalesManagerId(Integer.parseInt(salesManagerId[i]));
					if (role != null && i < role.length && role[i] != null)
						newWorkHistory.setRole(role[i]);
					if (numberOfPeople != null && i < numberOfPeople.length && numberOfPeople[i] != null
							&& !numberOfPeople[i].isEmpty())
						newWorkHistory.setNumberOfPeople(Integer.parseInt(numberOfPeople[i]));
					if (workPlace != null && i < workPlace.length && workPlace[i] != null)
						newWorkHistory.setWorkPlace(workPlace[i]);
					if (projectDetail != null && i < projectDetail.length && projectDetail[i] != null)
						newWorkHistory.setProjectDetail(projectDetail[i]);
					if (technicalDescription != null && i < technicalDescription.length
							&& technicalDescription[i] != null)
						newWorkHistory.setTechnicalDescription(technicalDescription[i]);
					if (employeeMaster.getId() != null)
						newWorkHistory.setEmployeeId(employeeMaster.getId());
					if (projectTimeFrom != null && i < projectTimeFrom.length && projectTimeFrom[i] != null
							&& !projectTimeFrom[i].isEmpty())
						newWorkHistory.setProjectTimeFrom(convertStringToDate(projectTimeFrom[i]));
					if (projectTimeTo != null && i < projectTimeTo.length && projectTimeTo[i] != null
							&& !projectTimeTo[i].isEmpty())
						newWorkHistory.setProjectTimeTo(convertStringToDate(projectTimeTo[i]));

					newWorkHistoryList.add(newWorkHistory);
				}
			}
		}

		workHistoryRepository.saveAll(newWorkHistoryList);
//			}
		// Create new SkillsMaster for updatedEmployee
		List<SkillsMaster> newSkillsList = new ArrayList<>();

		if (languageType != null) {
			for (int i = 0; i < languageType.length; i++) {
				if (languageType[i] != null && !languageType[i].isEmpty()) {
					SkillsMaster newSkill = new SkillsMaster();
					newSkill.setLanguageType(languageType[i]);
					if (speaking != null && i < speaking.length && speaking[i] != null && !speaking[i].isEmpty())
						newSkill.setSpeaking(Integer.parseInt(speaking[i]));
					if (reading != null && i < reading.length && reading[i] != null && !reading[i].isEmpty())
						newSkill.setReading(Integer.parseInt(reading[i]));
					if (writing != null && i < writing.length && writing[i] != null && !writing[i].isEmpty())
						newSkill.setWriting(Integer.parseInt(writing[i]));
					if (certification != null && i < certification.length && certification[i] != null
							&& !certification[i].isEmpty())
						newSkill.setDegreeCertification(certification[i]);
					if (languageYearOfPassing != null && i < languageYearOfPassing.length
							&& languageYearOfPassing[i] != null && !languageYearOfPassing[i].isEmpty())
						newSkill.setYearOfpassing(convertStringToDate(languageYearOfPassing[i]));
					newSkill.setEmployeeId(employeeMaster.getId());

					newSkillsList.add(newSkill);
				}
			}
		}

		if (skillType != null) {
			for (int i = 0; i < skillType.length; i++) {
				if (skillType[i] != null && !skillType[i].isEmpty()) {
					SkillsMaster newSkill = new SkillsMaster();
					newSkill.setTechType(skillType[i]);
					if (skillName != null && i < skillName.length && skillName[i] != null && !skillName[i].isEmpty())
						newSkill.setTechSkillName(skillName[i]);
					if (skillLevel != null && i < skillLevel.length && skillLevel[i] != null
							&& !skillLevel[i].isEmpty())
						newSkill.setTechLevel(skillLevel[i]);
					if (experience != null && i < experience.length && experience[i] != null
							&& !experience[i].isEmpty())
						newSkill.setTechExperienece(experience[i]);
					if (degreeCert != null && i < degreeCert.length && degreeCert[i] != null
							&& !degreeCert[i].isEmpty())
						newSkill.setTechDegree(degreeCert[i]);
					if (techYearOfPassing != null && i < techYearOfPassing.length && techYearOfPassing[i] != null
							&& !techYearOfPassing[i].isEmpty())
						newSkill.setTechYearOfpassing(convertStringToDate(techYearOfPassing[i]));
					newSkill.setEmployeeId(employeeMaster.getId());

					newSkillsList.add(newSkill);
				}
			}
		}

		// Save all new SkillsMaster records
		skillsRepository.saveAll(newSkillsList);

		SearchForUpdate s = employeeMasterService.searchForUpdate(employeeId);
		return s;

	}

	// ADDED[S] Pavan. for update employee
	private EducationDetalisForUpdate getUpdatedEducationHistory(Long id,
			List<EducationDetalisForUpdate> updatedWorkHistoryList) {
		if (updatedWorkHistoryList != null) {
			for (EducationDetalisForUpdate updatedHistory : updatedWorkHistoryList) {
				Long updatedHistoryId = updatedHistory.getId();
				if (updatedHistoryId != null && updatedHistoryId.equals(id)) {
					return updatedHistory;
				}
			}
		}
		return null;
	}

	private PastEmployeerForUpdate getUpdatedPastEmpHistory(Long id,
			List<PastEmployeerForUpdate> updatedWorkHistoryList) {
		if (updatedWorkHistoryList != null) {
			for (PastEmployeerForUpdate updatedPastEmp : updatedWorkHistoryList) {
				Long updatedHistoryId = updatedPastEmp.getId();
				if (updatedHistoryId != null && updatedHistoryId.equals(id)) {
					return updatedPastEmp;
				}
			}
		}
		return null;
	}

	private ProjectExpForUpdate getUpdatedProjectWork(Long id, List<ProjectExpForUpdate> updatedWorkHistoryList) {
		if (updatedWorkHistoryList != null) {
			for (ProjectExpForUpdate updatedPastEmp : updatedWorkHistoryList) {
				Long updatedHistoryId = updatedPastEmp.getId();
				if (updatedHistoryId != null && updatedHistoryId.equals(id)) {
					return updatedPastEmp;
				}
			}
		}
		return null;
	}

	private LanguageSkillForUpdate getUpdatedLanguageHistory(Long id,
			List<LanguageSkillForUpdate> updatedLanguageList) {
		if (updatedLanguageList != null) {
			for (LanguageSkillForUpdate updatedHistory : updatedLanguageList) {
				Long updatedHistoryId = updatedHistory.getId();
				if (updatedHistoryId != null && updatedHistoryId.equals(id)) {
					return updatedHistory;
				}
			}
		}
		return null;
	}

	private TechnicalSkillForUpdate getUpdatedtechHistory(Long id, List<TechnicalSkillForUpdate> updatedLanguageList) {
		if (updatedLanguageList != null) {
			for (TechnicalSkillForUpdate updateTechHistory : updatedLanguageList) {
				Long updatedHistoryId = updateTechHistory.getId();
				if (updatedHistoryId != null && updatedHistoryId.equals(id)) {
					return updateTechHistory;
				}
			}
		}
		return null;
	}

	@Override
	public List<EmployeeMaster> getemployeeDetails() {
		//
		return employeeRepository.salesManagers();
	}

	@Autowired
	private MergedEmpRepository mergedEmpRepository;

	@Override
	@Transactional
	public String mergeOuterEmployeeById(String id, String empid, MergeBody mergeBody) throws Exception {
		Optional<EmployeeMaster> employee = Optional.ofNullable(employeeRepository.findByOuterEmployeeId(empid))
				.orElseThrow();
		if (mergeBody != null) {
			if (mergeBody.getEmployeeId() != null && !mergeBody.getEmployeeId().isEmpty())
				employee.get().setEmp_id(mergeBody.getEmployeeId());
			else
				throw new Exception("Employee Id not available");

			if (mergeBody.getEmailId() != null && !mergeBody.getEmailId().isEmpty())
				employee.get().setEmailId(mergeBody.getEmailId());
			else
				throw new Exception("Email Id not available");

			if (mergeBody.getPassword() != null && !mergeBody.getPassword().isEmpty())
				employee.get().setPassword(mergeBody.getPassword());
			else
				throw new Exception("Password not available");

			if (mergeBody.getEmployeeRole() != null && !mergeBody.getEmployeeRole().isEmpty())
				employee.get().setEmployeeRole(mergeBody.getEmployeeRole());
			else
				throw new Exception("Employee Role not available");

			if (mergeBody.getEmployeeType() != null && !mergeBody.getEmployeeType().isEmpty())
				employee.get().setEmployeeType(mergeBody.getEmployeeType());
			else
				throw new Exception("Employee Type not available");

			if (employee.get().getOuteremp() != null && employee.get().getOuteremp().getPersonalEmail() != null
					&& !employee.get().getOuteremp().getPersonalEmail().isEmpty())
				employee.get().setPersonalEmailId(employee.get().getOuteremp().getPersonalEmail());
			if (mergeBody.getPanCardNo() != null && !mergeBody.getPanCardNo().isEmpty())
				employee.get().setPanCardNo(mergeBody.getPanCardNo());
			if (mergeBody.getSkypeId() != null && !mergeBody.getSkypeId().isEmpty())
				employee.get().setSkypeId(mergeBody.getSkypeId());
			List<String> m = Arrays.asList(employee.get().getFirstName().split(" "));

			if (m.size() == 2) {
				employee.get().setFirstName(m.get(0));
				employee.get().setLastName(m.get(1));
			} else if (m.size() > 2) {
				employee.get().setFirstName(m.get(0));
				employee.get().setMiddleName(m.get(1));
				String l = "";
				for (int i = 2; i < m.size(); i++)
					l += " " + m.get(i);
				employee.get().setLastName(l);
			}
			employee.get().setIsOuterEmployee("0");
			employee.get().setIsWorking(1);
			if (employee.get().getVisaValidTo() != null)
				employee.get().setVisaExpiry(employee.get().getVisaValidTo());
			EmployeeMaster e = employeeRepository.save(employee.get());

			MergedEmpHistory mergedEmpHistory = new MergedEmpHistory();
			mergedEmpHistory.setCandidate_empId(e.getId().toString());
			mergedEmpHistory.setMergedByEmpId(id);
			mergedEmpHistory.setMergedDate(new Date());
			mergedEmpHistory = mergedEmpRepository.save(mergedEmpHistory);

			if (mergeBody.getDateOfJoining() != null) {
				employee.get().setJoiningDate(convertStringToDate(mergeBody.getDateOfJoining()));
				WorkHistoryMaster w = new WorkHistoryMaster();
				w.setPastCompanyName("Indo Sakura Software Pvt Ltd");
				w.setPastDepartment(mergeBody.getEmployeeRole());
				w.setPastDesignation(mergeBody.getEmployeeType());
				w.setPastDateOfJoining(convertStringToDate(mergeBody.getDateOfJoining()));
				w.setEmployeeId(e.getId());
				workHistoryMasterRepo.save(w);
			} else {
				throw new Exception("Date of Joining not available");

			}
		}

		List<SkillsMaster> skills = skillsMasterRepository.findByOuterEmployeeId(empid);
		if (skills != null && !skills.isEmpty()) {
			skills.forEach(i -> {
				i.setEmployeeId(employee.get().getId());
			});
			skillsMasterRepository.saveAll(skills);
		}

		List<WorkHistoryMaster> work = workHistoryMasterRepo.getOuterEmployee(Long.parseLong(empid));

		if (work != null && !work.isEmpty()) {
			work.forEach(i -> {
				i.setEmployeeId(employee.get().getId());
			});
			workHistoryMasterRepo.saveAll(work);
		}
		return "1";
	}

	@Override
	public String employeeExcelUpdate(MultipartFile file, String id) throws IOException, ParseException {
		byte[] data = file.getBytes();
		try {
			InputStream stream = new ByteArrayInputStream(data);
			XSSFWorkbook excel = new XSSFWorkbook(stream);
			XSSFSheet sheet1 = excel.getSheetAt(0);
			if (sheet1 != null) {
				for (Integer i = 1; i < sheet1.getPhysicalNumberOfRows() - 1; i++) {
					Row row = sheet1.getRow(i);
					if (row != null) {
						Cell cell1 = row.getCell(1);
						Cell cell2 = row.getCell(2);
						if (cell1 != null && cell1.toString() != null && !cell1.toString().isEmpty() && cell2 != null
								&& cell2.toString() != null && !cell2.toString().isEmpty()) {
							System.out.println("LENNTHTTTGT " + cell1.toString().toString().length());
							String employeeId = null;
							if (cell1.toString().contains("[") || cell1.toString().contains("]"))
								employeeId = cell1.toString().toString().substring(1,
										cell1.toString().toString().length() - 1);
							else {
								Double id1 = cell1.getNumericCellValue();
								employeeId = id1.intValue() + "";
							}
							if (employeeId == null || employeeId.isEmpty())
								continue;
							String name = cell2.getStringCellValue();
							String[] fullName = name.split(" ");
							if (fullName != null && !Arrays.asList(fullName).isEmpty()) {
								String firstName = "";
								String middleName = "";
								String lastName = "";
								EmployeeMaster employee = employeeRepository.findByEmpId(employeeId);
								if (fullName.length == 2) {
									firstName = fullName[0];
									lastName = fullName[1];
								} else if (fullName.length > 2) {
									firstName = fullName[0];
									middleName = fullName[1];
									for (Integer r = 2; r < fullName.length; r++) {
										lastName += " " + fullName[r];
									}
								} else if (fullName.length == 1) {
									firstName = fullName[0];
								}
								List<String> dateFormats = new ArrayList<>();
								dateFormats.add("dd-MMM-yyyy");
								dateFormats.add("yyyy-MM-dd");
								WorkHistoryMaster whm = null;
								if (employee == null) {
									employee = new EmployeeMaster();
									employee.setEmp_id(employeeId);
									employee.setEmployeeRole(row.getCell(5).getStringCellValue());
									employee.setFirstName(firstName);
									if (middleName != null && !middleName.isEmpty())
										employee.setMiddleName(middleName);
									if (lastName != null && !lastName.isEmpty())
										employee.setLastName(lastName);
									employee.setPassword("ISS@123");
									employee.setIsWorking(1);
									employee.setIsOuterEmployee("0");
									employee.setEmployeeType("Engineer");
									whm = new WorkHistoryMaster();
									whm.setPastCompanyName("Indo Sakura Software Pvt Ltd");

									Cell cellJoiningDate = row.getCell(8);
									if (cellJoiningDate != null && !cellJoiningDate.toString().isEmpty()) {
										for (String x : dateFormats) {
											try {
												SimpleDateFormat sdf = new SimpleDateFormat(x);
												whm.setPastDateOfJoining(sdf.parse(cellJoiningDate.toString()));
												break;
											} catch (Exception e) {
												continue;
											}

										}

									}

									Cell cellReleaseDate = row.getCell(9);
									if (cellReleaseDate != null && !cellReleaseDate.toString().isEmpty()) {
										for (String x : dateFormats) {
											try {
												SimpleDateFormat sdf = new SimpleDateFormat(x);
												whm.setPastReleaseDate(sdf.parse(cellReleaseDate.toString()));
												break;
											} catch (Exception e) {
												continue;
											}

										}
									}

								}

								Cell cellJoiningDate = row.getCell(8);
								Date joining = null;
								Date release = null;
								System.out.println("JIFIBFIFIFFIJF " + cellJoiningDate.toString() + " "
										+ cellJoiningDate.getCellType());
								if (cellJoiningDate != null && !cellJoiningDate.toString().isEmpty()) {
									for (String x : dateFormats) {
										try {
											SimpleDateFormat sdf = new SimpleDateFormat(x);
											employee.setJoiningDate(sdf.parse(cellJoiningDate.toString()));
											joining = employee.getJoiningDate();
											break;
										} catch (Exception e) {
											continue;
										}
									}
								}

								Cell cellReleaseDate = row.getCell(9);
								if (cellReleaseDate != null && !cellReleaseDate.toString().isEmpty()) {
									for (String x : dateFormats) {
										try {
											SimpleDateFormat sdf = new SimpleDateFormat(x);
											employee.setReleaseDate(sdf.parse(cellReleaseDate.toString()));
											joining = employee.getJoiningDate();
											break;
										} catch (Exception e) {
											continue;
										}
									}
								}
								Cell cellTotalExperience = row.getCell(11);
								CellType y = cellTotalExperience.getCellType();

								if (cellTotalExperience != null && cellTotalExperience.getNumericCellValue() != 0) {
									Double roundOff1 = Math.round(cellTotalExperience.getNumericCellValue() * 10.0)
											/ 10.0;
									employee.setCurrent_experience(roundOff1 + " years");

								} else {
									if (release == null)
										release = new Date();
									long diffInMillies = Math.abs(release.getTime() - joining.getTime());
									long diff = TimeUnit.DAYS.convert(diffInMillies, TimeUnit.MILLISECONDS);
									long year = diff / 365;
									long m = diff % 365;
									m = m / 30;
									Double x = (Double) (m / 12.0d);
									Double roundOff = Math.round(x * 10.0) / 10.0;
									roundOff += year;
									System.out.println(roundOff + "years");
									employee.setCurrent_experience(roundOff + "years");
								}
								Cell cellLocation = row.getCell(12);
								if (cellLocation != null && cellLocation.toString() != null
										&& !cellLocation.toString().isEmpty()) {
									if (cellLocation.toString().equalsIgnoreCase("offshore"))
										employee.setInJapan("0");
									else if (cellLocation.toString().equalsIgnoreCase("onsite"))
										employee.setInJapan("1");
								} else {
									employee.setInJapan("0");
								}
								Cell cellDob = row.getCell(15);
								System.out.println("cellDob " + cellDob.getCellType());
								if (cellDob != null && !cellDob.toString().isEmpty()) {
									for (String x : dateFormats) {
										try {
											SimpleDateFormat sdf = new SimpleDateFormat(x);
											employee.setDob(sdf.parse(cellDob.toString()));
											joining = employee.getJoiningDate();
											break;
										} catch (Exception e) {
											continue;
										}
									}
								}

								Cell cellAge = row.getCell(16);
								System.out.println(cellAge.getNumericCellValue());
								if (cellAge != null && cellAge.getNumericCellValue() != 0) {
									Double age = cellAge.getNumericCellValue();
									employee.setAge(age.intValue());

								}
								Cell cellGender = row.getCell(18);
								if (cellGender != null && cellGender.toString() != null
										&& !cellGender.toString().isEmpty()) {
									if (cellGender.toString().equalsIgnoreCase("Male"))
										employee.setGender("male");
									else if (cellGender.toString().equalsIgnoreCase("Female"))
										employee.setGender("female");
								}
								Cell cellVisaType = row.getCell(19);
								if (cellVisaType != null && cellVisaType.toString() != null
										&& !cellVisaType.toString().isEmpty()) {
									employee.setVisaType(cellVisaType.toString());
								}

								Cell cellVisaExpiry = row.getCell(20);

								if (cellVisaExpiry != null && !cellVisaExpiry.toString().isEmpty()) {
									for (String x : dateFormats) {
										try {
											SimpleDateFormat sdf = new SimpleDateFormat(x);
											employee.setVisaExpiry(sdf.parse(cellVisaExpiry.toString()));
											joining = employee.getJoiningDate();
											break;
										} catch (Exception e) {
											continue;
										}
									}

								}

								Cell cellMobileNumberIn = row.getCell(25);

								if (cellMobileNumberIn != null) {
									if (cellMobileNumberIn.getCellType().toString().equalsIgnoreCase("Numeric")
											&& cellMobileNumberIn.getNumericCellValue() != 0d) {
										DecimalFormat df = new DecimalFormat("#,###");
										employee.setMobileNumber(df.parse(cellMobileNumberIn.toString()).toString());
									} else if (cellMobileNumberIn.getCellType().toString().equalsIgnoreCase("String")) {
										System.out.println(cellMobileNumberIn.toString().substring(
												cellMobileNumberIn.toString().length() - 11,
												cellMobileNumberIn.toString().length() - 1));
										employee.setMobileNumber(cellMobileNumberIn.toString().substring(
												cellMobileNumberIn.toString().length() - 11,
												cellMobileNumberIn.toString().length() - 1));
									}
								}

								Cell cellSkypeId = row.getCell(27);
								if (cellSkypeId != null && cellSkypeId.toString() != null
										&& !cellSkypeId.toString().isEmpty()) {
									employee.setSkypeId(cellSkypeId.toString());
								}

								Cell cellEmailId = row.getCell(28);
								if (cellEmailId != null && cellEmailId.toString() != null
										&& !cellEmailId.toString().isEmpty()) {
									employee.setEmailId(cellEmailId.toString());
								}

								Cell cellGmailId = row.getCell(29);
								if (cellGmailId != null && cellGmailId.toString() != null
										&& !cellGmailId.toString().isEmpty()) {
									employee.setPersonalEmailId(cellGmailId.toString());
								}

								Cell cellAddress = row.getCell(30);
								if (cellAddress != null && cellAddress.toString() != null
										&& !cellAddress.toString().isEmpty()) {
									employee.setAddress(cellAddress.toString());
								}

								Cell cellPAN = row.getCell(31);
								if (cellPAN != null && cellPAN.toString() != null && !cellPAN.toString().isEmpty()) {
									employee.setPanCardNo(cellPAN.toString());
								}
								EmployeeMaster employeeMaster = employeeRepository.save(employee);
								if (whm != null) {
									whm.setEmployeeId(employeeMaster.getId());
									workHistoryRepository.save(whm);
								}

							} else {
								continue;
							}
						} else {
							break;
						}
					}

				}
			}
			excel.close();
			return "1";
		} catch (Exception e) {
			e.printStackTrace();
			return "2";
		}
	}
}
