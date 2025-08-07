package com.indosakura.employeeskillsheet.controller;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.Properties;
import java.util.stream.Collectors;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.google.gson.Gson;
import com.indosakura.employeeskillsheet.model.ClientMaster;
import com.indosakura.employeeskillsheet.model.ClientRead;
import com.indosakura.employeeskillsheet.model.EmployeeMaster;
import com.indosakura.employeeskillsheet.model.JSonResp;
import com.indosakura.employeeskillsheet.model.JSonRrespForInnerEmpList;
import com.indosakura.employeeskillsheet.model.MergeBody;
import com.indosakura.employeeskillsheet.model.MergedEmpDataForView;
import com.indosakura.employeeskillsheet.model.MergedEmpHistory;
import com.indosakura.employeeskillsheet.model.OuterEmpViewData;
import com.indosakura.employeeskillsheet.model.OuterEmployeeMaster;
import com.indosakura.employeeskillsheet.model.ProfileView;
import com.indosakura.employeeskillsheet.model.SalesRead;
import com.indosakura.employeeskillsheet.model.SearchForUpdate;
import com.indosakura.employeeskillsheet.model.SelectionStatusForOutEmp;
import com.indosakura.employeeskillsheet.model.SessionManager;
import com.indosakura.employeeskillsheet.model.SkillsMaster;
import com.indosakura.employeeskillsheet.model.ValidateCondition;
import com.indosakura.employeeskillsheet.model.WorkHistoryMaster;
import com.indosakura.employeeskillsheet.repository.ClientMasterRepository;
import com.indosakura.employeeskillsheet.repository.EmployeeRepository;
import com.indosakura.employeeskillsheet.repository.MergedEmpRepository;
import com.indosakura.employeeskillsheet.repository.OuterEmployeeMasterRepository;
import com.indosakura.employeeskillsheet.repository.SessionManagerRepo;
import com.indosakura.employeeskillsheet.repository.SkillsMasterRepository;
import com.indosakura.employeeskillsheet.repository.WorkHistoryMasterRepository;
import com.indosakura.employeeskillsheet.service.ClientMasterService;
import com.indosakura.employeeskillsheet.service.EmployeeMasterService;
import com.indosakura.employeeskillsheet.service.ExcelService;
import com.indosakura.employeeskillsheet.service.HrOuterEmployeeService;
import com.indosakura.employeeskillsheet.service.ReportServiceViewProfile;
import com.indosakura.employeeskillsheet.service.ResumeReportPdfService;
import com.indosakura.employeeskillsheet.service.SearchExcelExportService;
import com.indosakura.employeeskillsheet.service.WordResService;
import com.indosakura.employeeskillsheet.service.impl.NewReport;
import com.indosakura.employeeskillsheet.service.impl.NewReportGen;
import com.indosakura.employeeskillsheet.service.impl.ResumeExcelServiceImpl;

/**
 * @author AmolJ This is the spring boot application's controller class, where
 *         all the screen controls are mapped.
 */
@Controller
@CrossOrigin("*")
public class RegistrationController {

	@Autowired
	private EmployeeMasterService employeeMasterService;
	public static String profilePicFileDirectory;
	private static Properties property = new Properties();

	@Autowired
	private HrOuterEmployeeService hrOuterEmployeeService;

	@Autowired
	private ClientMasterService clientMasterService;

	@Autowired
	EmployeeRepository employeeRepository;
	@Autowired
	OuterEmployeeMasterRepository outeremployeeRepo;
	private final static Logger log = LoggerFactory.getLogger(RegistrationController.class);

	@RequestMapping("/outerempview")
	public String index() {
		return "OuterEmpView";
	}

	@Autowired
	protected HttpSession session;
	
	@Autowired
	private SessionManagerRepo sessionManagerRepo;

	public Boolean checkSession(String id, String userId) {
		List<SessionManager> sessionWithuserID = sessionManagerRepo.findBySessionIdAndUserWorking(id, userId);
		if (sessionWithuserID != null && !sessionWithuserID.isEmpty()) {
			List<SessionManager> activeSessions = sessionManagerRepo.findBySessionId(id);
			List<SessionManager> activeUsers = sessionManagerRepo.findByUserId(userId);
			activeSessions.forEach(i -> {
				if (!i.getUsername().equals(userId)) {
					i.setStatus(false);
				}
			});
			activeUsers.forEach(i -> {
				if (!i.getSessionId().equals(id)) {
					i.setStatus(false);
				}
			});

			sessionManagerRepo.saveAll(activeSessions);
			sessionManagerRepo.saveAll(activeUsers);
			sessionManagerRepo.flush();
			return true;
		}
		return false;
	}

	@Autowired
	public SkillsMasterRepository skillsMasterRepository;

	@Scheduled(cron = "0 0 9 ? * *")
	public void runDailyTask() {
		List<OuterEmployeeMaster> alloutemp = outerEmployeeMasterRepository.selectAllOutEmployeeAfter3MonthsDuration();
		if (alloutemp != null && !alloutemp.isEmpty())
			outerEmployeeMasterRepository.deleteAll(alloutemp);
//		}
	}

	@GetMapping("/login")
	public String login(@ModelAttribute("user") EmployeeMaster employee, Model model) {
		model.addAttribute("user", "");
		model.addAttribute("message", "");
		return "loginScreen";
	}

	// Add[S]Gayatri for outer emp

	@RequestMapping("/outeremp")
	public String empregist(Model model) {

		model.addAttribute("outemployee", new OuterEmployeeMaster());
		return "outerEmpHome";
	}

	@Autowired
	private ResourceLoader resourceLoader;

	@GetMapping("/images/{id}")
	public ResponseEntity<byte[]> serveImage(@PathVariable("id") String id) {

		EmployeeMaster img = employeeRepository.findEmpById(id);
		if (img != null) {
			if (img.getProfilePicPath() != null) {
				return ResponseEntity.ok().contentType(MediaType.parseMediaType(img.getContentType()))
						.body(img.getProfilePicPath());
			} else {
				try {

					Resource resource = resourceLoader.getResource("classpath:static/assets/img/th.jpg");

					// Convert the image resource to byte[]
					return ResponseEntity.ok().contentType(MediaType.IMAGE_JPEG)
//							.body(Files.readAllBytes(Paths.get("src/main/resources/static/assets/img/th.jpg")));
							.body(Files.readAllBytes(resource.getFile().toPath()));
				} catch (IOException e) {
					e.getMessage();
				}
				return null;
			}

		} else {
			try {
				Resource resource = resourceLoader.getResource("classpath:static/assets/img/th.jpg");

				return ResponseEntity.ok().contentType(MediaType.IMAGE_JPEG)
//						.body(Files.readAllBytes(Paths.get("src/main/resources/static/assets/img/th.jpg")));
						.body(Files.readAllBytes(resource.getFile().toPath()));
			} catch (IOException e) {
				e.getMessage();
			}
			return null;
		}
	}

	private String flagForOutemp = "0";

	@RequestMapping(value = "/add_Outemployee", method = RequestMethod.GET)
	public String displayRegPage(Model model) {

		OuterEmployeeMaster outerEmployee = new OuterEmployeeMaster();

		List<SkillsMaster> skillMaster = new ArrayList<>();
		skillMaster.add(new SkillsMaster());

		List<WorkHistoryMaster> workMaster = new ArrayList<>();
		workMaster.add(new WorkHistoryMaster());

		outerEmployee.setSkillsMaster(skillMaster);
		outerEmployee.setWorkHistoryMaster(workMaster);

		model.addAttribute("outemployee", outerEmployee);
		if (flagForOutemp.equals("0"))
			return "OuterEmpRegist";
		else if (flagForOutemp.equals("1")) {
			flagForOutemp = "0";
			return "ThankYouPage";
		} else if (flagForOutemp.equals("2")) {
			model.addAttribute("errorMessage", "Email is already exists.");
			flagForOutemp = "0";
		} else if (flagForOutemp.equals("3")) {
			model.addAttribute("errorMessage", "Mobile No is already exists.");
			flagForOutemp = "0";
		}
		return "OuterEmpRegist";
	}

	@RequestMapping(value = "/add_Outemployee", method = RequestMethod.POST)
	public String register(@ModelAttribute("outemployee") OuterEmployeeMaster outemployee, Model model,
			@RequestParam("profilePic") MultipartFile file,
			@RequestParam(value = "major", required = false) String[] major,
			@RequestParam(value = "degree", required = false) String[] degree,
			@RequestParam(value = "instituteName", required = false) String[] instituteName,
			@RequestParam(value = "yearOfPassing", required = false) String[] yearOfPassing,
			@RequestParam(value = "pastCompanyName", required = false) String[] pastCompanyName,
			@RequestParam(value = "pastDepartment", required = false) String[] pastDepartment,
			@RequestParam(value = "pastDesignation", required = false) String[] pastDesignation,
			@RequestParam(value = "pastDateOfJoining", required = false) String[] pastDateOfJoining,
			@RequestParam(value = "pastReleaseDate", required = false) String[] pastReleaseDate,
			@RequestParam(value = "projectName", required = false) String[] projectName,
			@RequestParam(value = "clientName", required = false) String[] clientName,
			@RequestParam(value = "industryDomain", required = false) String[] industry,
			@RequestParam(value = "projectTimeFrom", required = false) String[] projectTimeFrom,
			@RequestParam(value = "projectTimeTo", required = false) String[] projectTimeTo,
			@RequestParam(value = "role", required = false) String[] role,
			@RequestParam(value = "numberOfPeople", required = false) Integer[] numberOfPeople,
			@RequestParam(value = "workPlace", required = false) String[] workPlace,
			@RequestParam(value = "projectDetail", required = false) String[] projectDetail,
			@RequestParam(value = "technicalDescription", required = false) String[] technicalDescription,
			@RequestParam(value = "skillsType", required = false) String[] skillsType,
			@RequestParam(value = "skillsName", required = false) String[] skillsName,
			@RequestParam(value = "skillsLevel", required = false) String[] skillsLevel,
			@RequestParam(value = "skillsExperience", required = false) String[] skillsExperience,
			@RequestParam(value = "skillsDegree", required = false) String[] skillsDegree,
			@RequestParam(value = "techyearOfPassing", required = false) String[] techyearOfPassing,
			@RequestParam(value = "langaugeType", required = false) String[] langaugeType,
			@RequestParam(value = "speaking", required = false) int[] speaking,
			@RequestParam(value = "reading", required = false) int[] reading,
			@RequestParam(value = "writing", required = false) int[] writing,
			@RequestParam(value = "degreeCertification", required = false) String[] degreeCertification,
			@RequestParam(value = "langYearOfpassing", required = false) String[] langYearOfpassing) {

		if (outemployee != null) {
			// Check for duplicate employee ID
			if (checkForDuplicateEmailId(outemployee.getPersonalEmail())) {
				log.error("Failed to Register outemployee with duplicate email: {}", outemployee.getPersonalEmail());
				flagForOutemp = "2";
				return "redirect:/add_Outemployee";
			}

			if (checkForDuplicateMobileNo(outemployee.getEmployeeMaster().getMobileNumber())) {
				log.error("Failed to Register outemployee with duplicate mobile no: {}",
						outemployee.getEmployeeMaster().getMobileNumber());
				flagForOutemp = "3";
				return "redirect:/add_Outemployee";
			}
			if (!file.isEmpty()) {
				outemployee.getEmployeeMaster().setFilename(file.getOriginalFilename());
				outemployee.getEmployeeMaster().setContentType(file.getContentType());

				try {
					outemployee.getEmployeeMaster().setProfilePicPath(file.getBytes());
					// employeeRepository.save(employee); // Assuming you have an ImageRepository
				} catch (IOException e) {
					e.printStackTrace();
				}
			}

			employeeMasterService.saveOuterEmployee(outemployee, file, major, degree, instituteName, yearOfPassing,
					pastCompanyName, pastDepartment, pastDesignation, pastDateOfJoining, pastReleaseDate, projectName,
					clientName, industry, projectTimeFrom, projectTimeTo, role, numberOfPeople, workPlace,
					projectDetail, technicalDescription, skillsType, skillsName, skillsLevel, skillsExperience,
					skillsDegree, techyearOfPassing, langaugeType, speaking, reading, writing, degreeCertification,
					langYearOfpassing);
			flagForOutemp = "1";

		}

		return "redirect:/add_Outemployee";
	}

	// Add[E]Gayatri for outer emp

	private boolean checkForDuplicateMobileNo(String mobileNumber) {
		List<EmployeeMaster> empmaster = employeeRepository.existsByMobileNo(mobileNumber);
		return empmaster != null && !empmaster.isEmpty();
	}

	private boolean checkForDuplicateEmailId(String personalEmail) {
		List<OuterEmployeeMaster> outemp = outerEmployeeMasterRepository.existsByEmailId(personalEmail);
		return outemp != null && !outemp.isEmpty();
	}

	@GetMapping("/checkduplicates")
	private ResponseEntity<String> checkFor(@RequestParam("mobileNumber") String mobileNumber,
			@RequestParam("personalEmail") String personalEmail, @RequestParam("empid") String id,
			@RequestParam("type") String type) {
		if (type.equals("0")) {
			List<EmployeeMaster> mobile = null;
			if (mobileNumber != null && !mobileNumber.isEmpty()) {
				mobile = employeeRepository.existsByMobileNo(mobileNumber);
				mobile = mobile.stream().filter(i -> !i.getEmp_id().equals(id)).collect(Collectors.toList());
			}
			List<EmployeeMaster> email = null;
			if (personalEmail != null && !personalEmail.isEmpty()) {
				email = employeeRepository.existsByEmalIdmul(personalEmail);
				email = email.stream().filter(i -> !i.getEmp_id().equals(id)).collect(Collectors.toList());
			}
			if (mobileNumber != null && !mobileNumber.isEmpty() && personalEmail != null && !personalEmail.isEmpty()
					&& mobile != null && !mobile.isEmpty() && email != null && !email.isEmpty())
				return new ResponseEntity<String>("1", HttpStatus.OK);
			else if (mobileNumber != null && !mobileNumber.isEmpty() && mobile != null && !mobile.isEmpty())
				return new ResponseEntity<String>("2", HttpStatus.OK);
			else if (personalEmail != null && !personalEmail.isEmpty() && email != null && !email.isEmpty())
				return new ResponseEntity<String>("3", HttpStatus.OK);
		} else if (type.equals("1")) {
			List<EmployeeMaster> mobile = employeeRepository.existsByMobileNo(mobileNumber);
			List<EmployeeMaster> email = employeeRepository.existsByEmalIdmul(personalEmail);
			List<OuterEmployeeMaster> outEmail = outerEmployeeMasterRepository.existsByEmailId(personalEmail);
			if (mobile != null && !mobile.isEmpty() && email != null && !email.isEmpty() && outEmail != null
					&& !outEmail.isEmpty())
				return new ResponseEntity<String>("1", HttpStatus.OK);
			else if (mobile != null && !mobile.isEmpty())
				return new ResponseEntity<String>("2", HttpStatus.OK);
			else if ((email != null && !email.isEmpty()) || (outEmail != null && !outEmail.isEmpty()))
				return new ResponseEntity<String>("3", HttpStatus.OK);
		}
		return new ResponseEntity<String>("0", HttpStatus.OK);
	}

	@GetMapping("/checkduplicatesForMerge")
	private ResponseEntity<String> checkFormerge(@RequestParam("panCard") String panCard,
			@RequestParam("email") String email) {
		List<EmployeeMaster> dupepanCard = new ArrayList<>();
		List<EmployeeMaster> dupemail = new ArrayList<>();
		if (panCard != null && !panCard.isEmpty())
			dupepanCard = employeeRepository.existsPANCard(panCard);
		if (email != null && !email.isEmpty())
			dupemail = employeeRepository.existsByEmalIdmul(email);
		if (dupepanCard != null && !dupepanCard.isEmpty() && dupemail != null && !dupemail.isEmpty())
			return new ResponseEntity<String>("1", HttpStatus.OK);
		else if (dupepanCard != null && !dupepanCard.isEmpty())
			return new ResponseEntity<String>("2", HttpStatus.OK);
		else if (dupemail != null && !dupemail.isEmpty())
			return new ResponseEntity<String>("3", HttpStatus.OK);
		return new ResponseEntity<String>("0", HttpStatus.OK);
	}

	@GetMapping("/checkempId")
	private ResponseEntity<String> checkempId(@RequestParam("empid") String id) {
		System.out.println("IDDD- " + id);
		EmployeeMaster emp = employeeRepository.findByEmpId(id);
		if (emp != null)
			return new ResponseEntity<String>("1", HttpStatus.OK);
		return new ResponseEntity<String>("0", HttpStatus.OK);
	}

	@PostMapping("/mergeoutemployee")
	private ResponseEntity<String> mergeOutemp(@RequestParam("id") String id, @RequestParam("emp") String empid,
			@RequestBody MergeBody mergeBody) throws Exception {
		if (id == null || id.equals("") || empid == null || empid.equals("")) {
			return new ResponseEntity<String>("Employee or Candidate not available", HttpStatus.INTERNAL_SERVER_ERROR);
		}
		String response = employeeMasterService.mergeOuterEmployeeById(id, empid, mergeBody);
		return new ResponseEntity<String>(response, HttpStatus.OK);
	}

	/**
	 * @author pavan
	 * @param Profile View
	 * @param model
	 * @return
	 * @throws IOException
	 */
	@GetMapping("/admin/details/{empid}")
	public String employeeDetails(@PathVariable("empid") String empid, Model model, @RequestParam("id") String id)
			throws IOException {

		if (!checkSession(session.getId(), id)) {
			return "redirect:/login";
		}

		if (messageProfileViewInner.equals("1")) {
			model.addAttribute("message", "Employee details successfully updated.");
		} else if (messageProfileViewInner.equals("2")) {
			model.addAttribute("message", "Failed to update employee details.");
		}
		messageProfileViewInner = "0";
		Path pa = Paths.get("C:/profileImg");
		// Retrieve the data for the employee based on the ID
		ProfileView p = employeeMasterService.getProfileDetails(empid, "view");
//			System.out.println(employee.getEmp_id());
		// Add the employee object to the model
		model.addAttribute("employee", p);
		List<ClientMaster> listClient = clientMasterService.getAllClients();
		model.addAttribute("listClientIds", listClient.stream().map(i -> i.getId()).collect(Collectors.toList()));
		model.addAttribute("listClient", listClient.stream().map(i -> i.getClientname()).collect(Collectors.toList()));
		List<EmployeeMaster> salesEmp = employeeRepository.findEligibleSalesManagers();
		List<String> m = new ArrayList<String>();
		List<Integer> ids = new ArrayList<>();
		salesEmp.forEach(i -> {
			String firstName = i.getFirstName();
			String middleName = i.getMiddleName() != null ? i.getMiddleName() : "";
			String lastName = i.getLastName() != null ? i.getLastName() : "";
			System.out.println(firstName + " " + middleName + " " + lastName);
			m.add(firstName + " " + middleName + " " + lastName);
			ids.add(i.getId().intValue());
		});
		List<ClientRead> c = new ArrayList<>();
		listClient.forEach(i -> {
			ClientRead r = new ClientRead();
			r.setId(i.getId().toString());
			r.setName(i.getClientname());
			c.add(r);
		});
		model.addAttribute("clientdetails", c);
		model.addAttribute("salesmanager", m);
		model.addAttribute("salesIds", ids);
		List<EmployeeMaster> eligibleSalesManagers1 = employeeRepository.findEligibleSalesManagers();
		List<SalesRead> eligibleSalesManagers = new ArrayList<SalesRead>();
		eligibleSalesManagers1.forEach(i -> {
			SalesRead r = new SalesRead();
			r.setId(i.getId().toString());
			String firstName = i.getFirstName();
			String middleName = i.getMiddleName() != null ? i.getMiddleName() : "";
			String lastName = i.getLastName() != null ? i.getLastName() : "";
			r.setName(firstName + " " + middleName + " " + lastName);
			eligibleSalesManagers.add(r);
		});
		System.out.println(eligibleSalesManagers);
		EmployeeMaster employeeData = employeeRepository.findEmpById(id);
		model.addAttribute("id", id);
		model.addAttribute("userName", employeeData.getFirstName());
		model.addAttribute("eligibleSalesManagers", eligibleSalesManagers);
		model.addAttribute("Employee_ID_For_Profile", p.getId());
		return "ProfileView";

	}

	/**
	 * @author pavan
	 * @param Profile View
	 * @param model
	 * @return
	 */
	@GetMapping("/sales/details/{empid}")
	public String employeeDetail(@PathVariable("empid") String empid, Model model, @RequestParam("id") String id) {
		if (!checkSession(session.getId(), id)) {
			return "redirect:/login";
		}
		if (messageProfileViewOuter.equals("1")) {
			model.addAttribute("message", "Employee details successfully updated.");
		} else if (messageProfileViewOuter.equals("2")) {
			model.addAttribute("message", "Failed to update employee details.");
		}
		messageProfileViewOuter = "0";
		ProfileView p = employeeMasterService.getProfileDetails(empid, "view");
//		System.out.println(employee.getEmp_id());
		// Add the employee object to the model
		model.addAttribute("employee", p);
		List<ClientMaster> listClient = clientMasterService.getAllClients();
		model.addAttribute("listClientIds", listClient.stream().map(i -> i.getId()).collect(Collectors.toList()));
		model.addAttribute("listClient", listClient.stream().map(i -> i.getClientname()).collect(Collectors.toList()));
		List<EmployeeMaster> salesEmp = employeeRepository.findEligibleSalesManagers();
		List<String> m = new ArrayList<String>();
		List<Integer> ids = new ArrayList<>();
		salesEmp.forEach(i -> {
			String firstName = i.getFirstName();
			String middleName = i.getMiddleName() != null ? i.getMiddleName() : "";
			String lastName = i.getLastName() != null ? i.getLastName() : "";
			System.out.println(firstName + " " + middleName + " " + lastName);
			m.add(firstName + " " + middleName + " " + lastName);
			ids.add(i.getId().intValue());
		});
		List<ClientRead> c = new ArrayList<>();
		listClient.forEach(i -> {
			ClientRead r = new ClientRead();
			r.setId(i.getId().toString());
			r.setName(i.getClientname());
			c.add(r);
		});
		model.addAttribute("clientdetails", c);
		model.addAttribute("salesmanager", m);
		model.addAttribute("salesIds", ids);
		List<EmployeeMaster> eligibleSalesManagers1 = employeeRepository.findEligibleSalesManagers();
		List<SalesRead> eligibleSalesManagers = new ArrayList<SalesRead>();
		eligibleSalesManagers1.forEach(i -> {
			SalesRead r = new SalesRead();
			r.setId(i.getId().toString());
			String firstName = i.getFirstName();
			String middleName = i.getMiddleName() != null ? i.getMiddleName() : "";
			String lastName = i.getLastName() != null ? i.getLastName() : "";
			r.setName(firstName + " " + middleName + " " + lastName);
			eligibleSalesManagers.add(r);
		});
		System.out.println(eligibleSalesManagers);
		model.addAttribute("eligibleSalesManagers", eligibleSalesManagers);
		EmployeeMaster employeeData = employeeRepository.findEmpById(id);
		model.addAttribute("userName", employeeData.getFirstName());
		model.addAttribute("id", id);
		model.addAttribute("Employee_ID_For_Profile", p.getId());
		return "ProfileViewForSales";
	}

	/**
	 * @author pavan
	 * @param Search Condition (HR/Admin page)
	 * @param model
	 * @return
	 */
	@GetMapping("/admin/hrSearch")
	public String hrSearchEmployee(Model model,
			@ModelAttribute("validateCondition") ValidateCondition validateCondition, @RequestParam("id") String id) {
		if (!checkSession(session.getId(), id)) {
			return "redirect:/login";
		}
		model = employeeMasterService.getAll(model, validateCondition);
		model = employeeMasterService.getChartValue(model);
		model.addAttribute("id", id);
		EmployeeMaster employeeData = employeeRepository.findEmpById(id);
		model.addAttribute("userName", employeeData.getFirstName());
		return "AdminPage";
	}

	@GetMapping("/admin/HRSearch")
	public ResponseEntity<List<EmployeeMaster>> hrSearchEmployee() {
		List<EmployeeMaster> employeeMasters = employeeRepository.findAll();
		SimpleDateFormat outputFormat = new SimpleDateFormat("MMM dd yyyy");
		employeeMasters.stream().forEach(i -> {
			String formattedJoiningDate = outputFormat.format(i.getJoiningDate());
			System.out.println(formattedJoiningDate);
			// i.setFormattedJoiningDate(formattedJoiningDate);

		});
		return new ResponseEntity<List<EmployeeMaster>>(employeeMasters, HttpStatus.OK);
	}

	/**
	 * @author pavan
	 * @param Profile View (SalesPage)
	 * @param model
	 * @return
	 */
	@GetMapping("/sales/salesSearch")
	public String salesSearchEmployee(Model model,
			@ModelAttribute("validateCondition") ValidateCondition validateCondition, @RequestParam("id") String id) {
		if (!checkSession(session.getId(), id)) {
			return "redirect:/login";
		}
		model = employeeMasterService.getAll(model, validateCondition);
		model = employeeMasterService.getChartValue(model);
		model.addAttribute("id", id);
		EmployeeMaster employeeData = employeeRepository.findEmpById(id);
		model.addAttribute("userName", employeeData.getFirstName());
		return "SalesPage";
	}

	/**
	 * @author AmolJ
	 * @param user
	 * @param model
	 * @return
	 */

	@PostMapping("/login_successss")
	public String loginSuccessss(@RequestParam("userId") String userId, @RequestParam("password") String password,
			@ModelAttribute("user") EmployeeMaster employee, Model model,
			@ModelAttribute("validateCondition") ValidateCondition validateCondition, HttpServletResponse response) {

		response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
		response.setHeader("Pragma", "no-cache");
		response.setHeader("Expires", "0");

		EmployeeMaster employeeData = employeeMasterService.findByEmployeeIdAndPassword(userId, password);

		String userDirectory = System.getProperty("user.dir");
		property = loadProperties();

		if (property != null) {
			profilePicFileDirectory = userDirectory + property.getProperty("ATTACHED_FILE_PATH");
		}

		if (employeeData == null) {
			model.addAttribute("user", "");
			model.addAttribute("message", "Invalid Employee Id or Password");
			return "loginScreen";
		}

		String employeeRole = employeeData.getEmployeeType();
		int employeeIsWorking = employeeData.getIsWorking();

		if (employeeData != null) {
			if (userId.equals(employeeData.getEmp_id()) && password.equals(employeeData.getPassword())
					&& employeeIsWorking == 1) {

				model.addAttribute("userId", employeeData.getEmailId());
				// employeeData = new EmployeeMaster();
				model.addAttribute("employee", employeeData);
				model.addAttribute("id", employeeData.getId().toString());
				// ADD[S] PAVAN
				if ((employeeRole.equals("HR") || employeeRole.equals("ADMIN"))) {
					// ADDED[S] Pavan
					model = employeeMasterService.getAll(model, validateCondition);
					model = employeeMasterService.getChartValue(model);
					log.info("Successfully logged in as HR");
					model.addAttribute("userName", employeeData.getFirstName());

					List<GrantedAuthority> authorities = new ArrayList<>();
					authorities.add(new SimpleGrantedAuthority("ROLE_USER"));
					User user = new User(employeeData.getId().toString(), employeeData.getPassword(), authorities);

					session.setAttribute(session.getId(), user);
					System.out.println("IDDDD " + session.getId());
					SessionManager manager = new SessionManager();
					manager.setSessionId(session.getId());
					manager.setStatus(true);
					manager.setUsername(employeeData.getId().toString());
					manager.setCreatedDate(new Date());
					sessionManagerRepo.save(manager);
//					session.setAttribute(session.getId(), user);
					System.out.println("IDDDD " + employeeData.getId().toString());
					if (!checkSession(session.getId(), employeeData.getId().toString())) {
						return "redirect:/login";
					}
					return findPaginatedForHR(model);
				} else if (employeeRole.equals("Sales") && employeeIsWorking == 1) {
					model.addAttribute("user", validateCondition);
					model = employeeMasterService.getChartValue(model);
					model.addAttribute("userName", employeeData.getFirstName());
					model.addAttribute("id", employeeData.getId().toString());
					log.info("Successfully logged in as Sales");

					List<GrantedAuthority> authorities = new ArrayList<>();
					authorities.add(new SimpleGrantedAuthority("ROLE_USER"));
					User user = new User(employeeData.getId().toString(), employeeData.getPassword(), authorities);
					System.out.println("IDDDD " + employeeData.getId().toString());

					session.setAttribute(employeeData.getId().toString(), user);
					SessionManager manager = new SessionManager();
					manager.setSessionId(session.getId());
					manager.setStatus(true);
					manager.setUsername(employeeData.getId().toString());
					manager.setCreatedDate(new Date());
					sessionManagerRepo.save(manager);
//					session.setAttribute(employeeData.getId().toString(), user);
					if (!checkSession(session.getId(), employeeData.getId().toString())) {
						return "redirect:/login";
					}
					return findPaginatedForSales(model);
				} else if (employeeRole.equals("Engineer") && employeeIsWorking == 1) {
					List<GrantedAuthority> authorities = new ArrayList<>();
					authorities.add(new SimpleGrantedAuthority("ROLE_USER"));
					User user = new User(employeeData.getId().toString(), employeeData.getPassword(), authorities);
					System.out.println("IDDDD " + employeeData.getId().toString());

					session.setAttribute(session.getId(), user);
					System.out.println("IDDDD " + session.getId());
					SessionManager manager = new SessionManager();
					manager.setSessionId(session.getId());
					manager.setStatus(true);
					manager.setUsername(employeeData.getId().toString());
					manager.setCreatedDate(new Date());
					sessionManagerRepo.save(manager);
					if (!checkSession(session.getId(), employeeData.getId().toString())) {
						return "redirect:/login";
					}
					return "redirect:/employeeupdate?id=" + employeeData.getId().toString();
				} else {
					model.addAttribute("user", "");
					model.addAttribute("message", "Invalid Credentials");
					return "loginScreen";
				}
				// ADDED[E].

			} else {
				model.addAttribute("message", "Invalid Employee Id or Password");
				return "loginScreen";
			}
		} else {
			model.addAttribute("message", "Invalid Employee Id or Password");
			return "loginScreen";
		}
	}

	@PostMapping("/login_success")
	public String loginSuccess(@RequestParam("userId") String userId, @RequestParam("password") String password,
			@ModelAttribute("user") EmployeeMaster employee, Model model,
			@ModelAttribute("validateCondition") ValidateCondition validateCondition, HttpServletResponse response,
			HttpSession session) { // Add HttpSession as a parameter

		response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
		response.setHeader("Pragma", "no-cache");
		response.setHeader("Expires", "0");

		EmployeeMaster employeeData = employeeMasterService.findByEmployeeIdAndPassword(userId, password);

		if (employeeData == null) {
			model.addAttribute("user", "");
			model.addAttribute("message", "Invalid Employee Id or Password");
			return "loginScreen";
		}

		String employeeRole = employeeData.getEmployeeType();
		int employeeIsWorking = employeeData.getIsWorking();

		if (userId.equals(employeeData.getEmp_id()) && password.equals(employeeData.getPassword())
				&& employeeIsWorking == 1) {

			List<GrantedAuthority> authorities = new ArrayList<>();
			authorities.add(new SimpleGrantedAuthority("ROLE_USER"));
			User user = new User(employeeData.getId().toString(), employeeData.getPassword(), authorities);

			// Set session attributes
			session.setAttribute("userId", employeeData.getEmp_id().toString());
			session.setAttribute("userRole", employeeData.getEmployeeType());
			session.setAttribute("id", employeeData.getId().toString());

			SessionManager manager = new SessionManager();
			manager.setSessionId(session.getId());
			manager.setStatus(true);
			manager.setUsername(employeeData.getId().toString());
			manager.setCreatedDate(new Date());
			sessionManagerRepo.save(manager);

			if (employeeRole.equals("HR") || employeeRole.equals("ADMIN")) {
				// Populate model attributes
				model = employeeMasterService.getAll(model, validateCondition);
				model = employeeMasterService.getChartValue(model);
				model.addAttribute("userName", employeeData.getFirstName());

				// Redirect to the AdminPage
				return "redirect:/admin";
			} else if (employeeRole.equals("Sales") && employeeIsWorking == 1) {
				model.addAttribute("user", validateCondition);
				model = employeeMasterService.getChartValue(model);
				model.addAttribute("userName", employeeData.getFirstName());
				model.addAttribute("id", employeeData.getId().toString());

				// Redirect to the SalesPage
				return "redirect:/sales";
			} else if (employeeRole.equals("Engineer") && employeeIsWorking == 1) {
				// Redirect to the Engineer Page
				return "redirect:/employeeupdate?id=" + employeeData.getId().toString();
			} else {
				model.addAttribute("user", "");
				model.addAttribute("message", "Invalid Credentials");
				return "loginScreen";
			}
		} else {
			model.addAttribute("message", "Invalid Employee Id or Password");
			return "loginScreen";
		}
	}

	@GetMapping("/admin")
	public String adminPage(Model model, HttpServletRequest request, HttpServletResponse response,
			@ModelAttribute("validateCondition") ValidateCondition validateCondition,
			@ModelAttribute("user") EmployeeMaster employee) {
		// Prevent caching
		response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
		response.setHeader("Pragma", "no-cache");
		response.setHeader("Expires", "0");

		// Get the current session
		HttpSession session = request.getSession(false);

		if (session != null) {
			String userId = (String) session.getAttribute("userId");
			String userRole = (String) session.getAttribute("userRole");
			String id = (String) session.getAttribute("id");

			EmployeeMaster employeeData = employeeMasterService.findByEmployeeId(userId);

			model = employeeMasterService.getAll(model, validateCondition);
			model = employeeMasterService.getChartValue(model);
			log.info("Successfully logged in as HR");
			model.addAttribute("userName", employeeData.getFirstName());

			List<GrantedAuthority> authorities = new ArrayList<>();
			authorities.add(new SimpleGrantedAuthority("ROLE_USER"));
			User user = new User(employeeData.getId().toString(), employeeData.getPassword(), authorities);

			session.setAttribute(session.getId(), user);
			System.out.println("IDDDD " + session.getId());
			SessionManager manager = new SessionManager();
			manager.setSessionId(session.getId());
			manager.setStatus(true);
			manager.setUsername(employeeData.getId().toString());
			manager.setCreatedDate(new Date());
			sessionManagerRepo.save(manager);

			// Print to console for debugging
			System.out.println("id = " + userId + " role: " + userRole);

			// Add attributes to the model
			model.addAttribute("userId", userId);
			model.addAttribute("userRole", userRole);
			model.addAttribute("id", id);
		} else {
			// Redirect to login if session is not available
			return "redirect:/login";
		}

		// Return view name
		return findPaginatedForHR(model);
	}

	@GetMapping("/sales")
	public String salesPage(Model model, HttpServletRequest request, HttpServletResponse response,
			@ModelAttribute("validateCondition") ValidateCondition validateCondition,
			@ModelAttribute("user") EmployeeMaster employee) {
		// Prevent caching
		response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
		response.setHeader("Pragma", "no-cache");
		response.setHeader("Expires", "0");

		// Get the current session
		HttpSession session = request.getSession(false);

		if (session != null) {
			String userId = (String) session.getAttribute("userId");
			String userRole = (String) session.getAttribute("userRole");
			String id = (String) session.getAttribute("id");

			EmployeeMaster employeeData = employeeMasterService.findByEmployeeId(userId);

			model.addAttribute("user", validateCondition);
			model = employeeMasterService.getChartValue(model);
			model.addAttribute("userName", employeeData.getFirstName());
			model.addAttribute("id", employeeData.getId().toString());
			log.info("Successfully logged in as Sales");

			List<GrantedAuthority> authorities = new ArrayList<>();
			authorities.add(new SimpleGrantedAuthority("ROLE_USER"));
			User user = new User(employeeData.getId().toString(), employeeData.getPassword(), authorities);
			System.out.println("IDDDD " + employeeData.getId().toString());

			session.setAttribute(employeeData.getId().toString(), user);
			SessionManager manager = new SessionManager();
			manager.setSessionId(session.getId());
			manager.setStatus(true);
			manager.setUsername(employeeData.getId().toString());
			manager.setCreatedDate(new Date());
			sessionManagerRepo.save(manager);

			// Add attributes to the model
			model.addAttribute("userId", userId);
			model.addAttribute("userRole", userRole);
			model.addAttribute("id", id);
		} else {
			// Redirect to login if session is not available
			return "redirect:/login";
		}

		// Return view name
		return findPaginatedForSales(model);
	}

	private boolean checkForDuplicateEmail(String emailId) {
		EmployeeMaster employee = employeeRepository.existsByEmalId(emailId);
		return employee != null;
	}

	private boolean checkForDuplicateMobileNumber(String mobileNumber) {
		EmployeeMaster employee = employeeRepository.existsByMobNo(mobileNumber);
		return employee != null;
	}

	private String messageEmployeeUpdatePage = "0";

	@GetMapping("/employeeupdate")
	public String employeeUpdate(@RequestParam("id") String userId, Model model) {
		if (!checkSession(session.getId(), userId)) {
			return "redirect:/login";
		}

		if (messageEmployeeUpdatePage.equals("1")) {
			model.addAttribute("successMessage", "Employee Details successfully updated.");
		} else if (messageEmployeeUpdatePage.equals("2")) {
			model.addAttribute("errorMessage", "Failed to update employee.");
		} else if (messageEmployeeUpdatePage.equals("3")) {
			model.addAttribute("errorMessage", "Mobile No already exists.");
		}

		messageEmployeeUpdatePage = "0";
		EmployeeMaster employeeData = employeeRepository.findById(Long.parseLong(userId));

		List<ClientMaster> c = clientMasterService.getAllClients();
		SearchForUpdate e = employeeMasterService.searchForProfileEmployee(employeeData.getId().toString());
		List<EmployeeMaster> salesEmp = employeeRepository.findEligibleSalesManagers();
		List<String> m = new ArrayList<String>();
		List<Integer> ids = new ArrayList<>();

		salesEmp.forEach(i -> {
			String firstName = i.getFirstName();
			String middleName = i.getMiddleName() != null ? i.getMiddleName() : "";
			String lastName = i.getLastName() != null ? i.getLastName() : "";
			System.out.println(firstName + " " + middleName + " " + lastName);
			m.add(firstName + " " + middleName + " " + lastName);
			ids.add(i.getId().intValue());
		});
		model.addAttribute("salesmanager", m);
		model.addAttribute("salesIds", ids);
		model.addAttribute("sales", salesEmp);
		model.addAttribute("listClientIds", c.stream().map(i -> i.getId()).collect(Collectors.toList()));
		model.addAttribute("listClient", c.stream().map(i -> i.getClientname()).collect(Collectors.toList()));
		model.addAttribute("userName", employeeData.getFirstName());

		model.addAttribute("employee", e);
		model.addAttribute("id", employeeData.getId().toString());
		model.addAttribute("c", c);
		model.addAttribute("userName", employeeData.getFirstName());
		return "EmployeeProfile";
	}

	/**
	 * @author amulya
	 * @param open Register employee
	 * @return
	 */
	@GetMapping("/addnewemployee")
	public String showAddNewEmployeeForm(Model model, @RequestParam("id") String id) {
		if (!checkSession(session.getId(), id)) {
			return "redirect:/login";
		}

		EmployeeMaster employeeMaster = new EmployeeMaster();

		List<SkillsMaster> skillMaster = new ArrayList<>();
		skillMaster.add(new SkillsMaster());

		List<WorkHistoryMaster> workMaster = new ArrayList<>();
		workMaster.add(new WorkHistoryMaster());

		employeeMaster.setSkillsMaster(skillMaster);
		employeeMaster.setWorkHistoryMaster(workMaster);

		// Fetch eligible sales managers and add to the model
		model.addAttribute("employee", employeeMaster);
		model.addAttribute("id", id);

		List<ClientMaster> listClient = clientMasterService.getAllClients();
		model.addAttribute("listClientIds", listClient.stream().map(i -> i.getId()).collect(Collectors.toList()));
		model.addAttribute("listClient", listClient.stream().map(i -> i.getClientname()).collect(Collectors.toList()));
		List<EmployeeMaster> salesEmp = employeeRepository.findEligibleSalesManagers();
		List<String> m = new ArrayList<String>();
		List<Integer> ids = new ArrayList<>();
		salesEmp.forEach(i -> {
			String firstName = i.getFirstName();
			String middleName = i.getMiddleName() != null ? i.getMiddleName() : "";
			String lastName = i.getLastName() != null ? i.getLastName() : "";
			System.out.println(firstName + " " + middleName + " " + lastName);
			m.add(firstName + " " + middleName + " " + lastName);
			ids.add(i.getId().intValue());
		});
		List<ClientRead> c = new ArrayList<>();
		listClient.forEach(i -> {
			ClientRead r = new ClientRead();
			r.setId(i.getId().toString());
			r.setName(i.getClientname());
			c.add(r);
		});
		model.addAttribute("clientdetails", c);
		model.addAttribute("salesmanager", m);
		model.addAttribute("salesIds", ids);
		List<EmployeeMaster> eligibleSalesManagers1 = employeeRepository.findEligibleSalesManagers();
		List<SalesRead> eligibleSalesManagers = new ArrayList<SalesRead>();
		eligibleSalesManagers1.forEach(i -> {
			SalesRead r = new SalesRead();
			r.setId(i.getId().toString());
			String firstName = i.getFirstName();
			String middleName = i.getMiddleName() != null ? i.getMiddleName() : "";
			String lastName = i.getLastName() != null ? i.getLastName() : "";
			r.setName(firstName + " " + middleName + " " + lastName);
			eligibleSalesManagers.add(r);
		});
		System.out.println(eligibleSalesManagers);
		model.addAttribute("eligibleSalesManagers", eligibleSalesManagers);
		EmployeeMaster employeeData = employeeRepository.findEmpById(id);
		model.addAttribute("userName", employeeData.getFirstName());

		return "RegisterEmpScreen";
	}

	/**
	 * /**
	 * 
	 * @author Amulya
	 * @param open Update employee
	 * @return
	 */

	/**
	 * @author pavan
	 * @param Return to Sales Page
	 * @return
	 */
	@GetMapping("/backToSalesPage")
	public String backToSalesPage(Model model, @RequestParam("id") String id) {
		if (!checkSession(session.getId(), id)) {
			return "redirect:/login";
		}
		model.addAttribute("employee", new EmployeeMaster());
		model.addAttribute("validateCondition", new ValidateCondition());
		model.addAttribute("id", id);
		model = employeeMasterService.getChartValue(model);
		return findPaginatedForSales(model);
	}

	/**
	 * @author pavan
	 * @param open client master when click on the back button in client master
	 *             screen
	 * @return
	 */
	/*
	 * @GetMapping("/addNewClient") public String showAddNewClientForm(Model
	 * model,@RequestParam("id") String id) { model.addAttribute("employee", new
	 * EmployeeMaster()); model.addAttribute("id",id); return "clientMaster"; }
	 */

	/**
	 * @author AmolJ
	 * @param employee
	 * @param model
	 * @return
	 */

	/**
	 * AmolJ
	 * 
	 * @param str
	 * @return
	 */
	private boolean isEmpty(String str) {
		if (str != null && !str.isEmpty()) {
			return false;
		} else {
			return true;
		}
	}

	/**
	 * @author AmolJ, loading the application properties to get the value as per the
	 *         set attribute.
	 * @return property
	 */
	private Properties loadProperties() {
		InputStream inputStream = null;
		try {
			inputStream = getClass().getResourceAsStream("/application.properties");
			property.load(inputStream);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return property;
		// TODO Auto-generated method stub
	}

	@GetMapping("/hRSearch")
	public String hrSearchAllEmployee(Model model,
			@ModelAttribute("validateCondition") ValidateCondition validateCondition, @RequestParam("id") String id) {
		if (!checkSession(session.getId(), id)) {
			return "redirect:/login";
		}
		model.addAttribute("id", id);
		EmployeeMaster employeeData = employeeRepository.findEmpById(id);
		model.addAttribute("userName", employeeData.getFirstName());

		model = employeeMasterService.getChartValue(model);
		return findPaginatedForHR(model);
	}

	/**
	 * @author pavan
	 * @param Profile View (SalesPage)
	 * @param model
	 * @return
	 */
	@GetMapping("/salesSearch")
	public String salesSearchEmployees(Model model,
			@ModelAttribute("validateCondition") ValidateCondition validateCondition, @RequestParam("id") String id) {
		if (!checkSession(session.getId(), id)) {
			return "redirect:/login";
		}
		model = employeeMasterService.getChartValue(model);
		EmployeeMaster employeeData = employeeRepository.findEmpById(id);
		model.addAttribute("userName", employeeData.getFirstName());

		model.addAttribute("id", id);
		return findPaginatedForSales(model);
		// return "SalesPage";
	}

	@GetMapping("/OuteradminPage")
	public String showOuterAdminDashboard(Model model,
			@ModelAttribute("validateCondition") ValidateCondition validateCondition, @RequestParam("id") String id) {
		if (!checkSession(session.getId(), id)) {
			return "redirect:/login";
		}
		model.addAttribute("id", id);
		EmployeeMaster employeeData = employeeRepository.findEmpById(id);
		model.addAttribute("userName", employeeData.getFirstName());

		model = employeeMasterService.getChartValue(model);
		return findPaginationForHrOuterEmployee(model);
	}

	@GetMapping("/OuterEmpForSales")
	public String showOuterSalesDashboard(Model model,
			@ModelAttribute("validateCondition") ValidateCondition validateCondition, @RequestParam("id") String id) {
		if (!checkSession(session.getId(), id)) {
			return "redirect:/login";
		}
		model.addAttribute("id", id);
		EmployeeMaster employeeData = employeeRepository.findEmpById(id);
		model.addAttribute("userName", employeeData.getFirstName());
		model = employeeMasterService.getChartValue(model);

		return findPaginationForSalesOuterEmployee(model);
	}

	public String findPaginatedForSales(Model model) {
		List<EmployeeMaster> listEmployees = employeeMasterService.getEMpByPaginate();
		List<EmployeeMaster> employeesDetails = employeeMasterService.getemployeeDetails();
		List<ClientMaster> listClient = clientMasterService.getAllClients();
		List<JSonRrespForInnerEmpList> jSonRrespForInnerEmpLists = new ArrayList<>();

		listEmployees.forEach(i -> {
			JSonRrespForInnerEmpList jSonRrespForInnerEmpList = new JSonRrespForInnerEmpList();
			String middleName = i.getMiddleName() != null && !i.getMiddleName().isEmpty() ? " " + i.getMiddleName()
					: "";
			String lastName = i.getLastName() != null && !i.getLastName().isEmpty() ? " " + i.getLastName() : "";
			jSonRrespForInnerEmpList.setName(i.getFirstName() + middleName + lastName);
			jSonRrespForInnerEmpList.setEmp_id(i.getEmp_id() != null ? i.getEmp_id() : "");
			jSonRrespForInnerEmpList.setDesignation(i.getEmployeeRole());
			jSonRrespForInnerEmpList
					.setDoj(i.getJoiningDate() != null ? fromateDate(i.getJoiningDate().toString()) : "");
			jSonRrespForInnerEmpList.setEmailId(i.getEmailId());
			jSonRrespForInnerEmpList
					.setProjectDuration(i.getJoiningDate() != null ? DateRange(i.getJoiningDate().toString()) : "");
			// jSonRrespForInnerEmpList.setClient();

			System.out.println(" ID  == " + i.getId());
			List<WorkHistoryMaster> whm = workHistoryMasterRepository.findByEmployee_id(i.getId());
//			List<String> empID = new ArrayList<>();
			Integer flag = 0;
			if (whm == null || whm.isEmpty()) {
				jSonRrespForInnerEmpList.setStartDate("");
				jSonRrespForInnerEmpList.setEnd_date("");
				jSonRrespForInnerEmpList.setProject_Status("OnBench");
			}
			if (i.getEmployeeType().equals("Engineer")) {
				for (WorkHistoryMaster history : whm) {
					if (flag == 0) {
						if (history.getProjectTimeFrom() != null && history.getProjectTimeTo() != null) {
							LocalDate currentDate = LocalDate.now();

							LocalDate inputDate = LocalDate.parse(history.getProjectTimeFrom().toString(),
									DateTimeFormatter.ofPattern("yyyy-MM-dd"));
							LocalDate outputDat = LocalDate.parse(history.getProjectTimeTo().toString(),
									DateTimeFormatter.ofPattern("yyyy-MM-dd"));

							if (currentDate.isBefore(outputDat) && currentDate.isAfter(inputDate)) {
								jSonRrespForInnerEmpList
										.setStartDate(fromateDate(history.getProjectTimeFrom().toString()));
								jSonRrespForInnerEmpList
										.setEnd_date(fromateDate(history.getProjectTimeTo().toString()));

								if (history.getClientId() != null) {
									Optional<ClientMaster> c = clientMasterRepository.findById(history.getClientId());
									jSonRrespForInnerEmpList.setClient(
											!c.isEmpty() && c.get().getClientname() != null ? c.get().getClientname()
													: "");

								}
								if (history.getSalesManagerId() != null) {
									EmployeeMaster e = employeeRepository
											.findEmpById(history.getSalesManagerId().toString());

									jSonRrespForInnerEmpList.setSalesManager(
											e.getFirstName() + " " + e.getMiddleName() + " " + e.getLastName());
								}
//							jSonRrespForInnerEmpList.setProjectDuration(whm.get(0).getProjectTimeFrom() != null
//									? DateRange(history.getProjectTimeFrom().toString())
//									: "");
								jSonRrespForInnerEmpList.setProjectDuration(whm.get(0).getProjectTimeTo() != null
										? DateRange(history.getProjectTimeTo().toString())
										: "");
								jSonRrespForInnerEmpList.setProject_Status("OnProject");
								flag = 1;
							} else {
								jSonRrespForInnerEmpList.setStartDate("");
								jSonRrespForInnerEmpList.setEnd_date("");
								jSonRrespForInnerEmpList.setClient("");
								jSonRrespForInnerEmpList.setSalesManager("");
								jSonRrespForInnerEmpList.setProjectDuration("");
								jSonRrespForInnerEmpList.setProject_Status("OnBench");
							}
						} else {
							jSonRrespForInnerEmpList.setStartDate("");
							jSonRrespForInnerEmpList.setEnd_date("");
							jSonRrespForInnerEmpList.setClient("");
							jSonRrespForInnerEmpList.setSalesManager("");
							jSonRrespForInnerEmpList.setProjectDuration("");
							jSonRrespForInnerEmpList.setProject_Status("OnBench");
						}
					}
				}
			} else {
				jSonRrespForInnerEmpList.setStartDate("");
				jSonRrespForInnerEmpList.setEnd_date("");
				jSonRrespForInnerEmpList.setClient("");
				jSonRrespForInnerEmpList.setSalesManager("");
				jSonRrespForInnerEmpList.setProject_Status("");
				jSonRrespForInnerEmpList.setProjectDuration("");
			}
			jSonRrespForInnerEmpLists.add(jSonRrespForInnerEmpList);
		});
		Gson gson = new Gson();
		String jsonCartList = gson.toJson(jSonRrespForInnerEmpLists);
		// replacing " "Space with "\\s"
		var x = jsonCartList.toString().replace(" ", "\\\\s");
//		System.out.println("RRRRRR" + jsonCartList);
		model.addAttribute("dataJson", x);
		model.addAttribute("employees", listEmployees);
		model.addAttribute("employeesDetails", employeesDetails);
		model.addAttribute("listClient", listClient);
		return "SalesPage";
	}

	@Autowired
	WorkHistoryMasterRepository workHistoryMasterRepository;

	@Autowired
	ClientMasterRepository clientMasterRepository;

	public String findPaginatedForHR(Model model) {

		List<EmployeeMaster> listEmployees = employeeMasterService.getEMpByPaginate();
		List<EmployeeMaster> employeesDetails = employeeMasterService.getemployeeDetails();
		List<ClientMaster> listClient = clientMasterService.getAllClients();
		List<JSonRrespForInnerEmpList> jSonRrespForInnerEmpLists = new ArrayList<>();

		listEmployees.forEach(i -> {
			JSonRrespForInnerEmpList jSonRrespForInnerEmpList = new JSonRrespForInnerEmpList();

			String middleName = i.getMiddleName() != null && !i.getMiddleName().isEmpty() ? " " + i.getMiddleName()
					: "";
			String lastName = i.getLastName() != null && !i.getLastName().isEmpty() ? " " + i.getLastName() : "";
			jSonRrespForInnerEmpList.setName(i.getFirstName() + middleName + lastName);
			jSonRrespForInnerEmpList.setEmp_id(i.getEmp_id() != null ? i.getEmp_id() : "");
			jSonRrespForInnerEmpList.setDesignation(i.getEmployeeRole());
			jSonRrespForInnerEmpList
					.setDoj(i.getJoiningDate() != null ? fromateDate(i.getJoiningDate().toString()) : "");
			jSonRrespForInnerEmpList.setEmailId(i.getEmailId());
			jSonRrespForInnerEmpList
					.setProjectDuration(i.getJoiningDate() != null ? DateRange(i.getJoiningDate().toString()) : "");
			// jSonRrespForInnerEmpList.setClient();

			System.out.println(" ID  == " + i.getId());
			List<WorkHistoryMaster> whm = workHistoryMasterRepository.findByEmployee_id(i.getId());
//			List<String> empID = new ArrayList<>();
			Integer flag = 0;
			if (whm == null || whm.isEmpty()) {
				jSonRrespForInnerEmpList.setStartDate("");
				jSonRrespForInnerEmpList.setEnd_date("");
				jSonRrespForInnerEmpList.setProject_Status("OnBench");
			}
			if (i.getEmployeeType().equals("Engineer")) {
				for (WorkHistoryMaster history : whm) {
					if (flag == 0) {
						if (history.getProjectTimeFrom() != null && history.getProjectTimeTo() != null) {
							LocalDate currentDate = LocalDate.now();

							LocalDate inputDate = LocalDate.parse(history.getProjectTimeFrom().toString(),
									DateTimeFormatter.ofPattern("yyyy-MM-dd"));
							LocalDate outputDat = LocalDate.parse(history.getProjectTimeTo().toString(),
									DateTimeFormatter.ofPattern("yyyy-MM-dd"));

							if (currentDate.isBefore(outputDat) && currentDate.isAfter(inputDate)) {
								jSonRrespForInnerEmpList
										.setStartDate(fromateDate(history.getProjectTimeFrom().toString()));
								jSonRrespForInnerEmpList
										.setEnd_date(fromateDate(history.getProjectTimeTo().toString()));
								if (history.getClientId() != null) {
									Optional<ClientMaster> c = clientMasterRepository.findById(history.getClientId());
									jSonRrespForInnerEmpList.setClient(
											!c.isEmpty() && c.get().getClientname() != null ? c.get().getClientname()
													: "");

								}
								if (history.getSalesManagerId() != null) {
									EmployeeMaster e = employeeRepository
											.findEmpById(history.getSalesManagerId().toString());

									jSonRrespForInnerEmpList.setSalesManager(
											e.getFirstName() + " " + e.getMiddleName() + " " + e.getLastName());
								}

								jSonRrespForInnerEmpList.setProjectDuration(whm.get(0).getProjectTimeTo() != null
										? DateRange(history.getProjectTimeTo().toString())
										: "");
								jSonRrespForInnerEmpList.setProject_Status("OnProject");
								flag = 1;
							} else {
								jSonRrespForInnerEmpList.setStartDate("");
								jSonRrespForInnerEmpList.setEnd_date("");
								jSonRrespForInnerEmpList.setClient("");
								jSonRrespForInnerEmpList.setSalesManager("");
								jSonRrespForInnerEmpList.setProjectDuration("");
								jSonRrespForInnerEmpList.setProject_Status("OnBench");
							}
						} else {
							jSonRrespForInnerEmpList.setStartDate("");
							jSonRrespForInnerEmpList.setEnd_date("");
							jSonRrespForInnerEmpList.setClient("");
							jSonRrespForInnerEmpList.setSalesManager("");
							jSonRrespForInnerEmpList.setProjectDuration("");
							jSonRrespForInnerEmpList.setProject_Status("OnBench");
						}
					}
				}
			} else {
				jSonRrespForInnerEmpList.setStartDate("");
				jSonRrespForInnerEmpList.setEnd_date("");
				jSonRrespForInnerEmpList.setClient("");
				jSonRrespForInnerEmpList.setSalesManager("");
				jSonRrespForInnerEmpList.setProject_Status("");
				jSonRrespForInnerEmpList.setProjectDuration("");
			}
			jSonRrespForInnerEmpLists.add(jSonRrespForInnerEmpList);
		});
		Gson gson = new Gson();
		String jsonCartList = gson.toJson(jSonRrespForInnerEmpLists);
		// replacing " "Space with "\\s"
		var x = jsonCartList.toString().replace(" ", "\\\\s");
//		System.out.println("RRRRRR" + jsonCartList);
		model.addAttribute("dataJson", x);
		model.addAttribute("employees", listEmployees);
		model.addAttribute("employeesDetails", employeesDetails);
		model.addAttribute("listClient", listClient);
		return "AdminPage";
	}

	public String findPaginationForHrOuterEmployee(Model model) {
		List<OuterEmployeeMaster> outerEmpList = hrOuterEmployeeService.getOuterEmpByPaginate();
		List<JSonResp> jSonResps = new ArrayList<>();
		outerEmpList.forEach(i -> {
			JSonResp jSonResp = new JSonResp();
			jSonResp.setCompany(i.getWorkHistoryMaster() != null && !i.getWorkHistoryMaster().isEmpty()
					&& i.getWorkHistoryMaster().get(0).getPastCompanyName() != null
							? i.getWorkHistoryMaster().get(0).getPastCompanyName()
							: "");
			jSonResp.setDesignation(i.getWorkHistoryMaster() != null && !i.getWorkHistoryMaster().isEmpty()
					&& i.getWorkHistoryMaster().get(0).getPastDesignation() != null
							? i.getWorkHistoryMaster().get(0).getPastDesignation()
							: "");
			jSonResp.setEmail(i.getPersonalEmail() != null ? i.getPersonalEmail() : "");
			jSonResp.setExp(i.getEmployeeMaster().getCurrent_experience() != null
					? i.getEmployeeMaster().getCurrent_experience()
					: "");
			jSonResp.setId(i.getOuter_emp_id() != null ? i.getOuter_emp_id() : "");
			jSonResp.setLocation(i.getLocation() != null ? i.getLocation() : "");
			jSonResp.setName((i.getEmployeeMaster() != null && i.getEmployeeMaster().getFirstName() != null
					? i.getEmployeeMaster().getFirstName()
					: "") + (i.getEmployeeMaster().getMiddleName() != null ? " " : "")
					+ (i.getEmployeeMaster().getMiddleName() != null ? i.getEmployeeMaster().getMiddleName() : "")
					+ (i.getEmployeeMaster().getLastName() != null ? " " : "")
					+ (i.getEmployeeMaster().getLastName() != null ? i.getEmployeeMaster().getLastName() : ""));
			jSonResp.setNationality(i.getEmployeeMaster() != null && i.getEmployeeMaster().getInJapan() != null
					? i.getEmployeeMaster().getInJapan()
					: "");
			jSonResp.setNoticePeriod(i.getNoticePeriod() != null ? i.getNoticePeriod() : "");
			jSonResp.setSelectionStatus(i.getSelectionStatus() != null ? i.getSelectionStatus().toString() : "");
			jSonResp.setProfileStatus(i.getProfileStatus() != null ? i.getProfileStatus().toString() : "");

			if (i.getSkillsMaster() != null && !i.getSkillsMaster().isEmpty() && i.getSkillsMaster().get(0) != null
					&& i.getSkillsMaster().get(0).getTechSkillName() != null) {
				jSonResp.setPrimarySkills(i.getSkillsMaster().get(0).getTechSkillName());
			} else {
				jSonResp.setPrimarySkills("");
			}
			if (i.getSkillsMaster() != null && !i.getSkillsMaster().isEmpty()) {
				jSonResp.setLanguageSkills(i.getSkillsMaster().get(0).getLanguageType());
			} else {
				jSonResp.setLanguageSkills("");
			}
			if (i.getProfileStatus() == 0)
				jSonResp.setMergeStatus("0");
			else if (i.getProfileStatus() == 1 && (i.getSelectionStatus() == 0)) {
				jSonResp.setMergeStatus("2");
			} else if (i.getProfileStatus() == 1 && i.getSelectionStatus() == 1 && (i.getOnboardStatus() == 0)) {
				jSonResp.setMergeStatus("3");
			} else
				jSonResp.setMergeStatus("1");
			jSonResps.add(jSonResp);
		});

		Gson gson = new Gson();
		String jsonCartList = gson.toJson(jSonResps);
		System.out.println(jsonCartList);
		var x = jsonCartList.toString().replace(" ", "\\\\s");
		model.addAttribute("dataJson", x);
//		model.addAttribute("outerEmpList", jsonCartList);

		return "OuterEmpAdminPage";
	}

	public String findPaginationForSalesOuterEmployee(Model model) {
		List<OuterEmployeeMaster> outerEmpList = hrOuterEmployeeService.getOuterEmpByPaginate();
		List<JSonResp> jSonResps = new ArrayList<>();
		outerEmpList.forEach(i -> {
			JSonResp jSonResp = new JSonResp();
			jSonResp.setCompany(i.getWorkHistoryMaster() != null && !i.getWorkHistoryMaster().isEmpty()
					&& i.getWorkHistoryMaster().get(0) != null
					&& i.getWorkHistoryMaster().get(0).getPastCompanyName() != null
							? i.getWorkHistoryMaster().get(0).getPastCompanyName()
							: "");
			jSonResp.setDesignation(i.getWorkHistoryMaster() != null && !i.getWorkHistoryMaster().isEmpty()
					&& i.getWorkHistoryMaster().get(0) != null
					&& i.getWorkHistoryMaster().get(0).getPastDesignation() != null
							? i.getWorkHistoryMaster().get(0).getPastDesignation()
							: "");
			jSonResp.setEmail(i.getPersonalEmail() != null ? i.getPersonalEmail() : "");
			jSonResp.setExp(i.getEmployeeMaster().getCurrent_experience() != null
					? i.getEmployeeMaster().getCurrent_experience()
					: "");
			jSonResp.setId(i.getOuter_emp_id() != null ? i.getOuter_emp_id() : "");
			jSonResp.setLocation(i.getLocation() != null ? i.getLocation() : "");
			jSonResp.setName((i.getEmployeeMaster().getFirstName() != null ? i.getEmployeeMaster().getFirstName() : "")
					+ (i.getEmployeeMaster().getMiddleName() != null ? " " : "")
					+ (i.getEmployeeMaster().getMiddleName() != null ? i.getEmployeeMaster().getMiddleName() : "")
					+ (i.getEmployeeMaster().getLastName() != null ? " " : "")
					+ (i.getEmployeeMaster().getLastName() != null ? i.getEmployeeMaster().getLastName() : ""));
			jSonResp.setNationality(
					i.getEmployeeMaster().getNationality() != null ? i.getEmployeeMaster().getNationality() : "");
			jSonResp.setNoticePeriod(i.getNoticePeriod() != null ? i.getNoticePeriod() : "");
			jSonResp.setOnboardStatus(i.getOnboardStatus() != null ? i.getOnboardStatus().toString() : "");
			jSonResp.setSelectionStatus(
					i.getClient_interview_status() != null ? i.getClient_interview_status().toString() : "");

			if (i.getSkillsMaster() != null && !i.getSkillsMaster().isEmpty()) {
				jSonResp.setPrimarySkills(i.getSkillsMaster().get(0).getTechSkillName());
			} else {
				jSonResp.setPrimarySkills("");
			}
			if (i.getSkillsMaster() != null && !i.getSkillsMaster().isEmpty()) {
				jSonResp.setLanguageSkills(i.getSkillsMaster().get(0).getLanguageType());
			} else {
				jSonResp.setLanguageSkills("");
			}
			if (i.getOnboardStatus() == 0 || i.getSelectionStatus() == 0 || i.getProfileStatus() == 0)
				jSonResp.setMergeStatus("0");
			else
				jSonResp.setMergeStatus("1");
			jSonResps.add(jSonResp);
		});

		Gson gson = new Gson();
		String jsonCartList = gson.toJson(jSonResps);
		System.out.println(jsonCartList);
		var x = jsonCartList.toString().replace(" ", "\\\\s");
		model.addAttribute("dataJson", x);
//		model.addAttribute("outerEmpList", jsonCartList);

		return "SalesPageOuterEmp";
	}

	public static String fromateDate(String inputDate) {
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

	public String DateRange(String endDate) {

		DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
		endDate = endDate.substring(0, 10);
		// Parse the input date string to a LocalDateTime object
		LocalDate inputDateTime = LocalDate.parse(endDate, inputFormatter);

		LocalDate currentDate = LocalDate.now();
		long remainingDays = ChronoUnit.DAYS.between(currentDate, inputDateTime);

		if (remainingDays > 90) {
			System.out.println(remainingDays);
			System.out.println("LongTerm");
			return "LongTerm";

		} else {
			System.out.println(remainingDays);
			System.out.println("ShortTerm");
			return "ShortTerm";
		}
	}

	public String profileStatus(int profileStatus) {

		if (profileStatus == 1) {
			return "Shortlist";
		} else {
			return "Rejected";
		}

	}

	public String selectionStatus(int selectionStatus) {

		if (selectionStatus == 1) {
			return "Selected";
		} else {
			return "Not Selected";
		}
	}

	private String messageUpdatePage = "0";

	@GetMapping("/UpdateEmpScreen")
	public String updateEmpScreens(Model model, @RequestParam("id") String id) {
		if (!checkSession(session.getId(), id)) {
			return "redirect:/login";
		}
		if (messageUpdatePage == "1") {
			model.addAttribute("successMessage", "Employee Details successfully updated.");
		} else if (messageUpdatePage == "2") {
			model.addAttribute("errorMessage", "Failed to update employee.");
		} else if (messageUpdatePage.equals("3")) {
			model.addAttribute("errorMessage", "Mobile number already exists.");
		}
		messageUpdatePage = "0";

		List<ClientMaster> c = clientMasterService.getAllClients();
		SearchForUpdate e = employeeMasterService.searchForUpdateEmployee(id);
		List<EmployeeMaster> salesEmp = employeeRepository.findEligibleSalesManagers();
		List<String> m = new ArrayList<String>();
		List<Integer> ids = new ArrayList<>();

		salesEmp.forEach(i -> {
			String firstName = i.getFirstName();
			String middleName = i.getMiddleName() != null ? i.getMiddleName() : "";
			String lastName = i.getLastName() != null ? i.getLastName() : "";
			System.out.println(firstName + " " + middleName + " " + lastName);
			m.add(firstName + " " + middleName + " " + lastName);
			ids.add(i.getId().intValue());
		});
		model.addAttribute("salesmanager", m);
		model.addAttribute("salesIds", ids);
		model.addAttribute("sales", salesEmp);
		model.addAttribute("listClientIds", c.stream().map(i -> i.getId()).collect(Collectors.toList()));
		model.addAttribute("listClient", c.stream().map(i -> i.getClientname()).collect(Collectors.toList()));

		EmployeeMaster employeeData = employeeRepository.findEmpById(id);
		model.addAttribute("userName", employeeData.getFirstName());

		model.addAttribute("employee", e);
		model.addAttribute("id", id);
		model.addAttribute("c", c);
		model.addAttribute("userName", employeeData.getFirstName());

		if (employeeData.getEmployeeType().equalsIgnoreCase("HR")
				|| employeeData.getEmployeeType().equalsIgnoreCase("Admin")) {
			model.addAttribute("empType", "admin");
		} else if (employeeData.getEmployeeType().equalsIgnoreCase("Sales")) {
			model.addAttribute("empType", "sales");
		}
		model.addAttribute("userName", employeeData.getFirstName());

		return "UpdateEmpScreen";
	}

	// ADDED[S] Amulya For Employee Update

	@PostMapping("/employeeSelfupdate")
	public String employeeSelfupdate(@RequestParam("id") String id,
			@ModelAttribute("employee") SearchForUpdate searchForUpdate, Model model,
			@RequestParam("profilePic") MultipartFile profilePic,
			@RequestParam(value = "major", required = false) String[] major,
			@RequestParam(value = "degree", required = false) String[] degree,
			@RequestParam(value = "nameOfInstitute", required = false) String[] instituteName,
			@RequestParam(value = "yearOfPassing", required = false) String[] yearOfPassing,
			@RequestParam(value = "pastCompanyName", required = false) String[] pastCompanyName,
			@RequestParam(value = "pastDepartment", required = false) String[] pastDepartment,
			@RequestParam(value = "pastDesignation", required = false) String[] pastDesignation,
			@RequestParam(value = "pastDateOfJoining", required = false) String[] pastDateOfJoining,
			@RequestParam(value = "pastReleaseDate", required = false) String[] pastReleaseDate,
			@RequestParam(value = "languageType", required = false) String[] languageType,
			@RequestParam(value = "speaking", required = false) String[] speaking,
			@RequestParam(value = "reading", required = false) String[] reading,
			@RequestParam(value = "writing", required = false) String[] writing,
			@RequestParam(value = "certification", required = false) String[] certification,
			@RequestParam(value = "languageYearOfPassing", required = false) String[] languageYearOfPassing,
			@RequestParam(value = "skillType", required = false) String[] skillType,
			@RequestParam(value = "skillName", required = false) String[] skillName,
			@RequestParam(value = "skillLevel", required = false) String[] skillLevel,
			@RequestParam(value = "experience", required = false) String[] experience,
			@RequestParam(value = "degreeCert", required = false) String[] degreeCert,
			@RequestParam(value = "techYearOfPassing", required = false) String[] techYop,
			@RequestParam(value = "projectName", required = false) String[] projectName,
			@RequestParam(value = "clientId", required = false) String[] clientId,
			@RequestParam(value = "clientCheckBox", required = false) String[] clientCheckBox,
			@RequestParam(value = "industry", required = false) String[] industry,
			@RequestParam(value = "salesManagerId", required = false) String[] salesManagerId,
			@RequestParam(value = "projectTimeFrom", required = false) String[] projectTimeFrom,
			@RequestParam(value = "projectTimeTo", required = false) String[] projectTimeTo,
			@RequestParam(value = "role", required = false) String[] role,
			@RequestParam(value = "numberOfPeople", required = false) String[] numberOfPeople,
			@RequestParam(value = "workPlace", required = false) String[] workPlace,
			@RequestParam(value = "projectDetail", required = false) String[] projectDetail,
			@RequestParam(value = "technicalDescription", required = false) String[] technicalDescription)
			throws Exception {
		if (!checkSession(session.getId(), id)) {
			return "redirect:/login";
		}
		log.debug("Entering updateEmployeeByEmployeeId method");
		EmployeeMaster existingEmployee = employeeMasterService.getEmployeeById(id);
		if (!existingEmployee.getMobileNumber().equals(searchForUpdate.getMobileNumber())) {
			// The mobile number is being updated, so check for duplicates
			if (checkForDuplicateMobileNumber(searchForUpdate.getMobileNumber())) {
				messageEmployeeUpdatePage = "3";
				log.error("Failed to update employee with duplicate mobile number: {}",
						searchForUpdate.getMobileNumber());
				return "redirect:/employeeupdate?id=" + id;
			}
		}
		SearchForUpdate updated = employeeMasterService.updateByEmployeeId(id, searchForUpdate, profilePic, major,
				degree, instituteName, yearOfPassing, pastCompanyName, pastDepartment, pastDesignation,
				pastDateOfJoining, pastReleaseDate, languageType, speaking, reading, writing, certification,
				languageYearOfPassing, skillType, skillName, skillLevel, experience, degreeCert, techYop, projectName,
				clientId, clientCheckBox, industry, salesManagerId, projectTimeFrom, projectTimeTo, role,
				numberOfPeople, workPlace, projectDetail, technicalDescription);

		log.debug("Updating employee with ID: {}", searchForUpdate.getId());
		model.addAttribute("employee", updated);
		// Handle profile picture upload

		if (updated != null) {
			messageEmployeeUpdatePage = "1";
		} else {
			messageEmployeeUpdatePage = "2";
		}

		return "redirect:/employeeupdate?id=" + id;
	}

	// ADDED[S] Amulya For Employee Update
	@PostMapping("/update_employee")
	public String updateEmployeeByEmployeeId(@RequestParam("id") String id,
			@ModelAttribute("employee") SearchForUpdate searchForUpdate, Model model,
			@RequestParam("profilePic") MultipartFile profilePic,
			@RequestParam(value = "major", required = false) String[] major,
			@RequestParam(value = "degree", required = false) String[] degree,
			@RequestParam(value = "nameOfInstitute", required = false) String[] instituteName,
			@RequestParam(value = "yearOfPassing", required = false) String[] yearOfPassing,
			@RequestParam(value = "pastCompanyName", required = false) String[] pastCompanyName,
			@RequestParam(value = "pastDepartment", required = false) String[] pastDepartment,
			@RequestParam(value = "pastDesignation", required = false) String[] pastDesignation,
			@RequestParam(value = "pastDateOfJoining", required = false) String[] pastDateOfJoining,
			@RequestParam(value = "pastReleaseDate", required = false) String[] pastReleaseDate,
			@RequestParam(value = "languageType", required = false) String[] languageType,
			@RequestParam(value = "speaking", required = false) String[] speaking,
			@RequestParam(value = "reading", required = false) String[] reading,
			@RequestParam(value = "writing", required = false) String[] writing,
			@RequestParam(value = "certification", required = false) String[] certification,
			@RequestParam(value = "languageYearOfPassing", required = false) String[] languageYearOfPassing,
			@RequestParam(value = "skillType", required = false) String[] skillType,
			@RequestParam(value = "skillName", required = false) String[] skillName,
			@RequestParam(value = "skillLevel", required = false) String[] skillLevel,
			@RequestParam(value = "experience", required = false) String[] experience,
			@RequestParam(value = "degreeCert", required = false) String[] degreeCert,
			@RequestParam(value = "techYearOfPassing", required = false) String[] techYop,
			@RequestParam(value = "projectName", required = false) String[] projectName,
			@RequestParam(value = "clientId", required = false) String[] clientId,
			@RequestParam(value = "clientCheckBox", required = false) String[] clientCheckBox,
			@RequestParam(value = "industry", required = false) String[] industry,
			@RequestParam(value = "salesManagerId", required = false) String[] salesManagerId,
			@RequestParam(value = "projectTimeFrom", required = false) String[] projectTimeFrom,
			@RequestParam(value = "projectTimeTo", required = false) String[] projectTimeTo,
			@RequestParam(value = "role", required = false) String[] role,
			@RequestParam(value = "numberOfPeople", required = false) String[] numberOfPeople,
			@RequestParam(value = "workPlace", required = false) String[] workPlace,
			@RequestParam(value = "projectDetail", required = false) String[] projectDetail,
			@RequestParam(value = "technicalDescription", required = false) String[] technicalDescription)
			throws Exception {
		System.out.println("update 1");
		if (!checkSession(session.getId(), id)) {
			return "redirect:/login";
		}
		EmployeeMaster existingEmployee = employeeMasterService.getEmployeeById(id);
		if (!existingEmployee.getMobileNumber().equals(searchForUpdate.getMobileNumber())) {
			// The mobile number is being updated, so check for duplicates
			if (checkForDuplicateMobileNumber(searchForUpdate.getMobileNumber())) {
				messageUpdatePage = "3";
				log.error("Failed to update employee with duplicate mobile number: {}",
						searchForUpdate.getMobileNumber());
				return "redirect:/UpdateEmpScreen?id=" + id;
			}
		}
		SearchForUpdate updated = employeeMasterService.updateEmployeeByEmployeeId(id, searchForUpdate, profilePic,
				major, degree, instituteName, yearOfPassing, pastCompanyName, pastDepartment, pastDesignation,
				pastDateOfJoining, pastReleaseDate, languageType, speaking, reading, writing, certification,
				languageYearOfPassing, skillType, skillName, skillLevel, experience, degreeCert, techYop, projectName,
				clientId, clientCheckBox, industry, salesManagerId, projectTimeFrom, projectTimeTo, role,
				numberOfPeople, workPlace, projectDetail, technicalDescription);

		log.debug("Updating employee with ID: {}", searchForUpdate.getId());
		model.addAttribute("employee", updated);
		// Handle profile picture upload

		if (updated != null) {
			messageUpdatePage = "1";
		} else {
			messageUpdatePage = "2";
		}
		return "redirect:/UpdateEmpScreen?id=" + id;
	}

	// ADDED[E] Amulya For Employee Update

	// ADDED[S] AMULYA
	// ADDED[S] AMULYA
	@PostMapping("/add_employee")
	public String addEmployee(@ModelAttribute("employee") EmployeeMaster employee, Model model,
			@RequestParam("profilePic") MultipartFile file, @ModelAttribute("id") String id,
			@RequestParam(value = "major", required = false) String[] major,
			@RequestParam(value = "degree", required = false) String[] degree,
			@RequestParam(value = "instituteName", required = false) String[] instituteName,
			@RequestParam(value = "yearOfPassing", required = false) String[] yearOfPassing,
			@RequestParam(value = "pastCompanyName", required = false) String[] pastCompanyName,
			@RequestParam(value = "pastDepartment", required = false) String[] pastDepartment,
			@RequestParam(value = "pastDesignation", required = false) String[] pastDesignation,
			@RequestParam(value = "pastDateOfJoining", required = false) String[] pastDateOfJoining,
			@RequestParam(value = "pastReleaseDate", required = false) String[] pastReleaseDate,
			@RequestParam(value = "projectName", required = false) String[] projectName,
			@RequestParam(value = "clientId", required = false) String[] clientId,
			@RequestParam(value = "clientCheckBox", required = false) String[] clientCheckBox,
			@RequestParam(value = "industry", required = false) String[] industry,
			@RequestParam(value = "salesManagerId", required = false) String[] salesManagerId,
			@RequestParam(value = "projectTimeFrom", required = false) String[] projectTimeFrom,
			@RequestParam(value = "projectTimeTo", required = false) String[] projectTimeTo,
			@RequestParam(value = "role", required = false) String[] role,
			@RequestParam(value = "numberOfPeople", required = false) Integer[] numberOfPeople,
			@RequestParam(value = "workPlace", required = false) String[] workPlace,
			@RequestParam(value = "projectDetail", required = false) String[] projectDetail,
			@RequestParam(value = "technicalDescription", required = false) String[] technicalDescription,
			@RequestParam(value = "techType", required = false) String[] skillsType,
			@RequestParam(value = "techSkillName", required = false) String[] skillsName,
			@RequestParam(value = "techLevel", required = false) String[] skillsLevel,
			@RequestParam(value = "techExperience", required = false) String[] skillsExperience,
			@RequestParam(value = "techDegree", required = false) String[] skillsDegree,
			@RequestParam(value = "langaugeType", required = false) String[] langaugeType,
			@RequestParam(value = "speaking", required = false) int[] speaking,
			@RequestParam(value = "reading", required = false) int[] reading,
			@RequestParam(value = "writing", required = false) int[] writing,
			@RequestParam(value = "degreeCertification", required = false) String[] degreeCertification,
			@RequestParam(value = "langYearOfPassing", required = false) String[] langYearOfpassing,
			@RequestParam(value = "techYearOfpassing", required = false) String[] techYearOfpassing) {
		System.out.println(employee.getWorkHistoryMaster().get(0).getCheckForClient() + " ===  client ");
		if (!checkSession(session.getId(), id)) {
			return "redirect:/login";
		}
		log.debug("Entering addEmployee method");
		if (employee != null && !isEmpty(employee.getEmp_id())) {
			// Check for duplicate employee ID
			if (checkForDuplicateEmployeeId(employee.getEmp_id())) {
				model.addAttribute("errorMessage", "Employee ID already exists.");
				log.error("Failed to Register employee with duplicate ID: {}", employee.getEmp_id());
			}
//			} else {
//				// Check for duplicate email
//				if (checkForDuplicateEmail(employee.getEmailId())) {
//					model.addAttribute("errorMessage", "Email Id already exists.");
//					log.error("Failed to Register employee with duplicate email: {}", employee.getEmailId());
//				} else {
//					// Check for duplicate mobile number
//					if (checkForDuplicateMobileNumber(employee.getMobileNumber())) {
//						model.addAttribute("errorMessage", "Mobile number already exists.");
//						log.error("Failed to Register employee with duplicate mobile number: {}",
//								employee.getMobileNumber());
			else {
				if (!file.isEmpty()) {
					employee.setFilename(file.getOriginalFilename());
					employee.setContentType(file.getContentType());

					try {
						employee.setProfilePicPath(file.getBytes());
						// employeeRepository.save(employee); // Assuming you have an ImageRepository
					} catch (IOException e) {
						e.printStackTrace();
					}
				}
				Date dob = employee.getDob();
				if (dob != null) {
					Calendar dobCalendar = Calendar.getInstance();
					dobCalendar.setTime(dob);
					Calendar currentCalendar = Calendar.getInstance();
					int age = currentCalendar.get(Calendar.YEAR) - dobCalendar.get(Calendar.YEAR);
					employee.setAge(age);
				}
				employeeMasterService.saveEmployee(employee, file, major, degree, instituteName, yearOfPassing,
						pastCompanyName, pastDepartment, pastDesignation, pastDateOfJoining, pastReleaseDate,
						projectName, clientId, clientCheckBox, industry, salesManagerId, projectTimeFrom, projectTimeTo,
						role, numberOfPeople, workPlace, projectDetail, technicalDescription, skillsType, skillsName,
						skillsLevel, skillsExperience, skillsDegree, langaugeType, speaking, reading, writing,
						degreeCertification, langYearOfpassing, techYearOfpassing);
				log.info("Saving employee with ID: {}", employee.getEmp_id());
				model.addAttribute("successMessage", "Employee successfully Registered.");
				log.info("Employee saved successfully");
			}
//				}
//			}
		}

		model.addAttribute("employee", new EmployeeMaster());
		model.addAttribute("id", id);

		EmployeeMaster employeeMaster = new EmployeeMaster();
		List<SkillsMaster> skillMaster = new ArrayList<>();
		skillMaster.add(new SkillsMaster());

		List<WorkHistoryMaster> workMaster = new ArrayList<>();
		workMaster.add(new WorkHistoryMaster());

		employeeMaster.setSkillsMaster(skillMaster);
		employeeMaster.setWorkHistoryMaster(workMaster);

		List<ClientMaster> listClient = clientMasterService.getAllClients();
		model.addAttribute("listClientIds", listClient.stream().map(i -> i.getId()).collect(Collectors.toList()));
		model.addAttribute("listClient", listClient.stream().map(i -> i.getClientname()).collect(Collectors.toList()));
		List<EmployeeMaster> salesEmp = employeeRepository.findEligibleSalesManagers();
		List<String> m = new ArrayList<String>();
		List<Integer> ids = new ArrayList<>();
		salesEmp.forEach(i -> {
			String firstName = i.getFirstName();
			String middleName = i.getMiddleName() != null ? i.getMiddleName() : "";
			String lastName = i.getLastName() != null ? i.getLastName() : "";
			System.out.println(firstName + " " + middleName + " " + lastName);
			m.add(firstName + " " + middleName + " " + lastName);
			ids.add(i.getId().intValue());
		});
		List<ClientRead> c = new ArrayList<>();
		listClient.forEach(i -> {
			ClientRead r = new ClientRead();
			r.setId(i.getId().toString());
			r.setName(i.getClientname());
			c.add(r);
		});
		model.addAttribute("clientdetails", c);
		model.addAttribute("salesmanager", m);
		model.addAttribute("salesIds", ids);
		List<EmployeeMaster> eligibleSalesManagers1 = employeeRepository.findEligibleSalesManagers();
		List<SalesRead> eligibleSalesManagers = new ArrayList<SalesRead>();
		eligibleSalesManagers1.forEach(i -> {
			SalesRead r = new SalesRead();
			r.setId(i.getId().toString());
			String firstName = i.getFirstName();
			String middleName = i.getMiddleName() != null ? i.getMiddleName() : "";
			String lastName = i.getLastName() != null ? i.getLastName() : "";
			r.setName(firstName + " " + middleName + " " + lastName);
			eligibleSalesManagers.add(r);
		});
		System.out.println(eligibleSalesManagers);
		model.addAttribute("eligibleSalesManagers", eligibleSalesManagers);

		model.addAttribute("employee", employeeMaster);
		log.debug("Exiting addEmployee method");
		EmployeeMaster employeeData = employeeRepository.findEmpById(id);
		model.addAttribute("userName", employeeData.getFirstName());

		return "RegisterEmpScreen";
	}

	private boolean checkForDuplicateEmployeeId(String emp_id) {
		EmployeeMaster employee = employeeRepository.existsByEmpId(emp_id);
		return employee != null;
	}

//		private boolean checkForDuplicateEmail(String emailId) {
//			EmployeeMaster employee = employeeRepository.existsByEmalId(emailId);
//			return employee != null;
//		}
//
//		private boolean checkForDuplicateMobileNumber(String mobileNumber) {
//			EmployeeMaster employee = employeeRepository.existsByMobNo(mobileNumber);
//			return employee != null;
//		}

	// ADDED[] Dheeraj for excel and pdf report for profile view
	@Autowired
	private ExcelService excelServiceImpl;
	@Autowired
	private ReportServiceViewProfile reportService;
	@Autowired
	NewReportGen reportGen;

	@Autowired
	NewReport newReport;

	@GetMapping("/export/{employeeId}")
	@ResponseBody
	public ResponseEntity<byte[]> exportData(@RequestParam("format") String format,
			@PathVariable("employeeId") String employeeId) throws Exception {

		byte[] reportBytes;
		String contentType;
		String filename;

		
		 // Retrieve employee details for the filename
		    EmployeeMaster e = employeeRepository.findByEmpId(employeeId);
		    String firstName = e.getFirstName() != null ? e.getFirstName() : "";
			String middleName = e.getMiddleName() != null ? e.getMiddleName() : "";
			String lastName = e.getLastName() != null ? e.getLastName() : "";
		// Generate the report based on the selected format
		if (format.equalsIgnoreCase("word")) {
			log.info("Started Word report generation for inner employee");

//			ByteArrayOutputStream pdfEngStream = wordres.generateWordReportWithTablesforNewFormat(employeeId,false);
//			reportBytes = pdfStream.toByteArray();
//			contentType = MediaType.APPLICATION_OCTET_STREAM_VALUE;
//			filename = firstName + " " + middleName + " " + lastName + ".docx";
			
			ByteArrayOutputStream zipOutputStream = new ByteArrayOutputStream();
			try (ZipOutputStream zipOut = new ZipOutputStream(zipOutputStream)) {
               // Add Japanese PDF
				ByteArrayOutputStream wordJpnStream = wordres.generateWordReportWithTablesforNewFormatJpns(employeeId,false);
				zipOut.putNextEntry(new ZipEntry(firstName + middleName + lastName + "_Japanese.docx"));
				zipOut.write(wordJpnStream.toByteArray());
				zipOut.closeEntry();

               // Add English PDF
				ByteArrayOutputStream wordEngStream = wordres.generateWordReportWithTablesforNewFormat(employeeId,false);
				zipOut.putNextEntry(new ZipEntry(firstName + middleName +lastName + "_English.docx"));
				zipOut.write(wordEngStream.toByteArray());
				zipOut.closeEntry();
			}

			reportBytes = zipOutputStream.toByteArray();
			contentType = "application/zip";
			filename = firstName + " " + middleName + " " + lastName + ".zip";
		} else if (format.equalsIgnoreCase("pdf")) { 
	          // Generate both Japanese and English PDFs and add them to a zip file
				log.info("Started PDF report generation for inner employee");
   
				
				ByteArrayOutputStream zipOutputStream = new ByteArrayOutputStream();
				try (ZipOutputStream zipOut = new ZipOutputStream(zipOutputStream)) {
	               // Add Japanese PDF
					ByteArrayOutputStream japanesePdfStream = newReport
							.generatePdfReportWithTablesforNewFormatJapanese(employeeId,false);
					zipOut.putNextEntry(new ZipEntry(firstName + middleName + lastName + "_Japanese.pdf"));
					zipOut.write(japanesePdfStream.toByteArray());
					zipOut.closeEntry();

	               // Add English PDF
					ByteArrayOutputStream englishPdfStream = newReport.generatePdfReportWithTablesforNewFormat(employeeId,false);
					zipOut.putNextEntry(new ZipEntry(firstName + middleName +lastName + "_English.pdf"));
					zipOut.write(englishPdfStream.toByteArray());
					zipOut.closeEntry();
				}

				reportBytes = zipOutputStream.toByteArray();
				contentType = "application/zip";
				filename = firstName + " " + middleName + " " + lastName + ".zip";

			} else if (format.equalsIgnoreCase("excel")) {
			//EmployeeMaster e = employeeRepository.findByEmpId(employeeId);
			reportBytes = excelServiceImpl.generateAndAddDataToCells(employeeId);

//			String firstName = e.getFirstName() != null ? e.getFirstName() : "";
//			String middleName = e.getMiddleName() != null ? e.getMiddleName() : "";
//			String lastName = e.getLastName() != null ? e.getLastName() : "";
			contentType = "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet";
			filename = firstName + " " + middleName + " " + lastName + ".xlsx";
		} else {
			log.error("Invalid export format: " + format);
			throw new IllegalArgumentException("Invalid export format: " + format);
		}

		String encodedFileName = null;
		try {
			encodedFileName = URLEncoder.encode(filename, "UTF-8").replaceAll("\\+", "%20");
		} catch (UnsupportedEncodingException e1) {
			log.error("Error encoding file name", e1);
			throw new RuntimeException("Error encoding file name", e1);
		}

		HttpHeaders headers = new HttpHeaders();
		headers.setContentType(MediaType.parseMediaType(contentType));
		headers.setContentDispositionFormData("attachment", encodedFileName);
		log.info("Completed report generation for inner employee");

		return new ResponseEntity<>(reportBytes, headers, HttpStatus.OK);

	}

	// ADDED[E] Dheeraj for excel and pdf report for profile view

	@Autowired
	WordResService wordres;

//	@GetMapping("/export1")
//	@ResponseBody
//	public ResponseEntity<byte[]> exportData1() throws Exception {
//
//		byte[] reportBytes;
//		String contentType;
//		String filename;
//
//		// Generate the report based on the selected format
//
//		// Generate PDF report
//		log.info("Started PDF report generation for inner employee");
//		ByteArrayOutputStream pdfStream = wordres.generateWordReportWithTablesforNewFormat();
//		ByteArrayResource resource = new ByteArrayResource(pdfStream.toByteArray());
//		EmployeeMaster e = employeeRepository.findByEmpId("ISS-1");
//
//		String firstName = e.getFirstName() != null ? e.getFirstName() : "";
//		String middleName = e.getMiddleName() != null ? e.getMiddleName() : "";
//		String lastName = e.getLastName() != null ? e.getLastName() : "";
//
//		reportBytes = resource.getByteArray();
//		contentType = MediaType.APPLICATION_OCTET_STREAM_VALUE;
//		filename = firstName + " " + middleName + " " + lastName + ".docx";
//
//		HttpHeaders headers = new HttpHeaders();
//		headers.setContentType(MediaType.parseMediaType(contentType));
//		headers.setContentDispositionFormData("attachment", filename);
//		log.info("Completed report generation for inner employee");
//		return new ResponseEntity<>(reportBytes, headers, HttpStatus.OK);
//
//	}

	@Autowired
	OuterEmployeeMasterRepository outerEmployeeMasterRepository;

	@GetMapping("/exportForOuterEmp/{employeeId}")
	@ResponseBody
	public ResponseEntity<byte[]> exportDataForOutEmp(@RequestParam("format") String format,
			@PathVariable("employeeId") String employeeId) throws Exception {
		if (format == null || employeeId == null) {
			log.error("Format or Employee Id is null");
			throw new Exception("Format or Employee Id is null");
		}
		byte[] reportBytes;
		String contentType;
		String filename;

		EmployeeMaster e = outerEmployeeMasterRepository.findByOutId(employeeId).getEmployeeMaster();
		String firstName = e.getFirstName() != null ? e.getFirstName() : "";
		String middleName = e.getMiddleName() != null ? e.getMiddleName() : "";
		String lastName = e.getLastName() != null ? e.getLastName() : "";
		// Generate the report based on the selected format
		if (format.equalsIgnoreCase("word1")) {
			// Generate Excel report
			System.out.println("------- outer emp word1---------");
			log.info("Started Word report generation for outer employee....");
			contentType = MediaType.APPLICATION_OCTET_STREAM_VALUE;
			//EmployeeMaster e = outerEmployeeMasterRepository.findByOutId(employeeId).getEmployeeMaster();
//			ByteArrayOutputStream pdfStream = wordres.generateWordReportWithTablesforNewFormatJpns(employeeId,true);
//			reportBytes = pdfStream.toByteArray();
//			String firstName = e.getFirstName() != null ? e.getFirstName() : "";
//			String middleName = e.getMiddleName() != null ? e.getMiddleName() : "";
//			String lastName = e.getLastName() != null ? e.getLastName() : "";
			ByteArrayOutputStream zipOutputStream = new ByteArrayOutputStream();
			try (ZipOutputStream zipOut = new ZipOutputStream(zipOutputStream)) {
               // Add Japanese Word
				ByteArrayOutputStream japaneseWordStream = wordres
						.generateWordReportWithTablesforNewFormatJpns(employeeId,true);
				zipOut.putNextEntry(new ZipEntry(firstName + middleName + lastName + "_Japanese.docx"));
				zipOut.write(japaneseWordStream.toByteArray());
				zipOut.closeEntry();

               // Add English Word
				ByteArrayOutputStream englishWordStream = wordres
						.generateWordReportWithTablesforNewFormat(employeeId,true);
				zipOut.putNextEntry(new ZipEntry(firstName + middleName +lastName + "_English.docx"));
				zipOut.write(englishWordStream.toByteArray());
				zipOut.closeEntry();
			}

			reportBytes = zipOutputStream.toByteArray();
			contentType = "application/zip";
			filename = firstName + " " + middleName + " " + lastName + ".zip";						
		}
		else if (format.equalsIgnoreCase("pdf")) {
	          // Generate both Japanese and English PDFs and add them to a zip file
				log.info("Started PDF report generation for inner employee");
 
				
				ByteArrayOutputStream zipOutputStream = new ByteArrayOutputStream();
				try (ZipOutputStream zipOut = new ZipOutputStream(zipOutputStream)) {
	               // Add Japanese PDF
					ByteArrayOutputStream japanesePdfStream = newReport
							.generatePdfReportWithTablesforNewFormatJapanese(employeeId,true);
					zipOut.putNextEntry(new ZipEntry(firstName + middleName + lastName + "_Japanese.pdf"));
					zipOut.write(japanesePdfStream.toByteArray());
					zipOut.closeEntry();

	               // Add English PDF
					ByteArrayOutputStream englishPdfStream = newReport.generatePdfReportWithTablesforNewFormat(employeeId,true);
					zipOut.putNextEntry(new ZipEntry(firstName + middleName +lastName + "_English.pdf"));
					zipOut.write(englishPdfStream.toByteArray());
					zipOut.closeEntry();
				}

				reportBytes = zipOutputStream.toByteArray();
				contentType = "application/zip";
				filename = firstName + " " + middleName + " " + lastName + ".zip";

			}
		else if (format.equalsIgnoreCase("word2")) {
			log.info("Started word report generation for outer employee");
			//EmployeeMaster e = outerEmployeeMasterRepository.findByOutId(employeeId).getEmployeeMaster();
//			String firstName = e.getFirstName() != null ? e.getFirstName() : "";
//			String middleName = e.getMiddleName() != null ? e.getMiddleName() : "";
//			String lastName = e.getLastName() != null ? e.getLastName() : "";
			filename = firstName + " " + middleName + " " + lastName + ".docx";
			reportBytes = reportService.loadTemplate(employeeId);
			contentType = MediaType.APPLICATION_OCTET_STREAM_VALUE;
		} else {
			log.error("Invalid export format: " + format);
			throw new IllegalArgumentException("Invalid export format: " + format);
		}

		HttpHeaders headers = new HttpHeaders();
		headers.setContentType(MediaType.parseMediaType(contentType));
		headers.setContentDispositionFormData("attachment", filename);
		log.info("Completed report generation for outer employee");
		return new ResponseEntity<>(reportBytes, headers, HttpStatus.OK);

	}

	/**
	 * @author Arvind
	 * @param open client master when click on the back button in client master
	 *             screen
	 * @return
	 */
	private String messageClient = "0";

	@GetMapping("/addNewClient")
	public String getAllClient(Model model, @RequestParam("id") String id) {
		if (!checkSession(session.getId(), id)) {
			return "redirect:/login";
		}
		List<ClientMaster> clients = clientMasterService.getAllClients();

		if (messageClient != null && !messageClient.isEmpty()) {
			if (messageClient.equals("3")) {
				model.addAttribute("showWarning", true);
				model.addAttribute("warningMessage", "Warning! Please enter all client details.");
			} else if (messageClient.equals("1")) {
				model.addAttribute("showAlert", true);
				model.addAttribute("alertType", "alert-success");
				model.addAttribute("alertMessage", "Client Data saved successfully.");
			} else if (messageClient.equals("2")) {
				model.addAttribute("showAlert", true);
				model.addAttribute("alertType", "alert-danger");
				model.addAttribute("alertMessage", "Client Details Already Exist");
			}
		}
		messageClient = "0";
		model.addAttribute("clients", clients);
		model.addAttribute("clientMaster", new ClientMaster());
		model.addAttribute("id", id);
		EmployeeMaster employeeData = employeeRepository.findEmpById(id);
		model.addAttribute("userName", employeeData.getFirstName());

		return "clientMaster";
	}

	/**
	 * 
	 * Arvind
	 * 
	 * @param client
	 * @param model
	 * @param file
	 * @return
	 * 
	 */
	@PostMapping("/save")
	public String saveClient(@RequestParam("id") String id, @ModelAttribute("clientMaster") ClientMaster clientMaster,
			Model model, BindingResult bindingResult) {
		if (!checkSession(session.getId(), id)) {
			return "redirect:/login";
		}
		boolean isEmpExist = clientMasterService.checkForClient(clientMaster.getClientname());
		EmployeeMaster employeeData = employeeRepository.findEmpById(id);

		if ((clientMaster.getClientname() == null || clientMaster.getClientname().trim().isEmpty()
				|| clientMaster.getIndustry_business() == null || clientMaster.getIndustry_business().trim().isEmpty()
				|| clientMaster.getLocation() == null || clientMaster.getLocation().trim().isEmpty())) {
			messageClient = "3";
			return "redirect:/addNewClient?id=" + id;

		} else {
			if (!isEmpExist) {
				clientMaster.setId(null);
				clientMasterService.save(clientMaster);
				messageClient = "1";
				return "redirect:/addNewClient?id=" + id;
			} else {
				messageClient = "2";
				return "redirect:/addNewClient?id=" + id;
			}
		}
	}

	/**
	 * @param clientMaster
	 * @param id
	 * @param model
	 * @return
	 */
	@PostMapping("/delete/{id}")
	public String deleteClient(@RequestParam("clientMaster") String clientId, @PathVariable("id") Integer id,
			Model model) {
		if (!checkSession(session.getId(), id.toString())) {
			return "redirect:/login";
		}
		clientMasterService.deleteClientIfNotPresentInOtherTables(Integer.parseInt(clientId), model);
		List<ClientMaster> clients = clientMasterService.getAllClients();
		model.addAttribute("clients", clients);
		model.addAttribute("clientMaster", new ClientMaster());
		model.addAttribute("id", id);
		EmployeeMaster employeeData = employeeRepository.findEmpById(id.toString());
		model.addAttribute("userName", employeeData.getFirstName());

		return "redirect:/addNewClient?id=" + id;
	}

	/**
	 * @author pavan
	 * @param Profile View
	 * @param model
	 * @return
	 * @throws Exception
	 */

	private String outEmpStatus = "0";

	@GetMapping("/sales/outerView/details/{empid}")
	public String employeeDetailSalesOuterEmp(@PathVariable("empid") String empid, @RequestParam("id") String id,
			Model model) throws Exception {

		if (empid == null || id == null) {
			log.error("Emp Id or Id is null");
			throw new Exception("Emp Id or Id is null");
		}
		if (!checkSession(session.getId(), id)) {
			return "redirect:/login";
		}
		model.addAttribute("id", id);
		OuterEmpViewData data = employeeMasterService.outerEmpView(empid, id);
		model.addAttribute("data", data);
		model.addAttribute("empid", empid);
		model.addAttribute("Employee_ID_For_Profile", data.getId());
		model.addAttribute("selectionStatus", new SelectionStatusForOutEmp());
		EmployeeMaster employeeData = employeeRepository.findEmpById(id);
		model.addAttribute("userName", employeeData.getFirstName());
		log.info("Outer employee details succesfully collected");
		if (outEmpStatus.equals("1")) {
			model.addAttribute("message", "Status successfully updated");
			outEmpStatus = "0";
		}
		return "SalesOuterEmpView";
	}

	@GetMapping("/admin/outerView/details/{empid}")
	public String employeeDetailHrOuterEmp(@PathVariable("empid") String empid, @RequestParam("id") String id,
			Model model) throws Exception {
		if (empid == null || id == null) {
			log.error("Emp Id or Id is null");
			throw new Exception("Emp Id or Id is null");
		}
		if (!checkSession(session.getId(), id)) {
			return "redirect:/login";
		}
		model.addAttribute("id", id);
		OuterEmpViewData data = employeeMasterService.outerEmpView(empid, id);
		model.addAttribute("data", data);
		model.addAttribute("Employee_ID_For_Profile", data.getId());
		model.addAttribute("empid", empid);
		model.addAttribute("selectionStatus", new SelectionStatusForOutEmp());
		EmployeeMaster employeeData = employeeRepository.findEmpById(id);
		model.addAttribute("userName", employeeData.getFirstName());
		if (outEmpStatus.equals("1")) {
			model.addAttribute("message", "Status successfully updated");
			outEmpStatus = "0";
		}
		log.info("Outer employee details succesfully collected");
		return "OuterEmpView";
	}

	@PostMapping("/updateOutEmpDetails/{empId}")
	public String saveSelectionStatus(@PathVariable("empId") String empId, Model model, @RequestParam("id") String id,
			@ModelAttribute("selectionStatus") SelectionStatusForOutEmp selectionStatus) throws Exception {
		if (empId == null || id == null) {
			log.error("Emp Id or Id is null");
			throw new Exception("Emp Id or Id is null");
		}
		if (!checkSession(session.getId(), id)) {
			return "redirect:/login";
		}
		model = employeeMasterService.updateOutEmpProfileStatus(model, empId, id, selectionStatus);
		model.addAttribute("id", id);
		model.addAttribute("empid", empId);
		log.info("Updated Outer Emp Details");
		EmployeeMaster employeeData = employeeRepository.findEmpById(id);
		model.addAttribute("userName", employeeData.getFirstName());

		model.addAttribute("message", "Hr Report Saved Successfully");
		EmployeeMaster e = employeeRepository.findById(Long.parseLong(id));
		outEmpStatus = "1";

		if (e.getEmployeeType().equalsIgnoreCase("HR") || e.getEmployeeType().equalsIgnoreCase("Admin"))
			return "redirect:/admin/outerView/details/" + empId + "?id=" + id;
		else if (e.getEmployeeType().equalsIgnoreCase("Sales"))
			return "redirect:/sales/outerView/details/" + empId + "?id=" + id;
		return null;
//		return "OuterEmpView";
	}

	@PostMapping("/updateOnboardingStatus/{empId}")
	public String saveOnboardingStatus(@PathVariable("empId") String empId, Model model, @RequestParam("id") String id,
			@ModelAttribute("selectionStatus") SelectionStatusForOutEmp selectionStatus) throws Exception {
		if (empId == null || id == null) {
			log.error("Emp Id or Id is null");
			throw new Exception("Emp Id or Id is null");
		}
		if (!checkSession(session.getId(), id)) {
			return "redirect:/login";
		}
		model = employeeMasterService.updateOnboardingStatus(model, empId, id, selectionStatus);
		model.addAttribute("id", id);
		model.addAttribute("empid", empId);
		log.info("Updated Outer Emp Status Details");
		EmployeeMaster employeeData = employeeRepository.findEmpById(id);
		model.addAttribute("userName", employeeData.getFirstName());

		model.addAttribute("message", " Resume Saved Successfully");
		EmployeeMaster e = employeeRepository.findById(Long.parseLong(id));
		outEmpStatus = "1";

		if (e.getEmployeeType().equalsIgnoreCase("HR") || e.getEmployeeType().equalsIgnoreCase("Admin"))
			return "redirect:/admin/outerView/details/" + empId + "?id=" + id;
		else if (e.getEmployeeType().equalsIgnoreCase("Sales"))
			return "redirect:/sales/outerView/details/" + empId + "?id=" + id;
		return null;
	}

	/**
	 * @author pavan
	 * @param Employee profile update
	 * @param model
	 * @return
	 */

	private String messageProfileViewInner = "0";
	private String messageProfileViewOuter = "0";

	@PostMapping("/update_employeedetails/{empId}")
	public String updateEmployeeDetails(@PathVariable("empId") String empId, @RequestParam("id") String id,
			@ModelAttribute("employee") ProfileView profileView,
//			@RequestParam("client") String[] client,
			@RequestParam(value = "projectName", required = false) String[] projectName,
			@RequestParam(value = "clientName", required = false) String[] clientId,
			@RequestParam(value = "clientCheckBox", required = false) String[] clientCheckBox,
			@RequestParam(value = "industry", required = false) String[] industry,
			@RequestParam(value = "salesManagerId", required = false) String[] salesManagerId,
			@RequestParam(value = "projectTimeFrom", required = false) String[] projectTimeFrom,
			@RequestParam(value = "projectTimeTo", required = false) String[] projectTimeTo,
			@RequestParam(value = "role", required = false) String[] role,
			@RequestParam(value = "numberOfPeople", required = false) Integer[] numberOfPeople,
			@RequestParam(value = "workPlace", required = false) String[] workPlace,
			@RequestParam(value = "projectDetail", required = false) String[] projectDetail,
			@RequestParam(value = "technicalDescription", required = false) String[] technicalDescription, Model model)
			throws Exception {
		if (!checkSession(session.getId(), id)) {
			return "redirect:/login";
		}
		ProfileView updated = employeeMasterService.updateEmployeeDetailsByHr(empId, id, profileView, projectName,
				clientId, clientCheckBox, industry, salesManagerId, projectTimeFrom, projectTimeTo, role,
				numberOfPeople, workPlace, projectDetail, technicalDescription, model);

		model.addAttribute("employee", updated);

		EmployeeMaster e = employeeRepository.findById(Long.parseLong(id));

		if (e.getEmployeeType().equalsIgnoreCase("HR") || e.getEmployeeType().equalsIgnoreCase("Admin")) {
			if (updated != null) {
				messageProfileViewInner = "1";
				log.info("Employee successfully updated.");
			} else {
				messageProfileViewInner = "2";
				log.error("Failed to update employee.");
			}
			return "redirect:/admin/details/" + empId + "?id=" + id;
		} else if (e.getEmployeeType().equalsIgnoreCase("Sales")) {
			if (updated != null) {
				messageProfileViewOuter = "1";
				log.info("Employee successfully updated.");
			} else {
				messageProfileViewOuter = "2";
				log.error("Failed to update employee.");
			}
			return "redirect:/sales/details/" + empId + "?id=" + id;
		}
		return null;
	}

	@PostMapping("/update_employeeById")
	public String updateEmployeeByEmpId(@RequestParam("id") String employeeId,
			@ModelAttribute("employee") EmployeeMaster employee, Model model,
			@RequestParam(value = "major", required = false) String[] major,
			@RequestParam(value = "degree", required = false) String[] degree,
			@RequestParam(value = "instituteName", required = false) String[] instituteName,
			@RequestParam(value = "yearOfPassing", required = false) String[] yearOfPassing,
			@RequestParam(value = "pastCompanyName", required = false) String[] pastCompanyName,
			@RequestParam(value = "pastDepartment", required = false) String[] pastDepartment,
			@RequestParam(value = "pastDesignation", required = false) String[] pastDesignation,
			@RequestParam(value = "pastDateOfJoining", required = false) String[] pastDateOfJoining,
			@RequestParam(value = "pastReleaseDate", required = false) String[] pastReleaseDate,
			@RequestParam(value = "projectName", required = false) String[] projectName,
			@RequestParam(value = "clientId", required = false) String[] clientId,
			@RequestParam(value = "industry", required = false) String[] industry,
			@RequestParam(value = "salesManagerId", required = false) int[] salesManagerId,
			@RequestParam(value = "projectTimeFrom", required = false) String[] projectTimeFrom,
			@RequestParam(value = "projectTimeTo", required = false) String[] projectTimeTo,
			@RequestParam(value = "role", required = false) String[] role,
			@RequestParam(value = "numberOfPeople", required = false) int[] numberOfPeople,
			@RequestParam(value = "workPlace", required = false) String[] workPlace,
			@RequestParam(value = "projectDetail", required = false) String[] projectDetail,
			@RequestParam(value = "technicalDescription", required = false) String[] technicalDescription,
			@RequestParam(value = "techType", required = false) String[] skillsType,
			@RequestParam(value = "techSkillName", required = false) String[] skillsName,
			@RequestParam(value = "techLevel", required = false) String[] skillsLevel,
			@RequestParam(value = "techExperience", required = false) String[] skillsExperience,
			@RequestParam(value = "techDegree", required = false) String[] skillsDegree) {
		System.out.println("update 3");
		if (!checkSession(session.getId(), employeeId)) {
			return "redirect:/login";
		}
		EmployeeMaster updated = employeeMasterService.updateEmployeeByHr(employee.getId(), employee, major, degree,
				instituteName, yearOfPassing, pastCompanyName, pastDepartment, pastDesignation, pastDateOfJoining,
				pastReleaseDate, projectName, clientId, industry, salesManagerId, projectTimeFrom, projectTimeTo, role,
				numberOfPeople, workPlace, projectDetail, technicalDescription, skillsType, skillsName, skillsLevel,
				skillsExperience, skillsDegree);
		List<ClientMaster> c = clientMasterService.getAllClients();
		model.addAttribute("employee", updated);

		if (updated != null) {
			model.addAttribute("employee", updated);
			model.addAttribute("successMessage", "Employee successfully updated.");
		} else {
			model.addAttribute("errorMessage", "Failed to update employee.");
		}
		model.addAttribute("id", employeeId);
		EmployeeMaster employeeData = employeeRepository.findEmpById(employeeId);
		model.addAttribute("userName", employeeData.getFirstName());

		model.addAttribute("c", c);
		return "ProfileUpdate";
	}

	@Autowired
	ResumeReportPdfService resumeReportPdf;

	@GetMapping("/details")
	public ResponseEntity<ByteArrayResource> employeeDetails() throws Exception {
		ByteArrayOutputStream pdfStream = resumeReportPdf.generatePdfReportWithTables("4");
		ByteArrayResource resource = new ByteArrayResource(pdfStream.toByteArray());
//		String contentType = MediaType.APPLICATION_PDF_VALUE;
//		String filename = "report.pdf";
//		HttpHeaders headers = new HttpHeaders();
//		headers.setContentType(MediaType.parseMediaType(contentType));
//		headers.setContentDispositionFormData("attachment", filename);
//		log.info("Completed report generation for outer employee");
		return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION, "attachment;filename=multi_table_report.pdf")
				.contentType(MediaType.APPLICATION_PDF).contentLength(pdfStream.size()).body(resource);
	}

	@GetMapping("/admin/update/{empid}")
	public String SearchForUpdateEmployeeProfile(@PathVariable("empid") String empid, Model model,
			@RequestParam("id") String id) {
		if (!checkSession(session.getId(), id)) {
			return "redirect:/login";
		}

		if (messageUpdateProfile.equals("1")) {
			model.addAttribute("successMessage", "Employee Details successfully updated");
		}
		messageUpdateProfile = "0";
		List<ClientMaster> c = clientMasterService.getAllClients();
		// List<EmployeeMaster> eligibleSalesManagers =
		// employeeRepository.findEligibleSalesManagers();
		SearchForUpdate e = employeeMasterService.searchForUpdate(empid);
		List<EmployeeMaster> salesEmp = employeeRepository.findEligibleSalesManagers();
		List<String> m = new ArrayList<String>();
		List<Integer> ids = new ArrayList<>();

		salesEmp.forEach(i -> {
			String firstName = i.getFirstName();
			String middleName = i.getMiddleName() != null ? i.getMiddleName() : "";
			String lastName = i.getLastName() != null ? i.getLastName() : "";
			System.out.println(firstName + " " + middleName + " " + lastName);
			m.add(firstName + " " + middleName + " " + lastName);
			ids.add(i.getId().intValue());
		});

		model.addAttribute("salesmanager", m);
		model.addAttribute("salesIds", ids);
		model.addAttribute("sales", salesEmp);
		model.addAttribute("listClientIds", c.stream().map(i -> i.getId()).collect(Collectors.toList()));
		model.addAttribute("listClient", c.stream().map(i -> i.getClientname()).collect(Collectors.toList()));

		EmployeeMaster employeeData = employeeRepository.findEmpById(id);
		model.addAttribute("userName", employeeData.getFirstName());

		model.addAttribute("employee", e);
		model.addAttribute("Employee_ID_For_Profile", e.getId());
		model.addAttribute("id", id);
		model.addAttribute("c", c);

		return "UpdateEmpProfil";
	}

	private String messageUpdateProfile = "0";

	private String messageEmployeePage = "0";

	@PostMapping("/update_employeeByHr")
	public String updateEmployeeProfile(@RequestParam("id") String id, @RequestParam("emp_id") String empid,
			@ModelAttribute("employee") SearchForUpdate searchForUpdate, Model model,
			@RequestParam("profilePic") MultipartFile profilePic,
			@RequestParam(value = "major", required = false) String[] major,
			@RequestParam(value = "degree", required = false) String[] degree,
			@RequestParam(value = "nameOfInstitute", required = false) String[] instituteName,
			@RequestParam(value = "yearOfPassing", required = false) String[] yearOfPassing,
			@RequestParam(value = "pastCompanyName", required = false) String[] pastCompanyName,
			@RequestParam(value = "pastDepartment", required = false) String[] pastDepartment,
			@RequestParam(value = "pastDesignation", required = false) String[] pastDesignation,
			@RequestParam(value = "pastDateOfJoining", required = false) String[] pastDateOfJoining,
			@RequestParam(value = "pastReleaseDate", required = false) String[] pastReleaseDate,
			@RequestParam(value = "languageType", required = false) String[] languageType,
			@RequestParam(value = "speaking", required = false) String[] speaking,
			@RequestParam(value = "reading", required = false) String[] reading,
			@RequestParam(value = "writing", required = false) String[] writing,
			@RequestParam(value = "certification", required = false) String[] certification,
			@RequestParam(value = "languageYearOfPassing", required = false) String[] languageYearOfPassing,
			@RequestParam(value = "skillType", required = false) String[] skillType,
			@RequestParam(value = "skillName", required = false) String[] skillName,
			@RequestParam(value = "skillLevel", required = false) String[] skillLevel,
			@RequestParam(value = "experience", required = false) String[] experience,
			@RequestParam(value = "degreeCert", required = false) String[] degreeCert,
			@RequestParam(value = "techYearOfPassing", required = false) String[] techYearOfPassing,
			@RequestParam(value = "projectName", required = false) String[] projectName,
			@RequestParam(value = "clientId", required = false) String[] clientId,
			@RequestParam(value = "clientCheckBox", required = false) String[] clientCheckBox,
			@RequestParam(value = "industry", required = false) String[] industry,
			@RequestParam(value = "salesManagerId", required = false) String[] salesManagerId,
			@RequestParam(value = "projectTimeFrom", required = false) String[] projectTimeFrom,
			@RequestParam(value = "projectTimeTo", required = false) String[] projectTimeTo,
			@RequestParam(value = "role", required = false) String[] role,
			@RequestParam(value = "numberOfPeople", required = false) String[] numberOfPeople,
			@RequestParam(value = "workPlace", required = false) String[] workPlace,
			@RequestParam(value = "projectDetail", required = false) String[] projectDetail,
			@RequestParam(value = "technicalDescription", required = false) String[] technicalDescription) {
		System.out.println("update 2");
		if (!checkSession(session.getId(), id)) {
			return "redirect:/login";
		}

		SearchForUpdate updated = employeeMasterService.updateEmpProfileByHr(empid, searchForUpdate, profilePic, major,
				degree, instituteName, yearOfPassing, pastCompanyName, pastDepartment, pastDesignation,
				pastDateOfJoining, pastReleaseDate, languageType, speaking, reading, writing, certification,
				languageYearOfPassing, skillType, skillName, skillLevel, experience, degreeCert, techYearOfPassing,
				projectName, clientId, clientCheckBox, industry, salesManagerId, projectTimeFrom, projectTimeTo, role,
				numberOfPeople, workPlace, projectDetail, technicalDescription);
		messageUpdateProfile = "1";
		return "redirect:/admin/update/" + empid + "?id=" + id;

	}

	@Autowired
	MergedEmpRepository mergedEmpRepository;

	@GetMapping("/mergedHistory")
	public String mergeHistory(Model model, @RequestParam("id") String id) {
		if (!checkSession(session.getId(), id)) {
			return "redirect:/login";
		}
		List<MergedEmpHistory> mergedEmpHistory = mergedEmpRepository.getMergedEmpById();
		List<EmployeeMaster> empList = employeeRepository.getHrAdminById();

		List<MergedEmpDataForView> mergedEmpView = new ArrayList<>();

		mergedEmpHistory.forEach(i -> {
			MergedEmpDataForView mergedEmpList = new MergedEmpDataForView();

			String middleName = i.getCandidate().getMiddleName() != null && !i.getCandidate().getMiddleName().isEmpty()
					? " " + i.getCandidate().getMiddleName()
					: "";

			String lastName = i.getCandidate().getLastName() != null && !i.getCandidate().getLastName().isEmpty()
					? " " + i.getCandidate().getLastName()
					: "";

			mergedEmpList.setCandidateName(i.getCandidate().getFirstName() + middleName + lastName);

			String middleNameMergedBy = i.getMergedBy().getMiddleName() != null
					&& !i.getMergedBy().getMiddleName().isEmpty() ? " " + i.getMergedBy().getMiddleName() : "";

			String lastNameMergedBy = i.getMergedBy().getLastName() != null && !i.getMergedBy().getLastName().isEmpty()
					? " " + i.getMergedBy().getLastName()
					: "";

			mergedEmpList.setCandidateId(i.getCandidate().getEmp_id());
			mergedEmpList.setMergedByEmpId(i.getMergedBy().getEmp_id());
			mergedEmpList.setMergedByEmpName(i.getMergedBy().getFirstName() + middleNameMergedBy + lastNameMergedBy);
			mergedEmpList.setMergedDate(i.getMergedDate().toString());

			mergedEmpView.add(mergedEmpList);
		});

		Gson gson = new Gson();
		String mergedList = gson.toJson(mergedEmpView);
		// replacing " "Space with "\\s"
		var x = mergedList.toString().replace(" ", "\\\\s");
		model.addAttribute("dataJson", x);
		model.addAttribute("employees", mergedEmpHistory);
		model.addAttribute("empList", empList);
		model.addAttribute("id", id);
		return "MergedHistory";
	}

	// Add[s]gayatri for export
	@Autowired
	private SearchExcelExportService searchExcelExportServiceImpl;

	@GetMapping("/exportExcel")
	@ResponseBody
	public ResponseEntity<byte[]> exportExcelData(@RequestParam(name = "format", defaultValue = "xlsx") String format)
			throws Exception {

		byte[] reportBytes;
		String contentType;
		String filename;

		// Generate the report based on the selected format
		log.info("Started Excel report generation for all employees");

		if ("xlsx".equals(format)) {
			// Generate Excel report for all employees
			reportBytes = searchExcelExportServiceImpl.generateAllExcelData();
			contentType = MediaType.APPLICATION_OCTET_STREAM_VALUE;
			filename = "All_Employees_Report.xlsx";
		} else {
			// Handle other formats or provide a default behavior
			throw new UnsupportedOperationException("Unsupported format: " + format);
		}

		HttpHeaders headers = new HttpHeaders();
		headers.setContentType(MediaType.parseMediaType(contentType));
		headers.setContentDispositionFormData("attachment", filename);
		log.info("Completed report generation for all employees");
		return new ResponseEntity<>(reportBytes, headers, HttpStatus.OK);
	}

	@GetMapping("/exportOuterExcel")
	@ResponseBody
	public ResponseEntity<byte[]> exportOuterExcelData(
			@RequestParam(name = "format", defaultValue = "xlsx") String format) throws Exception {

		byte[] reportBytes;
		String contentType;
		String filename;

		// Generate the report based on the selected format
		log.info("Started Excel report generation for all Outer employees");

		if ("xlsx".equals(format)) {
			// Generate Excel report for all employees
			reportBytes = searchExcelExportServiceImpl.generateAllOuterExcelData();
			contentType = MediaType.APPLICATION_OCTET_STREAM_VALUE;
			filename = "All_Outer_Employees_Report.xlsx";
		} else {
			// Handle other formats or provide a default behavior
			throw new UnsupportedOperationException("Unsupported format: " + format);
		}

		HttpHeaders headers = new HttpHeaders();
		headers.setContentType(MediaType.parseMediaType(contentType));
		headers.setContentDispositionFormData("attachment", filename);
		log.info("Completed report generation for all Outer employees");
		return new ResponseEntity<>(reportBytes, headers, HttpStatus.OK);
	}
	// Add[E}gayatri for export

	@PostMapping("/importExcel")
	public String importExcel(@RequestParam("excel") MultipartFile excel, @RequestParam("id") String id)
			throws IOException, ParseException {
		if (excel != null)
			employeeMasterService.employeeExcelUpdate(excel, id);
		return "redirect:/hRSearch?id=" + id;

	}

}
