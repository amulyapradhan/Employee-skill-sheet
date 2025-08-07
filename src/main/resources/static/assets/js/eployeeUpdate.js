async function validateOnLoad(){
	const eventObject = { key: "", keyCode: 9 };
	await validateInput(eventObject, 'firstName', 'error-message1');
	await validateInput(eventObject, 'middleName', 'error-message2');
	await validateInput(eventObject, 'lastName', 'error-message3');
	await validateInput(eventObject, 'nameFurgana', 'error-message4');
	await validateInput(eventObject, 'emailId', 'error-message5');
	await validateInput(eventObject, 'dateOfBirth', 'error-message6');
	await validateInput(eventObject, 'mobileNo', 'error-message7');
	await validateInput(eventObject, 'nationality', 'error-message8');
	await validateInput(eventObject, 'employeeType-select', 'error-message9');
	await validateInput(eventObject, 'employeeRole-select', 'error-message10');
	await validateInput(eventObject, 'visaExpiry', 'error-message11');
	await validateInput(eventObject, 'city', 'error-message12');
	await validateInput(eventObject, 'state', 'error-message13');
	await validateInput(eventObject, 'postal', 'error-message14');
	await validateInput(eventObject, 'nearestStn', 'error-message15');
	await validateInput(eventObject, 'country', 'error-message16');
	await validateInput(eventObject, 'visa-type', 'error-message-visa');
	await validateInput(eventObject, 'panCardNo', 'error-messagePan')
}

function validateOnClick() {

	var enableButton = 1;

	console.log('entered the method for validation')
	var projectName = document.getElementById("prjName");
	var workLocation = document.getElementById("workPlace")
	var projectStartTime = document.getElementById("prjStartTime")
	var projectEndTime = document.getElementById("prjEndTime")

	var projectNameValue = projectName.value;
	var workLocationValue = workLocation.value;
	var projectStartTimeValue = projectStartTime.value;
	var projectEndTimeValue = projectEndTime.value;

	console.log("prj name : ", projectNameValue);

	if (projectNameValue != null && projectNameValue != undefined && projectNameValue != '') {

		if (workLocationValue == null || workLocationValue == undefined || workLocationValue == '') {
			workLocation.classList.add("error-fields");
			enableButton = 0

		}
		if (projectStartTimeValue == null || projectStartTimeValue == undefined || projectStartTimeValue == '') {
			projectStartTime.classList.add("error-fields");
			enableButton = 0
		}
		if (projectEndTimeValue == null || projectEndTimeValue == undefined || projectEndTimeValue == '') {
			projectEndTime.classList.add("error-fields");
			enableButton = 0
		}

	}
	if (enableButton == 0) {
		return false;
	}

	// You can use the 'fieldValue' variable as needed in your code
	// For instance, you could display it on the webpage or perform further operations with it
	// Example: document.getElementById("output").innerText = fieldValue;

}


const z = Array.from(document.getElementsByClassName("hasOthersCheckbox"))
z.forEach(y =>
	y.addEventListener("click", function handleClick(event) {
		if (event.target.checked) {
			const select = event.currentTarget.previousElementSibling;
			console.log("SELECt " + select)
			const inputField = document.createElement('input');
			inputField.setAttribute('type', 'text');
			inputField.setAttribute('style', 'width: 190px; height: 30px;display: flex;');
			inputField.setAttribute('class', 'branch-select');
			inputField.setAttribute('id', 'client');
			inputField.setAttribute('placeholder', 'Enter Client Name');
			inputField.setAttribute('name', select.getAttribute("name"));
			select.replaceWith(inputField)
		} else {
			let clients1 = document.getElementById('client-list').value.split(/[,[\]]+/);
			let clients = clients1.filter(item => item.trim() !== '');
			var clientsids1 = document.getElementById('client-ids').value.split(/[,[\]]+/);
			var clientsids = clientsids1.filter(item => item.trim() !== '');
			const inputField = event.currentTarget.previousElementSibling;
			const select = document.createElement('select');
			select.setAttribute('type', 'select');
			select.setAttribute('style', 'width: 190px; height: 30px;display: flex;');
			select.setAttribute('class', 'branch-select');
			select.setAttribute('id', 'client');

			select.setAttribute('placeholder', 'Enter Client Name');
			select.setAttribute('name', inputField.getAttribute("name"));
			var option1 = document.createElement("option");
			option1.value = "";
			option1.text = "Select Client";
			select.appendChild(option1);
			for (var i = 0; i < clients.length; i++) {
				var option = document.createElement("option");
				option.value = clientsids[i].trim();
				option.text = clients[i];
				select.appendChild(option);
			}
			inputField.replaceWith(select)

		}
	}
	)
)


const form = document.getElementById("myForm");
let x = 1

$("#btn-addEducationRowforUpdate").click(function() {

	const deleter = document.createElement("button");
	deleter.classList.add("btn")
	deleter.classList.add("btn-danger")
	deleter.classList.add("btn-prjExpdelete")
	deleter.classList.add("btn-list-delete")
	deleter.innerHTML = "<i class='bi bi-trash-fill'></i>"
	deleter.style = "border: double;float: right;"


	if (document.getElementById("btn-clearEdu") != null)
		document.getElementById("btn-clearEdu").replaceWith(deleter);
	var newRowContent = `<tr><td style="width: 30px;"><label for="bulletLabe2" class="col-form-label"
														style="font-size: 15px; color: #062d73; text-align: center; width: 30px;"> </label></td><td><div class="row mb-4 "><p class="row-p"><label for="" class="col-sm-3 col-form-label">Name of Institute</label></p><p class="row-p"><input type="text" maxlength="50" id="instituteNameForEdu-${x}"+ name="nameOfInstitute" class="nameofInstituteData" onkeydown="validateInput(event, 'nameofInstituteData' , 'error-message24')" onchange="validateInput(event, 'nameofInstituteData' , 'error-message24')"  maxlength="50" /></p></div></td>`;
	newRowContent += `<td><div class="row mb-3"><p class="row-p"><label for="postal" class="col-sm-3 col-form-label">Degree</label></p><p class="row-p"><input maxlength="40" type="text" id="degreeForEdu-${x}" name="degree" class="degreeData" maxlength="15" onkeydown="validateInput(event, 'degreeData' , 'error-message23')" onchange="validateInput(event, 'degreeData' , 'error-message23')" /></p></div></td><td><div class="row mb-3"><p class="row-p"><label for="postal" class="col-sm-3 col-form-label">Major</label></p><p class="row-p"><input type="text" maxlength="30" id="majorForEdu-${x}" name="major" class="majorData" maxlength="50" onkeydown="validateInput(event, 'majorData' , 'error-message22')" onchange="validateInput(event, 'majorData' , 'error-message22')" /></p></div></td><td><div class="row mb-3"><p class="row-p"><label for="postal" class="col-sm-3 col-form-label">Year of passing</label></p><p class="row-p" style="display: flex;" ><input readonly="readonly" type="text" style="width: 170px;" id="yearOfPassingForEdu-${x}" placeholder="yyyy/mm/dd" name="yearOfPassing"  class="dobField datedata" onkeydown="validateInput(event, 'datedata' , 'error-message21')"  style="width: 170px"/><input type="date" class="datef" onchange="datevald(event)"
																id="" style="width: 22px; border: none" /></p></div></td><td><div><button type="button" class="btn btn-secondary btn-list" style="background-color: #808080; display: flex; border: double; float: right;" id="btn-clearEdu" onclick="clearEdu(${x})"><i class="bi bi-eraser-fill"></i></button></div></td></tr>`;
	//$(".updateEducationTable tbody").append(newRowContent);
	x++
	let existingTbody = document.querySelector('.updateEducationTable tbody');
	existingTbody.insertAdjacentHTML('beforebegin', newRowContent);
	let y = 1
	$("#updateEducationTable tbody tr").each(function(index) {
		if (index != 0) {
			$(this).find("label[for='bulletLabe2']").text(y + '.');
			y++
		}
	});

	initializeDatepickersForNewRow()

});

$(".updateEducationTable").on("click", ".btn-prjExpdelete", function() {
	var deletedRow = $(this).closest("tbody");
	var index = deletedRow.index();
	console.log(index)
	// Check if the current row is even (contains "projectName")

	deletedRow.remove();
	let y = 1
	// Update the row numbers for all remaining rows
	$(".updateEducationTable tbody tr").each(function(index) {
		if (index != 0) {
			$(this).find("label[for='bulletLabe2']").text(y + '.');
			y++;
		}
	});
	const eventObject = { key: "", keyCode: 9 };
	validateInput(eventObject, 'nameofInstituteData', 'error-message24')
	validateInput(eventObject, 'degreeData', 'error-message23');
	validateInput(eventObject, 'majorData', 'error-message22');
});

$("#btn-addPastEmplyerRowforUpdate").click(function() {

	const deleter = document.createElement("button");
	deleter.classList.add("btn")
	deleter.classList.add("btn-danger")
	deleter.classList.add("btn-prjExpdelete")
	deleter.classList.add("btn-list-delete")
	deleter.innerHTML = "<i class='bi bi-trash-fill'></i>"
	if (document.getElementById("btn-clearPastEmployment") != null)
		document.getElementById("btn-clearPastEmployment").replaceWith(deleter);

	var newRowContent = `<tr><td style="width: 30px;"><label for="bulletLabel5" class="col-form-label"
														style="font-size: 15px; color: #062d73; text-align: center; width: 30px;"> </label></td><td> <div class="row mb-4 "> <p class="row-p"><label for="" class="col-sm-3 col-form-label">Company Name</label> </p> <p class="row-p"><input type="text" id="companyName-${x}" name="pastCompanyName" maxlength="50" class="companyNameData" onkeydown="validateInput(event, 'companyNameData' , 'error-message31')"  /> </p> </div> </td><td><div class="row mb-3 "> <p class="row-p"><label for="" class="col-sm-3 col-form-label">Department</label></p> <p class="row-p"><input type="text" id="companyDept-${x}"  maxlength="20" name="pastDepartment" class="companyDeptData" onkeydown="validateInput(event, 'companyDeptData' , 'error-message32')" /> </p> </div> </td>`;
	newRowContent += ` <td> <div class="row mb-3"> <p class="row-p"><label for="postal" class="col-sm-3 col-form-label">Designation</label></p> <p class="row-p"><input type="text" id="companyDesignation-${x}" name="pastDesignation"  maxlength="25" class="companyDesignationData" onkeydown="validateInput(event, 'companyDesignationData' , 'error-message33')" /> </p> </div> </td> <td> <div class="row mb-3"> <p class="row-p"><label for="pastDateOfJoining" class="col-sm-3 col-form-label">Date of Joining</label></p> <p class="row-p" style="display: flex;" ><input readonly="readonly" id="pastDateOfJoining-${x}" class="pastDoj" type="text" name="pastDateOfJoining" placeholder="yyyy/mm/dd"    onchange="validateDates()" style="width: 170px"/> <input type="date" class="datef" onchange="datevald(event)"
																id="" style="width: 22px; border: none" /></p> </div> </td> <td> <div class="row mb-3"> <p class="row-p"><label for="pastReleaseDate" class="col-sm-3 col-form-label">Release Date</label></p> <p class="row-p" style="display: flex;" ><input readonly="readonly" id="pastReleaseDate-${x}" class="pastRel" type="text"  placeholder="yyyy/mm/dd"  name="pastReleaseDate"  onchange="validateDates()" style="width: 170px"/><input  type="date" class="datef" onchange="datevald(event)"
																id="" style="width: 22px; border: none" /> </p> </div> </td><td><div><button type="button" class="btn btn-secondary btn-list" style="background-color: #808080; border: double; float: right;display: flex; " id="btn-clearPastEmployment" onclick="clearPastEmployment(${x});updateTotalExperience();"><i class="bi bi-eraser-fill"></i></button></div></td></tr>`;
	//$(".pastEmployerTableforUpdate tbody").append(newRowContent);
	x++
	let existingTbody = document.querySelector('.pastEmployerTableforUpdate tbody');
	existingTbody.insertAdjacentHTML('beforebegin', newRowContent);
	let c = 1
	$("#pastEmployerTableforUpdate tbody tr").each(function(index) {
		if (index != 0) {
			$(this).find("label[for='bulletLabel5']").text(c + '.');
			c++
		}
	});
	initializeDatepickersForNewRow()

});

// js for project details.
$(".pastEmployerTableforUpdate").on("click", ".btn-prjExpdelete", function() {
	var deletedRow = $(this).closest("tbody");
	var index = deletedRow.index();
	console.log(index)
	// Check if the current row is even (contains "projectName")

	deletedRow.remove();
	let c = 1
	// Update the row numbers for all remaining rows
	$(".pastEmployerTableforUpdate tbody tr").each(function(index) {
		if (index != 0) {
			$(this).find("label[for='bulletLabel5']").text(c + ".");
			c++
		}
	});
	updateTotalExperience();
});


$("#btn-addLanguageSkillsRowforUpdate").click(function() {

	const deleter = document.createElement("button");
	deleter.classList.add("btn")
	deleter.classList.add("btn-danger")
	deleter.classList.add("btn-prjExpdelete")
	deleter.classList.add("btn-list-delete")
	deleter.innerHTML = "<i class='bi bi-trash-fill'></i>"

	if (document.getElementById("btn-clearLanguage") != null)
		document.getElementById("btn-clearLanguage").replaceWith(deleter);
	var newRowContent = `<tr><td style="width: 30px;"><label for="bulletLabel3" class="col-form-label"
														style="font-size: 15px; color: #062d73; text-align: center; width: 30px;"> </label></td><td><div class="row mb-3 "><p class="row-p"><label for="" class="col-sm-3 col-form-label">Language</label></p><p class="row-p"><input type="text" id="languageName-${x}" name="languageType" maxlength="30" class="languageDate" onkeydown="validateInput(event, 'languageDate' , 'error-message25')" /></p></div></td><td><div class="row mb-3"><p class="row-p"><label for="" class="col-sm-3 col-form-label">Speaking</label></p><p class="row-p"><select id="speaking-${x}" name="speaking" ><option value =0>Select Speaking skills</option><option value=0>NA</option><option value=1>Beginner</option><option value=2>Intermediate</option><option value=3>Advanced</option></select></p></div></td><td><div class="row mb-3"><p class="row-p"><label for="postal" class="col-sm-3 col-form-label" >Reading</label></p><p class="row-p"><select id="reading-${x}" name="reading" ><option value =0>Select Reading skills</option><option value=0>NA</option><option value=1>Beginner</option><option value=2>Intermediate</option><option value=3>Advanced</option></select></p></div></td><td><div class="row mb-3"><p class="row-p"><label for="postal" class="col-sm-3 col-form-label">Writing</label></p><p class="row-p"><select id="writing-${x}" name="writing" ><option value =0>Select writing skills</option><option value=0>NA</option><option value=1>Beginner</option><option value=2>Intermediate</option><option value=3>Advanced</option></select></p></div></td><td><div class="row mb-3"><p class="row-p"><label for="postal" class="col-sm-3 col-form-label">Degree/Certification</label></p><p class="row-p"><input type="text" id="drgreeCert-${x}" name="certification" maxlength="15" class="degreeCertData" onkeydown="validateInput(event, 'degreeCertData' , 'error-message26')" /></p></div></td><td><div class="row mb-3"><p class="row-p"><label for="postal" class="col-sm-3 col-form-label">Year Of Passing</label></p><p class="row-p"  style="display: flex;" ><input readonly="readonly" type="text" id="languageYOP-${x}" name="languageYearOfPassing" placeholder="yyyy/mm/dd" class="datedataforLanguage"   style="width: 170px; height=32px;"  onkeydown="validateInput(event, 'datedataforLanguage' , 'error-message27')" style="width: 170px"/><input type="date" class="datef" onchange="datevald(event)"
																id="" style="width: 22px; border: none" /></p></div></td><td><div><button type="button" class="btn btn-secondary btn-list" style="background-color: #808080; border: double; float: right;display: flex;" id="btn-clearLanguage" onclick="clearLanguage(${x})"> <i class="bi bi-eraser-fill"></i></button></div></td></tr>`;
	//$(".languageSkillsTableforUpdate tbody").append(newRowContent);
	x++
	let existingTbody = document.querySelector('.languageSkillsTableforUpdate tbody');
	existingTbody.insertAdjacentHTML('beforebegin', newRowContent);
	let c = 1
	$("#languageSkillsTableforUpdate tbody tr").each(function(index) {
		if (index != 0) {
			$(this).find("label[for='bulletLabel3']").text(c + '.');
			c++
		}
	});
	initializeDatepickersForNewRow()
});

$(".languageSkillsTableforUpdate").on("click", ".btn-prjExpdelete", function() {
	var deletedRow = $(this).closest("tbody");
	var index = deletedRow.index();
	console.log(index)
	// Check if the current row is even (contains "projectName")

	deletedRow.remove();
	let c = 1
	// Update the row numbers for all remaining rows
	$(".languageSkillsTableforUpdate tbody tr").each(function(index) {
		if (index != 0) {
			$(this).find("label[for='bulletLabel3']").text(c + ".");
			c++
		}
	});
});

$("#btn-addTechnicalSkillsRowforUpdate").click(function() {
	const deleter = document.createElement("button");
	deleter.classList.add("btn")
	deleter.classList.add("btn-danger")
	deleter.classList.add("btn-prjExpdelete")
	deleter.classList.add("btn-list-delete")
	deleter.innerHTML = "<i class='bi bi-trash-fill'></i>"

	if (document.getElementById("btn-clearTechenicalSkill") != null)
		document.getElementById("btn-clearTechenicalSkill").replaceWith(deleter);

	var newRowContent = `<tr><td style="width: 30px;"><label for="bulletLabel4" class="col-form-label"
														style="font-size: 15px; color: #062d73; text-align: center; width: 30px;"> </label></td><td><div class="row mb-3 "><p class="row-p"><label for="" class="col-sm-3 col-form-label">Type</label></p><p class="row-p"><select style="height: 30px; width: 197px;" id="techanicalType-${x}" name="skillType" ><option value="">Select Technical Type</option> <option value="Programming Language">Programming Language</option> <option value="Operating System">Operating System</option> <option value="Framework">Framework</option> <option value="Server">Server</option> <option value="Database">Database</option> <option value="Web Services">Web Services</option> <option value="IDE">IDE</option> <option value="Management Tools">Management Tools</option> <option value="Designing Tools">Designing Tools</option> <option value="Others">Others</option> /></p></div></td><td><div class="row mb-3"><p class="row-p"><label for="postal" class="col-sm-3 col-form-label">Skill Name</label></p><p class="row-p"><input type="text" name="skillName" id="skillName-${x}" maxlength="12" class="skillNameData" onkeydown="validateInput(event, 'skillNameData' , 'error-message28')" onchange="validateInput(event, 'skillNameData' , 'error-message28')" /></p></div></td><td><div class="row mb-3"><p class="row-p"><label for="" class="col-sm-3 col-form-label">Level</label></p><p class="row-p"><select name="skillLevel" id="techLevel-${x}" style="width: 198px; height: 30px;"><option value="">Select level</option>
															<option value="0">No Work Exp</option>
															<option value="1">Begineer</option>
															<option value="2">Intermediate</option>
															<option value="3">Advanced</option></select></p></div></td><td><div class="row mb-3"><p class="row-p"><label for="" class="col-sm-3 col-form-label">Experience</label></p><p class="row-p"><input name="experience" maxlength="15" id="techExp-${x}" type="text" class="techExpData" onkeydown="validateInput(event, 'techExpData' , 'error-message29')"  /></p></div></td><td><div class="row mb-3"><p class="row-p"><label for="postal" class="col-sm-3 col-form-label">Degree/Certification</label></p><p class="row-p"><input type="text" name="degreeCert" id="techDegree/cert-${x}" class="Degree/CertFortechData" onkeydown="validateInput(event, 'Degree/CertFortechData' , 'error-message30')" /></p></div></td>         <td><div class="row mb-3"><p class="row-p"><label for="postal" class="col-sm-3 col-form-label">Year of passing</label></p><p class="row-p" style="display: flex;" ><input readonly="readonly" type="text" name="techYearOfPassing" id="techYearOfPassing-${x}" placeholder="yyyy/mm/dd" class="datedataforTechSkill"   style="width: 170px; height=32px;"  onkeydown="validateInput(event, 'datedataforTechSkill' , 'error-message101')" style="width: 170px"/><input type="date" class="datef" onchange="datevald(event)"
																id="" style="width: 22px; border: none" /></p></div></td>      <td><div><button type="button" class="btn btn-secondary btn-list" style="background-color: #808080; border: double; float: right;display: flex;" id="btn-clearTechenicalSkill" onclick="clearTechenicalSkill(${x})"><i class="bi bi-eraser-fill"></i></button></div></td></tr>`;
	//$(".technicalSkillsTableforUpdate tbody").append(newRowContent);
	x++
	let existingTbody = document.querySelector('.technicalSkillsTableforUpdate tbody');
	existingTbody.insertAdjacentHTML('beforebegin', newRowContent);

	let c = 1
	$("#technicalSkillsTableforUpdate tbody tr").each(function(index) {
		if (index != 0) {
			$(this).find("label[for='bulletLabel4']").text(c + '.');
			c++
		}
	});
	initializeDatepickersForNewRow()
});

$(".technicalSkillsTableforUpdate").on("click", ".btn-prjExpdelete", function() {
	var deletedRow = $(this).closest("tbody");
	var index = deletedRow.index();
	console.log(index)
	// Check if the current row is even (contains "projectName")

	deletedRow.remove();
	let c = 1
	// Update the row numbers for all remaining rows
	$(".technicalSkillsTableforUpdate tbody tr").each(function(index) {
		if (index != 0) {
			$(this).find("label[for='bulletLabel4']").text(c + '.');
			c++
		}
	});
});



$("#btn-addProjectWorkExpRowUpdate").click(function() {
	let clients1 = document.getElementById('client-list').value.split(/[,[\]]+/);
	let clients = clients1.filter(item => item.trim() !== '');
	console.log(clients)
	var salesManagers1 = document.getElementById('salesmanager-list').value.split(/[,[\]]+/);
	var salesManagers = salesManagers1.filter(item => item.trim() !== '');
	console.log(salesManagers)
	var salesManagersids1 = document.getElementById('sales-ids').value.split(/[,[\]]+/);
	var salesManagersids = salesManagersids1.filter(item => item.trim() !== '');
	console.log(salesManagersids)
	var clientsids1 = document.getElementById('client-ids').value.split(/[,[\]]+/);
	var clientsids = clientsids1.filter(item => item.trim() !== '');
	console.log(clientsids)

	const deleter = document.createElement("button");
	deleter.classList.add("btn")
	deleter.classList.add("btn-danger")
	deleter.classList.add("btn-prjExpdelete")
	deleter.classList.add("btn-list-delete")
	deleter.innerHTML = "<i class='bi bi-trash-fill'></i>"
	if (document.getElementById("btn-clear1") != null)
		document.getElementById("btn-clear1").replaceWith(deleter);

	var newRowContent = `<tr class="projectExpRow"><td
												style="width: 30px;">
													<label for="bulletLabel" class="col-form-label"
														style="font-size: 15px; color: #062d73; text-align: center; width: 30px;"> </label>
												</td><td valign="top" ><div class="row mb-3 "><p class="row-p" ><label for="projectName" class="col-sm-3 col-form-label"> Project Name </label></p><p class="row-p" > <input type="text" maxlength="50" id="projectName-${x}" name="projectName"   class="projectNameData" onkeydown="validateInput(event, 'projectNameData' , 'error-message34')" ></p></div></td><td valign="top" ><div class="row mb-3"><p class="row-p"><label for="clientName"class="col-sm-3 col-form-label">Client Name</label></p><p class="row-p" id="replaceElement" ><select style="width: 190px; height: 30px; display: flex;" id="client-${x}" name="clientId" class = "branch-select replaceElement check-${x}">`
	newRowContent += `<option value = "" >Select Client</option>`
	for (let i = 0; i < clients.length; i++) {
		console.log(clients[i])
		newRowContent += `<option value = ${clientsids[i]} > ${clients[i]} </option>`
	}
	/*newRowContent += `<option value = "" >Others</option>`*/
	newRowContent += `</select><input type="checkbox" class="hasOthersCheckbox" id="hasOthersCheckbox" > <input type="hidden" class = "clientCheckBoxName" id="" name="clientCheckBox" value = "0"> <label for="hasOthersCheckbox">Has Others</label> </p></div></td><td valign="top" ><div class="row mb-3"><label for="domain"class="col-sm-3 col-form-label">Industry/Domain</label><p class="row-p"><input type="text" maxlength="30" name ="industry" id="industry-${x}" class="check-${x} IndustryData" onkeydown="validateInput(event, 'IndustryData' , 'error-message35')" /></p></div></td>`;
	newRowContent += `<td valign="top" ><div class="row mb-3"><p class="row-p"><label for="salesManager"class="col-sm-3 col-form-label">Sales Manager</label></p><p class="row-p"><select name="salesManagerId" id="select-selectSalesManager-${x}"class="selectField check-${x}" ><option value="">Select Sales Manager</option>`
	for (let i = 0; i < salesManagers.length; i++) {
		console.log(salesManagers[i])
		newRowContent += `<option value = ${salesManagersids[i]} > ${salesManagers[i]} </option>`
	}
	newRowContent += `<option value = "" >Others</option>`
	newRowContent += `</select></p></div></td><td valign="top" ><div class="" ><p class="row-p"><label for="timePeriod"class="col-sm-3 col-form-label">Time Period <span style="color: red;">*</span></label></p><p class="row-p" style="display: flex;" ><input readonly="readonly" type="text" placeholder = "yyyy/mm/dd" class="dobField timePeriodFrom startDate check-${x}" id="projectTimeFrom-${x}" name="projectTimeFrom" onchange="validateProjectDates(1)"  /><input type="date" class="datef" onchange="datevald(event)"
																id="" style="width: 22px; border: none" />~</p><p class="row-p" style="display: flex;" ><input readonly="readonly" type="text" placeholder="yyyy/mm/dd" class="dobField endDate timePeriodTo check-${x} " id="projectTimeTo-${x}" name="projectTimeTo" onchange="validateProjectDates(1)" /><input type="date" class="datef" onchange="datevald(event)"
																id="" style="width: 22px; border: none" /></p></div></td><td valign="top" ><div>
													<button type="button"
														class="btn btn-secondary btn-list"
														style="background-color: #808080; border: double; float: right;"
														id="btn-clear1" onclick="clearIndi(${x})"><i class="bi bi-eraser-fill"></i></button>
												</div></td></tr>`
	newRowContent += `<tr><td style="width: 30px;"></td><td valign="top" ><div class="row mb-3 "><p class="row-p" ><label for="projectRole"class="col-sm-3 col-form-label">Role</label></p><p class="row-p" ><input type="text" id="role-${x}" name="role" maxlength="30" class ="check-${x} projectRoleData" onkeydown="validateInput(event, 'projectRoleData' , 'error-message36')" ></p></div></td><td valign="top" ><div class="row mb-3"><p class="row-p"><label for="noOfPeople"class="col-sm-3 col-form-label">No. of People</label></p><p class="row-p"><input maxlength="6" type="text" id="noOfPeople-${x}" name="numberOfPeople" class="check-${x} noOfPeopleData" onkeydown="validateInput(event, 'noOfPeopleData' , 'error-message37')" ></p></div></td><td valign="top" ><div class="row mb-3"><p class="row-p"><label for="workPlace"class="col-sm-3 col-form-label">Work Place <span style="color: red;">*</span></label></p><p class="row-p"><select id="workplace-${x}" name="workPlace" class="check-${x} workPlaceData selectField"onclick="validateInput(event, 'workPlaceData' , 'error-message38')" ><option value="">Select Work Location</option><option value="India">India</option><option value="Japan">Japan</option></select></p></div></td><td valign="top" ><div class="row mb-3"><p class="row-p" ><label for="projectDetails"class="col-sm-3 col-form-label">Project Details</label></p><p class="row-p"><textarea id="prjDescription-${x}" rows="2" cols="" class="check-${x}" style="height: 60px;width: 300px;" maxlength="200" name="projectDetail" ></textarea></p></div></td><td><div class="row mb-3"><p class="row-p" ><label for="technicalDescri"class="col-sm-3 col-form-label ">TechnicalDescription</label></p><p class="row-p"><textarea id="techDesc-${x}" name="technicalDescription" rows="4" cols="50" class="check-${x}"style="height: 60px;width: 300px;" maxlength="200" ></textarea></p></div></td></tr>`
	x++
	let existingTbody = document.querySelector('#projectExpDetailsTableUpdate tbody');
	existingTbody.insertAdjacentHTML('beforebegin', newRowContent);
	let count = 0


	$("#projectExpDetailsTableUpdate tbody tr").each(function(index) {
		if (index != 0 && $(this).find("label[for='bulletLabel']")) {
			$(this).find("label[for='bulletLabel']").text(Math.floor(count / 2) + 1 + ".");
			count++
		}
	});
	const z = Array.from(document.getElementsByClassName("hasOthersCheckbox"))
	z.forEach(y =>
		y.addEventListener("click", function handleClick(event) {
			const hiddenInput = event.currentTarget.nextElementSibling;

			if (event.target.checked) {
				const select = event.currentTarget.previousElementSibling;

				console.log("SELECt " + select)
				const inputField = document.createElement('input');
				inputField.setAttribute('type', 'text');
				inputField.setAttribute('style', 'width: 190px; height: 30px;display: flex;');
				inputField.setAttribute('class', 'branch-select');
				inputField.setAttribute('id', select.getAttribute('id'));
				inputField.setAttribute('placeholder', 'Enter Client Name');
				inputField.setAttribute('name', 'clientName');
				select.replaceWith(inputField)
				hiddenInput.value = "1"
			} else {
				let clients1 = document.getElementById('client-list').value.split(/[,[\]]+/);
				let clients = clients1.filter(item => item.trim() !== '');
				const inputField = event.currentTarget.previousElementSibling;
				const select = document.createElement('select');
				select.setAttribute('type', 'select');
				select.setAttribute('id', inputField.getAttribute("id"));
				select.setAttribute('style', 'width: 190px; height: 30px;display: flex;');
				select.setAttribute('class', 'branch-select');
				select.setAttribute('placeholder', 'Enter Client Name');
				select.setAttribute('name', 'clientName');
				var option1 = document.createElement("option");
				option1.value = "";
				option1.text = "Select Client";
				select.appendChild(option1);
				for (var i = 0; i < clients.length; i++) {
					var option = document.createElement("option");
					option.value = clients[i];
					option.text = clients[i];
					select.appendChild(option);
				}
				inputField.replaceWith(select)
				hiddenInput.value = "0"
			}

		}
		)
	)
	initializeDatepickersForNewRow();
});

// js for project details.
$(".projectExpDetailsTableUpdate").on("click", ".btn-prjExpdelete", function() {
	var deletedRow = $(this).closest("tr");
	var index = deletedRow.index();

	// Check if the current row is even (contains "projectName")
	if (index % 2 === 0) {
		deletedRow.next().remove();
	} else {
		deletedRow.prev().remove();
	}

	deletedRow.remove();
	let count = 0
	// Update the row numbers for all remaining rows
	$("#projectExpDetailsTableUpdate tbody tr").each(function(index) {
		if (index != 0) {
			$(this).find("label[for='bulletLabel']").text(Math.floor(count / 2) + 1 + ".");

			count++
		}
	});
});

function initializeDatepickersForNewRow() {
	$(".datepicker-input").datepicker({
		dateFormat: "yy/mm/dd"
	});
}
let totalExperience = 0;




function formatDate(event, inputDate, fieldId) {
	let dateInput = null;
	let formattedDateDisplay = null;
	let flag = null;
	console.log(inputDate.value + ' input date value')
	if (document.getElementById(inputDate) != null && document.getElementById(inputDate) != undefined && document.getElementById(fieldId) != null && document.getElementById(fieldId) != undefined) {
		dateInput = document.getElementById(inputDate);
		formattedDateDisplay = document.getElementById(fieldId);
		flag = 0
	}
	else if (document.getElementsByClassName(inputDate) != null && document.getElementsByClassName(inputDate) != undefined && document.getElementsByClassName(fieldId) != null && document.getElementsByClassName(fieldId) != undefined) {
		dateInput = document.getElementsByClassName(inputDate);
		formattedDateDisplay = document.getElementsByClassName(fieldId);
		flag = 1
	}

	const selectedDate = new Date(dateInput.value);
	if (fieldId === 'dateOfBirth') {
		if (!isNaN(selectedDate.getTime())) {
			const formattedDate = selectedDate.getFullYear() + '/' +
				(selectedDate.getMonth() + 1).toString().padStart(2, '0') + '/' +
				selectedDate.getDate().toString().padStart(2, '0');
			formattedDateDisplay.value = formattedDate;
		}
		validateInput(event, 'dateOfBirth', 'error-message6')
	}

	if (fieldId === 'visaExpiry') {
		console.log('entered === ' + fieldId)
		console.log(formattedDateDisplay.value)
		if (!isNaN(selectedDate.getTime())) {
			const formattedDate = selectedDate.getFullYear() + '/' +
				(selectedDate.getMonth() + 1).toString().padStart(2, '0') + '/' +
				selectedDate.getDate().toString().padStart(2, '0');
			console.log('date added to visa exp')
			console.log(formattedDate + ' new date format')
			formattedDateDisplay.value = formattedDate;
			console.log(formattedDateDisplay.value)
		}
		validateInput(event, 'visaExpiry', 'error-message11')
	}
	if (fieldId === 'yearOfPassingForEdu') {
		console.log('entered === ' + fieldId)
		console.log(formattedDateDisplay.value)
		if (!isNaN(selectedDate.getTime())) {
			const formattedDate = selectedDate.getFullYear() + '/' +
				(selectedDate.getMonth() + 1).toString().padStart(2, '0') + '/' +
				selectedDate.getDate().toString().padStart(2, '0');
			console.log('date added to visa exp')
			console.log(formattedDate + ' new date format')
			formattedDateDisplay.value = formattedDate;
			console.log(formattedDateDisplay.value)
		}
		validateInput(event, 'datedata', 'error-message21')
	}

	if (fieldId === 'languageYOP') {
		console.log('entered === ' + fieldId)
		console.log(formattedDateDisplay.value)
		if (!isNaN(selectedDate.getTime())) {
			const formattedDate = selectedDate.getFullYear() + '/' +
				(selectedDate.getMonth() + 1).toString().padStart(2, '0') + '/' +
				selectedDate.getDate().toString().padStart(2, '0');
			console.log('date added to visa exp')
			console.log(formattedDate + ' new date format')
			formattedDateDisplay.value = formattedDate;
			console.log(formattedDateDisplay.value)
		}
		validateInput(event, 'datedataforLanguage', 'error-message27')
	}

	if (fieldId === 'techSkillYOP') {
		console.log('entered === ' + fieldId)
		console.log(formattedDateDisplay.value)
		if (!isNaN(selectedDate.getTime())) {
			const formattedDate = selectedDate.getFullYear() + '/' +
				(selectedDate.getMonth() + 1).toString().padStart(2, '0') + '/' +
				selectedDate.getDate().toString().padStart(2, '0');
			console.log('date added to visa exp')
			console.log(formattedDate + ' new date format')
			formattedDateDisplay.value = formattedDate;
			console.log(formattedDateDisplay.value)
		}
		validateInput(event, 'datedataforTechSkill', 'error-message101')
	}
	if (fieldId === 'pastDateOfJoining') {
		console.log('entered === ' + fieldId)
		console.log(formattedDateDisplay.value)
		if (!isNaN(selectedDate.getTime())) {
			const formattedDate = selectedDate.getFullYear() + '/' +
				(selectedDate.getMonth() + 1).toString().padStart(2, '0') + '/' +
				selectedDate.getDate().toString().padStart(2, '0');
			console.log('date added to visa exp')
			console.log(formattedDate + ' new date format')
			formattedDateDisplay.value = formattedDate;
			console.log(formattedDateDisplay.value)
		}
		validateDates()
	}
	if (fieldId === 'pastReleaseDate') {
		console.log('entered === ' + fieldId)
		console.log(formattedDateDisplay.value)
		if (!isNaN(selectedDate.getTime())) {
			const formattedDate = selectedDate.getFullYear() + '/' +
				(selectedDate.getMonth() + 1).toString().padStart(2, '0') + '/' +
				selectedDate.getDate().toString().padStart(2, '0');
			console.log('date added to visa exp')
			console.log(formattedDate + ' new date format')
			formattedDateDisplay.value = formattedDate;
			console.log(formattedDateDisplay.value)
		}
		validateDates()
	}

	if (fieldId === 'timePeriodFrom') {
		console.log('entered === ' + fieldId)
		console.log(formattedDateDisplay.value)
		if (!isNaN(selectedDate.getTime())) {
			const formattedDate = selectedDate.getFullYear() + '/' +
				(selectedDate.getMonth() + 1).toString().padStart(2, '0') + '/' +
				selectedDate.getDate().toString().padStart(2, '0');
			console.log('date added to visa exp')
			console.log(formattedDate + ' new date format')
			formattedDateDisplay.value = formattedDate;
			console.log(formattedDateDisplay.value)
		}
		validateProjectDates()
	}
	if (fieldId === 'timePeriodTo') {
		console.log('entered === ' + fieldId)
		console.log(formattedDateDisplay.value)
		if (!isNaN(selectedDate.getTime())) {
			const formattedDate = selectedDate.getFullYear() + '/' +
				(selectedDate.getMonth() + 1).toString().padStart(2, '0') + '/' +
				selectedDate.getDate().toString().padStart(2, '0');
			console.log('date added to visa exp')
			console.log(formattedDate + ' new date format')
			formattedDateDisplay.value = formattedDate;
			console.log(formattedDateDisplay.value)
		}
		validateProjectDates()
	}

}





// Function to calculate experience based on joining date and release date

async function validateInput(event, inputId, errorMessageId) {
	let inputdata = null;
	let flag = null
	if (document.getElementById(inputId) != null && document.getElementById(inputId) != undefined) {
		inputdata = document.getElementById(inputId);
		flag = 0
	}
	else if (document.getElementsByClassName(inputId) != null && document.getElementsByClassName(inputId) != undefined) {
		inputdata = document.getElementsByClassName(inputId)
		flag = 1
	}
	console.log("FLAGGG " + flag)
	const errorMessage = document.getElementById(errorMessageId);
	console.log('uhgr iulgri ===== ' + event);
	// Hiragana, Katakana, Han, Latin letters (A-Za-z), and tabs
	const regex = /^[\u3040-\u309F\u30A0-\u30FF\u4E00-\u9FFFA-Za-z\t]+$/u;

	// Same as regex
	const regex2 = /^[\u3040-\u309F\u30A0-\u30FF\u4E00-\u9FFFA-Za-z\t]+$/u;

	// Same as regex but allows spaces
	const regex3 = /^[\u3040-\u309F\u30A0-\u30FF\u4E00-\u9FFFA-Za-z\s\t]+$/u;

	// Allows spaces, tabs, dots, and hyphens
	const regex10 = /^[\u3040-\u309F\u30A0-\u30FF\u4E00-\u9FFFA-Za-z\s\t.\-]+$/u;

	// Similar to regex10 but does not allow tabs
	const regex4 = /^[\u3040-\u309F\u30A0-\u30FF\u4E00-\u9FFFA-Za-z\s\-\.]+$/u;

	// Allows numbers (0-9), letters, spaces, dots, and hyphens
	const regex5 = /^[\u3040-\u309F\u30A0-\u30FF\u4E00-\u9FFFA-Za-z0-9.\-\s]+$/u;

	// Same as regex5 but without dots
	const regex8 = /^[\u3040-\u309F\u30A0-\u30FF\u4E00-\u9FFFA-Za-z0-9\-\s]+$/u;

	// Same as regex5 but without hyphens
	const regex6 = /^[\u3040-\u309F\u30A0-\u30FF\u4E00-\u9FFFA-Za-z0-9\s.]+$/u;
	if (flag == 1) {
		console.log("CLASSSSSNAAAMMMME")
		if (inputId == 'datedata') {
			console.log("in yop");
			const datePattern = /^\d{4}\/\d{2}\/\d{2}$/;
			for (let i = 0; i < inputdata.length; i++) {

				if (inputdata[i].value.trim() === '') {
					errorMessage.textContent = "";
					inputdata[i].classList.remove("error");
				}
				else if (!datePattern.test(inputdata[i].value)) {
					errorMessage.textContent = "Invalid date format. Please use yyyy/mm/dd.";
					errorMessage.style.color = "red";
					inputdata[i].classList.add("error");
					break;
				} else if (!isValidDate(inputdata[i].value)) {
					errorMessage.textContent = "Invalid Year of Passing. Please use a valid date.";
					errorMessage.style.color = "red";
					inputdata[i].classList.add("error");
					break;
				} else {
					errorMessage.textContent = "";
					inputdata[i].classList.remove("error");
				}
			}
		}

		if (inputId == 'nameofInstituteData') {
			let flagk = 0
			console.log('in nameofInstituteData');
			for (let i = 0; i < inputdata.length; i++) {
				if (inputdata[i].value.trim() === '') {
					inputdata[i].classList.remove("error");
				}
				else if (!regex10.test(inputdata[i].value)) {
					flagk = 1
					inputdata[i].classList.add("error");

				} else {
					inputdata[i].classList.remove("error");
				}
			}
			if (flagk == 1) {
				errorMessage.style.color = "red";
				errorMessage.textContent = "Please enter a valid name of institute with only alphabets, space, dot , hyphen and japanese characters. "
			} else if (flagk == 0) {
				errorMessage.textContent = ""
			}
		}
		if (inputId == 'degreeData') {
			let flagk = 0
			for (let i = 0; i < inputdata.length; i++) {
				if (inputdata[i].value.trim() === '') {
					inputdata[i].classList.remove("error");
				}
				else if (!regex10.test(inputdata[i].value)) {
					flagk = 1
					errorMessage.style.color = "red";
					inputdata[i].classList.add("error");
				} else {
					errorMessage.textContent = "";
					inputdata[i].classList.remove("error");
				}

				if (flagk == 1) {
					errorMessage.style.color = "red";
					errorMessage.textContent = "Please enter a valid Degree with only alphabets, space, dot , hyphen and japanese characters.";
				} else if (flagk == 0) {
					errorMessage.textContent = ""
				}

			}
		}
		if (inputId == 'majorData') {
			let flagk = 0
			for (let i = 0; i < inputdata.length; i++) {
				if (inputdata[i].value.trim() === '') {
					inputdata[i].classList.remove("error");
				}
				else if (!regex10.test(inputdata[i].value)) {
					flagk = 1
					inputdata[i].classList.add("error");
				} else {
					errorMessage.textContent = "";
					inputdata[i].classList.remove("error");
				}

				if (flagk == 1) {
					errorMessage.style.color = "red";
					errorMessage.textContent = "Please enter a valid Major with only alphabets, space,dot , hyphen and japanese characters.";
				} else if (flagk == 0) {
					errorMessage.textContent = ""
				}

			}
		}
		if (inputId == 'languageDate') {
			for (let i = 0; i < inputdata.length; i++) {
				if (inputdata[i].value.trim() === '') {
					errorMessage.textContent = "";
					inputdata[i].classList.remove("error");
				}
				else if (!regex4.test(inputdata[i].value)) {
					errorMessage.textContent = "Please enter a Language with only alphabets , tabs and japanese characters.";
					errorMessage.style.color = "red";
					inputdata[i].classList.add("error");
					break;
				} else {
					errorMessage.textContent = "";
					inputdata[i].classList.remove("error");
				}
			}
		}

		if (inputId == 'degreeCertData') {
			console.log('entered degree')
			for (let i = 0; i < inputdata.length; i++) {
				if (inputdata[i].value.trim() === '') {
					errorMessage.textContent = "";
					inputdata[i].classList.remove("error");
				}
				else if (!regex5.test(inputdata[i].value)) {
					errorMessage.textContent = "Please enter a degree/Certificate with alphabets, numbers,dot,hyphen , tabs and japanese characters.";
					errorMessage.style.color = "red";
					inputdata[i].classList.add("error");
					break;
				} else {
					errorMessage.textContent = "";
					inputdata[i].classList.remove("error");
				}
				/*if (event.key.match(/[^A-Za-z0-9-.\s]/)) {
					event.preventDefault();
					errorMessage.textContent = "degree/Certificate should include a-z 1-0 @ . - .";
					errorMessage.style.color = "red";
					event.target.classList.add("error");
					break;
				}*/
			}
		}
		if (inputId == 'datedataforLanguage') {
			console.log("in yop");
			const datePattern = /^\d{4}\/\d{2}\/\d{2}$/;
			for (let i = 0; i < inputdata.length; i++) {
				if (inputdata[i].value.trim() === '') {
					errorMessage.textContent = "";
					inputdata[i].classList.remove("error");
				}
				else if (!datePattern.test(inputdata[i].value)) {
					errorMessage.textContent = "Invalid date format in Language. Please use yyyy/mm/dd.";
					errorMessage.style.color = "red";
					inputdata[i].classList.add("error");
					break;
				} else if (!isValidDate(inputdata[i].value)) {
					errorMessage.textContent = "Invalid Year of Passing. Please use a valid date.";
					errorMessage.style.color = "red";
					inputdata[i].classList.add("error");
					break;
				} else {
					errorMessage.textContent = "";
					inputdata[i].classList.remove("error");
				}
			}
		}

		if (inputId == 'datedataforTechSkill') {
			console.log("in yop");
			const datePattern = /^\d{4}\/\d{2}\/\d{2}$/;
			for (let i = 0; i < inputdata.length; i++) {
				if (inputdata[i].value.trim() === '') {
					errorMessage.textContent = "";
					inputdata[i].classList.remove("error");
				}
				else if (!datePattern.test(inputdata[i].value)) {
					errorMessage.textContent = "Invalid date format in Technical Skills. Please use yyyy/mm/dd.";
					errorMessage.style.color = "red";
					inputdata[i].classList.add("error");
					break;
				} else if (!isValidDate(inputdata[i].value)) {
					errorMessage.textContent = "Invalid Year of Passing. Please use a valid date.";
					errorMessage.style.color = "red";
					inputdata[i].classList.add("error");
					break;
				} else {
					errorMessage.textContent = "";
					inputdata[i].classList.remove("error");
				}
			}
		}

		if (inputId == 'skillNameData') {
			for (let i = 0; i < inputdata.length; i++) {

				if (inputdata[i].value.trim() === '') {
					errorMessage.textContent = "";
					inputdata[i].classList.remove("error");
				}
				else if (!regex4.test(inputdata[i].value)) {
					errorMessage.textContent = "Please enter a Skill Name with only alphabets, space , tabs and japanese characters.";
					errorMessage.style.color = "red";
					inputdata[i].classList.add("error");
					break;
				} else {
					errorMessage.textContent = "";
					inputdata[i].classList.remove("error");
				}
				/*if (event.key.match(/[^A-Za-z\s\-\.]/)) {
					event.preventDefault();
					errorMessage.textContent = "Please enter a Skill Name with only alphabets, space and tabs.";
					errorMessage.style.color = "red";
					event.target.classList.add("error");
					break;
				}*/
			}
		}
		if (inputId == 'techExpData') {
			for (let i = 0; i < inputdata.length; i++) {
				if (inputdata[i].value.trim() === '') {
					errorMessage.textContent = "";
					inputdata[i].classList.remove("error");
				}
				else if (!regex6.test(inputdata[i].value)) {
					errorMessage.textContent = "Please enter a Experience with only alphabets,number, space and tabs.";
					errorMessage.style.color = "red";
					inputdata[i].classList.add("error");
					break;
				} else {
					errorMessage.textContent = "";
					inputdata[i].classList.remove("error");
				}
				/*if (event.key.match(/[^A-Za-z0-9\s\.]/)) {
					event.preventDefault();
					errorMessage.textContent = "Please enter a Experience with only alphabets, number, space and tabs.";
					errorMessage.style.color = "red";
					event.target.classList.add("error");
					break;
				}*/
			}
		}
		if (inputId == 'Degree/CertFortechData') {

			for (let i = 0; i < inputdata.length; i++) {
				if (inputdata[i].value.trim() === '') {
					errorMessage.textContent = "";
					inputdata[i].classList.remove("error");
				}
				else if (!regex5.test(inputdata[i].value)) {
					errorMessage.textContent = "Please enter a degree/Certificate with alphabets, numbers,dot,hyphen , tabs and japanese characters.";
					errorMessage.style.color = "red";
					inputdata[i].classList.add("error");
					break;
				} else {
					errorMessage.textContent = "";
					inputdata[i].classList.remove("error");
				}
				/*if (event.key.match(/[^A-Za-z0-9-.\s]/)) {
					event.preventDefault();
					errorMessage.textContent = "degree/Certificate only includes a-z 1-0 . - .";
					errorMessage.style.color = "red";
					event.target.classList.add("error");
					break;
				}*/
			}
		}
		if (inputId == 'companyNameData') {
			for (let i = 0; i < inputdata.length; i++) {
				if (inputdata[i].value.trim() === '') {
					errorMessage.textContent = "";
					inputdata[i].classList.remove("error");
				}
				else if (!regex5.test(inputdata[i].value)) {
					errorMessage.textContent = "Please enter a Company Name with alphabets, numbers,dot,hyphen , tabs and japanese characters.";
					errorMessage.style.color = "red";
					inputdata[i].classList.add("error");
					break;
				} else {
					errorMessage.textContent = "";
					inputdata[i].classList.remove("error");
				}
				/*if (event.key.match(/[^A-Za-z0-9-.\s]/)) {
					event.preventDefault();
					errorMessage.textContent = "Company Name only includes a-z 1-0 . - .";
					errorMessage.style.color = "red";
					event.target.classList.add("error");
					break;
				}*/
			}
		}
		if (inputId == 'companyDeptData') {
			for (let i = 0; i < inputdata.length; i++) {
				if (inputdata[i].value.trim() === '') {
					errorMessage.textContent = "";
					inputdata[i].classList.remove("error");
				}
				else if (!regex3.test(inputdata[i].value)) {
					errorMessage.textContent = "Please enter a valid Department name with only alphabets , tabs and japanese characters.";
					errorMessage.style.color = "red";
					inputdata[i].classList.add("error");
				} else {
					errorMessage.textContent = "";
					inputdata[i].classList.remove("error");

				}
				/*if (event.key.match(/[^A-Za-z\s]/)) {
					event.preventDefault();
					errorMessage.textContent = "Special characters are not allowed in Department Name.";
					errorMessage.style.color = "red";
					event.target.classList.add("error");
					break;
				}*/
			}
		}
		if (inputId == 'companyDesignationData') {
			for (let i = 0; i < inputdata.length; i++) {
				if (inputdata[i].value.trim() === '') {
					errorMessage.textContent = "";
					inputdata[i].classList.remove("error");
				}
				else if (!regex5.test(inputdata[i].value)) {
					errorMessage.textContent = "Please enter a Designation with alphabets, numbers,dot,hyphen , tabs and japanese characters.";
					errorMessage.style.color = "red";
					inputdata[i].classList.add("error");
					break;
				} else {
					errorMessage.textContent = "";
					inputdata[i].classList.remove("error");
				}
				/*if (event.key.match(/[^A-Za-z0-9-.\s]/)) {
					event.preventDefault();
					errorMessage.textContent = "Designation only includes a-z 1-0 . - .";
					errorMessage.style.color = "red";
					event.target.classList.add("error");
					break;
				}*/
			}
		}
		if (inputId == 'projectNameData') {
			for (let i = 0; i < inputdata.length; i++) {
				if (inputdata[i].value.trim() === '') {
					errorMessage.textContent = "";
					inputdata[i].classList.remove("error");
				}
				else if (!regex5.test(inputdata[i].value)) {
					errorMessage.textContent = "Please enter a Project Name only with alphabets, numbers,dot,hyphen ,tabs and japanese characters.";
					errorMessage.style.color = "red";
					inputdata[i].classList.add("error");
					break;
				} else {
					errorMessage.textContent = "";
					inputdata[i].classList.remove("error");
				}
				/*if (event.key.match(/[^A-Za-z0-9-.\s]/)) {
					event.preventDefault();
					errorMessage.textContent = "Project Name only includes a-z 1-0 . - .";
					errorMessage.style.color = "red";
					event.target.classList.add("error");
					break;
				}*/
			}
		}
		if (inputId == 'IndustryData') {
			for (let i = 0; i < inputdata.length; i++) {
				if (inputdata[i].value.trim() === '') {
					errorMessage.textContent = "";
					inputdata[i].classList.remove("error");
				}
				else if (!regex3.test(inputdata[i].value)) {
					console.log("entered industry error")
					errorMessage.textContent = "Please enter  a Industry/Domain with only alphabets and japanese characters.";
					errorMessage.style.color = "red";
					inputdata[i].classList.add("error");
					break;
				} else {
					console.log("entered else if error exists")
					errorMessage.textContent = "";
					inputdata[i].classList.remove("error");

				}
				/*if (event.key.match(/[^A-Za-z\s]/)) {
					event.preventDefault();
					errorMessage.textContent = "Please enter  a Industry/Domain with only alphabets and tabs.";
					errorMessage.style.color = "red";
					event.target.classList.add("error");
					break;
				}*/
			}
		}
		if (inputId == 'projectRoleData') {
			for (let i = 0; i < inputdata.length; i++) {
				if (inputdata[i].value.trim() === '') {
					errorMessage.textContent = "";
					inputdata[i].classList.remove("error");
				}
				else if (!regex3.test(inputdata[i].value)) {
					errorMessage.textContent = "Please enter  a Role with only alphabets ,tabs and japanese characters.";
					errorMessage.style.color = "red";
					inputdata[i].classList.add("error");
					break;
				} else {
					errorMessage.textContent = "";
					inputdata[i].classList.remove("error");

				}
				/*if (event.key.match(/[^A-Za-z\s]/)) {
					event.preventDefault();
					errorMessage.textContent = "Please enter  a Role with only alphabets and tabs.";
					errorMessage.style.color = "red";
					event.target.classList.add("error");
					break;
				}*/
			}
		}
		if (inputId == 'noOfPeopleData') {
			for (let i = 0; i < inputdata.length; i++) {
				const inputValue = inputdata[i].value.trim();
				const allowedKeys = /^$|^[0-9\b]+$/; // Updated regex to allow empty, null, numeric characters, and backspace (keyCode 8)

				if (!allowedKeys.test(inputValue)) {
					errorMessage.textContent = "Only numeric characters are allowed for Number of People.";
					errorMessage.style.color = "red";
					inputdata[i].classList.add("error");
					break;
				} else {
					errorMessage.textContent = "";
					inputdata[i].classList.remove("error");
				}
			}
		}
		console.log('near the work place')
		if (inputId == 'workPlaceData') {
			var prjName = document.getElementsByClassName('projectNameData')
			console.log('entered the work place')
			for (let i = 0; i < inputdata.length; i++) {
				console.log('project name the work place == ' + prjName[i].value.trim())
				if (prjName[i].value.trim() != null && prjName[i].value.trim() != '') {
					console.log('project name the work place == ' + prjName[i].value.trim() + '----- true ------')
					if (inputdata[i].value.trim() == '') {
						errorMessage.textContent = "Project Work Place is Required";
						inputdata[i].classList.add('error-fields');
						break;
					}
					else {
						console.log('project name the work place == ' + prjName[i].value.trim() + '----- false ------')
						errorMessage.textContent = "";
						inputdata[i].classList.remove("error-fields");

					}
				}
			}
		}


	} else {
		if (inputId == 'firstName') {
			console.log('in first name');
			if (inputdata.value === null || inputdata.value === "" || inputdata.value === undefined) {
				errorMessage.textContent = "first name is required";
				errorMessage.style.color = "red";
				inputdata.classList.add("error");
			}
			else if (!regex.test(inputdata.value)) {
				errorMessage.textContent = "Please enter the First name with only alphabets and japanese characters";
				errorMessage.style.color = "red";
				inputdata.classList.add("error");
			} else {
				errorMessage.textContent = "";
				inputdata.classList.remove("error");

			}

			// Allow backspace and tab key, block other special characters
			/*if (event.key.match(/[^A-Za-z\t]/)) {
				event.preventDefault();
				errorMessage.textContent = "Special characters are not allowed in First name.";
				errorMessage.style.color = "red";
				inputdata.classList.add("error");
			}*/
		}


		if (inputId === 'middleName') {
			console.log('in middle name');
			if (inputdata.value.trim() === '') {
				errorMessage.textContent = ""; // Clear the error message if it's empty
				inputdata.classList.remove("error");
			} else if (!regex2.test(inputdata.value)) {
				errorMessage.textContent = "Please enter a valid name with only alphabets , tabs and japanese characters.";
				errorMessage.style.color = "red";
				inputdata.classList.add("error");
			} else {
				errorMessage.textContent = "";
				inputdata.classList.remove("error");
			}

			// Allow backspace and tab key, block other special characters
			/*if (event.key.match(/[^A-Za-z\t]/)) {
				event.preventDefault();
				errorMessage.textContent = "Special characters are not allowed.";
				errorMessage.style.color = "red";
				inputdata.classList.add("error");
			}*/
		}

		if (inputId == 'lastName') {

			console.log('in last name');
			if (inputdata.value === null || inputdata.value === '' || inputdata.value === undefined) {
				errorMessage.textContent = "Last Name is required.";
				errorMessage.style.color = "red";
				inputdata.classList.add("error");
			}
			else if (!regex3.test(inputdata.value)) {
				errorMessage.textContent = "Please enter a valid name with only alphabets , tabs and japanese characters.";
				errorMessage.style.color = "red";
				inputdata.classList.add("error");
			} else {
				errorMessage.textContent = "";
				inputdata.classList.remove("error");

			}
			/*if (event.key.match(/[^A-Za-z\s]/)) {
				event.preventDefault();
				errorMessage.textContent = "Special characters are not allowed.";
				errorMessage.style.color = "red";
				inputdata.classList.add("error");
			}*/
		}

		if (inputId == 'password') {
			if (inputdata.value.trim() === '') {
				errorMessage.textContent = "";
				inputdata.classList.remove("error");
			} else if (!isPasswordValid(inputdata.value)) {
				errorMessage.textContent = "Please enter a valid password with at least one lowercase letter, one uppercase letter, one number, and one special character. The password should be between 8 and 25 characters in length.";
				errorMessage.style.color = "red";
				inputdata.classList.add("error");
			} else {
				errorMessage.textContent = "";
				inputdata.classList.remove("error");
			}
		}

		if (inputId == 'nameFurgana') {
			console.log('in name Furgana');
			if (inputdata.value.trim() === '') {
				errorMessage.textContent = "";
				inputdata.classList.remove("error");
			}
			else if (!regex3.test(inputdata.value)) {
				errorMessage.textContent = "Please enter a valid name with only alphabets , tabs and japanese characters.";
				errorMessage.style.color = "red";
				inputdata.classList.add("error");
			} else {
				errorMessage.textContent = "";
				inputdata.classList.remove("error");
			}
			/*if (event.key.match(/[^A-Za-z\s]/)) {
				event.preventDefault();
				errorMessage.textContent = "Special characters are not allowed.";
				errorMessage.style.color = "red";
				inputdata.classList.add("error");
			}*/

		}
		if (inputId == 'personalEmailId') {

			if (inputdata.value === null || inputdata.value === '' || inputdata.value === undefined) {
				errorMessage.textContent = "";
				inputdata.classList.remove("error");
			} else if (!inputdata.value.includes('@') || !inputdata.value.includes('.')) {
				errorMessage.textContent = "Email must contain '@' and '.'";
				errorMessage.style.color = "red";
				inputdata.classList.add("error");
				flagemp = 0;
			} else if (!/^[A-Za-z0-9_.@]+$/.test(inputdata.value)) {
				errorMessage.textContent = "Email contains invalid characters";
				errorMessage.style.color = "red";
				inputdata.classList.add("error");
				flagemp = 0;

			}
			else {
				errorMessage.textContent = "";
				inputdata.classList.remove("error");
			}

		}
		if (inputId == 'emailId') {
			console.log("in emailID");
			var flagemp = 1;
			if (inputdata.value === null || inputdata.value === '' || inputdata.value === undefined) {
				console.log('null value');
				errorMessage.textContent = "Email is required.";
				errorMessage.style.color = "red";
				inputdata.classList.add("error");
				flagemp = 0;

			} else if (!inputdata.value.includes('@') || !inputdata.value.includes('.')) {
				errorMessage.textContent = "Email must contain '@' and '.'";
				errorMessage.style.color = "red";
				inputdata.classList.add("error");
				flagemp = 0;
			} else if (!/^[A-Za-z0-9_.@]+$/.test(inputdata.value)) {
				errorMessage.textContent = "Email contains invalid characters";
				errorMessage.style.color = "red";
				inputdata.classList.add("error");
				flagemp = 0;

			}
			else {
				errorMessage.textContent = "";
				inputdata.classList.remove("error");
				console.log('no error')
			} let x
			if (flagemp === 1) {
				console.log('no Error message')
				
					 let response = await checkDuplicate(); // Make sure this is awaited
            // Handle the response as needed
            console.log('Response from checkDuplicate:', response);
				

			}
		}

		if (inputId == 'panCardNo') {

			if (inputdata.value === null || inputdata.value === '' || inputdata.value === undefined) {
				errorMessage.textContent = "";
				errorMessage.style.color = "red";
				inputdata.classList.remove("error");
			} else if (!isValidPAN(inputdata.value)) {
				errorMessage.textContent = "Invalid PAN card format. Please enter a valid PAN.";
				errorMessage.style.color = "red";
				inputdata.classList.add("error");
				flag = 0;
			} else {
				errorMessage.textContent = "";
				errorMessage.style.color = "red";
				inputdata.classList.remove("error");
			}

		}
		function isValidPAN(pan) {

			var panRegex = /^[A-Z]{5}[0-9]{4}[A-Z]$/;
			return panRegex.test(pan);
		}


		if (inputId == 'dateOfBirth') {
			let flag = 1;
			console.log("in date");
			const datePattern = /^\d{4}\/\d{2}\/\d{2}$/;

			if (inputdata.value === null || inputdata.value === '') {
				errorMessage.textContent = "";
				errorMessage.style.color = "red";
				inputdata.classList.remove("error");
				flag = 0;

			} else if (!datePattern.test(inputdata.value)) {
				errorMessage.textContent = "Invalid date format. Please use yyyy/mm/dd.";
				errorMessage.style.color = "red";
				inputdata.classList.add("error");
				flag = 0;

			} else if (!isValidDate(inputdata.value)) {
				errorMessage.textContent = "Invalid Date of Birth. Please use a valid date.";
				errorMessage.style.color = "red";
				inputdata.classList.add("error");
				flag = 0;
			}

			else {
				errorMessage.textContent = "";
				errorMessage.style.color = "red";
				inputdata.classList.remove("error");

			}

			if (flag === 1) {
				validateDOB()
			}


		}

		if (inputId == 'mobileNo') {

			if (inputdata.value === null || inputdata.value === '' || inputdata.value === undefined) {
				errorMessage.textContent = "";
				inputdata.classList.remove("error");
			} else if (!(/^\d{10}$/.test(inputdata.value))) {
				errorMessage.textContent = "Mobile Number must contain only 10 Digit numbers.";
				errorMessage.style.color = "red";
				inputdata.classList.add("error");
			} else {
				errorMessage.textContent = "";
				inputdata.classList.remove("error");
			}
			if (errorMessage.textContent == "" && inputdata.value.length == 10){
				 let response = await checkDuplicate(); // Make sure this is awaited
            // Handle the response as needed
            console.log('Response from checkDuplicate:', response);
				}
		}


		if (inputId == 'nationality') {

			console.log('in last name');
			if (inputdata.value === null || inputdata.value === '' || inputdata.value === undefined) {
				errorMessage.textContent = "";
				inputdata.classList.remove("error");
			}
			else if (!regex3.test(inputdata.value)) {
				errorMessage.textContent = "Please enter a valid Nationality with only alphabets , tabs and japanese characters.";
				errorMessage.style.color = "red";
				inputdata.classList.add("error");
			} else {
				errorMessage.textContent = "";
				inputdata.classList.remove("error");

			}
			/*if (event.key.match(/[^A-Za-z\s]/)) {
				event.preventDefault();
				errorMessage.textContent = "Special characters are not allowed.";
				errorMessage.style.color = "red";
				inputdata.classList.add("error");
			}*/
		}
		if (inputId == 'employeeType-select') {

			console.log(inputdata.value);
			if (inputdata.value === null || inputdata.value === '') {
				errorMessage.textContent = "Please select an Employee Type.";
				errorMessage.style.color = "red";
				inputdata.classList.add("error");
			} else {
				errorMessage.textContent = "";
				inputdata.classList.remove("error");

			}

		}
		if (inputId == 'employeeRole-select') {
			console.log('role ==== ' + inputdata.value);
			if (inputdata.value === null || inputdata.value === '') {
				console.log("entered null emp role ");
				errorMessage.textContent = "Please select an Employee Role.";
				errorMessage.style.color = "red";
				inputdata.classList.add("error");
				console.log('erroe added');
			} else {
				errorMessage.textContent = "";
				inputdata.classList.remove("error");

			}
		}


		if (inputId == 'visatype11') {
			console.log('entered visa type')

			if (inputdata.value.trim() === '') {
				errorMessage.textContent = "";
				inputdata.classList.remove("error");
			}
			else if (!regex8.test(inputdata.value)) {
				errorMessage.textContent = "Please enter a Visa Type with alphabets, numbers and hyphen and japanese characters.";
				errorMessage.style.color = "red";
				inputdata.classList.add("error");

			} else {
				errorMessage.textContent = "";
				inputdata.classList.remove("error");
			}
			/*if (event.key.match(/[^A-Za-z0-9-.\s]/)) {
				event.preventDefault();
				errorMessage.textContent = "Company Name only includes a-z 1-0 -";
				errorMessage.style.color = "red";
				event.target.classList.add("error");
				break;
			}*/

		}


		if (inputId == 'visaExpiry') {
			console.log("in date");
			const datePattern = /^\d{4}\/\d{2}\/\d{2}$/;
			if (inputdata.value.trim() === '') {
				errorMessage.textContent = ""; // Clear the error message if it's empty
				inputdata.classList.remove("error");
			} else if (!datePattern.test(inputdata.value)) {
				errorMessage.textContent = "Invalid date format. Please use yyyy/mm/dd.";
				errorMessage.style.color = "red";
				inputdata.classList.add("error");
			} else if (!isValidDate(inputdata.value)) {
				errorMessage.textContent = "Invalid Date of Birth. Please use a valid date.";
				errorMessage.style.color = "red";
				inputdata.classList.add("error");
			} else {
				errorMessage.textContent = "";
				inputdata.classList.remove("error");

			}


		}

		if (inputId == 'city') {

			console.log('in city');
			if (inputdata.value.trim() === '') {
				errorMessage.textContent = ""; // Clear the error message if it's empty
				inputdata.classList.remove("error");
			} else if (!regex3.test(inputdata.value)) {
				errorMessage.textContent = "Please enter a valid city name with only alphabets and japanese characters";
				errorMessage.style.color = "red";
				inputdata.classList.add("error");
			} else {
				errorMessage.textContent = "";
				inputdata.classList.remove("error");

			}
			/*if (event.key.match(/[^A-Za-z\s]/)) {
				event.preventDefault();
				errorMessage.textContent = "Special characters are not allowed in city field.";
				errorMessage.style.color = "red";
				inputdata.classList.add("error");
			}*/

		}
		if (inputId == 'state') {

			console.log('in state');
			if (inputdata.value.trim() === '') {
				errorMessage.textContent = ""; // Clear the error message if it's empty
				inputdata.classList.remove("error");
			} else if (!regex3.test(inputdata.value)) {
				errorMessage.textContent = "Please enter a valid state name with only alphabets";
				errorMessage.style.color = "red";
				inputdata.classList.add("error");
			} else {
				errorMessage.textContent = "";
				inputdata.classList.remove("error");

			}
			/*if (event.key.match(/[^A-Za-z\s]/)) {
				event.preventDefault();
				errorMessage.textContent = "Special characters are not allowed in state field.";
				errorMessage.style.color = "red";
				inputdata.classList.add("error");
			}*/

		}
		if (inputId == 'postal') {

			if (!/^[0-9]*$/.test(inputdata.value)) {
				errorMessage.textContent = "Postal Code must contain only numbers.";
				errorMessage.style.color = "red";
				inputdata.classList.add("error");
			} else {
				errorMessage.textContent = "";
				inputdata.classList.remove("error");
			}


		}
		if (inputId == 'nearestStn') {
			const regex = /^[\u3040-\u309F\u30A0-\u30FF\u4E00-\u9FFFA-Za-z0-9\s]+$/u; 
			if (inputdata.value.trim() === '') {
				errorMessage.textContent = ""; // Clear the error message if it's empty
				inputdata.classList.remove("error");
			} else if (!regex.test(inputdata.value)) {
				errorMessage.textContent = "Please enter a valid country name with only alphanumeric characters , spaces and japanese characters.";
				errorMessage.style.color = "red";
				inputdata.classList.add("error");
			} else {
				errorMessage.textContent = "";
				inputdata.classList.remove("error");
			}

			/*if (event.key.match(/[^A-Za-z0-9\s]/)) {
				event.preventDefault();
				errorMessage.textContent = "Special characters are not allowed in Nearest Station field.";
				errorMessage.style.color = "red";
				inputdata.classList.add("error");
			}*/

		}
		if (inputId == 'country') {
			console.log('in country');
			if (inputdata.value.trim() === '') {
				errorMessage.textContent = ""; // Clear the error message if it's empty
				inputdata.classList.remove("error");
			} else if (!regex3.test(inputdata.value)) {
				errorMessage.textContent = "Please enter a valid country name with only alphabets";
				errorMessage.style.color = "red";
				inputdata.classList.add("error");
			} else {
				errorMessage.textContent = "";
				inputdata.classList.remove("error");

			}
			/*if (event.key.match(/[^A-Za-z\s]/)) {
				event.preventDefault();
				errorMessage.textContent = "Special characters are not allowed in country field.";
				errorMessage.style.color = "red";
				inputdata.classList.add("error");
			}*/

		}

		if (inputId == 'skypeId') {
			console.log('skype value == ' + inputdata.value)
			if (inputdata.value.trim() === '') {
				errorMessage.textContent = "";
				inputdata.classList.remove("error");
				console.log('if')
			}
			else if (!inputdata.value.startsWith('live:')) {
				errorMessage.textContent = "Please enter a valid Skype ID.";
				errorMessage.style.color = "red";
				inputdata.classList.add("error");
				console.log('else if')
			} else {
				errorMessage.textContent = "";
				inputdata.classList.remove("error");
				console.log('else')
			}


		}

	}


}
function validatenumber(mobileNo, errorMessageId) {
	const errorMessage = document.getElementById(errorMessageId);
	inputdata = document.getElementById(mobileNo);
	console.log('mobile number =    =  ' + inputdata.value);
	if (inputdata.value.trim() != null && inputdata.value.trim() != '' && inputdata.value != undefined) {
		if (!/^[0-9]{10}$/.test(inputdata.value)) {
			errorMessage.textContent = "Mobile Number must be 10.";
			errorMessage.style.color = "red";
			inputdata.classList.add("error");
		} else {
			errorMessage.textContent = "";
			inputdata.classList.remove("error");
			// await checkDuplicate();
		}
	}
}

function isPasswordValid(password) {
	const lowercaseRegex = /[a-z]/;
	const uppercaseRegex = /[A-Z]/;
	const numberRegex = /[0-9]/;
	const specialCharacterRegex = /[!@#$%^&*()_+{}\[\]:;<>,.?~\\-]/;

	if (password.length < 8 || password.length > 25) {
		return false;
	}

	if (!lowercaseRegex.test(password)) {
		return false;
	}

	if (!uppercaseRegex.test(password)) {
		return false;
	}

	if (!numberRegex.test(password)) {
		return false;
	}

	if (!specialCharacterRegex.test(password)) {
		return false;
	}

	return true;
}


function isValidDate(dateString) {
	const dateParts = dateString.split('/');
	const year = parseInt(dateParts[0], 10);
	const month = parseInt(dateParts[1], 10);
	const day = parseInt(dateParts[2], 10);

	const date = new Date(year, month - 1, day); // Note: Month is zero-based

	return !isNaN(date) && date.getFullYear() === year && date.getMonth() === month - 1 && date.getDate() === day;
}

function hasErrors() {
	const errorMessages = document.querySelectorAll(".error-message");

	for (const errorMessage of errorMessages) {
		if (errorMessage.textContent.trim() !== "") {
			return true; // Error exists, return true
		}
	}

	return false; // No errors found, return false
}



async function validateAllFields() {
	const eventObject = { key: "", keyCode: 9 };
	await validateInput(eventObject, 'firstName', 'error-message1');
	await validateInput(eventObject, 'middleName', 'error-message2');
	await validateInput(eventObject, 'lastName', 'error-message3');
	await validateInput(eventObject, 'nameFurgana', 'error-message4');
	await validateInput(eventObject, 'emailId', 'error-message5');
	await validateInput(eventObject, 'dateOfBirth', 'error-message6');
	await validateInput(eventObject, 'mobileNo', 'error-message7');
	await validateInput(eventObject, 'nationality', 'error-message8');
	await validateInput(eventObject, 'employeeType-select', 'error-message9');
	await validateInput(eventObject, 'employeeRole-select', 'error-message10');
	await validateInput(eventObject, 'visaExpiry', 'error-message11');
	await validateInput(eventObject, 'city', 'error-message12');
	await validateInput(eventObject, 'state', 'error-message13');
	await validateInput(eventObject, 'postal', 'error-message14');
	await validateInput(eventObject, 'nearestStn', 'error-message15');
	await validateInput(eventObject, 'country', 'error-message16');
	await validateInput(eventObject, 'visa-type', 'error-message-visa');
	await validateInput(eventObject, 'nameofInstituteData', 'error-message24');
	await validateInput(eventObject, 'degreeData', 'error-message23');
	await validateInput(eventObject, 'majorData', 'error-message22');
	await validateInput(eventObject, 'datedata', 'error-message21');
	await validateInput(eventObject, 'languageDate', 'error-message25');
	await validateInput(eventObject, 'degreeCertData', 'error-message26');
	await validateInput(eventObject, 'datedataforLanguage', 'error-message27');
	await validateInput(eventObject, 'skillNameData', 'error-message28');
	await validateInput(eventObject, 'techExpData', 'error-message29');
	await validateInput(eventObject, 'Degree/CertFortechData', 'error-message30');
	await validateInput(eventObject, 'companyNameData', 'error-message31');
	await validateInput(eventObject, 'companyDeptData', 'error-message32');
	await validateInput(eventObject, 'companyDesignationData', 'error-message33')
	await validateInput(eventObject, 'datedataforTechSkill', 'error-message101')
	await validateInput(eventObject, 'personalEmailId', 'error-messagePersonalEmail')
	await validateInput(eventObject, 'panCardNo', 'error-messagePan')
	await validateInput(eventObject, 'workPlaceData', 'error-message38')
	validatePrjNull();


	onkeydown = "validateInput(event, 'firstName', 'error-message1')"
	console.log("haserror " + hasErrors())
	if (!hasErrors()) {
		document.getElementById("myForm").submit()
	}
	else {
		window.scrollTo(0, 0);
	}

}

function deleteEmpEducation() {
	console.log("deleteEmpEducation function called");
	const eventObject = { key: "", keyCode: 9 };
	validateInput(eventObject, 'nameofInstituteData', 'error-message24');
	validateInput(eventObject, 'degreeData', 'error-message23');
	validateInput(eventObject, 'majorData', 'error-message22');
}
function validatePrjNull() {
	console.log('check for the project null field')

	let projectName = document.getElementsByClassName("projectNameData");
	let workLocation = document.getElementsByClassName("workPlaceData")
	let projectStartTime = document.getElementsByClassName("startDate")
	let projectEndTime = document.getElementsByClassName("endDate")


	for (let i = 0; i < projectName.length; i++) {

		console.log('================start================= ' + projectStartTime[i].value)
		console.log('================end================= ' + projectEndTime[i].value)

		if (projectName[i].value.trim() != '') {
			/*if (workLocation[i].value.trim() == '') {
				document.getElementById("error-message-PrjValid").innerHTML = "Please Select the project Work Place";
				workLocation[i].classList.add('error-fields');

			}*/
			if (projectStartTime[i].value.trim() == '' || projectEndTime[i].value.trim() == '') {
				document.getElementById("error-message100").innerHTML = "Please Select the project Start Date and End Date";
				if (projectStartTime[i].value.trim() == '') {
					projectStartTime[i].classList.add('error-fields');
				}
				if (projectEndTime[i].value.trim() == '') {
					projectEndTime[i].classList.add('error-fields');
				}
				console.log('true start time')

			} else {
				validateProjectDates(0)
			}
		}
		else {
			workLocation[i].classList.remove('error-fields');
			document.getElementById("error-message-PrjValid").innerHTML = ""
		}
	}
}
function validateProjectDates(numb) {
	let valflag = numb
	console.log('value ============= ' + valflag)
	let timePeriodFromInput = document.getElementsByClassName("startDate")
	let timePeriodToInput = document.getElementsByClassName("endDate")
	let projectName = document.getElementsByClassName("projectNameData")
	for (let k = 0; k < timePeriodFromInput.length; k++) {

		let flag = 0;
		/*if (timePeriodFromInput[k].value != null && timePeriodFromInput[k].value != '') {

			if (!isValidDate(timePeriodFromInput[k].value)) {
				document.getElementById("error-message100").innerHTML = "Invalid Project start date";
				timePeriodFromInput[k].classList.add('error-fields');
				console.log('error flag' + flag);
				break;
			}
			else {
				timePeriodFromInput[k].classList.remove('error-fields');
				document.getElementById("error-message100").innerHTML = ""
				console.log('correct flag' + flag);
				flag = 1;
			}
		}
		if (timePeriodToInput[k].value != null && timePeriodToInput[k].value != '') {
			if (!isValidDate(timePeriodToInput[k].value)) {
				document.getElementById("error-message100").innerHTML = "Invalid Project End date";
				timePeriodToInput[k].classList.add('error-fields');
				break;
			} else {

				timePeriodFromInput[k].classList.remove('error-fields');
				document.getElementById("error-message100").innerHTML = ""
				flag = 1;
			}
		}*/

		if (flag == 0) {
			if (
				(timePeriodFromInput[k].value == null || timePeriodFromInput[k].value == '') ||
				(timePeriodToInput[k].value == null || timePeriodToInput[k].value == '')
			) {
				console.log('both dates are empty ======================')
				if (projectName[k].value != null && projectName[k].value != '') {
					document.getElementById("error-message100").innerHTML = "Please Select the project Start Date and End Date !!";
					if ((timePeriodFromInput[k].value == null || timePeriodFromInput[k].value == '') &&
						(timePeriodToInput[k].value == null || timePeriodToInput[k].value == '')) {
						timePeriodFromInput[k].classList.add('error-fields');
						timePeriodToInput[k].classList.add('error-fields');

					}
					else if (timePeriodFromInput[k].value == '') {
						timePeriodFromInput[k].classList.add('error-fields');
						timePeriodToInput[k].classList.remove('error-fields');
						console.log('Start date is empty ======================')

					}
					else if (timePeriodToInput[k].value == '') {
						timePeriodToInput[k].classList.add('error-fields');
						timePeriodFromInput[k].classList.remove('error-fields');
						console.log('End date is empty ======================')

					}
				}

			} else if (timePeriodFromInput[k].value != null && timePeriodToInput[k].value != null && new Date(timePeriodFromInput[k].value)
				> new Date(timePeriodToInput[k].value)) {
				timePeriodToInput[k].classList.add('error-fields');
				timePeriodFromInput[k].classList.add('error-fields');
				document.getElementById("error-message101").innerHTML = "invalid Project Duration"


			} else {
				timePeriodToInput[k].classList.remove('error-fields');
				timePeriodFromInput[k].classList.remove('error-fields');
				document.getElementById("error-message100").innerHTML = ""
			}
		} else {

			timePeriodToInput[k].classList.remove('error-fields');
			timePeriodFromInput[k].classList.remove('error-fields');
			document.getElementById("error-message100").innerHTML = ""

		}
	}
}


let pastDateOfJoiningInput = document.getElementsByClassName("pastDoj")
let pastReleaseDateInput = document.getElementsByClassName("pastRel")

function validateDates() {
	let pastDateOfJoiningInput = document.getElementsByClassName("pastDoj")
	let pastReleaseDateInput = document.getElementsByClassName("pastRel")
	console.log("LENGTHHHHH of doj...." + pastDateOfJoiningInput.length)
	console.log("LENGTHHHHH of rel...." + pastReleaseDateInput.length)
	let x = [];
	let flag = 0
	let totalExperience = 0
	for (let j = 0; j < pastDateOfJoiningInput.length; j++) {

		console.log("entered loop");
		if (pastDateOfJoiningInput[j].value != null || pastReleaseDateInput[j].value != null) {
			if (pastDateOfJoiningInput[j].value != null && pastDateOfJoiningInput[j].value != "" && pastReleaseDateInput[j].value != null && pastReleaseDateInput[j].value != "" && (new Date(pastDateOfJoiningInput[j].value) > new Date(pastReleaseDateInput[j].value))) {
				x.push(pastReleaseDateInput[j])
				x.push(pastDateOfJoiningInput[j])
				document.getElementById("error-message17").innerHTML = "Joining date should be before release date";
				flag = 1
				break;
			}
			for (let k = 0; k != j && k < pastDateOfJoiningInput.length; k++) {
				if (pastDateOfJoiningInput[k].value != null || pastReleaseDateInput[k].value != null) {
					if (
						(new Date(pastDateOfJoiningInput[j].value) >= new Date(pastDateOfJoiningInput[k].value) && new Date(pastDateOfJoiningInput[j].value) <= new Date(pastReleaseDateInput[k].value)) ||
						(new Date(pastReleaseDateInput[j].value) >= new Date(pastDateOfJoiningInput[k].value) && new Date(pastReleaseDateInput[j].value) <= new Date(pastReleaseDateInput[k].value)) ||
						(new Date(pastDateOfJoiningInput[k].value) >= new Date(pastDateOfJoiningInput[j].value) && new Date(pastDateOfJoiningInput[k].value) <= new Date(pastReleaseDateInput[j].value)) ||
						(new Date(pastReleaseDateInput[k].value) >= new Date(pastDateOfJoiningInput[j].value) && new Date(pastReleaseDateInput[k].value) <= new Date(pastReleaseDateInput[j].value))
					) {
						console.log("Entered Error")
						x.push(pastReleaseDateInput[j])
						x.push(pastDateOfJoiningInput[j])
						x.push(pastReleaseDateInput[k])
						x.push(pastDateOfJoiningInput[k])
						pastReleaseDateInput[k].classList.add('error-fields');
						pastDateOfJoiningInput[k].classList.add('error-fields');
						pastReleaseDateInput[j].classList.add('error-fields');
						pastDateOfJoiningInput[j].classList.add('error-fields');
						document.getElementById("error-message17").innerHTML = "Dates Overlap"
						flag = 2
						break
					}
					else {
						pastReleaseDateInput[k].classList.remove('error-fields');
						pastDateOfJoiningInput[k].classList.remove('error-fields');
						pastReleaseDateInput[j].classList.remove('error-fields');
						pastDateOfJoiningInput[j].classList.remove('error-fields');

					}
				}
			}
		}
	}
	const dateRanges = [];
	let count = 0
	let relrel = null
	// Loop through all past date input fields
	for (let i = 0; i < pastDateOfJoiningInput.length; i++) {
		const joiningDate = pastDateOfJoiningInput[i].value;
		const releaseDate = pastReleaseDateInput[i].value;

		let flag1 = 0;
		if (joiningDate != null && joiningDate != "") {
			let relDate = null
			if (releaseDate != null && releaseDate != "") {
				relDate = releaseDate;
				flag1 = 1
				if (dateRanges.some(range => range.joining === joiningDate && range.release === releaseDate)) {
					//errorElement.textContent = 'Date ranges overlap. Please adjust your Joining date and Release Date ranges.';
					return;
				}
			} else {
				count++
				if (count == 1) {
					flag1 = 2
					relDate = new Date();
					relrel = pastReleaseDateInput[i]
				} else {
					x.push(relrel)
					x.push(pastReleaseDateInput[i])
					flag = 3
					break;
				}
			}
			// Check if the time period is the same as any previous entry

			const experience = parseFloat(calculateExperience(joiningDate, relDate, flag1));
			totalExperience += experience;
			// Store the date range for overlap check
			dateRanges.push({ joining: joiningDate, release: relDate });

		}
	}

	for (let i = 0; i < dateRanges.length; i++) {
		for (let j = i + 1; j < dateRanges.length; j++) {
			const range1 = dateRanges[i];
			const range2 = dateRanges[j];

			if (
				// Add the conditions for overlap between range1 and range2 here
				(new Date(range1.joining) > new Date(range2.joining) && new Date(range1.joining) < new Date(range2.release)) ||
				(new Date(range1.release) > new Date(range2.joining) && new Date(range1.release) < new Date(range2.release)) ||
				(new Date(range2.joining) > new Date(range1.joining) && new Date(range2.joining) < new Date(range1.release)) ||
				(new Date(range2.release) > new Date(range1.joining) && new Date(range2.release) < new Date(range1.release)) ||
				// Check if range1.release is the same as range2.joining
				(new Date(range1.release) === new Date(range2.joining)) ||
				// Check if range2.release is the same as range1.joining
				(new Date(range2.release) === new Date(range1.joining))
			) {
				// Dates overlap, display an error message and return
				//errorElement.textContent = 'Date ranges overlap. Please adjust your Joining date and Release Date ranges.';
				return;
			}
		}
	}

	// Update the "totalExperience" input field
	if (x.length != 0) {
		if (flag == 3)
			document.getElementById("error-message17").innerHTML = "Please check release dates";
		else if (flag == 2)
			document.getElementById("error-message17").innerHTML = "invalid date or Dates Overlap"
		else if (flag == 1)
			document.getElementById("error-message17").innerHTML = "Joining date should be before release date";


	} else {
		document.getElementById('totalExperience').value = totalExperience.toFixed(1) + ' Years';

		document.getElementById("error-message17").innerHTML = ""
	}
	x.forEach(i => {
		i.classList.add('error-fields');
	})
}





updateTotalExperience();
// Function to update and display the total experience
function calculateExperience(joiningDate, releaseDate, flag1) {
	console.log("FLAGGGG>>>>" + flag1)
	const partsJoining = joiningDate.split('/');
	const yearJoining = parseInt(partsJoining[0]);
	const monthJoining = parseInt(partsJoining[1]) - 1; // Month is 0-based in JavaScript
	const dayJoining = parseInt(partsJoining[2]);
	const joiningDateObj = new Date(yearJoining, monthJoining, dayJoining);

	let partsRelease = null;
	let yearRelease = null
	let monthRelease = null  // Month is 0-based in JavaScript
	let dayRelease = null
	let releaseDateObj = null;
	if (flag1 == 1) {
		partsRelease = releaseDate.split('/');

		yearRelease = parseInt(partsRelease[0]);
		monthRelease = parseInt(partsRelease[1]) - 1; // Month is 0-based in JavaScript
		dayRelease = parseInt(partsRelease[2]);
		releaseDateObj = new Date(yearRelease, monthRelease, dayRelease);
	} else if (flag1 == 2) {
		releaseDateObj = releaseDate
	}

	// Calculate the difference in years
	const yearDiff = releaseDateObj.getFullYear() - joiningDateObj.getFullYear();

	// Calculate the difference in months
	const monthDiff = releaseDateObj.getMonth() - joiningDateObj.getMonth();

	// Calculate the total years of experience, including months
	const experience = yearDiff + (monthDiff / 12);

	return experience.toFixed(1); // Round to 1 decimal place
}
function updateTotalExperience() {
	const pastDateInputsJoining = document.querySelectorAll('.pastDoj');
	const pastDateInputsRelease = document.querySelectorAll('.pastRel');
	const errorElement = document.getElementById('error-message39');

	// Reset total experience and clear the error message
	totalExperience = 0;
	errorElement.textContent = '';

	// Create an array to store date ranges for overlap check
	const dateRanges = [];
	let count = 0
	let relrel = null
	// Loop through all past date input fields
	for (let i = 0; i < pastDateInputsJoining.length; i++) {
		const joiningDate = pastDateInputsJoining[i].value;
		const releaseDate = pastDateInputsRelease[i].value;
		pastDateInputsJoining[i].classList.remove('error-fields')
		pastDateInputsRelease[i].classList.remove('error-fields')
		let flag1 = 0;
		if (joiningDate != null && joiningDate != "") {
			let relDate = null
			if (releaseDate != null && releaseDate != "") {
				relDate = releaseDate;
				flag1 = 1
				if (dateRanges.some(range => range.joining === joiningDate && range.release === releaseDate)) {
					//errorElement.textContent = 'Date ranges overlap. Please adjust your Joining date and Release Date ranges.';
					return;
				}
			} else {
				count++
				if (count == 1) {
					flag1 = 2
					relDate = new Date();
					relrel = pastDateInputsRelease[i]
				} else {
					pastDateInputsRelease[i].classList.add('error-fields')
					relrel.classList.add('error-fields')
					errorElement.textContent = 'Please check release dates';

				}
			}
			// Check if the time period is the same as any previous entry

			const experience = parseFloat(calculateExperience(joiningDate, relDate, flag1));
			totalExperience += experience;
			// Store the date range for overlap check
			dateRanges.push({ joining: joiningDate, release: relDate });

		}
	}

	for (let i = 0; i < dateRanges.length; i++) {
		for (let j = i + 1; j < dateRanges.length; j++) {
			const range1 = dateRanges[i];
			const range2 = dateRanges[j];

			if (
				// Add the conditions for overlap between range1 and range2 here
				(new Date(range1.joining) > new Date(range2.joining) && new Date(range1.joining) < new Date(range2.release)) ||
				(new Date(range1.release) > new Date(range2.joining) && new Date(range1.release) < new Date(range2.release)) ||
				(new Date(range2.joining) > new Date(range1.joining) && new Date(range2.joining) < new Date(range1.release)) ||
				(new Date(range2.release) > new Date(range1.joining) && new Date(range2.release) < new Date(range1.release)) ||
				// Check if range1.release is the same as range2.joining
				(new Date(range1.release) === new Date(range2.joining)) ||
				// Check if range2.release is the same as range1.joining
				(new Date(range2.release) === new Date(range1.joining))
			) {
				// Dates overlap, display an error message and return
				//errorElement.textContent = 'Date ranges overlap. Please adjust your Joining date and Release Date ranges.';
				return;
			}
		}
	}

	// Update the "totalExperience" input field
	document.getElementById('totalExperience').value = totalExperience.toFixed(1) + ' Years';
}

// Add event listener for changes in any past date input fields
//document.addEventListener('change', function(event) {
//	if (event.target.classList.contains('pastDateOfJoining1') || event.target.classList.contains('pastReleaseDate1')) {
//		updateTotalExperience();
//	}
//});

// Add event listener for delete button clicks
document.addEventListener('click', function(event) {
	if (event.target.classList.contains('btn-delete')) {
		const row = event.target.closest('tr'); // Find the parent row
		if (row) {
			row.remove(); // Remove the row
			updateTotalExperience(); // Recalculate the total experience
		}
	}
});






function validateTimePeriodValue(prop) {
	for (let k = 0; k < timePeriodFromInputValue.length; k++) {
		if (timePeriodFromInputValue[k].value != null && timePeriodToInputValue[k].value != null && new Date(timePeriodFromInputValue[k].value) > new Date(timePeriodToInputValue[k].value)) {
			// Add error-field class to the input fields with invalid values
			timePeriodFromInputValue[k].classList.add('error-fields');
			timePeriodToInputValue[k].classList.add('error-fields');

			prop.push("The 'From' date must be earlier than 'To' date. Please adjust your date range.");
			break;
		} else {
			// Remove error-field class from the input fields with valid values
			timePeriodFromInputValue[k].classList.remove('error-fields');
			timePeriodToInputValue[k].classList.remove('error-fields');
		}
	}
}


function clearEdu(x) {
	const eventObject = { key: "", keyCode: 9 };
	if (x == 0) {
		document.getElementById('instituteNameForEdu').value = ''
		document.getElementById('instituteNameForEdu').classList.remove("error")
		document.getElementById('degreeForEdu').value = ''
		document.getElementById('degreeForEdu').classList.remove("error")
		document.getElementById('majorForEdu').value = ''
		document.getElementById('majorForEdu').classList.remove("error")
		document.getElementById('yearOfPassingForEdu').value = ''
	} else if (x > 0) {
		document.getElementById('instituteNameForEdu-' + x).value = ''
		document.getElementById('instituteNameForEdu-' + x).classList.remove("error")
		document.getElementById('degreeForEdu-' + x).value = ''
		document.getElementById('degreeForEdu-' + x).classList.remove("error")
		document.getElementById('majorForEdu-' + x).value = ''
		document.getElementById('majorForEdu-' + x).classList.remove("error")
		document.getElementById('yearOfPassingForEdu-' + x).value = ''
	}
	validateInput(eventObject, 'nameofInstituteData', 'error-message24')
	validateInput(eventObject, 'degreeData', 'error-message23');
	validateInput(eventObject, 'majorData', 'error-message22');
}


function clearLanguage(x) {
	if (x == 0) {
		document.getElementById('languageName').value = ''
		document.getElementById('speaking').value = 'Select'
		document.getElementById('reading').value = 'Select'
		document.getElementById('writing').value = 'Select'
		document.getElementById('drgreeCert').value = ''
		document.getElementById('languageYOP').value = ''
	} else if (x > 0) {
		document.getElementById('languageName-' + x).value = ''
		document.getElementById('speaking-' + x).value = 0
		document.getElementById('reading-' + x).value = 0
		document.getElementById('writing-' + x).value = 0
		document.getElementById('drgreeCert-' + x).value = ''
		document.getElementById('languageYOP-' + x).value = ''
	}
}

function clearTechenicalSkill(x) {
	if (x == 0) {
		document.getElementById('techType').value = ''
		document.getElementById('skillsName').value = ''
		document.getElementById('selectOption').value = ''
		document.getElementById('techExperienece').value = ''
		document.getElementById('degree/cert').value = ''
		document.getElementById('techSkillYOP').value = ''
	} else if (x > 0) {
		document.getElementById('techanicalType-' + x).value = ''
		document.getElementById('skillName-' + x).value = ''
		document.getElementById('techLevel-' + x).value = ''
		document.getElementById('techExp-' + x).value = ''
		document.getElementById('techDegree/cert-' + x).value = ''
		document.getElementById('techYearOfPassing-' + x).value = ''
	}
}

function clearPastEmployment(x) {
	if (x == 0) {
		document.getElementById('companyName').value = ''
		document.getElementById('companyDept').value = ''
		document.getElementById('companyDesignation').value = ''
		document.getElementById('pastDateOfJoining').value = ''
		document.getElementById('pastReleaseDate').value = ''
	} else if (x > 0) {
		document.getElementById('companyName-' + x).value = ''
		document.getElementById('companyDept-' + x).value = ''
		document.getElementById('companyDesignation-' + x).value = ''
		document.getElementById('pastDateOfJoining-' + x).value = ''
		document.getElementById('pastReleaseDate-' + x).value = ''
	}
}


function clearIndi(x) {
	if (x == 0) {
		document.getElementById('projectName').value = ''
		document.getElementById('client').value = ''
		document.getElementById('industry').value = ''
		document
			.getElementById('timePeriodFrom').value = ''
		document
			.getElementById('timePeriodTo').value = ''
		document.getElementById('salesManagerId').value = ''
		document.getElementById('role').value = ''
		document.getElementById('projectExp0.noOfPeople').value = ''

		document.getElementById('projectExp0.workplace').value = ''

		document.getElementById('prjDescription').value = ''

		document.getElementById('techDescription').value = ''

	} else if (x > 0) {
		document.getElementById('projectName-' + x).value = ''
		document.getElementById('client-' + x).value = ''
		document.getElementById('industry-' + x).value = ''
		document
			.getElementById('projectTimeFrom-' + x).value = ''
		document
			.getElementById('projectTimeTo-' + x).value = ''
		document.getElementById('select-selectSalesManager-' + x).value = ''
		document.getElementById('role-' + x).value = ''
		document.getElementById('noOfPeople-' + x).value = ''
		document.getElementById('workplace-' + x).value = ''
		document.getElementById('prjDescription-' + x).value = ''
		document.getElementById('techDesc-' + x).value = ''
	}
}

function validateDOB() {
	let flag1 = 0
	let dates = document.getElementById("dateOfBirth");
	let errorMessage = document.getElementById('error-message6');

	if (dates != null) {
		let x = dates.value
		if (new Date(x) > new Date()) {
			flag1 = 1
		} else if (parseFloat(calculateExperience(x, new Date(), 2)) < 18 || parseFloat(calculateExperience(x, new Date(), 2)) > 80) {
			flag1 = 2
		}
	}
	if (flag1 == 1) {
		errorMessage.textContent = "Please enter a valid DOB.";
		errorMessage.style.color = "red";
		dates.classList.add("error");
	} else if (flag1 == 2) {
		errorMessage.textContent = "Please enter a valid DOB. Age of the employeee must be 18 to 80 years.";
		errorMessage.style.color = "red";
		dates.classList.add("error");
	} else if (flag1 == 0) {
		dates.classList.remove("error")
	}
}

for (let x = 0; x < document.getElementsByClassName("datef").length; x++) {
	document.getElementsByClassName("datef")[x].addEventListener("change", function(event) {
		datevald(event)
	});
}
function datevald(event) {
	let ix = event.target;
	let inp = ix.previousElementSibling
	console.log(inp)
	// Check if the current row is even (contains "projectName")
	const selectedDate = new Date(ix.value);
	if (!isNaN(selectedDate.getTime())) {
		const formattedDate = selectedDate.getFullYear()
			+ '/'
			+ (selectedDate.getMonth() + 1).toString().padStart(2,
				'0') + '/'
			+ selectedDate.getDate().toString().padStart(2, '0');
		inp.value = formattedDate;
		console.log("formattedDate " + formattedDate)
		validateProjectDates()
		validateDates()
	} else {
		inp.value = "";
		validateProjectDates()
		validateDates()
	}
}

