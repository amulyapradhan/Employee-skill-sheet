/**
 * 
 */
$("#btn-clear").click(function() {
	$("#emp_id").val("");
	$("#password").val("");
});

/*Next button operation*/
$("#btn-homeTabNext").click(function() {
	$("#pills-profile-tab").click()
});
$("#btn-employmentTabNext").click(function() {
	$("#pills-contact-tab").click()
});
/*Next END*/
$("#btn-homeTabPrevious").click(function() {
	$("#pills-home-tab").click()
});
/*Back button operation*/
$("#btn-employmentTabprev").click(function() {
	$("#pills-home-tab").click()
});

$("#btn-skillsTabprev").click(function() {
	$("#pills-profile-tab").click()
});
/*Back End*/





//added by Amulya[E] For technical Skills Row and Language skills row
//Add[s]Gayatri



$("#btn-addPastEmplyerRow").click(function() {



	// Increment the row counter and use it in the label
	var newRowContent = ' <td style="width: 30px;"><label for="bulletLabel" class="col-form-label"style="font-size: 15px; color: #062d73; text-align: center; width: 30px;"> </label></td><td> <div class="row mb-4 rowFirstDiv"> <p class="row-p"><label for="postal" class="col-sm-3 col-form-label">Company Name</label> </p> <p class="row-p"><input type="text" maxlength="50" name="pastCompanyName" id="postal" th:field="*{workHistoryMaster[__${workStatus.index}__].pastCompanyName}" class="alphabets-space-dot-number" onblur="multierror()"/> </p> </div> </td><td><div class="row mb-3"> <p class="row-p"><label for="postal" class="col-sm-3 col-form-label">Department</label></p> <p class="row-p"><input type="text" maxlenth="20" name="pastDepartment" id="postal" th:field="*{workHistoryMaster[__${workStatus.index}__].pastDepartment}"  class="name" onblur="multierror()"/> </p> </div> </td>';
	newRowContent += ' <td> <div class="row mb-3"> <p class="row-p"><label for="postal" class="col-sm-3 col-form-label">Designation</label></p> <p class="row-p"><input type="text" maxlenth="25" name="pastDesignation" "th:field="*{workHistoryMaster[__${workStatus.index}__].pastDesignation}" class="alphabets-space-dot-number"  onblur="multierror()" /> </p> </div> </td> <td> <div class="row mb-3"> <p class="row-p"><label for="postal" class="col-sm-3 col-form-label">Date of Joining</label></p> <p class="row-p"><input type="text" placeholder="yyyy/mm/dd" name="pastDateOfJoining"  th:field="*{workHistoryMaster[__${workStatus.index}__].pastDateOfJoining}" class="dateo datepicker-input pastDateOfJoining" onblur="multierror()" style="width: 170px;" readonly=readonly/><input type="date" class = "datef" onchange= "datevald(event)" id="" style="width: 22px; border: none"/> </p> </div> </td> <td> <div class="row mb-3"> <p class="row-p"><label for="postal" class="col-sm-3 col-form-label">Release Date</label></p> <p class="row-p"><input type="text" placeholder="yyyy/mm/dd" name="pastReleaseDate"  th:field="*{workHistoryMaster[__${workStatus.index}__].pastReleaseDate}" class="dateo datepicker-input pastReleaseDate" onblur="multierror()"style="width: 170px;" readonly=readonly/><input type="date" class = "datef" onchange= "datevald(event)" id="" style="width: 22px; border: none"/> </p> </div> </td><td><div><button type="button" class="btn btn-danger btn-delete btn-list-delete" style="border: double;float: right;" id="btn-delete"><i class="bi bi-trash-fill"></i></button></div></td>';


	var currentRow = $(".outerpastEmployerTable tbody tr").first();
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
	$(".outerpastEmployerTable tbody tr").each(function(index) {
		if (index != 0) {
			$(this).find("label[for='bulletLabel']").text(index);
			$(this).find("label[for='bulletLabel']").html(index + "." + "&nbsp;&nbsp;");
		}


	});

	// Clear the input values in the current row
	currentRow.find("input").val("");
	multierror()

});

// Event handler for the delete button
$(".outerpastEmployerTable").on("click", ".btn-delete", function() {
	$(this).closest("tr").remove();

	// Update the row numbers for all remaining rows
	$(".outerpastEmployerTable tbody tr").each(function(index) {
		if (index != 0) {
			$(this).find("label[for='bulletLabel']").text(index);
			$(this).find("label[for='bulletLabel']").html(index + "." + "&nbsp;&nbsp;");
		}

	});
	const errorElement = document.getElementById("mobileNumberError");
	if (errorElement) {
		errorElement.textContent = '';
	}
	multierror()
});



$("#btn-addSkills").click(function() {
	var newRowContent = '<td style="width: 30px;"><label for="bulletLabel" class="col-form-label"style="font-size: 15px; color: #062d73; text-align: center; width: 30px;"> </label></td><td><div class="row mb-4 rowFirstDiv"><p class="row-p"><label for="projectName" class="col-sm-3 col-form-label"> Type </label></p><p class="row-p"><select id="writing" name="skillsType" style="width: 198px; height: 30px;" th:field="*{skillsMaster[__${skillStatus.index}__].techType}"><option value="">Select Technical Type </option><option value="Programming Language">Programming Language</option><option value="Operating System">Operating System</option><option value="Framework">Framework</option><option value="Server">Server</option><option value="Database">Database </option><option value="Web Services">Web Services</option><option value="IDE">IDE</option><option value="Management Tools">Management Tools</option><option value="Designing Tools">Designing Tools</option><option value="Others">Others</option></select></p></div></td>';
	newRowContent += '<td><div class="row mb-3"><p class="row-p"><label for="projectName" class="col-sm-3 col-form-label"> Skill Name </label></p><p class="row-p"><input type="text" maxlength="20" name="skillsName " id="postal" th:field="*{skillsMaster[__${skillStatus.index}__].techSkillName}" class="employer"  onblur="multierror()"/></p></div></td><td><div class="row mb-3"><p class="row-p"><label for="projectName" class="col-sm-3 col-form-label"> Level</label></p><p class="row-p"><select name="skillsLevel" id="select-selectSalesManager"class="selectField" th:field="*{skillsMaster[__${skillStatus.index}__].techLevel}"><option value="">Select level</option><option value="1">No Work Exp</option><option value="2">Begineer</option><option value="3">Intermediate</option><option value="4">Advanced</option></select></p></div></td><td><div class="row mb-3"><p class="row-p"><label for="workPlace"class="col-sm-3 col-form-label">Experience</label></p><p class="row-p"><input type="text" maxlength="15" name="skillsExperience" id="postal" th:field="*{skillsMaster[__${skillStatus.index}__].techExperienece}" class="experience" onblur="multierror()"/></p></div></td><td><div class="row mb-3"><p class="row-p"><label for="workPlace"class="col-sm-3 col-form-label">Degree/Certification</label></p><p class="row-p"><input type="text" maxlength="15" name="skillsDegree" id="postal" th:field="*{postalCode}" class="alphabets-space-dot-number" onblur="multierror()"/></p></div></td><td><div class="row mb-3"><p class="row-p"><label for="workPlace"class="col-sm-3 col-form-label">Year Of Passing</label></p><p class="row-p"><input type="text" placeholder="yyyy/mm/dd" name="techyearOfPassing" class="datepicker-input dobField dateo"  th:field="*{skillsMaster[__${skillStatus.index}__].techYearOfpassing}" onblur="multierror()" style="width: 170px;" readonly=readonly/><input type="date" class = "datef" onchange= "datevald(event)" id="" style="width: 22px; border: none"/></p></div></td><td><div><button type="button" class="btn btn-danger btn-delete btn-list-delete" style=" border: double;float: right;margin-right:2px; " id="btn-delete"><i class="bi bi-trash-fill"></i></button></div></td>';


	var currentRow = $(".outerSkills tbody tr").first();
	var newRow = currentRow.clone();

	currentRow.after(newRow);
	newRow.html(newRowContent);

	// Copy the values from the current row to the new row
	var inputsInCurrentRow = currentRow.find("input,select");
	var inputsInNewRow = newRow.find("input,select");

	inputsInNewRow.each(function(index) {
		$(this).val(inputsInCurrentRow.eq(index).val());
	});

	// Update the row numbers for all rows
	$(".outerSkills tbody tr").each(function(index) {
		if (index != 0) {
			$(this).find("label[for='bulletLabel']").text(index);
			$(this).find("label[for='bulletLabel']").html(index + "." + "&nbsp;&nbsp;");
		}

	});

	// Clear the input values in the current row
	currentRow.find("input,select").val("");
	multierror()

});

// Event handler for the delete button
$(".outerSkills").on("click", ".btn-delete", function() {
	$(this).closest("tr").remove();

	// Update the row numbers for all remaining rows
	$(".outerSkills tbody tr").each(function(index) {
		if (index != 0) {
			$(this).find("label[for='bulletLabel']").text(index);
			$(this).find("label[for='bulletLabel']").html(index + "." + "&nbsp;&nbsp;");
		}

	});
	const errorElement = document.getElementById("mobileNumberError");
	if (errorElement) {
		errorElement.textContent = '';
	}
	multierror()
});

$("#btn-addEducationRow").click(function() {
	var newRowContent = '<td style="width: 30px;"><label for="bulletLabel" class="col-form-label"style="font-size: 15px; color: #062d73; text-align: center; width: 30px;"> </label></td><td><div class="row mb-4 rowFirstDiv"><p class="row-p" ><label for="postal" class="col-sm-3 col-form-label">Name of Institute</label></p><p class="row-p"><input type="text" id="postal"  maxlength="50" name="instituteName" th:field="*{workHistoryMaster[__${workStatus.index}__].instituteName}" class="employer" onblur="multierror()"/></p></div></td>';
	newRowContent += '<td><div class="row mb-3"><p class="row-p"><label for="postal" class="col-sm-3 col-form-label">Degree</label></p><p class="row-p"><input type="text" name="degree" maxlength="40" id="postal" th:field="*{workHistoryMaster[__${workStatus.index}__].degree}" class="employer" onblur="multierror()"/></p></div></td><td><div class="row mb-3"><p class="row-p"><label for="postal" class="col-sm-3 col-form-label">Major</label></p><p class="row-p"><input type="text" id="" name="major" th:field="*{workHistoryMaster[__${workStatus.index}__].major}" maxlength="30" class="employer" onblur="multierror()"></p></div></td><td><div class="row mb-3"><p class="row-p"><label for="postal" class="col-sm-3 col-form-label">Year of passing</label></p><p class="row-p"><input type="text" name="yearOfPassing" placeholder="yyyy/mm/dd" class="datepicker-input dateo" th:field="*{workHistoryMaster[__${workStatus.index}__].yearOfPassing}" onblur="multierror()"style="width: 170px;" readonly=readonly/><input type="date" class = "datef" onchange= "datevald(event)" id="" style="width: 22px; border: none"/></p></div></td><td><div><button type="button" class="btn btn-danger btn-delete btn-list-delete" style="border: double;float: right;" id="btn-delete"><i class="bi bi-trash-fill"></i></button></div></td>';


	var currentRow = $(".outereducationTable tbody tr").first();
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
	$(".outereducationTable tbody tr").each(function(index) {
		if (index != 0) {
			$(this).find("label[for='bulletLabel']").text(index);
			$(this).find("label[for='bulletLabel']").html(index + "." + "&nbsp;&nbsp;");
		}
	});

	// Clear the input values in the current row
	currentRow.find("input").val("");
	multierror()

});

// Event handler for the delete button
$(".outereducationTable").on("click", ".btn-delete", function() {
	$(this).closest("tr").remove();

	// Update the row numbers for all remaining rows
	$(".outereducationTable tbody tr").each(function(index) {
		if (index != 0) {
			$(this).find("label[for='bulletLabel']").text(index);
			$(this).find("label[for='bulletLabel']").html(index + "." + "&nbsp;&nbsp;");
		}

	});
	const errorElement = document.getElementById("mobileNumberError");
	if (errorElement) {
		errorElement.textContent = '';
	}
	multierror()
});


$("#btn-addProjectWorkExpRow").click(function() {
	//var newRowContent = '<tr>';
	var newRowContent = '<tr><td style="width: 30px;"><label for="bulletLabel" class="col-form-label"style="font-size: 15px; color: #062d73; text-align: center; width: 30px;"> </label></td><td><div class="row mb-4 rowFirstDiv"><p class="row-p"><label for="projectName" class="col-sm-3 col-form-label"> Project Name </label></p><p class="row-p"><input type="text" id="" name="projectName" th:field="*{workHistoryMaster[__${workStatus.index}__].projectName}" maxlength="50" class="alphabets-space-dot-number projectName" onblur="multierror()"></p></div></td><td><div class="row mb-3"><p class="row-p"><label for="clientName"class="col-sm-3 col-form-label">Client Name</label></p><p class="row-p"><input type="text" id="" name="clientName" th:field="*{workHistoryMaster[__${workStatus.index}__].clientName}" maxlength="50" class="employer" onblur="multierror()"/></p></div></td><td><div class="row mb-3"><p class="row-p"><label for="domain"class="col-sm-3 col-form-label">Industry/Domain</label></p><p class="row-p"><input type="text" id="" name="industryDomain" th:field="*{workHistoryMaster[__${workStatus.index}__].industry}" maxlength="50" class="name" onblur="multierror()"/></p></div></td>';
	newRowContent += '<td><div class="" style="margin-top: 15px;"><p class="row-p"><label for="timePeriod"class="col-sm-3 col-form-label">Time Period</label></p><p class="row-p"><input type="text" placeholder="yyyy/mm/dd" name="projectTimeFrom"  class="dateo datepicker-input timePeriodFrom"   th:field="*{workHistoryMaster[__${workStatus.index}__].projectTimeFrom}"  onblur="multierror()"style="width: 170px;" readonly=readonly/><input type="date" class = "datef" onchange= "datevald(event)" id="" style="width: 22px; border: none"/> ~<input type="text" placeholder="yyyy/mm/dd" name="projectTimeTo" class="dateo datepicker-input timePeriodTo"  th:field="*{workHistoryMaster[__${workStatus.index}__].projectTimeTo}"  onblur = "multierror()"style="width: 170px;" readonly=readonly/><input type="date" class = "datef" onchange= "datevald(event)" id="" style="width: 22px; border: none"/></p></div></td><td><div><button type="button" class="btn btn-danger btn-prjExpdelete btn-list-delete" style="border: double;float: right;" id="btn-delete"><i class="bi bi-trash-fill"></i></button></div></td></tr>'
	newRowContent += '<tr><td></td><td><div class="row mb-3 rowFirstDiv"><p class="row-p" ><label for="projectRole"class="col-sm-3 col-form-label">Role</label></p><p class="row-p"><input type="text" id="role" name="role" th:field="*{workHistoryMaster[__${workStatus.index}__].role}" maxlength="50" class="name" onblur="multierror()"/></p></div></td><td><div class="row mb-3"><p class="row-p"><label for="noOfPeople"class="col-sm-3 col-form-label">No. of People</label></p><p class="row-p"><input type="text" id="" name="numberOfPeople" th:field="*{workHistoryMaster[__${workStatus.index}__].numberOfPeople}" maxlength="10" class="numbers-validation" onblur="multierror()"/></p></div></td><td><div class="row mb-3"><p class="row-p"><label for="workPlace"class="col-sm-3 col-form-label">Work Place</label></p><p class="row-p"><select th:field="*{workHistoryMaster[__${workStatus.index}__].workPlace}" name="workPlace" class="name selectField workLocation" onblur="multierror()"><option value="">Select Work Location</option><option value="India">India</option><option value="Japan">Japan</option></select></p></div></td><td><div class="row mb-3"><p class="row-p" style="margin-top: 35px;"><label for="projectDetails"class="col-sm-3 col-form-label">Project Details</label></p><p class="row-p"><textarea id="prjDescription" name="projectDetail" rows="2" cols="" class="" style="height: 60px; width: 300px;" th:field="*{workHistoryMaster[__${workStatus.index}__].projectDetail}" maxlength="500"></textarea></p></div></td><td><div class="row mb-3"><p class="row-p" style="margin-top: 35px;"><label for="technicalDescri"class="col-sm-3 col-form-label">TechnicalDescription</label></p><p class="row-p"><textarea id="techDescription" rows="4" cols="50" name="technicalDescription"	class="" style="height: 60px; width: 300px;" th:field="*{workHistoryMaster[__${workStatus.index}__].technicalDescription}" maxlength="500"></textarea></p></div></td></tr>';
	//newRowContent += '</tr>';
	var currentRow = $(".outerproject tbody").first();
	var newRow = currentRow.clone();

	currentRow.after(newRow);
	newRow.html(newRowContent);

	// Copy the values from the current row to the new row
	var inputsInCurrentRow = currentRow.find("input, textarea, select");
	var inputsInNewRow = newRow.find("input, textarea, select");

	inputsInNewRow.each(function(index) {
		$(this).val(inputsInCurrentRow.eq(index).val());
	});

	// Update the row numbers for all rows
	$(".outerproject tbody tr").each(function(index) {
		if (index != 0) {
			$(this).find("label[for='bulletLabel']").text(Math.floor((index) / 2));
			$(this).find("label[for='bulletLabel']").html(Math.floor((index) / 2) + "." + "&nbsp;&nbsp;");
		}

	});

	// Clear the input values in the current row
	currentRow.find("input, textarea, select").val("");
	multierror()

});


$(".outerproject").on("click", ".btn-prjExpdelete", function() {
	var deletedRow = $(this).closest("tr");
	var index = deletedRow.index();

	// Check if the current row is even (contains "projectName")
	if (index % 2 === 0) {
		deletedRow.next().remove(); // Remove the corresponding description row
	} else {
		deletedRow.prev().remove(); // Remove the corresponding header row
	}

	deletedRow.remove();

	// Update the row numbers for all remaining rows
	$(".outerproject tbody tr").each(function(index) {
		if (index != 0) {
			var bulletLabel = $(this).find("label[for='bulletLabel']");
			bulletLabel.text(" " + (Math.floor(index / 2)));
			$(this).find("label[for='bulletLabel']").html(Math.floor((index) / 2) + "." + "&nbsp;&nbsp;");
		}
	});
	const errorElement = document.getElementById("mobileNumberError");
	if (errorElement) {
		errorElement.textContent = '';
	}
	multierror()
});
$("#btn-addLanguageSkillsRow").click(function() {
	var newRowContent = '<td style="width: 30px;"><label for="bulletLabel" class="col-form-label"style="font-size: 15px; color: #062d73; text-align: center; width: 30px;"> </label></td><td><div class="row mb-4 rowFirstDiv"><p class="row-p"><label for="postal" class="col-sm-3 col-form-label">Language</label></p><p class="row-p"><input type="text" maxlength="30" name="langaugeType" th:field="*{skillsMaster[__${skillStatus.index}__].languageType}"  class="name" onblur="multierror()"/></p></div></td><td><div class="row mb-3"><p class="row-p"><label for="postal" class="col-sm-3 col-form-label">Speaking</label></p><p class="row-p"><select name="speaking" th:field="*{skillsMaster[__${skillStatus.index}__].speaking}" style="width: 198px; height: 30px;" class="speaking"><option value=5>Select speaking skills</option><option value=0>NA</option><option value=1>Beginner</option><option value=2>Intermediate</option><option value=3>Advanced</option></select></p></div></td><td><div class="row mb-3"><p class="row-p"><label for="postal" class="col-sm-3 col-form-label">Reading</label></p><p class="row-p"><select name="reading" th:field="*{skillsMaster[__${skillStatus.index}__].reading}" style="width: 198px; height: 30px;" class="reading"><option value=5>Select reading skills</option><option value=0>NA</option><option value=1>Beginner</option><option value=2>Intermediate</option><option value=3>Advanced</option></select></div></td><td><div class="row mb-3"><p class="row-p"><label for="postal" class="col-sm-3 col-form-label">Writing</label></p><p class="row-p"><select name="writing" th:field="*{skillsMaster[__${skillStatus.index}__].writing}" style="width: 198px; height: 30px;" class="writing"><option value=5>Select writing skills</option><option value=0>NA</option><option value=1>Beginner</option><option value=2>Intermediate</option><option value=3>Advanced</option></select></p></div></td><td><div class="row mb-3"><p class="row-p"><label for="postal" class="col-sm-3 col-form-label">Degree/Certification</label></p><p class="row-p"><input type="text" maxlength="15" name="degreeCertification" th:field="*{skillsMaster[__${skillStatus.index}__].degreeCertification}"class="alphabets-space-dot-number" onblur="multierror()"/></p></div></td><td><div class="row mb-3"><p class="row-p"><label for="postal" class="col-sm-3 col-form-label">Year Of Passing</label></p><p class="row-p"><input type="text"  placeholder="yyyy/mm/dd" name="langYearOfpassing"  class="dateo datepicker-input" th:field="*{skillsMaster[__${skillStatus.index}__].yearOfpassing}"  onblur="multierror()" style="width: 170px;" readonly=readonly/><input type="date" class = "datef" onchange= "datevald(event)" id="" style="width: 22px; border: none"/></p></div></td><td><div><button type="button" class="btn btn-danger btn-delete btn-list-delete" style="border: double;float: right;" id="btn-delete"><i class="bi bi-trash-fill"></i></button></div></td>';
	var currentRow = $(".outerlanguageSkillsTable tbody tr").first();
	var newRow = currentRow.clone();

	currentRow.after(newRow);
	newRow.html(newRowContent);

	// Copy the values from the current row to the new row
	var inputsInCurrentRow = currentRow.find("input,select");
	var inputsInNewRow = newRow.find("input,select");
	console.log(inputsInCurrentRow)
	console.log(inputsInNewRow)

	inputsInNewRow.each(function(index) {
		$(this).val(inputsInCurrentRow.eq(index).val());
	});

	// Update the row numbers for all rows
	$(".outerlanguageSkillsTable tbody tr").each(function(index) {
		if (index != 0) {
			$(this).find("label[for='bulletLabel']").text(index);
			$(this).find("label[for='bulletLabel']").html(index + "." + "&nbsp;&nbsp;");
		}

	});

	// Clear the input values in the current row
	currentRow.find("input").val("");
	currentRow.find("select").val(5);
	multierror()

});

// Event handler for the delete button
$(".outerlanguageSkillsTable").on("click", ".btn-delete", function() {
	$(this).closest("tr").remove();

	// Update the row numbers for all remaining rows
	$(".outerlanguageSkillsTable tbody tr").each(function(index) {
		if (index != 0) {
			$(this).find("label[for='bulletLabel']").text(index);
			$(this).find("label[for='bulletLabel']").html(index + "." + "&nbsp;&nbsp;");
		}

	});
	const errorElement = document.getElementById("mobileNumberError");
	if (errorElement) {
		errorElement.textContent = '';
	}
	multierror()
});

//Add[E]Gayatri																																																																																																				  




/* This method will delete a row from the table for the corresponding clicked row*/
$(document).on("click", '.btn-delete', function() {
	$(this).closest('tr').remove();
});

$(document).on("click", '.btn-prjExpdelete', function() {
	var closestRow = $(this).closest('tr');
	closestRow.add(closestRow.next()).remove();
});


/*Clear btn operation*/

$("#homeTabBtnClear").click(function() {
	document.getElementById('mobileNumberError').textContent = '';
	jQuery("#pills-home").find(':input').each(function() {
		clearAllInputFields(this);
	});
});
$("#employmentTabBtnClear").click(function() {
	jQuery("#pills-profile").find(':input').each(function() {
		clearAllInputFields(this);
	});
});
$("#skillsTabBtnClear").click(function() {
	jQuery("#pills-contact").find(':input').each(function() {
		clearAllInputFields(this);
	});
});

function clearAllInputFields(inputType) {
	switch (inputType.type) {
		case 'password':
		case 'text':
		case 'textarea':
		case 'file':
		case 'select-one':
		case 'select-multiple':
		case 'date':
		case 'number':
		case 'tel':

		case 'email':
			jQuery(inputType).val('');
			break;
		case 'checkbox':
		case 'radio':
			// Check one of the radio buttons in the group
			const radioGroup = document.getElementsByName(inputType.name);
			if (radioGroup.length > 0) {
				radioGroup[0].checked = true;
			}
			break;
	}
	//flagonsubmit = 0
	console.log("dwdwdwdwdw" + flagerroronsubmit)
	flagerroronsubmit = 0
	flag = 0
	//ADDED [S] Amulya 

	// Reset radio buttons to their initial state
	if (inputType.type === 'radio') {
		const radioGroup = document.getElementsByName(inputType.name);
		if (radioGroup.length > 0) {
			radioGroup[0].checked = true; // Check the first radio button in the group
		}
	}
	// to clear the success message
	const successMessage = document.getElementById("success-message");
	if (successMessage) {
		successMessage.textContent = '';
	}

	const errorMessage2 = document.getElementById("errorMessage2");
	if (errorMessage2) {
		errorMessage2.textContent = '';
	}

	// Reset the "reading" select element to its initial state
	const readingSelects = document.querySelectorAll('.reading');
	readingSelects.forEach(select => {
		select.value = '5'; // Set it to the initial value (in this case, 5) for each element
	});

	// Reset the "writing" select element to its initial state
	const writingSelect = document.querySelectorAll('.writing');
	writingSelect.forEach(select => {
		select.value = '5'; // Set it to the initial value (in this case, 5) for each element
	});

	// Reset the "writing" select element to its initial state
	const speakingSelect = document.querySelectorAll('.speaking');
	speakingSelect.forEach(select => {
		select.value = '5'; // Set it to the initial value (in this case, 5) for each element
	});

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

	const repuiredErrorElement = document.getElementById("requiredFieldError");
	if (repuiredErrorElement) {
		repuiredErrorElement.textContent = '';
	}
	
	
	const injapanSelect = document.querySelectorAll('.injapan');
	injapanSelect.forEach(select => {
		select.value = '2'; 
	});

	//ADDED [E] Amulya
}

/* slider bar script */

const select = (el, all = false) => {
	el = el.trim()
	if (all) {
		return [...document.querySelectorAll(el)]
	} else {
		return document.querySelector(el)
	}
}

/**
 * Easy event listener function
 */
const on = (type, el, listener, all = false) => {
	if (all) {
		select(el, all).forEach(e => e.addEventListener(type, listener))
	} else {
		select(el, all).addEventListener(type, listener)
	}
}

/**
 * Easy on scroll event listener 
 */
const onscroll = (el, listener) => {
	el.addEventListener('scroll', listener)
}

/**
 * Sidebar toggle
 */
if (select('.toggle-sidebar-btn')) {
	on('click', '.toggle-sidebar-btn', function(e) {
		select('body').classList.toggle('toggle-sidebar')
	})
}


/*End*/
