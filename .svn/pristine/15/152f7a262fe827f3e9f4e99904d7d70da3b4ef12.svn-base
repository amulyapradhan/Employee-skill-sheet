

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
			inputField.setAttribute('id', 'clientName');
			inputField.setAttribute('placeholder', 'Enter Client Name');
			inputField.setAttribute('name', select.getAttribute("name"));
			if (select.getAttribute("name") == 'projectViewExp[0].clientId') {
				console.log("X " + select.getAttribute("name"))
				inputField.setAttribute('name', 'projectViewExp[0].clientName');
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
			select.setAttribute('id', 'clientName');
			if (inputField.getAttribute("name") == 'projectViewExp[0].clientName') {
				console.log("XY " + inputField.getAttribute("name"))
				select.setAttribute('name', 'projectViewExp[0].clientId');
			} else {
				console.log("YX " + inputField.getAttribute("name"))
				select.setAttribute('name', 'clientId');
			}
			select.setAttribute('placeholder', 'Enter Client Name');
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
	)
)


const submitButton = document.getElementById("regBtnRegister");
const form = document.getElementById("myForm");
let x = 1
$("#btn-addProjectWorkExpRow1").click(function() {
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
	deleter.addEventListener("blur", multierror)
	if (document.getElementById("btn-clear1") != null)
		document.getElementById("btn-clear1").replaceWith(deleter);

	var newRowContent = `<tr class="projectExpRow"><td
												style="width: 30px;">
													<label for="bulletLabel" class="col-form-label"
														style="font-size: 15px; color: #062d73; text-align: center; width: 30px;"> </label>
												</td><td valign="top" ><div class="row mb-3"><p class="row-p" ><label for="projectName" class="col-sm-3 col-form-label"> Project Name </label></p><p class="row-p" > <input type="text" maxlength="50" class="alphabets-space-dot-number projectName" id="projectName-${x}" name="projectName"  onblur="projectNameCheck(${x});multierror();" tabindex="-1"></p></div></td><td valign="top"><div class="row mb-3"><p class="row-p"><label for="clientName"class="col-sm-3 col-form-label">Client Name</label></p><p class="row-p"><select id="client-${x}" name="clientName" style="display: flex;" class = "check-${x} disabled-field" tabindex="-1">`
	newRowContent += `<option value = "" >Select Client Name</option>`
	for (let i = 0; i < clients.length; i++) {
		console.log(clients[i])
		newRowContent += `<option value = ${clientsids[i]} > ${clients[i]} </option>`
	}
	newRowContent += `</select><input type="checkbox" class="hasOthersCheckbox disabled-field check-${x}" id="hasOthersCheckbox" > <input type="hidden" class = "clientCheckBoxName" id="" name="clientCheckBox" value = "0"> <label for="">Has Others</label> </p></div></td><td valign="top" ><div class="row mb-3"><label for="domain"class="col-sm-3 col-form-label">Industry/Domain</label><p class="row-p"><input type="text" maxlength="30" name ="industry" id="industry-${x}" class="check-${x} disabled-field alphabets-space" tabindex="-1" onblur="multierror();"/></p></div></td>`;
	newRowContent += `<td valign="top" ><div class="row mb-3"><p class="row-p"><label for="salesManager"class="col-sm-3 col-form-label">Sales Manager</label></p><p class="row-p"><select name="salesManagerId" id="select-selectSalesManager-${x}"class="selectField check-${x} disabled-field" tabindex="-1"><option value="">Select Sales Manager</option>`
	for (let i = 0; i < salesManagers.length; i++) {
		console.log(salesManagers[i])
		newRowContent += `<option value = ${salesManagersids[i]} > ${salesManagers[i]} </option>`
	}
	newRowContent += `</select></p></div></td><td valign="top" ><div class="" style = "display:flex; flex-direction: column;"><p class="row-p"><label for="timePeriod"class="col-sm-3 col-form-label">Time Period <span style="color: red;">*</span></label></p><p class="row-p" ><input type="text" placeholder = "yyyy/mm/dd" class="dobField timePeriodFrom check-${x} datepicker-input disabled-field timePeriodFrom1" id="projectTimeFrom-${x}" name="projectTimeFrom" onchange="multierror()"  tabindex="-1"style="width: 130px;" readonly="readonly"/>
															<input type="date" class="datef disabled-field check-${x} " onchange="datevald(event)"
																id='datePickerForFrom- ${x}' style="width: 22px; border: none" /> ~</p>
														<p class="row-p" ><input type="text" placeholder="yyyy/mm/dd" class="dobField timePeriodTo check-${x} datepicker-input disabled-field timePeriodTo1" id="projectTimeTo-${x}" name="projectTimeTo" onchange="multierror()" tabindex="-1"style="width: 130px;" readonly="readonly"/>
															<input type="date" class="datef disabled-field check-${x}" onchange="datevald(event)"
																id='datePickerForTo- ${x}' style="width: 22px; border: none" /></p></div></td><td><div>
													<button type="button"
														class="btn btn-secondary btn-list"
														style=" border: double; float: right;"
														id="btn-clear1" onclick="clearIndi(${x})"> <i class="bi bi-eraser-fill"></i></button>
												</div></td></tr>`
	newRowContent += `<tr><td style="width: 30px;"></td><td valign="top" ><div class="row mb-3"><p class="row-p" ><label for="projectRole"class="col-sm-3 col-form-label">Role</label></p><p class="row-p" ><input type="text" maxlength="30" id="role-${x}" name="role" class ="check-${x} alphabets-space disabled-field"}" onblur="multierror();"tabindex="-1"></p></div></td><td valign="top" ><div class="row mb-3"><p class="row-p"><label for="noOfPeople"class="col-sm-3 col-form-label">No. of People</label></p><p class="row-p"><input type="text" maxlength="6" id="noOfPeople-${x}" name="numberOfPeople" class="check-${x} numbers-validation disabled-field"}" tabindex="-1" onblur="multierror();"></p></div></td><td valign="top" ><div class="row mb-3"><p class="row-p"><label for="workPlace"class="col-sm-3 col-form-label">Work Place <span style="color: red;">*</span></label></p><p class="row-p"><select id="workplace-${x}"
																class="check-${x} disabled-field alphabets-space workPlace" style = "height: 30px;"
																onblur="multierror()"
							tabindex="-1"									name="workPlace">
																<option value="">Select Work Location</option>
																<option value="India">India</option>
																<option value="Japan">Japan</option>
															</select></p></div></td><td valign="top" ><div class="row mb-3"><p class="row-p" ><label for="projectDetails"class="col-sm-3 col-form-label">Project Details</label></p><p class="row-p"><textarea  maxlength="500" id="prjDescription-${x}" rows="2" cols="" class="check-${x} disabled-field" style="height: 60px;width: 300px;" name="projectDetail" tabindex="-1"></textarea></p></div></td><td valign="top" ><div class="row mb-3"><p class="row-p" ><label for="technicalDescri"class="col-sm-3 col-form-label ">TechnicalDescription</label></p><p class="row-p"><textarea maxlength="500" id="techDesc-${x}" name="technicalDescription" rows="4" cols="50" class="check-${x} disabled-field" style="height: 60px;width: 300px;" tabindex="-1"></textarea></p></div></td></tr>`
	x++
	let existingTbody = document.querySelector('#projectExpDetailsTable tbody');
	existingTbody.insertAdjacentHTML('beforebegin', newRowContent);
	let count = 0




	$("#projectExpDetailsTable tbody tr").each(function(index) {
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
				inputField.setAttribute('class', select.getAttribute('class'));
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
				select.setAttribute('class', select.getAttribute('class'));
				select.setAttribute('placeholder', 'Enter Client Name');
				select.setAttribute('name', 'clientName');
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
				hiddenInput.value = "0"
			}

		}
		)
	)

});


$("#projectExpDetailsTable").on("click", ".btn-prjExpdelete", function() {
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
	$("#projectExpDetailsTable tbody tr").each(function(index) {
		if (index != 0) {
			$(this).find("label[for='bulletLabel']").text(Math.floor(count / 2) + 1 + ".");

			count++
		}
	});
	multierror()
});

let flagOnUpdate = 0;
function multierror() {
	console.log("ON BLUR")
	document.getElementById("errorBox").textContent = ''
	let error = []
	validateTimePeriod(error);
	validateNumbers(error);
	validateNameFormat(error)
	validateAlphabetsWithSpacesNumberAndDots(error);
	if (flagOnUpdate == 1)
		validateTimePeriodAndWorkPlace(error);
	for (let k = 0; k < error.length; k++) {
		let errorMessageElement = document.createElement('p');
		errorMessageElement.textContent = error[k];
		document.getElementById("errorBox").appendChild(errorMessageElement);
	}
	if (error.length != 0)
		window.scrollTo(0, 0);
}
function initializeDatepickersForNewRow() {
	$(".datepicker-input").datepicker({
		dateFormat: "yy/mm/dd"
	});
}

submitButton.addEventListener("click", function() {
	flagOnUpdate = 1
	multierror()
	const errorMessages = document.querySelectorAll("#errorBox");
	let hasErrors = false;

	errorMessages.forEach(message => {
		if (message.textContent != "") {
			hasErrors = true;
			window.scrollTo(0, 0);
		}
	});

	if (!hasErrors) {
		// If no errors, submit the form
		form.submit();
		/*console.log("WORKING")
		document.addEventListener("DOMContentLoaded", function() {
			if (document.getElementById('message').value != null && document.getElementById('message').value != '') {
				let errorMessageElement = document.createElement('p');
				errorMessageElement.textContent = document.getElementById('message').value;
				document.getElementById("errorBox").appendChild(errorMessageElement);
				window.scrollTo(0, 0);
				setTimeout(function() { document.getElementById("errorBox").value = "" }, 6000)
			}
		});*/

	}
});

function validateTimePeriod(prop) {
	const timePeriodFromInput = document.getElementsByClassName("timePeriodFrom");
	const timePeriodToInput = document.getElementsByClassName("timePeriodTo");
	// const timePeriodFrom = timePeriodFromInput.value;
	// const timePeriodTo = timePeriodFromInput.value;
	let flag1 = 1
	let flag2 = 1
	let flag3 = 1
	let flag4 = 1
	for (let k = 0; k < timePeriodFromInput.length; k++) {
		console.log("FROM " + timePeriodFromInput[k].value)
		console.log("TO " + timePeriodToInput[k].value)
		const minDate = new Date(1900, 0, 1); // January 1, 2020
		const maxDate = new Date(2099, 11, 31); // December 31, 2023
		if (timePeriodFromInput[k].value != null && timePeriodFromInput[k].value != "") {
			const inputDate1 = new Date(timePeriodFromInput[k].value);
			if (inputDate1 < minDate || inputDate1 > maxDate) {
				timePeriodFromInput[k].classList.add('error-fields');
				flag3 = 0;
			} else {
				timePeriodFromInput[k].classList.remove('error-fields');
			}
		}
		if (timePeriodToInput[k].value != null && timePeriodToInput[k].value != "") {
			const inputDate2 = new Date(timePeriodToInput[k].value); // Subtract 1 from month because months are 0-indexed
			if (inputDate2 < minDate || inputDate2 > maxDate) {
				timePeriodToInput[k].classList.add('error-fields');
				flag4 = 0;
			} else {
				timePeriodToInput[k].classList.remove('error-fields');
			}
		}

		let dateFormat1 = true
		let dateFormat2 = true
		console.log(timePeriodFromInput[k].value)
		if (timePeriodFromInput[k].value != null && timePeriodFromInput[k].value != "")
			dateFormat1 = isValidDate(timePeriodFromInput[k].value)
		if (timePeriodToInput[k].value != null && timePeriodToInput[k].value != "")
			dateFormat2 = isValidDate(timePeriodToInput[k].value)

		if (!dateFormat1 || !dateFormat2) {
			timePeriodToInput[k].classList.add('error-fields')
			timePeriodFromInput[k].classList.add('error-fields')
			flag1 = 0
		} else {
			timePeriodToInput[k].classList.remove('error-fields');
			timePeriodFromInput[k].classList.remove('error-fields');
		}
		if (flag1 == 1) {
			if (timePeriodFromInput[k].value != null && timePeriodToInput[k].value != null && new Date(timePeriodFromInput[k].value)
				> new Date(timePeriodToInput[k].value)) {
				console.log("ERROR")
				timePeriodToInput[k].classList.add('error-fields');
				timePeriodFromInput[k].classList.add('error-fields');
				flag2 = 0
			} else {
				timePeriodToInput[k].classList.remove('error-fields');
				timePeriodFromInput[k].classList.remove('error-fields');
			}
		}
	}
	if (flag1 == 0) {
		prop.push("Invalid date")
	}

	if (flag2 == 0) {
		prop.push("The 'From' date must be earlier than 'To' date . Please adjust your date range.");
	}
	if (flag3 == 0 || flag4 == 0) {
		prop.push('Date is outside the allowed range.');
	}


}

function clearIndi(x) {
	if (x == 0) {
		document.getElementById('projectViewExp0.projectName').value = ''
		document.getElementById('projectViewExp0.projectName').classList.remove('error-fields')

		document.getElementById('clientName').value = ''
		document.getElementById('clientName').setAttribute('tabindex', '-1')
		document.getElementById('clientName').classList.add('disabled-field')
		document.getElementById('clientName').classList.remove('error-fields')

		document.getElementById('projectViewExp0.industry').value = ''
		document.getElementById('projectViewExp0.industry').setAttribute('tabindex', '-1')
		document.getElementById('projectViewExp0.industry').classList.add('disabled-field')
		document.getElementById('projectViewExp0.industry').classList.remove('error-fields')

		document
			.getElementById('projectViewExp0.startTimePeriodString').value = ''
		document
			.getElementById('projectViewExp0.startTimePeriodString').setAttribute('tabindex', '-1')
		document
			.getElementById('projectViewExp0.startTimePeriodString').classList.add('disabled-field')
		document.getElementById('projectViewExp0.startTimePeriodString').classList.remove('error-fields')

		document
			.getElementById('projectViewExp0.endTimePeriodString').value = ''
		document
			.getElementById('projectViewExp0.endTimePeriodString').setAttribute('tabindex', '-1')
		document
			.getElementById('projectViewExp0.endTimePeriodString').classList.add('disabled-field')
		document.getElementById('projectViewExp0.endTimePeriodString').classList.remove('error-fields')

		document.getElementById('salesManager').value = ''
		document.getElementById('salesManager').setAttribute('tabindex', '-1')
		document.getElementById('salesManager').classList.add('disabled-field')
		document.getElementById('salesManager').classList.remove('error-fields')

		document.getElementById('projectViewExp0.role').value = ''
		document.getElementById('projectViewExp0.role').setAttribute('tabindex', '-1')
		document.getElementById('projectViewExp0.role').classList.add('disabled-field')
		document.getElementById('projectViewExp0.role').classList.remove('error-fields')

		document.getElementById('projectViewExp0.noOfPeople').value = ''
		document.getElementById('projectViewExp0.noOfPeople').setAttribute('tabindex', '-1')
		document.getElementById('projectViewExp0.noOfPeople').classList.add('disabled-field')
		document.getElementById('projectViewExp0.noOfPeople').classList.remove('error-fields')

		document.getElementById('projectViewExp0.workplace').value = ''
		document.getElementById('projectViewExp0.workplace').setAttribute('tabindex', '-1')
		document.getElementById('projectViewExp0.workplace').classList.add('disabled-field')
		document.getElementById('projectViewExp0.workplace').classList.remove('error-fields')

		document.getElementById('prjDescription').value = ''
		document.getElementById('prjDescription').setAttribute('tabindex', '-1')
		document.getElementById('prjDescription').classList.add('disabled-field')
		document.getElementById('prjDescription').classList.remove('error-fields')

		document.getElementById('projectViewExp0.techDesc').value = ''
		document.getElementById('projectViewExp0.techDesc').setAttribute('tabindex', '-1')
		document.getElementById('projectViewExp0.techDesc').classList.add('disabled-field')
		document.getElementById('projectViewExp0.techDesc').classList.remove('error-fields')

		document.getElementById('datePickerForFrom').value = ""
		document.getElementById('datePickerForFrom').classList.add('disabled-field')
		document.getElementById('datePickerForFrom').setAttribute('tabindex', '-1')

		document.getElementById('datePickerForTo').value = ""
		document.getElementById('datePickerForTo').classList.add('disabled-field')
		document.getElementById('datePickerForTo').setAttribute('tabindex', '-1')

	} else if (x > 0) {
		document.getElementById('projectName-' + x).value = ''
		document.getElementById('projectName-' + x).classList.remove('error-fields')

		document.getElementById('client-' + x).value = ''
		document.getElementById('client-' + x).setAttribute('tabindex', '-1')
		document.getElementById('client-' + x).classList.add('disabled-field')
		document.getElementById('client-' + x).classList.remove('error-fields')

		document.getElementById('industry-' + x).value = ''
		document.getElementById('industry-' + x).setAttribute('tabindex', '-1')
		document.getElementById('industry-' + x).classList.add('disabled-field')
		document.getElementById('industry-' + x).classList.remove('error-fields')

		document
			.getElementById('projectTimeFrom-' + x).value = ''
		document
			.getElementById('projectTimeFrom-' + x).setAttribute('tabindex', '-1')
		document
			.getElementById('projectTimeFrom-' + x).classList.add('disabled-field')
		document.getElementById('projectTimeFrom-' + x).classList.remove('error-fields')


		document
			.getElementById('projectTimeTo-' + x).value = ''
		document
			.getElementById('projectTimeTo-' + x).setAttribute('tabindex', '-1')
		document
			.getElementById('projectTimeTo-' + x).classList.add('disabled-field')
		document.getElementById('projectTimeTo-' + x).classList.remove('error-fields')

		document.getElementById('select-selectSalesManager-' + x).value = ''
		document.getElementById('select-selectSalesManager-' + x).setAttribute('tabindex', '-1')
		document.getElementById('select-selectSalesManager-' + x).classList.add('disabled-field')
		document.getElementById('select-selectSalesManager-' + x).classList.remove('error-fields')

		document.getElementById('role-' + x).value = ''
		document.getElementById('role-' + x).setAttribute('tabindex', '-1')
		document.getElementById('role-' + x).classList.add('disabled-field')
		document.getElementById('role-' + x).classList.remove('error-fields')

		document.getElementById('noOfPeople-' + x).value = ''
		document.getElementById('noOfPeople-' + x).setAttribute('tabindex', '-1')
		document.getElementById('noOfPeople-' + x).classList.add('disabled-field')
		document.getElementById('noOfPeople-' + x).classList.remove('error-fields')

		document.getElementById('workplace-' + x).value = ''
		document.getElementById('workplace-' + x).setAttribute('tabindex', '-1')
		document.getElementById('workplace-' + x).classList.add('disabled-field')
		document.getElementById('workplace-' + x).classList.remove('error-fields')

		document.getElementById('prjDescription-' + x).value = ''
		document.getElementById('prjDescription-' + x).setAttribute('tabindex', '-1')
		document.getElementById('prjDescription-' + x).classList.add('disabled-field')
		document.getElementById('prjDescription-' + x).classList.remove('error-fields')

		document.getElementById('techDesc-' + x).value = ''
		document.getElementById('techDesc-' + x).setAttribute('tabindex', '-1')
		document.getElementById('techDesc-' + x).classList.add('disabled-field')
		document.getElementById('techDesc-' + x).classList.remove('error-fields')

		/*		$('#datePickerForFrom- ' + x).val("")*/
		/*$('#datePickerForFrom- ' + x).datetimepicker('update')*/
		document.getElementById('datePickerForFrom- ' + x).value = ""

		document.getElementById('datePickerForFrom- ' + x).classList.add('disabled-field')
		document.getElementById('datePickerForFrom- ' + x).setAttribute('tabindex', '-1')

		/*$('#datePickerForTo- ' + x).val("")*/
		/*$('#datePickerForTo- ' + x).datetimepicker('update')*/
		document.getElementById('datePickerForTo- ' + x).value = ""

		document.getElementById('datePickerForTo- ' + x).classList.add('disabled-field')
		document.getElementById('datePickerForTo- ' + x).setAttribute('tabindex', '-1')
	}
	multierror();
}
function isValidDate(dateString) {
	const dateRegex = /^\d{4}\/\d{2}\/\d{2}$/;
	if (!dateString.match(dateRegex))
		return false
	const date = new Date(dateString);
	return (date instanceof Date && !isNaN(date.valueOf()));
}

function validateAlphabetsWithSpacesNumberAndDots(prop) {
	const inputs = document.getElementsByClassName("alphabets-space-dot-number");
	let flag = 1;

	for (let i = 0; i < inputs.length; i++) {
		const inputValue = inputs[i].value;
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


function validateNameFormat(prop) {
	// Regular expression to check for a valid first name format (only alphabets)
	var firstNameInputValue = document.getElementsByClassName("alphabets-space");
	let flag = 0
	for (var i = 0; i < firstNameInputValue.length; i++) {
		var firstName = firstNameInputValue[i].value;
		if (firstName != null && firstName != "") {
			firstNameInputValue[i].classList.remove('error-fields');

			var nameRegex = /^[\u3040-\u309F\u30A0-\u30FF\u4E00-\u9FFFA-Za-z\s]+$/;
			if (!nameRegex.test(firstName)) {
				firstNameInputValue[i].classList.add('error-fields');
				flag = 1
			} else {
				firstNameInputValue[i].classList.remove('error-fields');
			}

		}
		else {
			firstNameInputValue[i].classList.remove('error-fields');
		}
	}
	if (flag == 1) {
		prop.push('Please enter a valid Name containing only alphabets,spaces and japenese characters.');
	}

}
function validateNumbers(prop) {
	// Regular expression to check for a valid first name format (only alphabets)
	var numberInputs = document.getElementsByClassName("numbers-validation");
	let flag = 1
	for (var i = 0; i < numberInputs.length; i++) {
		var number = numberInputs[i].value;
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
for (let x = 0; x < document.getElementsByClassName("datef").length; x++) {
	document.getElementsByClassName("datef")[x].addEventListener("change", function(event) {
		datevald(event)
	});
}
function datevald(event) {
	let ix = event.target;
	console.log("IXXXX" + ix)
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
		console.log("formattedDate " + formattedDate)
		multierror()
	} else {
		inp.value = "";
		multierror()

	}
}

function validateTimePeriodAndWorkPlace(prop) {
	let projName = document.getElementsByClassName("projectName");
	let timeStart = document.getElementsByClassName("timePeriodFrom1");
	let timeEnd = document.getElementsByClassName("timePeriodTo1");
	let workPlace = document.getElementsByClassName("workPlace");
	let flag1 = 0;
	for (let i = 0; i < timeStart.length; i++) {
		if (projName[i].value != null && projName[i].value != "" && projName[i].value != undefined) {
			if (timeStart != null && timeStart.length != 0) {

				if (timeStart[i].value == null || timeStart[i].value == "" || timeStart[i].value == undefined) {
					timeStart[i].classList.add('error-fields');
					flag1 = 1
				} else {
					if (timeStart[i].classList.contains('error-fields')) {
						timeStart[i].classList.remove('error-fields');
					}
				}
			}
			if (timeStart != null && timeStart.length != 0) {

				if (timeEnd[i].value == null || timeEnd[i].value == "" || timeEnd[i].value == undefined) {
					timeEnd[i].classList.add('error-fields');
					flag1 = 1
				} else {
					if (timeEnd[i].classList.contains('error-fields')) {
						timeEnd[i].classList.remove('error-fields');
					}
				}
			}
			if (workPlace != null && workPlace.length != 0) {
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
	}
	if (flag1 == 1) {
		prop.push("Enter Work Place details");
	}
	if (flag1 == 2) {
		prop.push("Enter Time period details");
	}


}
