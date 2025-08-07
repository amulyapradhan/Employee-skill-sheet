let flag = 0

async function addErrorList() {
	document.getElementById("employeeIdmessage").innerHTML = '';
	document.getElementById("passwordMessage").innerHTML = '';
	document.getElementById("emailmessage").innerHTML = '';
	document.getElementById("employeeTypemessage").innerHTML = '';
	document.getElementById("employeeRolemessage").innerHTML = '';
	document.getElementById("panmessage").innerHTML = '';
	document.getElementById("joiningdatemessage").innerHTML = '';

	if (flag != 0) {
		await validateAllFields();
	}
	await validateEmployeeIdFormat();
	await validateEmployeeRoleandType();
	await validateEmailIdFormat();
	await validatePanCardFormat();
	await validatePasswordForSpaces();
	await validateJoiningDate();

}

const mergingButton = document.getElementById("merging-button")

mergingButton.addEventListener("click", async function() {
	flag = 0
	document.getElementById("employeeIdmessage").innerHTML = '';
	document.getElementById("passwordMessage").innerHTML = '';
	document.getElementById("emailmessage").innerHTML = '';
	document.getElementById("employeeTypemessage").innerHTML = '';
	document.getElementById("employeeRolemessage").innerHTML = '';
	document.getElementById("panmessage").innerHTML = '';
	document.getElementById("joiningdatemessage").innerHTML = '';

	validateAllFields();

	await validateEmployeeIdFormat();
	await validateEmployeeRoleandType();
	await validateEmailIdFormat();
	await validatePanCardFormat();
	await validatePasswordForSpaces();
	await validateJoiningDate();

	if (document.getElementById("employeeIdmessage").innerHTML == '' &&
		document.getElementById("passwordMessage").innerHTML == '' &&
		document.getElementById("emailmessage").innerHTML == '' &&
		document.getElementById("employeeTypemessage").innerHTML == '' &&
		document.getElementById("employeeRolemessage").innerHTML == '' &&
		document.getElementById("panmessage").innerHTML == '' &&
		document.getElementById("joiningdatemessage").innerHTML == '') {
		merge();
	}
})
async function validateJoiningDate() {
	let joiningDate = document.getElementById("dateOfJoin")
	let joiningDateMessage = document.getElementById("joiningdatemessage")
	if (flag == 0) {
		joiningDate.classList.remove("error-fields")
	} else {
		if (joiningDate.value == null || joiningDate.value == "") {
			joiningDate.classList.add('error-fields');
			joiningDateMessage.innerHTML = 'Please enter required Employee Type'
		} else {
			joiningDate.classList.remove('error-fields');
		}
	}

}
async function validateEmployeeRoleandType() {
	let employeetype = document.getElementById("employeeType-select")
	let employeerole = document.getElementById("employeeRole-select")
	if (flag != 0) {
		employeetype.classList.remove('error-fields');
		employeerole.classList.remove('error-fields');

		if (employeetype.value == null || employeetype.value == '') {
			employeetype.classList.add('error-fields');
			document.getElementById("employeeTypemessage").innerHTML = 'Please enter required Employee Type'
		}
		else {
			console.log("Entered")
			document.getElementById("employeeTypemessage").innerHTML = ''
			employeetype.classList.remove('error-fields');
		}

		if (employeerole.value == null || employeerole.value == '') {
			employeerole.classList.add('error-fields');
			document.getElementById("employeeRolemessage").innerHTML = 'Please enter required Employee Role'
		}
		else {
			document.getElementById("employeeRolemessage").innerHTML = ''
			employeerole.classList.remove('error-fields');
		}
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

async function validateAllFields() {
	let firstNameInput = document.getElementById("employeeId");
	if (firstNameInput.value === null || firstNameInput.value === "" || firstNameInput.value === undefined) {
		flag = 1
		firstNameInput.classList.add('error-fields');
		document.getElementById("employeeIdmessage").innerHTML = 'Please enter required Employee Id'
		//.push('Please enter required Employee Id');
	}
	let lastNameInput = document.getElementById("password");
	if (lastNameInput.value === null || lastNameInput.value === "" || lastNameInput.value === undefined) {
		flag = 1
		lastNameInput.classList.add('error-fields');
		document.getElementById("passwordMessage").innerHTML = 'Please enter required Password'

		//.push('Please enter required Password');
	}

	let inputs = document.getElementById("emailId");
	if (inputs.value === null || inputs.value === "" || inputs.value === undefined) {
		inputs.classList.add('error-fields');
		document.getElementById("emailmessage").innerHTML = 'Please enter required email id'
		//.push('Please enter required email id');
		flag = 1
	}
	let employeeType = document.getElementById("employeeType-select");
	if (employeeType.value === null || employeeType.value === "" || employeeType.value === undefined) {
		employeeType.classList.add('error-fields');
		document.getElementById("employeeTypemessage").innerHTML = 'Please enter required Employee Type'
		//.push('Please enter required Employee Type');
		flag = 1
	}
	let employeeRole = document.getElementById("employeeRole-select");
	if (employeeRole.value === null || employeeRole.value === '' || employeeRole.value === undefined) {
		employeeRole.classList.add('error-fields');
		document.getElementById("employeeRolemessage").innerHTML = 'Please enter required Employee Role'
		//.push('Please enter required Employee Role');
		flag = 1;
	}



	let dateOfJoin = document.getElementById("dateOfJoin");
	if (dateOfJoin.value === null || dateOfJoin.value === '' || dateOfJoin.value === undefined) {
		dateOfJoin.classList.add('error-fields');
		document.getElementById("joiningdatemessage").innerHTML = 'Please enter required Date Of Joining'
		//.push('Please enter required Date Of Joining');
		flag = 1
	}


	return flag;
}

async function validateEmployeeIdFormat() {
	console.log("EMPLOYEE ID")

	var employeeIdInputs = document.getElementsByClassName("employee-id-validation"); // Use a common class name
	for (var i = 0; i < employeeIdInputs.length; i++) {
		if (flag == 0) {
			employeeIdInputs[i].classList.remove('error-fields');
		}
		var empid = employeeIdInputs[i].value;
		var empidRegex = /^[A-Za-z0-9/-]+$/;
		if (empid != null && empid != "") {
			employeeIdInputs[i].classList.remove('error-fields');
			if (!empidRegex.test(empid)) {
				employeeIdInputs[i].classList.add('error-fields');
				document.getElementById("employeeIdmessage").innerHTML = 'Please enter a valid EmployeeId containing  alphabets,Number ,/ and -.';
			} else {
			await	checkEmpId();
			}

		}

	}
}


async function validateEmailIdFormat() {
	var EmailInput = document.getElementById("emailId");
	var emailId = EmailInput.value;
	if (flag == 0) {
		EmailInput.classList.remove('error-fields');
	}
	if (emailId != null && emailId != "") {
		EmailInput.classList.remove('error-fields');

		if (!(/^[a-zA-Z0-9.]+@([a-zA-Z]+\.)+[a-zA-Z]{2,}$/.test(emailId)) ||
			!(emailId.substring(emailId.length - 15, emailId.length) == "@indosakura.com")) {
			EmailInput.classList.add('error-fields');
			document.getElementById("emailmessage").innerHTML = 'Invalid Email Id';
		}
		else {
			await checkDuplicate();

		}
	}
}

async function validatePanCardFormat() {
	var pancardnumInput = document.getElementById("panCardNo");
	var pannumber = pancardnumInput.value;
	if (flag == 0) {
		pancardnumInput.classList.remove('error-fields');
	}
	if (pannumber != null && pannumber != "") {
		pancardnumInput.classList.remove('error-fields');

		// Basic validation: Check if the input is a valid mobile number (10 digits)
		if (!/^[A-Z]{5}[0-9]{4}[A-Z]$/.test(pannumber)) {
			pancardnumInput.classList.add('error-fields');
			document.getElementById("panmessage").innerHTML = 'Invalid PAN number';
		} else {
			await checkDuplicate();
		}

	}
}

async function validatePasswordForSpaces() {
	const passwordInputs = document.getElementsByClassName("password-validation");

	// Regular expression to enforce password requirements
	const capitalLetterRegex = /[A-Z]/;
	const specialCharacterRegex = /[!@#$%^&*()_+{}\[\]:;<>,.?~\\-]/;
	const numberRegex = /[0-9]/;

	for (var i = 0; i < passwordInputs.length; i++) {
		if (flag == 0) {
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
				// Password is invalid, add error class and message to 
				passwordInputs[i].classList.add('error-fields');
				document.getElementById("passwordMessage").innerHTML = 'Password should have at least one capital letter, one special character, and one number.';
			}
		}
	}
}

function delay(ms) {
	return new Promise(resolve => setTimeout(resolve, ms));
}

async function merge() {
	const rawResponse = await fetch(contextPath + "/mergeoutemployee?id=" + document.getElementById("id").value + "&emp=" + document.getElementById("empId-merge").value, {
		method: 'POST',
		headers: {
			'Accept': 'application/json',
			'Content-Type': 'application/json'
		},
		body: JSON.stringify({
			employeeId: document.getElementById("employeeId").value,
			password: document.getElementById("password").value,
			emailId: document.getElementById("emailId").value,
			employeeType: document.getElementById("employeeType-select").value,
			employeeRole: document.getElementById("employeeRole-select").value,
			panCardNo: document.getElementById("panCardNo").value,
			dateOfJoining: document.getElementById("dateOfJoin").value,
			skypeId: document.getElementById("skypeId").value
		})
	});
	const content = await rawResponse.json();
	let modal1 = document.getElementById("myModal1")
	if (content == "1") {
		modal1.style.display = "flex";
		await delay(3000);
		location.reload();
	}
}


async function checkEmpId() {
	let empid = document.getElementById('employeeId').value;
	let x = await fetch(contextPath + "/checkempId?empid=" + empid)
		.then(response => response.json())  // Convert the fetched response to a blob
		.then(response => {
			const employeeID = document.getElementById('employeeId')
			console.log('resp ' + response)
			if (response == "1") {
				document.getElementById("employeeIdmessage").innerHTML = "Employee Id is already exists";
				document.getElementById("employeeIdmessage").style.color = "red";
				employeeID.classList.add("error-fields");
			} else if (response == "0") {
				if (employeeID.classList.contains("error-fields"))
					employeeID.classList.remove("error-fields");
			}
		});
}