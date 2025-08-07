
const z = Array.from(document.getElementsByClassName("hasOthersCheckbox"))
let countForRep = 0

function handleClick(event) {
	if (event.target.checked) {
		const select = event.currentTarget.previousElementSibling;

		const inputField = document.createElement('input');
		inputField.setAttribute('type', 'text');
		inputField.setAttribute('style', 'width: 190px; height: 30px;display: flex;');
		inputField.setAttribute('class', 'branch-select');
		inputField.setAttribute('id', 'client');
		inputField.setAttribute('placeholder', 'Enter Client Name');

		if (select.getAttribute("name") == 'workHistoryMaster[0].clientId') {
			console.log("X " + select.getAttribute("name"))
			inputField.setAttribute('name', 'workHistoryMaster[0].clientName');
		} else {
			console.log("Y " + select.getAttribute("name"))
			inputField.setAttribute('name', 'clientId');

		}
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
		if (inputField.getAttribute("name") == 'workHistoryMaster[0].clientName') {
			console.log("XY " + inputField.getAttribute("name"))
			select.setAttribute('name', 'workHistoryMaster[0].clientId');
		} else {
			console.log("YX " + inputField.getAttribute("name"))
			select.setAttribute('name', 'clientId');
		}
		var option1 = document.createElement("option");
		option1.value = "";
		option1.text = "Select Client Name";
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

z.forEach(y => {
	y.addEventListener("click", handleClick)
}
)





$("#btn-addEducationRow").click(function() {
	var newRowContent = '<td"><div class="row mb-4 rowFirstDiv"><p class="row-p">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<label for="postal" class="col-sm-3 col-form-label">Name of Institute</label></p><p class="row-p"><label for="rowNumber" class="col-form-label" style="font-size: 20px;color: #062d73;"></label><input type="text"   name="instituteName" maxlength="50" class="alphabets-space-dot-hypen" onblur="addErrorList()" /></p></div></td>';
	newRowContent += '<td><div class="row mb-3"><p class="row-p"><label for="postal" class="col-sm-3 col-form-label">Degree</label></p><p class="row-p"><input type="text" name="degree"  maxlength="15" class="alphabets-space-dot-hypen" onblur="addErrorList()" /></p></div></td><td><div class="row mb-3"><p class="row-p"><label for="postal" class="col-sm-3 col-form-label">Major</label></p><p class="row-p"><input type="text" name="major"  maxlength="50" class="alphabets-space-dot-hypen" onblur="addErrorList()" /></p></div></td><td><div class="row mb-3"><p class="row-p"><label for="postal" class="col-sm-3 col-form-label">Year of passing</label></p><p class="row-p" style="display:flex"><input type="text"  placeholder="yyyy/mm/dd"  class="dobField datepicker-input"  name="yearOfPassing" onblur="addErrorList()" maxlength="10" style="width: 145px;" readonly="readonly"/><input type="date" class = "datef" onchange= "datevald(event)" id="" style="width: 22px; border: none"/></p></div></td><td><div><button type="button" class="btn btn-danger btn-delete btn-list-delete" style="border: double;float: right;" id="btn-delete"><i class="bi bi-trash-fill"></i></button></div></td>';
	var currentRow = $(".educationTable tbody tr").first();
	var newRow = currentRow.clone();

	currentRow.after(newRow);
	newRow.html(newRowContent);

	var inputsInCurrentRow = currentRow.find("input");
	var inputsInNewRow = newRow.find("input");
	inputsInNewRow.find(".error-fields").addClass("error-fields");

	inputsInNewRow.each(function(index) {
		$(this).val(inputsInCurrentRow.eq(index).val());
	});

	// Update the row numbers for all rows
	$(".educationTable tbody tr").each(function(index) {
		var rowNumberLabel = $(this).find("label[for='rowNumber']");
		rowNumberLabel.text(index + "."); // Add 1 to index for space
		rowNumberLabel.css("margin-right", "10px"); // Add padding for space
	});

	// Clear the input values in the current row
	currentRow.find("input").val("");
	currentRow.find(".error-fields").removeClass("error-fields");
	addErrorList();

});
// Event handler for the delete button
$(".educationTable").on("click", ".btn-delete", function() {
	$(this).closest("tr").remove();
	// Update the row numbers for all remaining rows
	$(".educationTable tbody tr").each(function(index) {
		var rowNumberLabel = $(this).find("label[for='rowNumber']");
		rowNumberLabel.text(index + ".");
		rowNumberLabel.css("margin-right", "10px"); // Add padding for space
	});
	const errorElement = document.getElementById("mobileNumberError");
	if (errorElement) {
		errorElement.textContent = '';
	}
	addErrorList();

});



$("#btn-addPastEmplyerRow").click(function() {
	var newRowContent = ' <td style="width: 20%;"> <div class="row mb-4 rowFirstDiv"> <p class="row-p">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<label for="postal" class="col-sm-3 col-form-label" style="font-size: 15px;">Company Name</label> </p> <p class="row-p"><label for="bulletLabel" class="col-form-label" style="font-size: 20px;color: #062d73;"></label><input type="text" id="postal" name="pastCompanyName" maxlength="50" class="alphabets-space-dot-number" onblur="addErrorList()" th:field="*{workHistoryMaster[__${workStatus.index}__].pastCompanyName}" /> </p> </div> </td><td><div class="row mb-3"> <p class="row-p"><label for="postal" class="col-sm-3 col-form-label">Department</label></p> <p class="row-p"><input type="text" id="postal" name="pastDepartment" maxlength="50" th:field="*{workHistoryMaster[__${workStatus.index}__].pastDepartment}" class="alphabets-space" onblur="addErrorList()"/> </p> </div> </td>';
	newRowContent += ' <td> <div class="row mb-3"> <p class="row-p"><label for="postal" class="col-sm-3 col-form-label">Designation</label></p> <p class="row-p"><input type="text" id="postal" name="pastDesignation" th:field="*{workHistoryMaster[__${workStatus.index}__].pastDesignation}" maxlength="50" class="alphabets-space-dot-number" onblur="addErrorList()" /> </p> </div> </td> <td> <div class="row mb-3"> <p class="row-p"><label for="pastDateOfJoining" class="col-sm-3 col-form-label">Date of Joining</label></p> <p class="row-p"><input type="text" placeholder="yyyy/mm/dd"  name="pastDateOfJoining" th:field="*{workHistoryMaster[__${workStatus.index}__].pastDateOfJoining}"  class="pastDateOfJoining1 datepicker-input" onblur="addErrorList()" onchange="updateTotalExperience()" maxlength="10"style="width: 145px;" readonly="readonly"/> <input type="date"class="datef" onchange="datevald(event)" id=""style="width: 22px; border: none" /> </p> </div> </td> <td> <div class="row mb-3"> <p class="row-p"><label for="pastReleaseDate" class="col-sm-3 col-form-label">Release Date</label></p> <p class="row-p"><input type="text"  placeholder="yyyy/mm/dd"   name="pastReleaseDate" th:field="*{workHistoryMaster[__${workStatus.index}__].pastReleaseDate}" class="pastReleaseDate1 datepicker-input" onblur="addErrorList()" onchange="updateTotalExperience()" maxlength="10"style="width: 145px;" readonly="readonly"/><input type="date" class = "datef" onchange= "datevald(event)" id="" style="width: 22px; border: none"/> </p> </div> </td><td><div><button type="button" class="btn btn-danger btn-delete btn-list-delete" style="border: double;float: right;" id="btn-delete"><i class="bi bi-trash-fill"></i></button></div></td>';
	var currentRow = $(".pastEmployerTable tbody tr").first();
	var newRow = currentRow.clone();

	currentRow.after(newRow);
	newRow.html(newRowContent);

	// Copy the values from the current row to the new row
	var inputsInCurrentRow = currentRow.find("input");
	var inputsInNewRow = newRow.find("input");

	inputsInNewRow.each(function(index) {
		$(this).val(inputsInCurrentRow.eq(index).val());
	});

	// Update the row numbers for all rows
	$(".pastEmployerTable tbody tr").each(function(index) {
		var rowNumberLabel = $(this).find("label[for='bulletLabel']");
		rowNumberLabel.text(index + ".");
		rowNumberLabel.css("margin-right", "10px"); // Add padding for space
	});

	// Clear the input values in the current row
	currentRow.find("input").val("");
	currentRow.find(".error-fields").removeClass("error-fields");
	addErrorList();

});

// Event handler for the delete button
$(".pastEmployerTable").on("click", ".btn-delete", function() {
	$(this).closest("tr").remove();

	// Update the row numbers for all remaining rows
	$(".pastEmployerTable tbody tr").each(function(index) {
		var rowNumberLabel = $(this).find("label[for='bulletLabel']");
		rowNumberLabel.text(index + ".");
		rowNumberLabel.css("margin-right", "10px"); // Add padding for space 
	});
	const errorElement = document.getElementById("mobileNumberError");
	if (errorElement) {
		errorElement.textContent = '';
	}
	addErrorList();
});

$("#btn-addProjectWorkExpRow").click(function() {
	var salesManagers1 = document.getElementById('salesmanager-list').value.split(/[,[\]]+/);
	var salesManagers = salesManagers1.filter(item => item.trim() !== '');

	var salesManagersids1 = document.getElementById('sales-ids').value.split(/[,[\]]+/);
	var salesManagersids = salesManagersids1.filter(item => item.trim() !== '');
	console.log(salesManagersids)
	var clientsids1 = document.getElementById('client-ids').value.split(/[,[\]]+/);
	var clientsids = clientsids1.filter(item => item.trim() !== '');
	console.log(clientsids)

	var clients1 = document.getElementById('client-list').value.split(/[,[\]]+/);
	var clients = clients1.filter(item => item.trim() !== '');
	console.log("Sales Managers:", salesManagers);
	console.log("Clients:", clients);

	var newRowContent = `<tr><td valign="top" ><div class="row mb-4"><p class="row-p"style="margin-left: 30px;"><label for="projectName" class="col-sm-3 col-form-label"> Project Name </label></p><p class="row-p"><label for="bulletLabel" class="col-form-label" style="font-size: 15px;color: #062d73;"></label><input type="text" id="" name="projectName" maxlength="50" class="alphabets-space-dot-number projectName" onblur="addErrorList()"></p></div></td><td valign="top" ><div class="row mb-3"><p class="row-p"><label for="clientName"class="col-sm-3 col-form-label">Client Name</label></p><p class="row-p"><select name="clientId" style="display: flex;"  class="selectField">`;
	newRowContent += `<option value="">Select Client Name</option>`;
	for (let i = 0; i < clients.length; i++) {
		newRowContent += `<option value=${clientsids[i]}>${clients[i]} </option>`;
	}
	newRowContent += `</select><input type="checkbox" class="hasOthersCheckbox" id="hasOthersCheckbox" onclick = "handleClick(event)"> <input type="hidden" class = "clientCheckBoxName" id="" name="clientCheckBox" value = "0"> <label for="hasOthersCheckbox">Has Others</label></p></div></td><td valign="top" ><div class="row mb-3"><p class="row-p"><label for="domain"class="col-sm-3 col-form-label">Industry/Domain</label></p><p class="row-p"><input type="text" name="industry" id=""  maxlength="50" class="alphabets-space" onblur="addErrorList()"/></p></div></td>`;
	newRowContent += `<td valign="top" ><div class="row mb-3"><p class="row-p"><label for="salesManager"class="col-sm-3 col-form-label">Sales Manager</label></p><p class="row-p"><select name = "salesManagerId" class="selectField">`;
	newRowContent += `<option value="">Select Sales Manager</option>`;

	for (let i = 0; i < salesManagers.length; i++) {
		newRowContent += `<option value=${salesManagersids[i]}> ${salesManagers[i]} </option>`;
	}
	newRowContent += `<option value="">Others </option>`;
	newRowContent += `</select></p></div></td><td valign="top" ><div class=""><p class="row-p"><label for="timePeriod"class="col-sm-3 col-form-label">Time Period <span style="color: red;">*</span> </label></p><p class="row-p"><input type="text" class="dobField timePeriodFrom1 datepicker-input" placeholder="yyyy/mm/dd"    name="projectTimeFrom" onblur="addErrorList()" maxlength="10"style="width: 170px;" readonly="readonly"/>
														<input type="date" class = "datef" onchange= "datevald(event)" id="" 
															style="width: 22px; border: none"/> ~<input type="text" class="dobField timePeriodTo1 datepicker-input" placeholder="yyyy/mm/dd" name="projectTimeTo"   onblur="addErrorList()" maxlength="10"style="width: 170px;" readonly="readonly"/>
														<input type="date" class = "datef" onchange= "datevald(event)" id="" 
															style="width: 22px; border: none"/></p></div></td><td><div><button type="button" class="btn btn-danger btn-prjExpdelete btn-list-delete" style="border: double;float: right;" id="btn-delete"><i class="bi bi-trash-fill"></i></button></div></td></tr>`
	newRowContent += `<tr><td valign="top" ><div class="row mb-3"><p class="row-p"style="margin-left: 30px;"><label for="projectRole"class="col-sm-3 col-form-label">Role</label></p><p class="row-p" style="margin-left: 30px;"><input type="text" id="" name="role"  maxlength="50" class="alphabets-space" onblur="addErrorList()" /></p></div></td><td valign="top" ><div class="row mb-3"><p class="row-p"><label for="noOfPeople"class="col-sm-3 col-form-label">No. of People</label></p><p class="row-p"><input type="text" id="" name="numberOfPeople" maxlength="10" class="numbers-validation" onblur="addErrorList()" /></p></div></td><td valign="top" ><div class="row mb-3"><p class="row-p"><label for="workPlace"class="col-sm-3 col-form-label">Work Place <span style="color: red;">*</span></label></p><p class="row-p"><select name="workPlace" id="workPlace" class="alphabets-space selectField workPlace" onblur="addErrorList()" ><option value="">Select Work Location</option><option value="India">India</option><option value="Japan">Japan</option></select></p></div></td><td valign="top" ><div class="row mb-3"><p class="row-p"> <label for="projectDetails" class="col-sm-3 col-form-label" >Project Details</label></p><p class="row-p"><textarea id="prjDescription" rows="2" cols="" class=""style="height: 60px;width: 300px;" name="projectDetail"  maxlength="500"></textarea></p></div></td><td valign="top" ><div class="row mb-3"><p class="row-p" ><label for="technicalDescri"class="col-sm-3 col-form-label">TechnicalDescription</label></p><p class="row-p"><textarea id="techDescription" name="technicalDescription" rows="4" cols="50" class=""style="height: 60px;width: 300px;"  maxlength="500"></textarea></p></div></td></tr>`;
	var currentRow = $(".projectExpDetailsTable tbody").first();
	var newRow = currentRow.clone();

	currentRow.after(newRow);
	newRow.html(newRowContent);

	// Copy the values from the current row to the new row (both input fields and textareas)
	var inputsInCurrentRow = currentRow.find("input, textarea,select");
	var inputsInNewRow = newRow.find("input, textarea,select");

	let m = `<select name="workHistoryMaster[0].clientId"  class="selectField" style="display: flex; >`;
	m += `<option value="">Select Client Name</option>`;
	for (let i = 0; i < clients.length; i++) {
		m += `<option value=${clientsids[i]}>${clients[i]} </option>`;
	}
	m += `</select>`
	for (let x = 0; x < inputsInCurrentRow.length; x++) {
		if (inputsInCurrentRow.eq(x + 1).hasClass('hasOthersCheckbox') && inputsInCurrentRow.eq(x + 1).is(":checked")) {
			//console.log("Enterd " + inputsInCurrentRow.eq(x + 2).getInputType())

			inputsInNewRow.eq(x + 1).prop('checked', true);
			inputsInNewRow.eq(x).replaceWith(("<input type =  'text' style = 'width: 190px; height: 30px;' class = 'branch-select' placeholder = 'Enter Client Name' name  = 'clientId' value =" + inputsInCurrentRow.eq(x).val() + " ></input>"))
			inputsInCurrentRow.eq(x + 1).prop('checked', false);
			inputsInNewRow.eq(x + 2).val("1")
			inputsInCurrentRow.eq(x).replaceWith((m));
			//inputsInNewRow.eq(x).val(inputsInCurrentRow.eq(x).val())
		} else {
			inputsInNewRow.eq(x).val(inputsInCurrentRow.eq(x).val());
			if (inputsInCurrentRow.eq(x).prop('tagName') == "INPUT" && inputsInCurrentRow.eq(x).attr('type') == "hidden") {
				inputsInCurrentRow.eq(x).val("0")
				console.log("ENTERED+++++s " + inputsInCurrentRow.eq(x).val())
			}

		}
	}
	/*inputsInNewRow.each(function(index) {
		$(this).val(inputsInCurrentRow.eq(index).val());
	});*/
	// Update the row numbers for all rows
	$(".projectExpDetailsTable tbody tr").each(function(index) {
		var bulletLabel = $(this).find("label[for='bulletLabel']");
		bulletLabel.text(" " + (Math.floor(index / 2)) + ".");
		bulletLabel.css("margin-right", "10px");
	});

	/*const z = Array.from(document.getElementsByClassName("hasOthersCheckbox"))
	z.forEach(y =>
		y.addEventListener("click", function handleClick(event) {
			const hiddenInput = event.currentTarget.nextElementSibling;

			if (event.target.checked) {
				const select = event.currentTarget.previousElementSibling;

				console.log("SELECt " + select)
				const inputField = document.createElement('input');
				inputField.setAttribute('type', 'text');
				inputField.setAttribute('style', 'width: 190px; height: 30px;');
				inputField.setAttribute('class', 'branch-select');
				inputField.setAttribute('id', select.getAttribute('id'));
				inputField.setAttribute('placeholder', 'Enter Client Name');
				if (select.getAttribute("name") == 'workHistoryMaster[0].clientId') {
					console.log("X " + select.getAttribute("name"))
					inputField.setAttribute('name', 'workHistoryMaster[0].clientName');
				} else {
					console.log("Y " + select.getAttribute("name"))
					inputField.setAttribute('name', 'clientId');

				}
				select.replaceWith(inputField)
				hiddenInput.value = "1"
			} else {
				let clients1 = document.getElementById('client-list').value.split(/[,[\]]+/);
				let clients = clients1.filter(item => item.trim() !== '');
				const inputField = event.currentTarget.previousElementSibling;
				const select = document.createElement('select');
				select.setAttribute('type', 'select');
				select.setAttribute('id', inputField.getAttribute("id"));
				select.setAttribute('style', 'width: 190px; height: 30px;');
				select.setAttribute('class', 'branch-select');
				select.setAttribute('placeholder', 'Enter Client Name');
				if (inputField.getAttribute("name") == 'workHistoryMaster[0].clientName') {
					console.log("XY " + inputField.getAttribute("name"))
					select.setAttribute('name', 'workHistoryMaster[0].clientId');
				} else {
					console.log("YX " + inputField.getAttribute("name"))
					select.setAttribute('name', 'clientId');
				}
				var option1 = document.createElement("option");
				option1.value = "0";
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
	)*/


	// Clear the input values in the current row
	currentRow.find("input, textarea").val("");
	currentRow.find("select").val("");
	currentRow.find(".error-fields").removeClass("error-fields");

	addErrorList();
});


// Event handler for the delete button
$(".projectExpDetailsTable").on("click", ".btn-prjExpdelete", function() {
	var deletedRow = $(this).closest("tr");
	var index = deletedRow.index();

	// Check if the current row is even (contains "projectName")
	if (index % 2 === 0) {
		deletedRow.next().remove();
	} else {
		deletedRow.prev().remove();
	}

	deletedRow.remove();

	// Update the row numbers for all remaining rows
	$(".projectExpDetailsTable tbody tr").each(function(index) {
		var bulletLabel = $(this).find("label[for='bulletLabel']");
		bulletLabel.text(" " + (Math.floor(index / 2)) + ".");
		bulletLabel.css("margin-right", "10px");
	});
	const errorElement = document.getElementById("mobileNumberError");
	if (errorElement) {
		errorElement.textContent = '';
	}
	addErrorList();
});



//added by Amulya[s] For technical Skills Row and Language skills row
$("#btn-addTechnicalSkillsRow").click(function() {
	var newRowContent = '<td><div class="row mb-3 rowFirstDiv"><p class="row-p">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<label for="postal" class="col-sm-3 col-form-label">Type</label></p><p class="row-p"><label for="bulletLabel" class="col-form-label" style="font-size: 20px;color: #062d73;"></label><select id="writing" name="techType" style="height:30px; width:197px;" ><option value="">Select Technical Type </option><option value="Programming Language">Programming Language</option><option value="Operating System">Operating System</option><option value="Framework">Framework</option><option value="Server">Server</option><option value="Database">Database </option><option value="Web Services">Web Services</option><option value="IDE">IDE</option><option value="Management Tools">Management Tools</option><option value="Designing Tools">Designing Tools</option><option value="Others">Others</option></select></p></div></td><td><div class="row mb-3"><p class="row-p"><label for="postal" class="col-sm-3 col-form-label">Skill Name</label></p><p class="row-p"><input type="text" name="techSkillName" class="alphabets-space-dot-hypen" onblur="addErrorList()" th:field="*{skillsMaster[__${skillStatus.index}__].techSkillName}" maxlength="12"/></p></div></td><td><div class="row mb-3"><p class="row-p"><label for="postal" class="col-sm-3 col-form-label">Level</label></p><p class="row-p"><select name="techLevel" th:field="*{skillsMaster[__${skillStatus.index}__].techLevel}" style="width: 198px; height: 30px;"><option value="">Select level</option><option value="0">No Work Experience</option><option value="1">Beginner</option><option value="2">Intermediate</option><option value="3">Advanced</option></select></p></div></td><td><div class="row mb-3"><p class="row-p"><label for="postal" class="col-sm-3 col-form-label">Experience</label></p><p class="row-p"><input type="text" name="techExperience" th:field="*{skillsMaster[__${skillStatus.index}__].techExperience}" class="experience" onblur="addErrorList()" maxlength="8"/></p></div></td><td><div class="row mb-3"><p class="row-p"><label for="postal" class="col-sm-3 col-form-label">Degree/Certification</label></p><p class="row-p"><input type="text" name="techDegree" class="alphabets-space-dot-number" onblur="addErrorList()"th:field="*{skillsMaster[__${skillStatus.index}__].techDegree}" maxlength="15"/></p>         </div></td><td><div class="row mb-3"><p class="row-p"><label for="postal" class="col-sm-3 col-form-label">Yearof passing</label></p><p class="row-p"><input type="text" placeholder="yyyy/mm/dd" class="datepicker-input" name= "techYearOfpassing" onblur="addErrorList()" maxlength="10" style="width: 145px;" readonly="readonly"/><input type="date" class = "datef" onchange= "datevald(event)" id="" style="width: 22px; border: none"/></p></div></td><td><div><button type="button" class="btn btn-danger btn-delete btn-list-delete" style="border: double;float: right;" id="btn-delete"><i class="bi bi-trash-fill"></i></button></div></td>';
	var currentRow = $(".technicalSkillsTable tbody tr").first();
	var newRow = currentRow.clone();

	currentRow.after(newRow);
	newRow.html(newRowContent);

	// Copy the values from the current row to the new row
	var inputsInCurrentRow = currentRow.find("input,select");
	var inputsInNewRow = newRow.find("input,select");

	inputsInNewRow.each(function(index) {
		$(this).val(inputsInCurrentRow.eq(index).val());
	});

	// Update the row numbers for all rows with some space
	$(".technicalSkillsTable tbody tr").each(function(index) {
		var rowNumberLabel = $(this).find("label[for='bulletLabel']");
		rowNumberLabel.text(index + "."); // Add 1 to index for space
		rowNumberLabel.css("margin-right", "10px"); // Add padding for space // Add padding for space
	});

	// Clear the input values in the current row
	currentRow.find("input,select").val("");
	currentRow.find(".error-fields").removeClass("error-fields");
	addErrorList();

});

// Event handler for the delete button
$(".technicalSkillsTable").on("click", ".btn-delete", function() {
	$(this).closest("tr").remove();

	// Update the row numbers for all remaining rows with some space
	$(".technicalSkillsTable tbody tr").each(function(index) {
		var rowNumberLabel = $(this).find("label[for='bulletLabel']");
		rowNumberLabel.text(index + "."); // Add 1 to index for space
		rowNumberLabel.css("margin-right", "10px"); // Add padding for space // Add padding for space
	});
		addErrorList();
});
$("#btn-addLanguageSkillsRow").click(function() {
	var newRowContent = '<td><div class="row mb-3 rowFirstDiv"><p class="row-p">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<label for="postal" class="col-sm-3 col-form-label">Language</label></p><p class="row-p"><label for="bulletLabel" class="col-form-label" style="font-size: 20px;color: #062d73;"></label><input type="text" name="langaugeType"  maxlength="12"  class="firstName" onblur="addErrorList()"/></p></div></td><td><div class="row mb-3"><p class="row-p"><label for="postal" class="col-sm-3 col-form-label">Speaking</label></p><p class="row-p"><select class="speaking" name="speaking" style="width: 185px; height: 30px;"><option value="5">Select Speaking skills</option><option value="0">NA</option><option value="1">Beginner</option><option value="2">Intermediate</option><option value="3">Advanced</option></select></p></div></td><td><div class="row mb-3"><p class="row-p"><label for="postal" class="col-sm-3 col-form-label" >Reading</label></p><p class="row-p"><select class="reading" name="reading" style="width: 185px; height: 30px;"><option value="5">Select Reading skills</option><option value="0">NA</option><option value="1">Beginner</option><option value="2">Intermediate</option><option value="3">Advanced</option></select></p></div></td><td><div class="row mb-3"><p class="row-p"><label for="postal" class="col-sm-3 col-form-label">Writing</label></p><p class="row-p"><select class="writing" name="writing" style="width: 185px; height: 30px;"><option value="5">Select Writing skills</option><option value="0">NA</option><option value="1">Beginner</option><option value="2">Intermediate</option><option value="3">Advanced</option></select></p></div></td><td><div class="row mb-3"><p class="row-p"><label for="postal" class="col-sm-3 col-form-label">Degree/Certification</label></p><p class="row-p"><input type="text" name="degreeCertification"  maxlength="15" style="width: 185px; height: 30px;" class="alphabets-space-dot-number" onblur="addErrorList()"/></p></div></td><td><div class="row mb-3"><p class="row-p"><label for="postal" class="col-sm-3 col-form-label">Year Of Passing</label></p><p class="row-p"><input type="text" placeholder="yyyy/mm/dd" class="datepicker-input"  name="langYearOfPassing"   maxlength="10" style="width: 145px;" readonly="readonly"/><input type="date" class = "datef" onchange= "datevald(event)" id="" style="width: 22px; border: none"/></p></div></td><td><div><button type="button" class="btn btn-danger btn-delete btn-list-delete" style="border: double;float: right;" id="btn-delete"><i class="bi bi-trash-fill"></i></button></div></td>';
	var currentRow = $(".languageSkillsTable tbody tr").first();
	var newRow = currentRow.clone();

	currentRow.after(newRow);
	newRow.html(newRowContent);

	// Copy the values from the current row to the new row
	var inputsInCurrentRow = currentRow.find("input, select");
	var inputsInNewRow = newRow.find("input, select");

	inputsInNewRow.each(function(index) {
		$(this).val(inputsInCurrentRow.eq(index).val());
	});

	// Update the row numbers for all rows with some space
	$(".languageSkillsTable tbody tr").each(function(index) {
		var rowNumberLabel = $(this).find("label[for='bulletLabel']");
		rowNumberLabel.text(index + "."); // Add 1 to index for space
		rowNumberLabel.css("margin-right", "10px"); // Add padding for space // Add padding for space
	});

	// Clear the input values in the current row
	currentRow.find("input").val("");
	currentRow.find("select").val(5);
	currentRow.find(".error-fields").removeClass("error-fields");
	addErrorList();
});

// Event handler for the delete button
$(".languageSkillsTable").on("click", ".btn-delete", function() {
	$(this).closest("tr").remove();

	// Update the row numbers for all remaining rows with some space
	$(".languageSkillsTable tbody tr").each(function(index) {
		var rowNumberLabel = $(this).find("label[for='bulletLabel']");
		rowNumberLabel.text(index + "."); // Add 1 to index for space
		rowNumberLabel.css("margin-right", "10px"); // Add padding for space // Add padding for space
	});
	const errorElement = document.getElementById("mobileNumberError");
	if (errorElement) {
		errorElement.textContent = '';
	}
		addErrorList();
});
//added by Amulya[E] For technical Skills Row and Language skills row
async function validateMobileNumberFormat(prop) {
	var mobileNumberInput = document.getElementById("mobileNo");
	var mobileNumber = mobileNumberInput.value;
	if (flagerroronsubmit == 0) {
		mobileNumberInput.classList.remove('error-fields');
	}
	if (mobileNumber != null && mobileNumber != "") {
		/*mobileNumberInput.classList.remove('error-fields');*/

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
			await checkDuplicate(prop)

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
		var regex = /^[\u3040-\u309F\u30A0-\u30FF\u4E00-\u9FFFA-Za-z\s]+$/;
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
	console.log("DATESSSSSSSSSSS " + dateInputs[0].value)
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
		prop.push('Only alphabets, spaces, hyphens, dots and japanese characters are allowed in this field.');
	}
}

function validateAlphabetsWithSpacesNumberAndDots(prop) {
	const inputs = document.getElementsByClassName("alphabets-space-dot-number");
	let flag = 1;

	for (let i = 0; i < inputs.length; i++) {
		const inputValue = inputs[i].value.trim();;
		const regex = /^[\u3040-\u309F\u30A0-\u30FF\u4E00-\u9FFFA-Za-z0-9\s\-\.]+$/u; // Updated regex to allow alphabets, numbers, spaces, hyphens, and dots

		if (inputValue != null && inputValue !== '' && !regex.test(inputValue)) {
			inputs[i].classList.add('error-fields');
			flag = 0;
		} else {
			inputs[i].classList.remove('error-fields');
		}
	}

	if (flag === 0) {
		prop.push('Only alphabets, numbers, spaces, hyphens, dots and japanese characters are allowed in this field.');
	}
}

async function validateEmployeeIdFormat(prop) {
	var employeeIdInputs = document.getElementsByClassName("employee-id-validation"); // Use a common class name
	for (var i = 0; i < employeeIdInputs.length; i++) {
		if (flagerroronsubmit == 0) {
			employeeIdInputs[i].classList.remove('error-fields');
		}
		var empid = employeeIdInputs[i].value;
		var empidRegex = /^[\u3040-\u309F\u30A0-\u30FF\u4E00-\u9FFFA-Za-z0-9\-]+$/u;
		if (empid != null && empid != "") {
			employeeIdInputs[i].classList.remove('error-fields');
			if (!empidRegex.test(empid)) {
				employeeIdInputs[i].classList.add('error-fields');
				prop.push('Please enter a valid EmployeeId containing  alphabets,Number and -.');

			} else {
				await checkEmpId(prop);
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

function validateAlphabetsNumbersAndDots(prop) {
	const inputs = document.querySelectorAll(".experience");
	let flag = 1;

	const regex = /^[A-Za-z0-9.\s]+$/;

	inputs.forEach(input => {
		const inputValue = input.value.trim();;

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

async function validateSkypeID(prop) {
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

async function validatePanCardFormat(prop) {
	console.log("PAN card")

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
	var firstNameInputValue = document.getElementsByClassName("requiredname");
	console.log("flagerroronsubmit " + flagerroronsubmit)
	for (var i = 0; i < firstNameInputValue.length; i++) {
		if (flagerroronsubmit == 0) {
			firstNameInputValue[i].classList.remove('error-fields');
		}
		var firstName = firstNameInputValue[i].value;
		var nameRegex = /^[\u3040-\u309F\u30A0-\u30FF\u4E00-\u9FFFA-Za-z\s]+$/;
		if (firstName != null && firstName != "") {
			firstNameInputValue[i].classList.remove('error-fields');
			if (!nameRegex.test(firstName)) {
				firstNameInputValue[i].classList.add('error-fields');
				prop.push('Please enter a valid Name containing only alphabets,spaces and japenese characters.');

			} else {
				firstNameInputValue[i].classList.remove('error-fields');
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

			var nameRegex = /^[\u3040-\u309F\u30A0-\u30FF\u4E00-\u9FFFA-Za-z\s]+$/;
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
const timePeriodFromInputValue = document.getElementsByClassName("timePeriodFrom1");
const timePeriodToInputValue = document.getElementsByClassName("timePeriodTo1");
const pastDateOfJoiningInputValue = document.getElementsByClassName("pastDateOfJoining1");
const pastReleaseDateInputValue = document.getElementsByClassName("pastReleaseDate1");

let submitflag = 0;
async function addErrorList() {
	console.log("HHUHUHUHUHH " + flagerroronsubmit)
	document.getElementById("mobileNumberError").textContent = '';
	let errorMessages = [];
	if (flag != 0) {
		flag = validateAllFields(errorMessages, flag);
	}
	validateNameFormat(errorMessages);
	validateFirstName(errorMessages);
	validateLastName(errorMessages);
	validateNationalityFormat(errorMessages);
	await validateEmployeeIdFormat(errorMessages);
	validateFirstNameFormat(errorMessages);
	await validateMobileNumberFormat(errorMessages);
	await validateEmailIdFormat(errorMessages);
	await validatePanCardFormat(errorMessages);
	await validatePersonalEmail(errorMessages);
	validateSkypeID(errorMessages);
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
	validateTimePeriodValue(errorMessages);
	validateDOB(errorMessages);
	if (flagonsubmit == 1)
		validateTimePeriodAndWorkPlace(errorMessages);


	//addRequiredFieldErrors(errorMessages);    
	// Validate profile picture size
	const profilePicInput = document.getElementById("profilePic");
	const maxSize = 1024 * 1024; // 1 MB in bytes, adjust as needed
	const profilePicErrorMessage = validateImageSize(profilePicInput, maxSize);
	if (profilePicErrorMessage) {
		errorMessages.push(profilePicErrorMessage);
	}

	for (let k = 0; k < errorMessages.length; k++) {
		let errorMessageElement = document.createElement('p');
		errorMessageElement.textContent = errorMessages[k];
		document.getElementById("mobileNumberError").appendChild(errorMessageElement);
	}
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
		await validateEmployeeIdFormat(errorMessages);
		validateFirstNameFormat(errorMessages);
		await validateMobileNumberFormat(errorMessages);
		await validateEmailIdFormat(errorMessages);
		await validatePanCardFormat(errorMessages);
		await validatePersonalEmail(errorMessages);
		validateSkypeID(errorMessages);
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

	if (errorMessages.length === 0) {
		// If no errors, submit the form
		myForm.submit();
	}
	else{
		window.scrollTo(0, 0);
	}
});

Submitbtn2.addEventListener("click", async function() {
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
		await validateEmployeeIdFormat(errorMessages);
		validateFirstNameFormat(errorMessages);
		await validateMobileNumberFormat(errorMessages);
		await validateEmailIdFormat(errorMessages);
		await validatePanCardFormat(errorMessages);
		await validatePersonalEmail(errorMessages);
		validateSkypeID(errorMessages);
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

	if (errorMessages.length === 0) {
		// If no errors, submit the form
		myForm.submit();
	}
	else{
		window.scrollTo(0, 0);
	}
});

Submitbtn3.addEventListener("click", async function() {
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
		await validateEmployeeIdFormat(errorMessages);
		validateFirstNameFormat(errorMessages);
		await validateMobileNumberFormat(errorMessages);
		await validateEmailIdFormat(errorMessages);
		await validatePanCardFormat(errorMessages);
		await validatePersonalEmail(errorMessages);
		validateSkypeID(errorMessages);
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

	if (errorMessages.length === 0) {
		// If no errors, submit the form
		myForm.submit();
	}
	else{
		window.scrollTo(0, 0);
	}
});

function validateTimePeriodAndWorkPlace(prop) {
	let projName = document.getElementsByClassName("projectName");
	let timeStart = document.getElementsByClassName("timePeriodFrom1");
	let timeEnd = document.getElementsByClassName("timePeriodTo1");
	let workPlace = document.getElementsByClassName("workPlace");
	let flag1 = 0;
	for (let i = 0; i < timeStart.length; i++) {
		if (projName[i].value != null && projName[i].value != "" && projName[i].value != undefined) {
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
		prop.push("Enter Work Place details");
	}
	if (flag1 == 2) {
		prop.push("Enter Time period details");
	}


}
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
						console.log("Entered")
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
	console.log("TOTALLLLL " + totalExperience)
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
	console.log(totalExperience.toFixed(1) + ' Years')
	// Update the "totalExperience" input field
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
	/*let dateInputs = document.querySelectorAll(".requiredatepicker-input");
	let dateValue = dateInputs[0];
	if (dateValue.value === null || dateValue.value === '' || dateValue.value === undefined) {
		dateValue.classList.add('error-fields');
		prop.push('Please enter required DOB field');
		flag = 1;
	}*/
/*	let mobileNumber = document.getElementById("mobileNo");
	if (mobileNumber.value === null || mobileNumber.value === '' || mobileNumber.value === undefined) {
		mobileNumber.classList.add('error-fields');
		prop.push('Please enter required mobile no field');
		flag = 1

	}*/
	let emailId = document.getElementById("emailId");
	if (emailId.value === null || emailId.value === '' || emailId.value === undefined) {
		emailId.classList.add('error-fields');
		prop.push('Please enter required email id field');
		flag = 1
	}
/*
	let personalEmailId = document.getElementById("personalEmailId");
	if (personalEmailId.value === null || personalEmailId.value === '' || personalEmailId.value === undefined) {
		personalEmailId.classList.add('error-fields');
		prop.push('Please enter required personal email id field');
		flag = 1
	}*/

	/*let nationality = document.getElementsByClassName("Nationality");
	if (nationality[0].value === null || nationality[0].value === "" || nationality[0].value === undefined) {
		nationality[0].classList.add('error-fields');
		prop.push('Please enter required nationality field');
		flag = 1
	}*/

	let selectField = document.getElementById("employeeRole-select");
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
	}
	let selectFieldType = document.getElementById("employeeType-select");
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
	}
	return flag;
}

const selectField = document.getElementById("employeeRole-select");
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
		addErrorList()
	} else {
		inp.value = ""
		addErrorList()

	}
}










