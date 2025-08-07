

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






const form = document.getElementById("myForm1");
let x = 1


function educationAddButton() {

	const deleter = document.createElement("button");
	deleter.classList.add("btn")
	deleter.classList.add("btn-danger")
	deleter.classList.add("btn-prjExpdelete")
	deleter.classList.add("btn-list-delete")
	deleter.innerHTML = "<span style='margin-right: 8px;'></span> <i class='bi bi-trash-fill'></i>"
	deleter.style = "border: double;float: right;"
	if (document.getElementById("btn-clearEdu") != null)
		document.getElementById("btn-clearEdu").replaceWith(deleter);
	var newRowContent = `<tr><td style="width: 30px;"><label for="bulletLabe2" class="col-form-label"
														style="font-size: 15px; color: #062d73; text-align: center; width: 30px;"> </label></td><td><div class="row mb-4 rowFirstDiv"><p class="row-p"><label for="postal" class="col-sm-4 col-form-label" >Name of Institute</label></p><p class="row-p"><input type="text" id="instituteNameForEdu-${x}"+ name="nameOfInstitute"  maxlength="50" class="alphabets-space-dot-hypen" onblur="addErrorList()"/></p></div></td>`;
	newRowContent += `<td><div class="row mb-4"><p class="row-p" style="margin-right:30px;"><label for="postal" class="col-sm-4 col-form-label" style="margin-right:50px;">Degree</label></p><p class="row-p"><input type="text" id="degreeForEdu-${x}" name="degree" maxlength="15" class="alphabets-space-dot-hypen" onblur="addErrorList()" style="margin-right:50px;"/></p></div></td><td><div class="row mb-4"><p class="row-p"><label for="postal" class="col-sm-4 col-form-label" style="margin-right:50px;">Major</label></p><p class="row-p"><input type="text"  id="majorForEdu-${x}" name="major" maxlength="50" class="alphabets-space-dot-hypen" onblur="addErrorList()" style="margin-right:50px;"/></p></div></td><td><div class="row mb-4"><p class="row-p"><label for="postal" class="col-sm-4 col-form-label">Year of passing</label></p><p class="row-p" style="display: flex"><input type="text" id="yearOfPassingForEdu-${x}" placeholder="yyyy/mm/dd" name="yearOfPassing"  class="dobField datepicker-input" onblur="addErrorList()" maxlength="10"style="width: 170px;" readonly="readonly" /> <input
															type="date" class="datef" onchange="datevald(event)" id=""
															style="width: 22px; border: none" /></p></div></td><td><div><button type="button" class="btn btn-secondary btn-list" style="border: double; float: right;" id="btn-clearEdu" onclick="clearEdu(${x})"><span style="margin-right: 8px;"></span> <i class="bi bi-eraser-fill"></i></button></div></td></tr>`;
	//$(".updateEducationTable tbody").append(newRowContent);
	x++
	if (document.querySelector('#updateEducationTable tbody tr') != null && document.querySelector('#updateEducationTable tbody tr') != undefined) {
		let existingTbody = document.querySelector('#updateEducationTable tbody tr');
		existingTbody.insertAdjacentHTML('beforebegin', newRowContent);
	}
	else {
		let existingTbody = document.querySelector('#updateEducationTable tbody');
		existingTbody.innerHTML = newRowContent;
	}
	let y = 1
	$("#updateEducationTable tbody tr").each(function(index) {
		if (index != 0) {
			$(this).find("label[for='bulletLabe2']").text(y + '.');
			y++
		}
	});

}

$("#btn-addEducationRowforUpdate").click(educationAddButton);

$("#updateEducationTable").on("click", ".btn-prjExpdelete", function() {
	var deletedRow = $(this).closest("tr");
	var index = deletedRow.index();
	// Check if the current row is even (contains "projectName")

	deletedRow.remove();
	let y = 1
	let count = $("#updateEducationTable tbody tr").length
	console.log("count " + count)
	if (count == 0) {
		educationAddButton();
	} else {
		// Update the row numbers for all remaining rows
		$("#updateEducationTable tbody tr").each(function(index) {
			if (index != 0) {
				$(this).find("label[for='bulletLabe2']").text(y + '.');
				y++;
			}

		});
	}
	// Clear the specific error message
	const errorElement = document.getElementById("mobileNumberError");
	if (errorElement) {
		errorElement.textContent = '';
	}

});

function pastEmployerAddButton() {
	const deleter = document.createElement("button");
	deleter.classList.add("btn")
	deleter.classList.add("btn-danger")
	deleter.classList.add("btn-prjExpdelete")
	deleter.classList.add("btn-list-delete")
	deleter.innerHTML = "<span style='margin-right: 8px;'></span> <i class='bi bi-trash-fill'></i>"
	deleter.style = "border: double;float: right;"
	if (document.getElementById("btn-clearPastEmployment") != null)
		document.getElementById("btn-clearPastEmployment").replaceWith(deleter);
	var newRowContent = `<tr><td style="width: 30px;"><label for="bulletLabel5" class="col-form-label"
														style="font-size: 15px; color: #062d73; text-align: center; width: 30px;"> </label></td><td> <div class="row mb-4 rowFirstDiv"> <p class="row-p"><label for="postal" class="col-sm-3 col-form-label">Company Name</label> </p> <p class="row-p"><input type="text" id="companyName-${x}" name="pastCompanyName" maxlength="50" class="alphabets-space-dot-number" onblur="addErrorList()"  /> </p> </div> </td><td><div class="row mb-3 rowFirstDiv"> <p class="row-p "><label for="postal" class="col-sm-3 col-form-label">Department</label></p> <p class="row-p"><input type="text" maxlength="50" name="pastDepartment" id="companyDept-${x}" class="alphabets-space" onblur="addErrorList()" /> </p> </div> </td>`;
	newRowContent += ` <td> <div class="row mb-3"> <p class="row-p"><label for="postal" class="col-sm-3 col-form-label">Designation</label></p> <p class="row-p"><input type="text"  name="pastDesignation" id="companyDesignation-${x}" maxlength="50" class="alphabets-space-dot-number" onblur="addErrorList()" /> </p> </div> </td> <td> <div class="row mb-3"> <p class="row-p"><label for="pastDateOfJoining" class="col-sm-3 col-form-label">Date of Joining</label></p> <p class="row-p" style="display: flex"> <input type="text" name="pastDateOfJoining" placeholder="yyyy/mm/dd" maxlength="10"   class="pastDateOfJoining1 datepicker-input" id="pastDateOfJoining-${x}" onblur="addErrorList()" onchange="updateTotalExperience()"style="width: 170px;" readonly="readonly"/> <input
															type="date" class="datef" onchange="datevald(event)" id=""
															style="width: 22px; border: none" /> </p> </div> </td> <td> <div class="row mb-3"> <p class="row-p"><label for="pastReleaseDate" class="col-sm-3 col-form-label">Release Date</label></p> <p class="row-p" style="display: flex" ><input type="text"  placeholder="yyyy/mm/dd" id="pastReleaseDate-${x}" name="pastReleaseDate" class="pastReleaseDate1 datepicker-input" onblur="addErrorList()" onchange="updateTotalExperience()" maxlength="10"style="width: 170px;" readonly="readonly"/> <input
															type="date" class="datef" onchange="datevald(event)" id=""
															style="width: 22px; border: none" /></p> </div> </td><td><div><button type="button" class="btn btn-secondary btn-list" style="border: double; float: right;" id="btn-clearPastEmployment" onclick="clearPastEmployment(${x});updateTotalExperience();"><span style="margin-right: 8px;"></span> <i class="bi bi-eraser-fill"></i></button></div></td></tr>`;
	//$(".pastEmployerTableforUpdate tbody").append(newRowContent);
	x++
	if (document.querySelector('#pastEmployerTableforUpdate tbody tr') != null && document.querySelector('#pastEmployerTableforUpdate tbody tr') != undefined) {
		let existingTbody = document.querySelector('#pastEmployerTableforUpdate tbody tr');
		existingTbody.insertAdjacentHTML('beforebegin', newRowContent);
	}
	else {
		let existingTbody = document.querySelector('#pastEmployerTableforUpdate tbody');
		existingTbody.innerHTML = newRowContent;
	}
	let c = 1
	$("#pastEmployerTableforUpdate tbody tr").each(function(index) {
		if (index != 0) {
			$(this).find("label[for='bulletLabel5']").text(c + '.');
			c++
		}
	});


}

$("#btn-addPastEmplyerRowforUpdate").click(pastEmployerAddButton);

// js for project details.
$("#pastEmployerTableforUpdate").on("click", ".btn-prjExpdelete", function() {
	var deletedRow = $(this).closest("tr");
	var index = deletedRow.index();
	// Check if the current row is even (contains "projectName")

	deletedRow.remove();
	let c = 1
	let count = $("#pastEmployerTableforUpdate tbody tr").length
	if (count == 0) {
		pastEmployerAddButton();
	}
	// Update the row numbers for all remaining rows
	$("#pastEmployerTableforUpdate tbody tr").each(function(index) {
		if (index != 0) {
			$(this).find("label[for='bulletLabel5']").text(c + ".");

			c++
		}
	});
	// Clear the specific error message
	const errorElement = document.getElementById("mobileNumberError");
	if (errorElement) {
		errorElement.textContent = '';
	}
});

function languageAddButton() {

	const deleter = document.createElement("button");
	deleter.classList.add("btn")
	deleter.classList.add("btn-danger")
	deleter.classList.add("btn-prjExpdelete")
	deleter.classList.add("btn-list-delete")
	deleter.innerHTML = "<span style='margin-right: 8px;'></span> <i class='bi bi-trash-fill'></i>"
	deleter.style = "border: double;float: right;"

	if (document.getElementById("btn-clearLanguage") != null)
		document.getElementById("btn-clearLanguage").replaceWith(deleter);
	var newRowContent = `<tr><td style="width: 30px;"><label for="bulletLabel3" class="col-form-label"
														style="font-size: 15px; color: #062d73; text-align: center; width: 30px;"> </label></td><td><div class="row mb-3 rowFirstDiv"><p class="row-p"><label for="postal" class="col-sm-3 col-form-label">Language</label></p><p class="row-p"><input type="text" name="languageType" id="languageName-${x}" maxlength="12" class="firstName" onblur="addErrorList()" maxlength="12"/></p></div></td><td><div class="row mb-3"><p class="row-p"><label for="postal" class="col-sm-3 col-form-label">Speaking</label></p><p class="row-p"><select id="speaking-${x}" name="speaking" style="width: 187px; height: 30px;" ><option value=0>Select Speaking skills</option><option value=0>NA</option><option value=1>Beginner</option><option value=2>Intermediate</option><option value=3>Advanced</option></select></p></div></td><td><div class="row mb-3"><p class="row-p"><label for="postal" class="col-sm-3 col-form-label" >Reading</label></p><p class="row-p"><select id="reading-${x}" name="reading" style="width: 187px; height: 30px;" ><option value=0>Select Reading skills</option><option value=0>NA</option><option value=1>Beginner</option><option value=2>Intermediate</option><option value=3>Advanced</option></select></p></div></td><td><div class="row mb-3"><p class="row-p"><label for="postal" class="col-sm-3 col-form-label">Writing</label></p><p class="row-p"><select id="writing-${x}" name="writing" style="width: 187px; height: 30px;" ><option value=0>Select writing skills</option><option value=0>NA</option><option value=1>Beginner</option><option value=2>Intermediate</option><option value=3>Advanced</option></select></p></div></td><td><div class="row mb-3"><p class="row-p"><label for="postal" class="col-sm-3 col-form-label">Degree/Certification</label></p><p class="row-p"><input type="text" name="certification" maxlength="15" class="alphabets-space-dot-number" id="drgreeCert-${x}" onblur="addErrorList()"/></p></div></td><td><div class="row mb-3"><p class="row-p"><label for="postal" class="col-sm-3 col-form-label">Year of Passing</label></p><p class="row-p" style="display: flex"><input type="text" name="languageYearOfPassing" id="languageYOP-${x}" placeholder="yyyy/mm/dd" class="datepicker-input" maxlength="10"style="width: 170px;" readonly="readonly"/> <input
															type="date" class="datef" onchange="datevald(event)" id=""
															style="width: 22px; border: none" /></p></div></td><td><div><button type="button" class="btn btn-secondary btn-list" style="border: double; float: right;" id="btn-clearLanguage" onclick="clearLanguage(${x})"><span style="margin-right: 8px;"></span> <i class="bi bi-eraser-fill"></i></button></div></td></tr>`;
	//$(".languageSkillsTableforUpdate tbody").append(newRowContent);
	x++
	if (document.querySelector('#languageSkillsTableforUpdate tbody tr') != null && document.querySelector('#languageSkillsTableforUpdate tbody tr') != undefined) {
		let existingTbody = document.querySelector('#languageSkillsTableforUpdate tbody tr');
		existingTbody.insertAdjacentHTML('beforebegin', newRowContent);
	} else {
		let existingTbody = document.querySelector('#languageSkillsTableforUpdate tbody');
		existingTbody.innerHTML = newRowContent;
	}
	let c = 1
	$("#languageSkillsTableforUpdate tbody tr").each(function(index) {
		if (index != 0) {
			$(this).find("label[for='bulletLabel3']").text(c + '.');
			c++
		}
	});

}
$("#btn-addLanguageSkillsRowforUpdate").click(languageAddButton);

$("#languageSkillsTableforUpdate").on("click", ".btn-prjExpdelete", function() {
	var deletedRow = $(this).closest("tr");
	var index = deletedRow.index();

	deletedRow.remove();
	let c = 1
	let count = $("#languageSkillsTableforUpdate tbody tr").length
	if (count == 0) {
		languageAddButton();
	}
	$("#languageSkillsTableforUpdate tbody tr").each(function(index) {
		if (index != 0) {
			$(this).find("label[for='bulletLabel4']").text(c + '.');

			c++
		}
	});
	// Clear the specific error message
	const errorElement = document.getElementById("mobileNumberError");
	if (errorElement) {
		errorElement.textContent = '';
	}
});

function technicalSkillsAddButton() {
	const deleter = document.createElement("button");
	deleter.classList.add("btn")
	deleter.classList.add("btn-danger")
	deleter.classList.add("btn-prjExpdelete")
	deleter.classList.add("btn-list-delete")
	deleter.innerHTML = "<span style='margin-right: 8px;'></span> <i class='bi bi-trash-fill'></i>"
	deleter.style = "border: double;float: right;"

	if (document.getElementById("btn-clearTechenicalSkill") != null)
		document.getElementById("btn-clearTechenicalSkill").replaceWith(deleter);
	var newRowContent = `<tr><td style="width: 30px;"><label for="bulletLabel4" class="col-form-label"
														style="font-size: 15px; color: #062d73; text-align: center; width: 30px;"> </label></td><td><div class="row mb-3 rowFirstDiv"><p class="row-p"><label for="postal" class="col-sm-3 col-form-label">Type</label></p><p class="row-p"><label for="bulletLabel" class="col-form-label" style="font-size: 20px;color: #062d73;"></label><select id="techanicalType-${x}" name="skillType" style="height:30px; width:197px;"><option value="">Select Technical Type </option><option value="Programming Language">Programming Language</option><option value="Operating System">Operating System</option><option value="Framework">Framework</option><option value="Server">Server</option><option value="Database">Database </option><option value="Web Services">Web Services</option><option value="IDE">IDE</option><option value="Management Tools">Management Tools</option><option value="Designing Tools">Designing Tools</option><option value="Others">Others</option></select></p></div></td><td><div class="row mb-3"><p class="row-p"><label for="postal" class="col-sm-3 col-form-label">Skill Name</label></p><p class="row-p"><input type="text" name="skillName" class="alphabets-space-dot-hypen" maxlength="12" onblur="addErrorList()" id="skillName-${x}" /></p></div></td><td><div class="row mb-3"><p class="row-p"><label for="postal" class="col-sm-3 col-form-label">Level</label></p><p class="row-p"><select name="skillLevel" style="width: 198px; height: 30px;" id="techLevel-${x}"><option value="0">Select level</option>
															<option value="0">No Work Experience</option>
															<option value="1">Begineer</option>
															<option value="2">Intermediate</option>
															<option value="3">Advanced</option></select></p></div></td><td><div class="row mb-3"><p class="row-p"><label for="postal" class="col-sm-3 col-form-label">Experience</label></p><p class="row-p"><input name="experience" type="text" id="techExp-${x}" class="experience" onblur="addErrorList()" maxlength="8" /></p></div></td><td><div class="row mb-3"><p class="row-p"><label for="postal" class="col-sm-3 col-form-label">Degree/Certification</label></p><p class="row-p"><input type="text" name="degreeCert" class="alphabets-space-dot-number" id="techDegree/cert-${x}" onblur="addErrorList()" maxlength="15"/></p></div></td><td><div class="row mb-3"><p class="row-p"><label for="postal" class="col-sm-3 col-form-label">Year of passing</label></p><p class="row-p" style="display: flex"><input type="text" name="techYearOfPassing" id="techYearOfPassing-${x}" placeholder="yyyy/mm/dd" class="datepicker-input" style="width: 170px;" readonly="readonly" /> <input
															type="date" class="datef" onchange="datevald(event)" id=""
															style="width: 22px; border: none" /></p></div></td><td><div><button type="button" class="btn btn-secondary btn-list" style="border: double; float: right;" id="btn-clearTechenicalSkill" onclick="clearTechenicalSkill(${x})"><span style="margin-right: 8px;"></span> <i class="bi bi-eraser-fill"></i></button></div></td></tr>`;
	//$(".technicalSkillsTableforUpdate tbody").append(newRowContent);
	x++
	if (document.querySelector('#technicalSkillsTableforUpdate tbody tr') != null && document.querySelector('#technicalSkillsTableforUpdate tbody tr') != undefined) {
		let existingTbody = document.querySelector('#technicalSkillsTableforUpdate tbody tr');
		existingTbody.insertAdjacentHTML('beforebegin', newRowContent);
	}
	else {
		let existingTbody = document.querySelector('#technicalSkillsTableforUpdate tbody');
		existingTbody.innerHTML = newRowContent;
	}
	let c = 1
	$("#technicalSkillsTableforUpdate tbody tr").each(function(index) {
		if (index != 0) {
			$(this).find("label[for='bulletLabel4']").text(c + '.');
			c++
		}
	});

}
$("#btn-addTechnicalSkillsRowforUpdate").click(technicalSkillsAddButton);

$("#technicalSkillsTableforUpdate").on("click", ".btn-prjExpdelete", function() {
	var deletedRow = $(this).closest("tr");
	var index = deletedRow.index();
	// Check if the current row is even (contains "projectName")

	deletedRow.remove();
	let c = 1
	let count = $("#technicalSkillsTableforUpdate tbody tr").length
	if (count == 0) {
		technicalSkillsAddButton();
	}
	// Update the row numbers for all remaining rows
	$("#technicalSkillsTableforUpdate tbody tr").each(function(index) {
		if (index != 0) {
			$(this).find("label[for='bulletLabel4']").text(c + '.');

			c++
		}
	});
	// Clear the specific error message
	const errorElement = document.getElementById("mobileNumberError");
	if (errorElement) {
		errorElement.textContent = '';
	}
});


function projectAddButton() {
	let clients1 = document.getElementById('client-list').value.split(/[,[\]]+/);
	let clients = clients1.filter(item => item.trim() !== '');
	var salesManagers1 = document.getElementById('salesmanager-list').value.split(/[,[\]]+/);
	var salesManagers = salesManagers1.filter(item => item.trim() !== '');
	var salesManagersids1 = document.getElementById('sales-ids').value.split(/[,[\]]+/);
	var salesManagersids = salesManagersids1.filter(item => item.trim() !== '');
	var clientsids1 = document.getElementById('client-ids').value.split(/[,[\]]+/);
	var clientsids = clientsids1.filter(item => item.trim() !== '');

	const deleter = document.createElement("button");
	deleter.classList.add("btn")
	deleter.classList.add("btn-danger")
	deleter.classList.add("btn-prjExpdelete")
	deleter.classList.add("btn-list-delete")
	deleter.innerHTML = "<span style='margin-right: 8px;'></span> <i class='bi bi-trash-fill'></i>"
	deleter.style = "border: double;float: right;"
	if (document.getElementById("btn-clear1") != null)
		document.getElementById("btn-clear1").replaceWith(deleter);

	var newRowContent = `<tr class="projectExpRow"><td
												style="width: 30px;">
													<label for="bulletLabel" class="col-form-label"
														style="font-size: 15px; color: #062d73; text-align: center; width: 30px;"> </label>
												</td><td valign="top" ><div class="row mb-3 "><p class="row-p" ><label for="projectName" class="col-sm-3 col-form-label"> Project Name </label></p><p class="row-p" > <input type="text" id="projectName-${x}" name="projectName" class="projectNameData"  onblur="projectNameCheck(${x})"}" maxlength="50"></p></div></td><td valign="top" ><div class="row mb-3"><p class="row-p"><label for="clientName"class="col-sm-3 col-form-label">Client Name</label></p><p class="row-p"><select style="width: 190px; height: 30px;display: flex;" id="client-${x}" name="clientId" class = "check-${x}">`
	newRowContent += `<option value = "" >Select Client</option>`
	for (let i = 0; i < clients.length; i++) {
		newRowContent += `<option value = ${clientsids[i]} > ${clients[i]} </option>`
	}
	newRowContent += `</select><input type="checkbox" class="hasOthersCheckbox" id="hasOthersCheckbox" > <input type="hidden" class = "clientCheckBoxName" id="" name="clientCheckBox" value = "0"> <label for="hasOthersCheckbox">Has Others</label> </p></div></td><td valign="top" ><div class="row mb-3"><label for="domain"class="col-sm-3 col-form-label">Industry/Domain</label><p class="row-p"><input type="text" name ="industry" id="industry-${x}" class="check-${x}" maxlength="50"  /></p></div></td>`;
	newRowContent += `<td valign="top" ><div class="row mb-3"><p class="row-p"><label for="salesManager"class="col-sm-3 col-form-label">Sales Manager</label></p><p class="row-p"><select name="salesManagerId" id="select-selectSalesManager-${x}"class="selectField check-${x}" ><option value="">Select Sales Manager</option>`;
	for (let i = 0; i < salesManagers.length; i++) {
		newRowContent += `<option value = ${salesManagersids[i]} > ${salesManagers[i]} </option>`
	}
	newRowContent += `<option value="">Others </option>`;
	newRowContent += `</select></p></div></td><td valign="top" ><div class=""><p class="row-p"><label for="timePeriod"class="col-sm-3 col-form-label">Time Period <span style="color: red;">*</span></label></p><p class="row-p" style="display: flex"><input type="text" placeholder = "yyyy/mm/dd" class="dobField timePeriodFrom2 check-${x} datepicker-input" id="projectTimeFrom-${x}" name="projectTimeFrom" onchange="multierror()" maxlength="10" style="width: 170px;" readonly="readonly" /> <input
															type="date" class="datef" onchange="datevald(event)" id=""
															style="width: 22px; border: none" /> ~<input type="text" placeholder="yyyy/mm/dd" class="dobField timePeriodTo timePeriodTo2 check-${x} datepicker-input" id="projectTimeTo-${x}" name="projectTimeTo" onchange="multierror()" maxlength="10"style="width: 170px;" readonly="readonly"/> <input
															type="date" class="datef" onchange="datevald(event)" id=""
															style="width: 22px; border: none" /></p></div></td><td><div>
													<button type="button"
														class="btn btn-secondary btn-list"
														style="border: double; float: right;"
														id="btn-clear1" onclick="clearIndi(${x})"><span style="margin-right: 8px;"></span> <i class="bi bi-eraser-fill"></i></button>
												</div></td></tr>`
	newRowContent += `<tr><td style="width: 30px;"></td><td valign="top" ><div class="row mb-3"><p class="row-p" ><label for="projectRole"class="col-sm-3 col-form-label">Role</label></p><p class="row-p" ><input type="text" id="role-${x}" name="role" class ="check-${x}"}" maxlength="50" ></p></div></td><td valign="top" ><div class="row mb-3"><p class="row-p"><label for="noOfPeople"class="col-sm-3 col-form-label">No. of People</label></p><p class="row-p"><input type="text" id="noOfPeople-${x}" name="numberOfPeople" class="check-${x}"}" maxlength="10"></p></div></td><td valign="top"><div class="row mb-3"><p class="row-p"><label for="workPlace"class="col-sm-3 col-form-label">Work Place <span style="color: red;">*</span></label></p><p class="row-p"><select id="workplace-${x}" name="workPlace" class="check-${x} selectField workPlace"onblur="addErrorList()" ><option value="">Select Work Location</option><option value="India">India</option><option value="Japan">Japan</option></select></p></div></td><td valign="top" ><div class="row mb-3"><p class="row-p"><label for="projectDetails"class="col-sm-3 col-form-label">Project Details</label></p><p class="row-p"><textarea id="prjDescription-${x}" rows="2" cols="" class="check-${x}" style="height: 60px;width: 300px;" name="projectDetail" maxlength="500" ></textarea></p></div></td><td valign="top" ><div class="row mb-3"><p class="row-p" ><label for="technicalDescri"class="col-sm-3 col-form-label ">TechnicalDescription</label></p><p class="row-p"><textarea id="techDesc-${x}" name="technicalDescription" rows="4" cols="50" class="check-${x}"style="height: 60px;width: 300px;" maxlength="500"></textarea></p></div></td></tr>`
	x++
	if (document.querySelector('#projectExpDetailsTableUpdate tbody tr') != null && document.querySelector('#projectExpDetailsTableUpdate tbody tr') != undefined) {
		let existingTbody = document.querySelector('#projectExpDetailsTableUpdate tbody tr');
		existingTbody.insertAdjacentHTML('beforebegin', newRowContent);
	}
	else {
		let existingTbody = document.querySelector('#projectExpDetailsTableUpdate tbody');
		existingTbody.innerHTML = newRowContent;
	}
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
				inputField.setAttribute('name', 'clientId');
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
				select.setAttribute('name', 'clientId');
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


}
$("#btn-addProjectWorkExpRowUpdate").click(projectAddButton);

// js for project details.
$("#projectExpDetailsTableUpdate").on("click", ".btn-prjExpdelete", function() {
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

	let count1 = $("#projectExpDetailsTableUpdate tbody tr").length
	if (count1 == 0) {
		projectAddButton();
	}
	// Update the row numbers for all remaining rows
	$("#projectExpDetailsTableUpdate tbody tr").each(function(index) {
		if (index != 0) {
			$(this).find("label[for='bulletLabel']").text(Math.floor(count / 2) + 1 + ".");

			count++
		}
	});
	// Clear the specific error message
	const errorElement = document.getElementById("mobileNumberError");
	if (errorElement) {
		errorElement.textContent = '';
	}
});


function clearEdu(x) {
	if (x == 0) {
		document.getElementById('instituteNameForEdu').value = ''
		document.getElementById('degreeForEdu').value = ''
		document.getElementById('majorForEdu').value = ''
		document.getElementById('yearOfPassingForEdu').value = ''
	} else if (x > 0) {
		document.getElementById('instituteNameForEdu-' + x).value = ''
		document.getElementById('degreeForEdu-' + x).value = ''
		document.getElementById('majorForEdu-' + x).value = ''
		document.getElementById('yearOfPassingForEdu-' + x).value = ''
	}
	// Clear the specific error message
	const errorElement = document.getElementById("mobileNumberError");
	if (errorElement) {
		errorElement.textContent = '';
	}

	// Clear the error-fields class from all elements with that class
	const errorFields = document.querySelectorAll('.error-fields');
	errorFields.forEach(field => {
		field.classList.remove('error-fields');
	});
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
	// Clear the specific error message
	const errorElement = document.getElementById("mobileNumberError");
	if (errorElement) {
		errorElement.textContent = '';
	}

	// Clear the error-fields class from all elements with that class
	const errorFields = document.querySelectorAll('.error-fields');
	errorFields.forEach(field => {
		field.classList.remove('error-fields');
	});
}

function clearTechenicalSkill(x) {
	if (x == 0) {
		document.getElementById('techType').value = ''
		document.getElementById('skillsName').value = ''
		document.getElementById('techLevel').value = ''
		document.getElementById('techExperienece').value = ''
		document.getElementById('degree/cert').value = ''
		document.getElementById('techSkillYOP').value = ''
	} else if (x > 0) {
		document.getElementById('techanicalType-' + x).value = ''
		document.getElementById('skillName-' + x).value = ''
		document.getElementById('techLevel-' + x).value = 0
		document.getElementById('techExp-' + x).value = ''
		document.getElementById('techDegree/cert-' + x).value = ''
		document.getElementById('techYearOfPassing-' + x).value = ''
	}
	// Clear the specific error message
	const errorElement = document.getElementById("mobileNumberError");
	if (errorElement) {
		errorElement.textContent = '';
	}

	// Clear the error-fields class from all elements with that class
	const errorFields = document.querySelectorAll('.error-fields');
	errorFields.forEach(field => {
		field.classList.remove('error-fields');
	});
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
	// Clear the specific error message
	const errorElement = document.getElementById("mobileNumberError");
	if (errorElement) {
		errorElement.textContent = '';
	}

	// Clear the error-fields class from all elements with that class
	const errorFields = document.querySelectorAll('.error-fields');
	errorFields.forEach(field => {
		field.classList.remove('error-fields');
	});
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
		document.getElementById('noOfPeople').value = ''

		document.getElementById('workplace').value = ''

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
	// Clear the specific error message
	const errorElement = document.getElementById("mobileNumberError");
	if (errorElement) {
		errorElement.textContent = '';
	}

	// Clear the error-fields class from all elements with that class
	const errorFields = document.querySelectorAll('.error-fields');
	errorFields.forEach(field => {
		field.classList.remove('error-fields');
	});
}

//added by Amulya[E] For technical Skills Row and Language skills row
async function validateMobileNumberFormat(prop) {
	var mobileNumberInput = document.getElementById("mobileNo");
	var mobileNumber = mobileNumberInput.value;
	if (flagerroronsubmit == 0) {
		mobileNumberInput.classList.remove('error-fields');
	}
	if (mobileNumber != null && mobileNumber != "") {
		mobileNumberInput.classList.remove('error-fields');

		// Basic validation: Check if the input is a valid mobile number (10 digits)
		if (!(/^\d{10}$/.test(mobileNumber))) {
			mobileNumberInput.classList.add('error-fields');
			prop.push('Invalid mobile no field');

		} else
			await checkDuplicate(prop);
	}
}


async function validateEmailIdFormat(prop) {
	var EmailInput = document.getElementById("emailId");
	var emailId = EmailInput.value;
	if (flagerroronsubmit == 0) {
		EmailInput.classList.remove('error-fields');
	}
	if (emailId != null && emailId != "") {
		EmailInput.classList.remove('error-fields');

		if (!(/^[a-zA-Z0-9.]+@([a-zA-Z]+\.)+[a-zA-Z]{2,}$/.test(emailId))) {
			EmailInput.classList.add('error-fields');
			prop.push('Invalid Email Id')

		} else {
			EmailInput.classList.remove('error-fields');

		}
	}
}

async function validatePersonalEmail(prop) {

	var EmailInput = document.getElementById("personalEmailId");
	var emailId = EmailInput.value;
	if (flagerroronsubmit == 0) {
		EmailInput.classList.remove('error-fields');
	}
	if (emailId != null && emailId != "") {
		EmailInput.classList.remove('error-fields');

		if (!(/^[a-zA-Z0-9.]+@([a-zA-Z]+\.)+[a-zA-Z]{2,}$/.test(emailId))) {
			EmailInput.classList.add('error-fields');
			prop.push('Invalid Personal Email Id')

		} else {
			EmailInput.classList.remove('error-fields');

		}
	}
}

async function validatePanCardFormat(prop) {

	var pancardnumInput = document.getElementById("panCardNo");
	var pannumber = pancardnumInput.value;
	if (flagerroronsubmit == 0) {
		pancardnumInput.classList.remove('error-fields');
	}
	if (pannumber != null && pannumber != "") {
		pancardnumInput.classList.remove('error-fields');

		// Basic validation: Check if the input is a valid mobile number (10 digits)
		if (!/^[A-Z]{5}[0-9]{4}[A-Z]$/.test(pannumber)) {
			pancardnumInput.classList.add('error-fields');
			prop.push('Invalid PAN number');
		} else {
			console.log("ENTERED");
			pancardnumInput.classList.remove('error-fields');
		}

	}
}


function validateFirstNameFormat(prop) {
	// Regular expression to check for a valid first name format (only alphabets)
	var inputs = document.getElementsByClassName("firstName");
	let flag = 1
	for (var i = 0; i < inputs.length; i++) {
		if (flagerroronsubmit == 0) {
			inputs[i].classList.remove('error-fields');
		}
		var employee = inputs[i].value.trim();
		var regex = /^[\u3040-\u309F\u30A0-\u30FF\u4E00-\u9FFFA-Za-z\s]+$/u;
		if (employee != null && employee !== '' && !(regex.test(employee))) {
			inputs[i].classList.add('error-fields');
			flag = 0
		} else {
			inputs[i].classList.remove('error-fields');
		}

	}
	if (flag == 0) {
		prop.push('Please enter a valid input containing only alphabets and japanese characters.');

	}
}
let flagerroronsubmit = 0

function validateDateFormat(prop) {
	const dateInputs = document.querySelectorAll(".datepicker-input"); // Use a common class name
	dateInputs.forEach(dateInput => {
		const dateValue = dateInput.value.trim(); // Remove leading/trailing whitespace
		if (dateValue !== '') {
			// Check if the date format is yyyy/mm/dd
			const dateRegex = /^\d{4}\/\d{2}\/\d{2}$/;
			if (!dateValue.match(dateRegex)) {
				dateInput.classList.add('error-fields');
				prop.push('Invalid date format. Please use yyyy/mm/dd format.');
				return;
			}

			// Parse the date components
			const [year, month, day] = dateValue.split('/').map(Number);

			// Check if it's a valid date
			const isValidDate = !isNaN(year) && !isNaN(month) && !isNaN(day) &&
				month >= 1 && month <= 12 &&
				day >= 1 && day <= new Date(year, month, 0).getDate();
			year !== 0 && year !== 0000 && month !== 0 && day !== 0; // Ensure year, month, and day are not zero

			if (!isValidDate) {
				dateInput.classList.add('error-fields');
				prop.push('Invalid date, please enter valid year month and day');
				return;
			}

			// Check your date range conditions here, e.g., minimum and maximum dates
			// Example:
			const minDate = new Date(1900, 0, 1); // January 1, 2020
			const maxDate = new Date(2099, 11, 31); // December 31, 2023
			const inputDate = new Date(year, month - 1, day); // Subtract 1 from month because months are 0-indexed
			if (inputDate < minDate || inputDate > maxDate) {
				dateInput.classList.add('error-fields');
				prop.push('Date is outside the allowed range.');
				return;
			}
			dateInput.classList.remove('error-fields');
		}
	});
}


function validateAlphabetsWithSpaces(prop) {
	const inputs = document.getElementsByClassName("alphabets-space");
	let flag = 1;

	for (let i = 0; i < inputs.length; i++) {
		const inputValue = inputs[i].value.trim();;
		const regex = /^[\u3040-\u309F\u30A0-\u30FF\u4E00-\u9FFFA-Za-z\s]+$/u;

		if (inputValue != null && inputValue !== '' && !regex.test(inputValue)) {
			inputs[i].classList.add('error-fields');
			flag = 0;
		} else {
			inputs[i].classList.remove('error-fields');
		}
	}

	if (flag === 0) {
		prop.push('Only alphabets ,spaces and japanese characters are allowed in this field.');
	}
}

function validateAlphabetsSpacesWithHypen(prop) {
	const inputs = document.getElementsByClassName("alphabets-space-hypen");
	let flag = 1;

	for (let i = 0; i < inputs.length; i++) {
		const inputValue = inputs[i].value.trim();;
		const regex = /^[\u3040-\u309F\u30A0-\u30FF\u4E00-\u9FFFA-Za-z\s\-]+$/u; // Updated regex to allow hyphens

		if (inputValue != null && inputValue !== '' && !regex.test(inputValue)) {
			inputs[i].classList.add('error-fields');
			flag = 0;
		} else {
			inputs[i].classList.remove('error-fields');
		}
	}

	if (flag === 0) {
		prop.push('Only alphabets, spaces, , hyphens and japanese characters are allowed in this field.');
	}
}

function validateAlphabetsWithSpacesAndDots(prop) {
	const inputs = document.getElementsByClassName("alphabets-space-dot-hypen");
	let flag = 1;

	for (let i = 0; i < inputs.length; i++) {
		const inputValue = inputs[i].value.trim();;
		const regex = /^[\u3040-\u309F\u30A0-\u30FF\u4E00-\u9FFFA-Za-z\s\-\.]+$/u; // Updated regex to allow alphabets, spaces, hyphens, and dots

		if (inputValue != null && inputValue !== '' && !regex.test(inputValue)) {
			inputs[i].classList.add('error-fields');
			flag = 0;
		} else {
			inputs[i].classList.remove('error-fields');
		}
	}

	if (flag === 0) {
		prop.push('Only alphabets, spaces, hyphens, and dots are allowed in this field.');
	}
}

function validateAlphabetsWithSpacesNumberAndDots(prop) {
	const inputs = document.getElementsByClassName("alphabets-space-dot-number");
	let flag = 1;

	for (let i = 0; i < inputs.length; i++) {
		const inputValue = inputs[i].value.trim();;
		const regex = /^[\u3040-\u309F\u30A0-\u30FF\u4E00-\u9FFFA-Za-z\s\-\.]+$/u; // Updated regex to allow alphabets, numbers, spaces, hyphens, and dots

		if (inputValue != null && inputValue !== '' && !regex.test(inputValue)) {
			inputs[i].classList.add('error-fields');
			flag = 0;
		} else {
			inputs[i].classList.remove('error-fields');
		}
	}

	if (flag === 0) {
		prop.push('Only alphabets, spaces, hyphens, dots and japanese characters are allowed in this field.');
	}
}

function validateEmployeeIdFormat(prop) {
	var employeeIdInputs = document.getElementsByClassName("employee-id-validation"); // Use a common class name
	for (var i = 0; i < employeeIdInputs.length; i++) {
		if (flagerroronsubmit == 0) {
			employeeIdInputs[i].classList.remove('error-fields');
		}
		var empid = employeeIdInputs[i].value;
		var empidRegex = /^[A-Za-z0-9/-]+$/;
		if (empid != null && empid != "") {
			employeeIdInputs[i].classList.remove('error-fields');
			if (!empidRegex.test(empid)) {
				employeeIdInputs[i].classList.add('error-fields');
				prop.push('Please enter a valid EmployeeId containing  alphabets,Number ,/ and -.');

			} else {
				employeeIdInputs[i].classList.remove('error-fields');
			}

		}

	}
}
function validateNumbers(prop) {
	// Regular expression to check for a valid first name format (only alphabets)
	var numberInputs = document.getElementsByClassName("numbers-validation");
	let flag = 1
	for (var i = 0; i < numberInputs.length; i++) {
		var number = numberInputs[i].value.trim();;
		var numbersRegex = /^[0-9]+$/;
		if (number != null && number !== '' && !(numbersRegex.test(number))) {
			numberInputs[i].classList.add('error-fields');
			flag = 0
		} else {
			numberInputs[i].classList.remove('error-fields');
		}

	}
	if (flag == 0) {
		prop.push('Only numbers are allowed in this field.');

	}
}

function validateSkypeID(prop) {
	var skypeID = document.getElementById("skypeId");
	var skype = skypeID.value;
	console.log('skypeID  == ' + skype)
	if (flagerroronsubmit == 0) {
		skypeID.classList.remove('error-fields');
	}
	if (skype != null && skype != "") {
		skypeID.classList.remove('error-fields');

		if (!skype.startsWith('live:')) {
			skypeID.classList.add('error-fields');
			prop.push('Invalid Skype ID.')

		} else {
			skypeID.classList.remove('error-fields');

		}
	}
}

function validateAlphabetsNumbersAndDots(prop) {
	const inputs = document.querySelectorAll(".experience");
	let flag = 1;

	const regex = /^[A-Za-z0-9.\s]+$/;

	inputs.forEach(input => {
		const inputValue = input.value.trim();
		if (inputValue != null && inputValue !== '' && !regex.test(inputValue)) {
			input.classList.add('error-fields');
			flag = 0;
		} else {
			input.classList.remove('error-fields');
		}
	});

	if (flag === 0) {
		prop.push('Invalid Experience format');
	}
}

function validateAlphabetsNumbersSpacesHyphens(prop) {
	const inputs = document.querySelectorAll(".validation-NumbersSpacesHyphens");
	let flag = 1;

	// Regular expression to allow alphabets, numbers, spaces, and hyphens
	const regex = /^[\u3040-\u309F\u30A0-\u30FF\u4E00-\u9FFFA-Za-z0-9\s\-]+$/u;

	inputs.forEach(input => {
		const inputValue = input.value.trim();

		// Check if the input is not empty
		if (inputValue !== '') {
			if (regex.test(inputValue)) {
				input.classList.remove('error-fields');
			} else {
				input.classList.add('error-fields');
				flag = 0;
			}
		} else {
			input.classList.remove('error-fields'); // Clear error style if input is empty
		}
	});

	if (flag === 0) {
		prop.push('Only alphabets, numbers, spaces,  hyphens and japanese characters are allowed.');
	}
}



function validatePasswordForSpaces(prop) {
	const passwordInputs = document.getElementsByClassName("password-validation");

	// Regular expression to enforce password requirements
	const capitalLetterRegex = /[A-Z]/;
	const specialCharacterRegex = /[!@#$%^&*()_+{}\[\]:;<>,.?~\\-]/;
	const numberRegex = /[0-9]/;

	for (var i = 0; i < passwordInputs.length; i++) {
		if (flagerroronsubmit == 0) {
			passwordInputs[i].classList.remove('error-fields');
		}
		var password = passwordInputs[i].value;
		if (password != null && password != "") {
			passwordInputs[i].classList.remove('error-fields');

			// Check if the password meets the criteria
			if (
				capitalLetterRegex.test(password) && // At least one capital letter
				specialCharacterRegex.test(password) && // At least one special character
				numberRegex.test(password) // At least one number
			) {
				// Password is valid, remove error class
				passwordInputs[i].classList.remove('error-fields');
			} else {
				// Password is invalid, add error class and message to prop
				passwordInputs[i].classList.add('error-fields');
				prop.push('Password should have at least one capital letter, one special character, and one number.');
			}
		}
	}
}


function validateImageSize(input, maxSizeInBytes) {
	const files = input.files;

	if (files.length === 0) {
		return ""; // No file selected, so no error message
	}

	const file = files[0];
	const fileSizeInBytes = file.size;

	if (fileSizeInBytes > maxSizeInBytes) {
		return "Profile picture size should be less than 1MB.";
	}

	return "";

}

function validateNationalityFormat(prop) {
	// Regular expression to check for a valid first name format (only alphabets)
	var firstNameInputValue = document.getElementsByClassName("Nationality");

	for (var i = 0; i < firstNameInputValue.length; i++) {
		if (flagerroronsubmit == 0) {
			firstNameInputValue[i].classList.remove('error-fields');
		}
		var firstName = firstNameInputValue[i].value;
		var nameRegex = /^[\u3040-\u309F\u30A0-\u30FF\u4E00-\u9FFFA-Za-z\s]+$/u;
		if (firstName != null && firstName != "") {
			firstNameInputValue[i].classList.remove('error-fields');
			if (!nameRegex.test(firstName)) {
				firstNameInputValue[i].classList.add('error-fields');
				prop.push('Please enter a valid Nationality containing only alphabets , spaces and japanese characters.');

			} else {
				firstNameInputValue[i].classList.remove('error-fields');
			}
		}
	}
}

function validateNameFormat(prop) {
	// Regular expression to check for a valid first name format (only alphabets)
	var nameInputValues = document.getElementsByClassName("requiredname");

	for (var i = 0; i < nameInputValues.length; i++) {
		if (flagerroronsubmit == 0) {
			nameInputValues[i].classList.remove('error-fields');
		}

		var name = nameInputValues[i].value;
		// Allow A-Za-z for English alphabets, \s for spaces, and the Japanese character range
		var nameRegex = /^[\u3040-\u309F\u30A0-\u30FF\u4E00-\u9FFFA-Za-z\s]+$/u;
		if (name != null && name != "") {
			nameInputValues[i].classList.remove('error-fields');
			if (!nameRegex.test(name)) {
				nameInputValues[i].classList.add('error-fields');
				prop.push('Please enter a valid name containing alphabets, spaces, and Japanese characters.');
			} else {
				nameInputValues[i].classList.remove('error-fields');
			}
		}
	}
}

function validateFirstName(prop) {
	// Regular expression to check for a valid first name format (only alphabets)
	var inputs = document.getElementsByClassName("requiredFirstname");

	for (var i = 0; i < inputs.length; i++) {
		if (flagerroronsubmit == 0) {
			inputs[i].classList.remove('error-fields');
		}
		var firstName = inputs[i].value;
		if (firstName != null && firstName != "") {
			inputs[i].classList.remove('error-fields');

			var nameRegex = /^[\u3040-\u309F\u30A0-\u30FF\u4E00-\u9FFFA-Za-z\s]+$/u;
			if (!nameRegex.test(firstName)) {
				inputs[i].classList.add('error-fields');
				prop.push('Please enter a valid First Name containing only alphabets,spaces and japenese characters.');

			} else {
				inputs[i].classList.remove('error-fields');
			}

		}

	}
}


function validateLastName(prop) {
	// Regular expression to check for a valid first name format (only alphabets)
	var inputs = document.getElementsByClassName("requiredLastname");
	for (var i = 0; i < inputs.length; i++) {
		if (flagerroronsubmit == 0) {
			inputs[i].classList.remove('error-fields');
		}
		var lastName = inputs[i].value;
		if (lastName != null && lastName != "") {
			inputs[i].classList.remove('error-fields');

			var nameRegex = /^[\u3040-\u309F\u30A0-\u30FF\u4E00-\u9FFFA-Za-z\s]+$/u;
			if (!nameRegex.test(lastName)) {
				inputs[i].classList.add('error-fields');
				prop.push('Please enter a valid Last Name containing only alphabets ,spaces and japanese characters.');

			} else {
				inputs[i].classList.remove('error-fields');
			}

		}
	}
}

const profilePicInput = document.getElementById("profilePic");
const maxSize = 1024 * 1024;

profilePicInput.addEventListener("change", function() {
	const errorMessage = validateImageSize(profilePicInput, maxSize);

	if (errorMessage) {
		// Display error message in the error container
		errorContainerValue.textContent = errorMessage;
		// Clear the file input
		profilePicInput.value = "";
	} else {
		// Clear any previous error message
		errorContainerValue.textContent = "";
	}
});
const errorContainerValue = document.getElementById("mobileNumberError");
const Submitbtn1 = document.getElementById("submitBtn1");
const Submitbtn2 = document.getElementById("submitBtn2");
const Submitbtn3 = document.getElementById("submitBtn3");
const myForm = document.getElementById("myForm1");
const timePeriodFromInputValue = document.getElementsByClassName("timePeriodFrom2");
const timePeriodToInputValue = document.getElementsByClassName("timePeriodTo2");
const pastDateOfJoiningInputValue = document.getElementsByClassName("pastDateOfJoining1");
const pastReleaseDateInputValue = document.getElementsByClassName("pastReleaseDate1");

async function addErrorList() {
	document.getElementById("mobileNumberError").textContent = '';
	let errorMessages = [];
	if (flag != 0) {
		validateAllFields(errorMessages);
	}
	validateNameFormat(errorMessages);
	validateFirstName(errorMessages);
	validateLastName(errorMessages);
	validateNationalityFormat(errorMessages);
	validateEmployeeIdFormat(errorMessages);
	validateFirstNameFormat(errorMessages);
	await validateMobileNumberFormat(errorMessages);
	validateEmailIdFormat(errorMessages);
	validatePersonalEmail(errorMessages);
	validatePanCardFormat(errorMessages);
	validateDateFormat(errorMessages);
	validateDates(errorMessages);
	validateNumbers(errorMessages);
	validateAlphabetsWithSpaces(errorMessages);
	validateAlphabetsNumbersAndDots(errorMessages);
	validatePasswordForSpaces(errorMessages);
	validateAlphabetsWithSpacesNumberAndDots(errorMessages);
	validateAlphabetsNumbersSpacesHyphens(errorMessages);
	validateAlphabetsSpacesWithHypen(errorMessages);
	validateAlphabetsWithSpacesAndDots(errorMessages);
	validatePastReleaseDateValue(errorMessages);
    validateSkypeID(errorMessages);
	validateDOB(errorMessages);

	if (flagonsubmit == 0) {
		validateTimePeriodValue(errorMessages);
	}

	if (flagonsubmit == 1) {
		validateTimePeriodAndWorkPlace(errorMessages);
	}

	//addRequiredFieldErrors(errorMessages);    
	// Validate profile picture size
	const profilePicInput = document.getElementById("profilePic");
	const maxSize = 1024 * 1024; // 1 MB in bytes, adjust as needed
	const profilePicErrorMessage = validateImageSize(profilePicInput, maxSize);
	if (profilePicErrorMessage) {
		errorMessages.push(profilePicErrorMessage);
	}
	console.log("ERRORS " + errorMessages)
	for (let k = 0; k < errorMessages.length; k++) {
		let errorMessageElement = document.createElement('p');
		errorMessageElement.textContent = errorMessages[k];
		document.getElementById("mobileNumberError").appendChild(errorMessageElement);
	}

	errorMessages.forEach(message => {
		if (message.textContent != "") {
			window.scrollTo(0, 0);
		}
	});
}
let flag = 0
Submitbtn1.addEventListener("click", async function() {
	flagerroronsubmit = 0
	//event.preventDefault(); // Prevent the form from submitting
	document.getElementById("mobileNumberError").textContent = '';
	let errorMessages = [];
	flagonsubmit = 1
	flag = 0
	flag = validateAllFields(errorMessages, flag);
	if (flag == 0) {
		validateNameFormat(errorMessages);
		validateFirstName(errorMessages);
		validateLastName(errorMessages);
		validateNationalityFormat(errorMessages);
		validateEmployeeIdFormat(errorMessages);
		validateFirstNameFormat(errorMessages);
		await validateMobileNumberFormat(errorMessages);
		validateEmailIdFormat(errorMessages);
		validatePastReleaseDateValue(errorMessages);
		validateTimePeriodValue(errorMessages);
		validateDateFormat(errorMessages);
		validateNumbers(errorMessages);
		validateAlphabetsWithSpaces(errorMessages);
		validateAlphabetsNumbersAndDots(errorMessages);
		validatePasswordForSpaces(errorMessages);
		validateDates(errorMessages);
		validateAlphabetsWithSpacesNumberAndDots(errorMessages);
		validateAlphabetsNumbersSpacesHyphens(errorMessages);
		validateAlphabetsSpacesWithHypen(errorMessages);
		validateAlphabetsWithSpacesAndDots(errorMessages);
		validateTimePeriodAndWorkPlace(errorMessages);
	}
	if (flag == 0)
		validateDOB(errorMessages);

	// Validate profile picture size
	const profilePicInput = document.getElementById("profilePic");
	const maxSize = 1024 * 1024; // 1 MB in bytes, adjust as needed
	const profilePicErrorMessage = validateImageSize(profilePicInput, maxSize);
	if (profilePicErrorMessage) {
		errorMessages.push(profilePicErrorMessage);
	}
	for (let k = 0; k < errorMessages.length; k++) {
		flagerroronsubmit = 1
		let errorMessageElement = document.createElement('p');
		errorMessageElement.textContent = errorMessages[k];
		document.getElementById("mobileNumberError").appendChild(errorMessageElement);
	}
	errorMessages.forEach(message => {
		if (message.textContent != "") {
			window.scrollTo(0, 0);
		}
	});
	if (errorMessages.length === 0) {
		// If no errors, submit the form
		myForm.submit();
	}
});

Submitbtn2.addEventListener("click", async function() {
	flagerroronsubmit = 0
	//event.preventDefault(); // Prevent the form from submitting
	document.getElementById("mobileNumberError").textContent = '';
	let errorMessages = [];
	flagonsubmit = 1
	let flag = 0
	flag = validateAllFields(errorMessages, flag);
	if (flag == 0) {
		validateNameFormat(errorMessages);
		validateFirstName(errorMessages);
		validateLastName(errorMessages);
		validateNationalityFormat(errorMessages);
		validateEmployeeIdFormat(errorMessages);
		validateFirstNameFormat(errorMessages);
		await validateMobileNumberFormat(errorMessages);
		validateEmailIdFormat(errorMessages);
		validatePastReleaseDateValue(errorMessages);
		validateTimePeriodValue(errorMessages);
		validateDateFormat(errorMessages);
		validateNumbers(errorMessages);
		validateAlphabetsWithSpaces(errorMessages);
		validateAlphabetsNumbersAndDots(errorMessages);
		validatePasswordForSpaces(errorMessages);
		validateDates(errorMessages);
		validateAlphabetsWithSpacesNumberAndDots(errorMessages);
		validateAlphabetsNumbersSpacesHyphens(errorMessages);
		validateAlphabetsSpacesWithHypen(errorMessages);
		validateAlphabetsWithSpacesAndDots(errorMessages);
		validateTimePeriodAndWorkPlace(errorMessages);
	}
	if (flag == 0)
		validateDOB(errorMessages);
	// Validate profile picture size
	const profilePicInput = document.getElementById("profilePic");
	const maxSize = 1024 * 1024; // 1 MB in bytes, adjust as needed
	const profilePicErrorMessage = validateImageSize(profilePicInput, maxSize);
	if (profilePicErrorMessage) {
		errorMessages.push(profilePicErrorMessage);
	}
	for (let k = 0; k < errorMessages.length; k++) {
		flagerroronsubmit = 1
		let errorMessageElement = document.createElement('p');
		errorMessageElement.textContent = errorMessages[k];
		document.getElementById("mobileNumberError").appendChild(errorMessageElement);
	}
	errorMessages.forEach(message => {
		if (message.textContent != "") {
			window.scrollTo(0, 0);
		}
	});
	if (errorMessages.length === 0) {
		// If no errors, submit the form
		myForm.submit();
	}
});

Submitbtn3.addEventListener("click", async function() {
	flagerroronsubmit = 0
	//event.preventDefault(); // Prevent the form from submitting
	document.getElementById("mobileNumberError").textContent = '';
	let errorMessages = [];
	flagonsubmit = 1
	let flag = 0
	flag = validateAllFields(errorMessages, flag);
	if (flag == 0) {
		validateNameFormat(errorMessages);
		validateFirstName(errorMessages);
		validateLastName(errorMessages);
		validateNationalityFormat(errorMessages);
		validateEmployeeIdFormat(errorMessages);
		validateFirstNameFormat(errorMessages);
		await validateMobileNumberFormat(errorMessages);
		validateEmailIdFormat(errorMessages);
		validatePastReleaseDateValue(errorMessages);
		validateTimePeriodValue(errorMessages);
		validateDateFormat(errorMessages);
		validateNumbers(errorMessages);
		validateAlphabetsWithSpaces(errorMessages);
		validateAlphabetsNumbersAndDots(errorMessages);
		validatePasswordForSpaces(errorMessages);
		validateDates(errorMessages);
		validateAlphabetsWithSpacesNumberAndDots(errorMessages);
		validateAlphabetsNumbersSpacesHyphens(errorMessages);
		validateAlphabetsSpacesWithHypen(errorMessages);
		validateAlphabetsWithSpacesAndDots(errorMessages);
		validateTimePeriodAndWorkPlace(errorMessages);
	}
	if (flag == 0)
		validateDOB(errorMessages);
	// Validate profile picture size
	const profilePicInput = document.getElementById("profilePic");
	const maxSize = 1024 * 1024; // 1 MB in bytes, adjust as needed
	const profilePicErrorMessage = validateImageSize(profilePicInput, maxSize);
	if (profilePicErrorMessage) {
		errorMessages.push(profilePicErrorMessage);
	}
	for (let k = 0; k < errorMessages.length; k++) {
		flagerroronsubmit = 1
		let errorMessageElement = document.createElement('p');
		errorMessageElement.textContent = errorMessages[k];
		document.getElementById("mobileNumberError").appendChild(errorMessageElement);
	}

	errorMessages.forEach(message => {
		if (message.textContent != "") {
			window.scrollTo(0, 0);
		}
	});

	if (errorMessages.length === 0) {
		// If no errors, submit the form
		myForm.submit();
	}
});


// Add event listeners for other inputs as needed

for (let x = 0; x < pastDateOfJoiningInputValue.length; x++) {
	pastDateOfJoiningInputValue[x].addEventListener("change", function() {
		addErrorList();
	});
}
for (let y = 0; y < pastReleaseDateInputValue.length; y++) {
	pastReleaseDateInputValue[y].addEventListener("change", function() {
		addErrorList();
	});
}
for (let i = 0; i < timePeriodFromInputValue.length; i++) {
	timePeriodFromInputValue[i].addEventListener("change", function() {
		addErrorList();
	});
}

for (let k = 0; k < timePeriodToInputValue.length; k++) {
	timePeriodToInputValue[k].addEventListener("change", function() {
		addErrorList();
	});
}

function validatePastReleaseDateValue(prop) {

	for (let j = 0; j < pastDateOfJoiningInputValue.length; j++) {

		if (pastDateOfJoiningInputValue[j].value != null && pastReleaseDateInputValue[j].value != null && new Date(pastDateOfJoiningInputValue[j].value) > new Date(pastReleaseDateInputValue[j].value)) {
			// Add error-field class to the input fields with invalid values
			pastDateOfJoiningInputValue[j].classList.add('error-fields');
			pastReleaseDateInputValue[j].classList.add('error-fields');

			prop.push("The 'Past Joining' date must be earlier than 'Past Release' date. Please adjust your date range.");
			break;
		} else {
			// Remove error-field class from the input fields with valid values
			pastDateOfJoiningInputValue[j].classList.remove('error-fields');
			pastReleaseDateInputValue[j].classList.remove('error-fields');
		}
	}
}


function validateTimePeriodAndWorkPlace(prop) {
	let projName = document.getElementsByClassName("projectNameData");
	let timeStart = document.getElementsByClassName("timePeriodFrom2");
	let timeEnd = document.getElementsByClassName("timePeriodTo2");
	let workPlace = document.getElementsByClassName("workPlace");
	let flag1 = 0;
	console.log('method again loaded ================================== ')
	for (let i = 0; i < timeStart.length; i++) {
		if (projName[i].value != null && projName[i].value != "" && projName[i].value != undefined) {
			if ((timeStart[i].value == null || timeStart[i].value == "" || timeStart[i].value == undefined) ||
				(timeEnd[i].value == null || timeEnd[i].value == "" || timeEnd[i].value == undefined)) {
				if (timeStart[i].value == null || timeStart[i].value == "" || timeStart[i].value == undefined) {
					timeStart[i].classList.add('error-fields');
					flag1 = 1
				} else {
					if (timeStart[i].classList.contains('error-fields')) {
						timeStart[i].classList.remove('error-fields');
					}
				}

				if (timeEnd[i].value == null || timeEnd[i].value == "" || timeEnd[i].value == undefined) {
					timeEnd[i].classList.add('error-fields');
					flag1 = 1
				} else {
					if (timeEnd[i].classList.contains('error-fields')) {
						timeEnd[i].classList.remove('error-fields');
					}
				}
			} else {
				if (timeStart[i].value != null && timeEnd[i].value != null && new Date(timeStart[i].value) > new Date(timeEnd[i].value)) {
					// Add error-field class to the input fields with invalid values
					timeStart[i].classList.add('error-fields');
					timeEnd[i].classList.add('error-fields');

					prop.push("The 'From' date must be earlier than 'To' date. Please adjust your date range.");

				}
			}

			if (workPlace[i].value == null || workPlace[i].value == "" || workPlace[i].value == undefined) {
				workPlace[i].classList.add('error-fields');
				flag1 = 2
			} else {
				if (workPlace[i].classList.contains('error-fields')) {
					workPlace[i].classList.remove('error-fields');
				}
			}
		}
	}
	if (flag1 == 1) {
		prop.push("Enter Time period details");
	}
	if (flag1 == 2) {
		prop.push("Enter Work Place details");
	}



}

function validateTimePeriodValue(prop) {
	for (let j = 0; j < pastDateOfJoiningInputValue.length; j++) {

		const timePeriodFromInputValue1 = document.getElementsByClassName("timePeriodFrom2");
		const timePeriodToInputValue1 = document.getElementsByClassName("timePeriodTo2");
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
}
	function validateDates(prop) {
		for (let j = 0; j < pastDateOfJoiningInputValue.length; j++) {
			if (pastDateOfJoiningInputValue[j].value != null && pastReleaseDateInputValue[j].value != null) {
				for (let k = 0; k != j && k < pastDateOfJoiningInputValue.length; k++) {
					if (pastDateOfJoiningInputValue[k].value != null && pastReleaseDateInputValue[k].value != null) {
						if (
							(new Date(pastDateOfJoiningInputValue[j].value) >= new Date(pastDateOfJoiningInputValue[k].value) && new Date(pastDateOfJoiningInputValue[j].value) <= new Date(pastReleaseDateInputValue[k].value)) ||
							(new Date(pastReleaseDateInputValue[j].value) >= new Date(pastDateOfJoiningInputValue[k].value) && new Date(pastReleaseDateInputValue[j].value) <= new Date(pastReleaseDateInputValue[k].value)) ||
							(new Date(pastDateOfJoiningInputValue[k].value) >= new Date(pastDateOfJoiningInputValue[j].value) && new Date(pastDateOfJoiningInputValue[k].value) <= new Date(pastReleaseDateInputValue[j].value)) ||
							(new Date(pastReleaseDateInputValue[k].value) >= new Date(pastDateOfJoiningInputValue[j].value) && new Date(pastReleaseDateInputValue[k].value) <= new Date(pastReleaseDateInputValue[j].value))
						) {
							pastReleaseDateInputValue[k].classList.add('error-fields');
							pastDateOfJoiningInputValue[k].classList.add('error-fields');
							pastReleaseDateInputValue[j].classList.add('error-fields');
							pastDateOfJoiningInputValue[j].classList.add('error-fields');
							prop.push("Joining date and Release date is Over Laping please adjest Your date range ");
							break;
						}
					}
					else {
						pastReleaseDateInputValue[k].classList.remove('error-fields');
						pastDateOfJoiningInputValue[k].classList.remove('error-fields');
						pastReleaseDateInputValue[j].classList.remove('error-fields');
						pastDateOfJoiningInputValue[j].classList.remove('error-fields');
					}

				}
			} else {
				pastReleaseDateInputValue[j].classList.remove('error-fields');
				pastDateOfJoiningInputValue[j].classList.remove('error-fields');
			}
		}
		updateTotalExperience()
	}



	// Initialize the total experience variable
	let totalExperience = 0;

	// Function to calculate experience based on joining date and release date
	function calculateExperience(joiningDate, releaseDate, flag1) {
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

	// Function to update and display the total experience
	function updateTotalExperience() {
		const pastDateInputsJoining = document.querySelectorAll('.pastDateOfJoining1');
		const pastDateInputsRelease = document.querySelectorAll('.pastReleaseDate1');
		const errorElement = document.getElementById('dateOverlapError');

		// Reset total experience and clear the error message
		totalExperience = 0;
		errorElement.textContent = '';

		// Create an array to store date ranges for overlap check
		const dateRanges = [];

		// Loop through all past date input fields
		for (let i = 0; i < pastDateInputsJoining.length; i++) {
			const joiningDate = pastDateInputsJoining[i].value;
			const releaseDate = pastDateInputsRelease[i].value;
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
					flag1 = 2
					relDate = new Date();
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
		}	// Update the "totalExperience" input field
		document.getElementById('totalExperience').value = totalExperience.toFixed(1) + ' Years';
	}

	// Add event listener for changes in any past date input fields
	document.addEventListener('change', function(event) {
		if (event.target.classList.contains('pastDateOfJoining1') || event.target.classList.contains('pastReleaseDate1')) {
			updateTotalExperience();
		}
	});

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

	function validateAllFields(prop, flag) {
		let firstNameInput = document.getElementsByClassName("requiredFirstname");
		let firstNamereq = firstNameInput[0];
		if (firstNamereq.value === null || firstNamereq.value === "" || firstNamereq.value === undefined) {
			flag = 1
			firstNamereq.classList.add('error-fields');
			prop.push('Please enter required First Name field');
		}
		let lastNameInput = document.getElementsByClassName("requiredLastname");
		let lastNamereq = lastNameInput[0];
		if (lastNamereq.value === null || lastNamereq.value === "" || lastNamereq.value === undefined) {
			flag = 1
			lastNamereq.classList.add('error-fields');
			prop.push('Please enter required Last Name field');
		}

		let inputs = document.getElementsByClassName("employee-id-validation");
		let empId = inputs[0]; // Remove leading/trailing spaces
		if (empId.value === null || empId.value === "" || empId.value === undefined) {
			empId.classList.add('error-fields');
			prop.push('Please enter required EmployeeId field');
			flag = 1
		}
		let passwordInput = document.getElementsByClassName("password-validation");
		let password = passwordInput[0]; // Remove leading/trailing spaces
		if (password.value === null || password.value === "" || password.value === undefined) {
			password.classList.add('error-fields');
			prop.push('Please enter required Password field');
			flag = 1
		}
		let dateInputs = document.querySelectorAll(".requiredatepicker-input");
		let dateValue = dateInputs[0];
		if (dateValue.value === null || dateValue.value === '' || dateValue.value === undefined) {
			dateValue.classList.add('error-fields');
			prop.push('Please enter required DOB field');
			flag = 1;
		}
		let mobileNumber = document.getElementById("mobileNo");
		if (mobileNumber.value === null || mobileNumber.value === '' || mobileNumber.value === undefined) {
			mobileNumber.classList.add('error-fields');
			prop.push('Please enter required mobile no field');
			flag = 1

		}
		let emailId = document.getElementById("emailId");
		if (emailId.value === null || emailId.value === '' || emailId.value === undefined) {
			emailId.classList.add('error-fields');
			prop.push('Please enter required email id field');
			flag = 1
		}
		let nationality = document.getElementsByClassName("Nationality");
		if (nationality[0].value === null || nationality[0].value === "" || nationality[0].value === undefined) {
			nationality[0].classList.add('error-fields');
			prop.push('Please enter required nationality field');
			flag = 1
		}

		/*let selectField = document.getElementById("employeeRole-select");
		if (selectField.value === null || selectField.value === "" || selectField.value === undefined) {
			selectField.classList.add('error-fields');
			const errorMessageToAdd = 'Please select Required employee role field';
			if (!prop.includes(errorMessageToAdd)) {
				// Add the error message if it doesn't already exist
				prop.push(errorMessageToAdd);
			}
			flag = 1;
		} else {
			// If the selectField is not empty, remove the error message if it exists
			const errorMessageToRemove = 'Please select Required employee role field';
			const indexToRemove = prop.indexOf(errorMessageToRemove);
			if (indexToRemove !== -1) {
				prop.splice(indexToRemove, 1);
			}
		}*/
		/*	let selectFieldType = document.getElementById("employeeType-select");
			if (selectFieldType.value === null || selectFieldType.value === "" || selectFieldType.value === undefined) {
				selectFieldType.classList.add('error-fields');
				const errorMessageToAdd = 'Please select Required employee type field';
				if (!prop.includes(errorMessageToAdd)) {
					// Add the error message if it doesn't already exist
					prop.push(errorMessageToAdd);
				}
				flag = 1;
			} else {
				// If the selectFieldType is not empty, remove the error message if it exists
				const errorMessageToRemove = 'Please select Required employee type field';
				const indexToRemove = prop.indexOf(errorMessageToRemove);
				if (indexToRemove !== -1) {
					prop.splice(indexToRemove, 1);
				}
			}*/
		return flag;
	}

	/*const selectField = document.getElementById("employeeRole-select");
	selectField.addEventListener("change", function() {
		// Check if a valid selection is made
		if (selectField.value !== null && selectField.value !== "" && selectField.value !== undefined) {
			// Remove the "error-fields" class
			selectField.classList.remove('error-fields');
		}
	});
	
	const selectFieldType = document.getElementById("employeeType-select");
	selectFieldType.addEventListener("change", function() {
		// Check if a valid selection is made
		if (selectFieldType.value !== null && selectFieldType.value !== "" && selectFieldType.value !== undefined) {
			// Remove the "error-fields" class
			selectFieldType.classList.remove('error-fields');
		}
	});
	
	*/
	let flagonsubmit = 0

	function validateDOB(prop) {
		let flag1 = 0
		let dates = document.getElementById("dob");
		if (dates != null) {
			let x = dates.value
			if (new Date(x) > new Date()) {
				flag1 = 1
			} else if (parseFloat(calculateExperience(x, new Date(), 2)) < 18 || parseFloat(calculateExperience(x, new Date(), 2)) > 80) {
				flag1 = 2
			}

			const dateValue = dates.value.trim(); // Remove leading/trailing whitespace
			if (dateValue !== '') {
				// Check if the date format is yyyy/mm/dd
				const dateRegex = /^\d{4}\/\d{2}\/\d{2}$/;
				if (!dateValue.match(dateRegex)) {
					flag1 = 3
				}

				// Parse the date components
				const [year, month, day] = dateValue.split('/').map(Number);

				// Check if it's a valid date
				const isValidDate = !isNaN(year) && !isNaN(month) && !isNaN(day) &&
					month >= 1 && month <= 12 &&
					day >= 1 && day <= new Date(year, month, 0).getDate();
				year !== 0 && year !== 0000 && month !== 0 && day !== 0; // Ensure year, month, and day are not zero

				if (!isValidDate) {
					flag1 = 4
				}

				// Check your date range conditions here, e.g., minimum and maximum dates
				// Example:
				const minDate = new Date(1900, 0, 1); // January 1, 2020
				const maxDate = new Date(2099, 11, 31); // December 31, 2023
				const inputDate = new Date(year, month - 1, day); // Subtract 1 from month because months are 0-indexed
				if (inputDate < minDate || inputDate > maxDate) {
					flag1 = 5
				}
			}
		}

		if (flag1 == 1) {
			dates.classList.add("error-fields")
			prop.push("Please enter a valid DOB.")
		} else if (flag1 == 2) {
			dates.classList.add("error-fields")
			prop.push("Please enter a valid DOB. Age of the employeee must be 18 to 80 years.")
		} else if (flag1 == 0 && flagonsubmit == 0) {
			dates.classList.remove("error-fields")
		} else if (flag1 == 3) {
			dates.classList.add('error-fields');
			prop.push('Invalid date format. Please use yyyy/mm/dd format.');
		} else if (flag1 == 4) {
			dates.classList.add('error-fields');
			prop.push('Invalid date, please enter valid year month and day');
		} else if (flag1 == 5) {
			dates.classList.add('error-fields');
			prop.push('Date is outside the allowed range.');
		}
	}
	for (let x = 0; x < document.getElementsByClassName("datef").length; x++) {
		document.getElementsByClassName("datef")[x].addEventListener("change", function(event) {
			datevald(event)
		});
	}
	function datevald(event) {
		let ix = event.target;

		var inp = ix.previousElementSibling
		// Check if the current row is even (contains "projectName")
		const selectedDate = new Date(ix.value);
		if (!isNaN(selectedDate.getTime())) {
			const formattedDate = selectedDate.getFullYear()
				+ '/'
				+ (selectedDate.getMonth() + 1).toString().padStart(2,
					'0') + '/'
				+ selectedDate.getDate().toString().padStart(2, '0');
			inp.value = formattedDate;
			addErrorList()
		} else {
			inp.value = ""
			addErrorList()

		}
	}


