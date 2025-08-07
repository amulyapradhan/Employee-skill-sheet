//ADD[S]Gayatri_mobileNo_Validation

let flagonsubmitc = 0

async function validateMobileNumber(prop) {
	var mobileNumberInput = document.getElementById("mobileNumber");
	if (flagerroronsubmit == 0) {
		mobileNumberInput.classList.remove('error-fields');
	}
	var mobileNumber = mobileNumberInput.value;
	if (mobileNumber != null && mobileNumber != "") {
		mobileNumberInput.classList.remove('error-fields');

		// Basic validation: Check if the input is a valid mobile number (10 digits)
		if (!(/^\d{10}$/.test(mobileNumber))) {
			mobileNumberInput.classList.add('error-fields');
			prop.push('Invalid Mobile No');

		} else {
			await checkDuplicate(prop);
		}

	}
}



//ADD[E]Gayatri_mobileNo_Validation
//ADD[S]Gayatri_Age_Validation

//ADD[E]Gayatri_Age_Validation

//ADD[S]Gayatri_Email_Validation
async function validateEmailId(prop) {
	var EmailInput = document.getElementById("EmailId");
	if (flagerroronsubmit == 0) {
		EmailInput.classList.remove('error-fields');
	}
	var emailId = EmailInput.value;
	if (emailId != null && emailId != "") {
		EmailInput.classList.remove('error-fields');

		if (!(/^[a-zA-Z0-9.]+@([a-zA-Z]+\.)+[a-zA-Z]{2,}$/.test(emailId))) {
			EmailInput.classList.add('error-fields');
			prop.push('Invalid Email Id')

		} else {
			await checkDuplicate(prop);
		}

	}
}


function validateNumbers(prop) {
	// Regular expression to check for a valid first name format (only alphabets)
	var numberInputs = document.getElementsByClassName("numbers-validation");
	let flag1 = 1
	for (var i = 0; i < numberInputs.length; i++) {
		var number = numberInputs[i].value;
		var numbersRegex = /^[0-9]+$/;
		if (number != null && number !== '' && !(numbersRegex.test(number))) {
			numberInputs[i].classList.add('error-fields');
			flag1 = 0
		} else {
			numberInputs[i].classList.remove('error-fields');
		}

	}
	if (flag1 == 0) {
		prop.push('Only numbers are allowed in this field.');

	}
}

function validateAlphabetsNumbersAndDots(prop) {
	// Regular expression to check for a valid first name format (only alphabets)
	var inputs = document.getElementsByClassName("experience");
	let flag1 = 1
	for (var i = 0; i < inputs.length; i++) {
		var alphabets = inputs[i].value;
		var regex = /^[\u3040-\u309F\u30A0-\u30FF\u4E00-\u9FFFA-Za-z0-9\s\-\.]+$/u;
		if (alphabets != null && alphabets !== '' && !(regex.test(alphabets))) {
			inputs[i].classList.add('error-fields');
			flag1 = 0
		} else {
			inputs[i].classList.remove('error-fields');
		}

	}
	if (flag1 == 0) {
		prop.push('Only alphabets, numbers, spaces, hyphens, dots and japanese characters are allowed in this field.');
	}
}
function validateAlphabetsNumbersAndSpace(prop) {
	// Regular expression to check for a valid first name format (only alphabets)
	var inputs = document.getElementsByClassName("Aspiration");
	let flag1 = 1
	for (var i = 0; i < inputs.length; i++) {
		var alphabets = inputs[i].value;
		var regex = /^[\u3040-\u309F\u30A0-\u30FF\u4E00-\u9FFFA-Za-z0-9\s]+$/u;
		if (alphabets != null && alphabets !== '' && !(regex.test(alphabets))) {
			inputs[i].classList.add('error-fields');
			flag1 = 0
		} else {
			inputs[i].classList.remove('error-fields');
		}

	}
	if (flag1 == 0) {
		prop.push('Please enter a valid input containing only numbers, letters , spaces and japanese characters.');

	}
}




function validateforCurrentEmployer(prop) {
	// Regular expression to check for a valid first name format (only alphabets)
	var inputs = document.getElementsByClassName("employer");
	let flag1 = 1
	for (var i = 0; i < inputs.length; i++) {
		var employee = inputs[i].value;
		var regex = /^[\u3040-\u309F\u30A0-\u30FF\u4E00-\u9FFFA-Za-z0-9\s\-\.]+$/u;
		if (employee != null && employee !== '' && !(regex.test(employee))) {
			inputs[i].classList.add('error-fields');
			flag1 = 0
		} else {
			inputs[i].classList.remove('error-fields');
		}

	}
	if (flag1 == 0) {
		prop.push('Only alphabets, numbers, spaces, hyphens, dots and japanese characters are allowed in this field.');

	}
}
function validateforVisaType(prop) {
	// Regular expression to check for a valid first name format (only alphabets)
	var inputs = document.getElementsByClassName("type");
	let flag1 = 1
	for (var i = 0; i < inputs.length; i++) {
		var employee = inputs[i].value;
		var regex = /^[\u3040-\u309F\u30A0-\u30FF\u4E00-\u9FFFA-Za-z0-9\s\-]+$/u;
		if (employee != null && employee !== '' && !(regex.test(employee))) {
			inputs[i].classList.add('error-fields');
			flag1 = 0
		} else {
			inputs[i].classList.remove('error-fields');
		}

	}
	if (flag1 == 0) {
		prop.push('Please enter a valid input containing only letters, numbers, space ,hyphens and japanese characters.');

	}
}
function validateforNearestStation(prop) {
	// Regular expression to check for a valid first name format (only alphabets)
	var inputs = document.getElementsByClassName("station");
	let flag1 = 1
	for (var i = 0; i < inputs.length; i++) {
		var employee = inputs[i].value;
		var regex = /^[\u3040-\u309F\u30A0-\u30FF\u4E00-\u9FFFA-Za-z\s\-]+$/u;
		if (employee != null && employee !== '' && !(regex.test(employee))) {
			inputs[i].classList.add('error-fields');
			flag1 = 0
		} else {
			inputs[i].classList.remove('error-fields');
		}

	}
	if (flag1 == 0) {
		prop.push('Please enter a valid input containing only letters,  space , hyphens and japanese characters.');

	}
}


function validateAge(prop) {
	// Regular expression to check for a valid first name format (only alphabets)
	var inputs = document.getElementsByClassName("Age-validation");

	for (var i = 0; i < inputs.length; i++) {
		if (flagerroronsubmit == 0) {
			inputs[i].classList.remove('error-fields');
		}
		var age = inputs[i].value.trim(); // Remove leading/trailing spaces
		var numericRegex = /^[0-9]+$/;
		console.log(inputs[i].value)
		if (inputs[i].value != null && inputs[i].value != "" && inputs[i].value != undefined) {
			inputs[i].classList.remove('error-fields');

			if (!age.match(numericRegex) || age < 18 || age > 80) {
				inputs[i].classList.add('error-fields');
				prop.push('Please enter a valid age with no special character,containing only numeric value between 18 to 80.');
			} else {
				inputs[i].classList.remove('error-fields');
			}
		}
	}
}

function validateAlphabetsWithSpacesNumberAndDots(prop) {
	const inputs = document.getElementsByClassName("alphabets-space-dot-number");
	let flag1 = 1;

	for (let i = 0; i < inputs.length; i++) {
		const inputValue = inputs[i].value;
		const regex = /^[\u3040-\u309F\u30A0-\u30FF\u4E00-\u9FFFA-Za-z0-9\s\-\.]+$/u; // Updated regex to allow alphabets, numbers, spaces, hyphens, and dots

		if (inputValue != null && inputValue !== '' && !regex.test(inputValue)) {
			inputs[i].classList.add('error-fields');
			flag1 = 0;
		} else {
			inputs[i].classList.remove('error-fields');
		}
	}

	if (flag1 === 0) {
		prop.push('Only alphabets, numbers, spaces, hyphens, dots and japanese characters are allowed in this field.');
	}
}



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
				flagDate = 1
				return  // Skip further validation for this input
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
				prop.push('Invalid date.');
				flagDate = 1
				return
			}

			// Check your date range conditions here, e.g., minimum and maximum dates
			// Example:
			const minDate = new Date(1900, 0, 1); // January 1, 2020
			const maxDate = new Date(2099, 11, 31); // December 31, 2023
			const inputDate = new Date(year, month - 1, day); // Subtract 1 from month because months are 0-indexed
			if (inputDate < minDate || inputDate > maxDate) {
				dateInput.classList.add('error-fields');
				prop.push('Date is outside the allowed range.');
				flagDate = 1
				return
			}

			dateInput.classList.remove('error-fields');
		}
	});
	return

}

function validateAvailableDateFormat(prop) {

	const dateInputs = document.querySelectorAll(".datepicker-input-available"); // Use a common class name

	dateInputs.forEach(dateInput => {
		const dateValue = dateInput.value.trim(); // Remove leading/trailing whitespace
		if (dateValue !== '') {
			// Check if the date format is yyyy/mm/dd
			const dateRegex = /^\d{4}\/\d{2}\/\d{2}$/;
			if (!dateValue.match(dateRegex)) {
				dateInput.classList.add('error-fields');
				prop.push('Invalid Available from date format. Please use yyyy/mm/dd format.');

				return  // Skip further validation for this input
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
				prop.push('Invalid Available from date.');

				return
			}

			// Check your date range conditions here, e.g., minimum and maximum dates
			// Example:
			const minDate = new Date(1900, 0, 1); // January 1, 2020
			const maxDate = new Date(2099, 11, 31); // December 31, 2023
			const inputDate = new Date(year, month - 1, day); // Subtract 1 from month because months are 0-indexed
			if (inputDate < minDate || inputDate > maxDate) {
				dateInput.classList.add('error-fields');
				prop.push('Available from Date is outside the allowed range.');
				return
			}

			dateInput.classList.remove('error-fields');
		}
	});
	return

}

function validateDob(prop) {
	const dateInputs = document.querySelectorAll(".requiredatepicker-input"); // Use a common class name

	dateInputs.forEach(dateInput => {
		if (flagerroronsubmit == 0) {
			dateInput.classList.remove('error-fields');
		}
		const dateValue = dateInput.value.trim(); // Remove leading/trailing whitespace
		if (dateValue !== '') {
			// Check if the date format is yyyy/mm/dd
			const dateRegex = /^\d{4}\/\d{2}\/\d{2}$/;
			if (!dateValue.match(dateRegex)) {
				dateInput.classList.add('error-fields');
				prop.push('Invalid date format. Please use yyyy/mm/dd format.');

				return  // Skip further validation for this input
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
				prop.push('Invalid date.');

				return
			}

			// Check your date range conditions here, e.g., minimum and maximum dates
			// Example:
			const minDate = new Date(1900, 0, 1); // January 1, 2020
			const maxDate = new Date(2099, 11, 31); // December 31, 2023
			const inputDate = new Date(year, month - 1, day); // Subtract 1 from month because months are 0-indexed
			if (inputDate < minDate || inputDate > maxDate) {
				dateInput.classList.add('error-fields');
				prop.push('Date is outside the allowed range.');
				return flag = 1;
			}
			dateInput.classList.remove('error-fields');
		}
	});
	return


}

function validateNameFormat(prop) {
	// Regular expression to check for a valid first name format (only alphabets)
	var firstNameInputValue = document.getElementsByClassName("requiredname");

	for (var i = 0; i < firstNameInputValue.length; i++) {
		var firstName = firstNameInputValue[i].value;
		if (flagerroronsubmit == 0) {
			firstNameInputValue[i].classList.remove('error-fields');
		}
		if (firstName != null && firstName != "") {


			var nameRegex = /^[\u3040-\u309F\u30A0-\u30FF\u4E00-\u9FFFA-Za-z\s]+$/u;
			if (!nameRegex.test(firstName)) {
				firstNameInputValue[i].classList.add('error-fields');
				prop.push('Please enter a valid Name containing only alphabets , spaces and japanese characters.');

			} else {
				firstNameInputValue[i].classList.remove('error-fields');
			}

		}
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


function validateNationalityFormat(prop) {
	// Regular expression to check for a valid first name format (only alphabets)
	var firstNameInputValue = document.getElementsByClassName("nationality");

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
function validateFirstNameFormat(prop) {
	// Regular expression to check for a valid first name format (only alphabets)
	var firstNameInputValue = document.getElementsByClassName("name");
	let flag1 = 1
	for (var i = 0; i < firstNameInputValue.length; i++) {
		var firstName = firstNameInputValue[i].value;
		var nameRegex = /^[\u3040-\u309F\u30A0-\u30FF\u4E00-\u9FFFA-Za-z\s]+$/u;
		if (firstName != null && firstName !== '' && !(nameRegex.test(firstName))) {
			firstNameInputValue[i].classList.add('error-fields');
			flag1 = 0
		} else {
			firstNameInputValue[i].classList.remove('error-fields');
		}

	}
	if (flag1 == 0) {
		prop.push('Please enter a valid input containing only alphabets , spaces and japanese characters.');

	}

}

function validateProfileImg(prop) {
	// Regular expression to check for a valid first name format (only alphabets)
	const profilePicInput = document.getElementById("profilePic");
	const maxSize = 1024 * 1024; // 1 MB in bytes, adjust as needed
	const profilePicErrorMessage = validateImageSize(profilePicInput, maxSize);
	if (profilePicErrorMessage) {
		profilePicInput.classList.add('error-fields');
		prop.push(profilePicErrorMessage);
	}else{
		profilePicInput.classList.remove('error-fields');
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
		console.log("file size is more");
		return "Profile picture size should be less than 1MB.";
	}

	return "";

} 

const errorContainer = document.getElementById("mobileNumberError");
const submitButton = document.getElementById("regBtnRegister");
const form = document.getElementById("myForm");
//const timePeriodFromInput = document.getElementsByClassName("timePeriodFrom");

//const timePeriodToInput = document.getElementsByClassName("timePeriodTo");

const pastDateOfJoiningInput = document.getElementsByClassName("pastDateOfJoining");
const pastReleaseDateInput = document.getElementsByClassName("pastReleaseDate");
const timePeriodFromInput = document.getElementsByClassName("timePeriodFrom");
const timePeriodToInput = document.getElementsByClassName("timePeriodTo");
const visafromInput = document.getElementById("validFrom");
const visaToInput = document.getElementById("validTo");
let flagDate = 0
async function multierror() {
	flagDate = 0
	let error = []
	console.log("FLAGGGG " + flag)
	document.getElementById("mobileNumberError").textContent = ''
	if (flag != 0) {
		validateAllFields(error);
	}
	validateNationalityFormat(error);
	await validateMobileNumber(error);
	await validateEmailId(error);
	validateAge(error);
	validateNameFormat(error);
	validateDob(error)
	validateNumbers(error);
	validateDateFormat(error);
	validateAvailableDateFormat(error);
	validatevisa(error);
	validateAlphabetsNumbersAndSpace(error);
	validateAlphabetsNumbersAndDots(error);
	validateforCurrentEmployer(error);
	validateFirstNameFormat(error);
	validateforVisaType(error);
	validateSkypeID(error);
	validateProfileImg(error);

	if (flagDate == 0) {

		validatePastReleaseDate(error);
		if (flagonsubmitc == 0) {
			validateTimePeriod(error);
		}
		validateDates(error);
		if (flagonsubmitc == 1) {
			validateTimePeriodAndWorkPlace(error);
		}
	}
	validateforNearestStation(error);
	validateAlphabetsWithSpacesNumberAndDots(error);
	
	//addRequiredFieldErrors(errorMessages);    
	// Validate profile picture size
	const profilePicInput = document.getElementById("profilePic");
	const maxSize = 1024 * 1024; // 1 MB in bytes, adjust as needed
	const profilePicErrorMessage = validateImageSize(profilePicInput, maxSize);
	if (profilePicErrorMessage) {
		error.push(profilePicErrorMessage);
	}
	
	console.log("ERRROROROROOR " + error)
	for (let k = 0; k < error.length; k++) {
		let errorMessageElement = document.createElement('p');
		errorMessageElement.textContent = error[k];
		document.getElementById("mobileNumberError").appendChild(errorMessageElement);
	}
	

}

let flag = 0
let flagerroronsubmit = 0
//ADD[S]Gayatri_to prevent form from sumitting when error occure
submitButton.addEventListener("click", async function() {
	flag = 0
	flagerroronsubmit = 0
	flagonsubmitc = 1
	document.getElementById("mobileNumberError").textContent = ''
	let error = [];
	validateAllFields(error);
	if (flag == 0) {
		validateAlphabetsWithSpacesNumberAndDots(error);
		validatePastReleaseDate(error);
		validateTimePeriod(error);
		validateDates(error);
		validateNumbers(error);
		validateDateFormat(error);
		validateAvailableDateFormat(error);
		validatevisa(error);
		validateforNearestStation(error);
		validateAlphabetsNumbersAndDots(error);
		validateforCurrentEmployer(error);
		validateforVisaType(error);
		validateAlphabetsNumbersAndSpace(error);
		await checkDuplicate(error);
		validateTimePeriodAndWorkPlace(error);
		validateProfileImg(error);

	}

	// Check if any error messages are present

	for (let k = 0; k < error.length; k++) {
		flagerroronsubmit = 1
		let errorMessageElement = document.createElement('p');
		errorMessageElement.textContent = error[k];
		document.getElementById("mobileNumberError").appendChild(errorMessageElement);
	}
	if (error.length == 0) {
		// If no errors, submit the form
		form.submit();
	}
	else{
		window.scrollTo(0, 0);
	}

});

// ADD[E]Gayatri_to prevent form from sumitting when error occure
for (let i = 0; i < timePeriodFromInput.length; i++) {
	timePeriodFromInput[i].addEventListener("blur", function() {
		multierror();
	});
}
for (let k = 0; k < timePeriodToInput.length; k++) {

	timePeriodToInput[k].addEventListener("blur", function() {
		multierror();

	});
}
for (let x = 0; x < pastDateOfJoiningInput.length; x++) {
	pastDateOfJoiningInput[x].addEventListener("blur", function() {
		multierror();
	});
}

for (let y = 0; y < pastReleaseDateInput.length; y++) {
	pastReleaseDateInput[y].addEventListener("blur", function() {
		multierror();
	});
}

visafromInput.addEventListener("blur", function() {
	multierror();
});

visaToInput.addEventListener("blur", function() {
	multierror();
});


function displayErrorMessage(message) {
	let errorMessageElement = document.createElement('p');
	errorMessageElement.textContent = message;
	document.getElementById("mobileNumberError").appendChild(errorMessageElement);
}

function clearErrorMessage() {
	errorContainer.textContent = "";
}

function validateTimePeriodAndWorkPlace(prop) {
	let projName = document.getElementsByClassName("projectName");
	let timeStart = document.getElementsByClassName("timePeriodFrom");
	let timeEnd = document.getElementsByClassName("timePeriodTo");
	let workPlace = document.getElementsByClassName("workLocation");
	let flag1 = 0;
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

function validateTimePeriod(prop) {

	// const timePeriodFrom = timePeriodFromInput.value;
	// const timePeriodTo = timePeriodFromInput.value;
	let flag = 1
	for (let k = 0; k < timePeriodFromInput.length; k++) {
		console.log("FROM " + timePeriodFromInput[k].value)
		console.log("TO " + timePeriodToInput[k].value)
		if (timePeriodFromInput[k].value != null && timePeriodToInput[k].value != null && new Date(timePeriodFromInput[k].value)
			>= new Date(timePeriodToInput[k].value)) {
			console.log("ERROR")
			timePeriodToInput[k].classList.add('error-fields');
			timePeriodFromInput[k].classList.add('error-fields');
			flag = 0
		} else {
			timePeriodToInput[k].classList.remove('error-fields');
			timePeriodFromInput[k].classList.remove('error-fields');
		}
	}
	if (flag == 0) {
		prop.push("The 'timePeriodFrom' date must be earlier than 'timePeriodTo' date . Please adjust your date range.");
	}

}

function validateDates(prop) {
	for (let j = 0; j < pastDateOfJoiningInput.length; j++) {
		if (pastDateOfJoiningInput[j].value != null && pastReleaseDateInput[j].value != null) {
			for (let k = 0; k != j && k < pastDateOfJoiningInput.length; k++) {
				if (pastDateOfJoiningInput[k].value != null && pastReleaseDateInput[k].value != null) {
					if (
						(new Date(pastDateOfJoiningInput[j].value) >= new Date(pastDateOfJoiningInput[k].value) && new Date(pastDateOfJoiningInput[j].value) <= new Date(pastReleaseDateInput[k].value)) ||
						(new Date(pastReleaseDateInput[j].value) >= new Date(pastDateOfJoiningInput[k].value) && new Date(pastReleaseDateInput[j].value) <= new Date(pastReleaseDateInput[k].value)) ||
						(new Date(pastDateOfJoiningInput[k].value) >= new Date(pastDateOfJoiningInput[j].value) && new Date(pastDateOfJoiningInput[k].value) <= new Date(pastReleaseDateInput[j].value)) ||
						(new Date(pastReleaseDateInput[k].value) >= new Date(pastDateOfJoiningInput[j].value) && new Date(pastReleaseDateInput[k].value) <= new Date(pastReleaseDateInput[j].value))
					) {
						console.log("Entered")
						pastReleaseDateInput[k].classList.add('error-fields');
						pastDateOfJoiningInput[k].classList.add('error-fields');
						pastReleaseDateInput[j].classList.add('error-fields');
						pastDateOfJoiningInput[j].classList.add('error-fields');
						prop.push("Dublicate dates not allowed for Dates of joining and Dates of release.");
						break;
					}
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
	updateTotalExperience()
}

function validatePastReleaseDate(prop) {
	for (let j = 0; j < pastDateOfJoiningInput.length; j++) {
		if (pastDateOfJoiningInput[j].value != null && pastReleaseDateInput[j].value != null && new Date(pastDateOfJoiningInput[j].value) >= new Date(pastReleaseDateInput[j].value)) {
			// Add error-field class to the input fields with invalid values
			pastDateOfJoiningInput[j].classList.add('error-fields');
			pastReleaseDateInput[j].classList.add('error-fields');

			prop.push("The 'Past Joining' date must be earlier than 'Past Release' date. Please adjust your date range.");
			break;
		} else {
			// Remove error-field class from the input fields with valid values
			pastDateOfJoiningInput[j].classList.remove('error-fields');
			pastReleaseDateInput[j].classList.remove('error-fields');
		}
	}
}



function validatevisa(prop) {

	if (visafromInput.value != null && visaToInput.value != null && new Date(visafromInput.value) >= new Date(visaToInput.value)) {
		visafromInput.classList.add('error-fields');
		visaToInput.classList.add('error-fields');
		prop.push("The 'VisaFrom' date must be earlier than 'VisaTo' date. Please adjust your date range.");

	} else {
		visafromInput.classList.remove('error-fields');
		visaToInput.classList.remove('error-fields');
	}
}


//ADD[E]Gayatri_Validation

// Initialize the total experience variable
let totalExperience = 0;

// Function to calculate experience based on joining date and release date
function calculateExperience(joiningDate, releaseDate, flag2) {
	const partsJoining = joiningDate.split('/');
	const yearJoining = parseInt(partsJoining[0]);
	const monthJoining = parseInt(partsJoining[1]) - 1; // Month is 0-based in JavaScript
	const dayJoining = parseInt(partsJoining[2]);
	const joiningDateObj = new Date(yearJoining, monthJoining, dayJoining);

	let partsRelease = null;
	let yearRelease = null;
	let monthRelease = null;
	let dayRelease = null;
	let releaseDateObj = null;

	if (flag2 == 1) {
		partsRelease = releaseDate.split('/');

		yearRelease = parseInt(partsRelease[0]);
		monthRelease = parseInt(partsRelease[1]) - 1; // Month is 0-based in JavaScript
		dayRelease = parseInt(partsRelease[2]);
		releaseDateObj = new Date(yearRelease, monthRelease, dayRelease);
	} else if (flag2 == 2) {
		releaseDateObj = releaseDate
	}
	let yearDiff = null
	let monthDiff = null
	let experience = 0
	console.log("JOINING " + joiningDateObj + " RELEASE " + releaseDateObj)
	// Calculate the difference in years
	yearDiff = releaseDateObj.getFullYear() - joiningDateObj.getFullYear();

	// Calculate the difference in months
	monthDiff = releaseDateObj.getMonth() - joiningDateObj.getMonth();

	// Calculate the total years of experience, including months
	experience = yearDiff + (monthDiff / 12);

	return experience.toFixed(1); // Round to 1 decimal place
}
// Function to update and display the total experience
function updateTotalExperience() {
	const pastDateInputsJoining = document.querySelectorAll('.pastDateOfJoining');
	const pastDateInputsRelease = document.querySelectorAll('.pastReleaseDate');

	// Reset total experience
	totalExperience = 0;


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
	if (event.target.classList.contains('pastDateOfJoining') || event.target.classList.contains('pastReleaseDate')) {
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


function validateAllFields(prop) {
	let firstNameInputValue = document.getElementsByClassName("requiredname");
	flag = 0
	let firstName = firstNameInputValue[0];
	if (firstName.value === null || firstName.value === "" || firstName.value === undefined) {
		flag = 1
		firstName.classList.add('error-fields');
		prop.push('Please enter required Name field');
	} else {
		let flag1 = 1
		var nameRegex = /^[A-Za-z\s]+$/;
		if (firstName.value != null && firstName.value !== '' && !(nameRegex.test(firstName.value))) {
			firstName.classList.add('error-fields');
			flag1 = 0
		} else {
			firstName.classList.remove('error-fields');
		}
		console.log("FLAG1 " + flag1)
		if (flag1 == 0) {
			prop.push('Please enter a valid input containing only alphabets and spaces.');

		}
	}
	let inputs = document.getElementsByClassName("Age-validation");
	let age = inputs[0]; // Remove leading/trailing spaces
	if (age.value === null || age.value === "" || age.value === undefined) {
		age.classList.add('error-fields');
		prop.push('Please enter required age field');
		flag = 1
	} else {
		for (var i = 0; i < inputs.length; i++) {
			var age1 = inputs[i].value.trim(); // Remove leading/trailing spaces
			var numericRegex = /^[0-9]+$/;
			console.log(inputs[i].value)
			if (inputs[i].value != null && inputs[i].value != "" && inputs[i].value != undefined) {
				inputs[i].classList.remove('error-fields');

				if (!age1.match(numericRegex) || age1 < 18 || age1 > 80) {
					inputs[i].classList.add('error-fields');
					prop.push('Please enter a valid age with no special character,containing only numeric value between 18 to 80.');
				} else {
					inputs[i].classList.remove('error-fields');
				}
			} else {
				inputs[i].classList.remove('error-fields');
			}
		}
	}
	let dateInputs = document.querySelectorAll(".requiredatepicker-input");
	let dateValue1 = dateInputs[0];
	if (dateValue1.value === null || dateValue1.value === '' || dateValue1.value === undefined) {
		dateValue1.classList.add('error-fields');
		prop.push('Please enter required DOB field');
		flag = 1;
	} else {
		let flag1 = 0
		let dateValue = dateValue1.value.trim(); // Remove leading/trailing whitespace
		if (dateValue !== '') {
			// Check if the date format is yyyy/mm/dd
			const dateRegex = /^\d{4}\/\d{2}\/\d{2}$/;
			if (!dateValue.match(dateRegex)) {
				dateValue1.classList.add('error-fields');
				prop.push('Invalid date format. Please use yyyy/mm/dd format.');
				flag1 = 1
			}
			if (flag1 == 0) {
				// Parse the date components
				const [year, month, day] = dateValue.split('/').map(Number);

				// Check if it's a valid date
				const isValidDate = !isNaN(year) && !isNaN(month) && !isNaN(day) &&
					month >= 1 && month <= 12 &&
					day >= 1 && day <= new Date(year, month, 0).getDate();
				year !== 0 && year !== 0000 && month !== 0 && day !== 0; // Ensure year, month, and day are not zero

				if (!isValidDate) {
					dateValue1.classList.add('error-fields');
					prop.push('Invalid date.');
					flag1 = 1
				}
				if (flag1 == 0) {

					// Check your date range conditions here, e.g., minimum and maximum dates
					// Example:
					const minDate = new Date(1900, 0, 1); // January 1, 2020
					const maxDate = new Date(2099, 11, 31); // December 31, 2023
					const inputDate = new Date(year, month - 1, day); // Subtract 1 from month because months are 0-indexed
					if (inputDate < minDate || inputDate > maxDate) {
						dateValue1.classList.add('error-fields');
						prop.push('Date is outside the allowed range.');
						flag1 = 1
					}
					if (flag1 == 0) {
						dateValue1.classList.remove('error-fields');
					}
				}
			}
		}
	}
	let mobileNumber = document.getElementById("mobileNumber");
	if (mobileNumber.value === null || mobileNumber.value === '' || mobileNumber.value === undefined) {
		mobileNumber.classList.add('error-fields');
		prop.push('Please enter required mobile no field');
		flag = 1;

	} else {
		var mobileNumberInput = document.getElementById("mobileNumber");
		var mobileNumber1 = mobileNumberInput.value;
		if (mobileNumber1 != null && mobileNumber1 != "") {
			mobileNumberInput.classList.remove('error-fields');

			// Basic validation: Check if the input is a valid mobile number (10 digits)
			if (!(/^\d{10}$/.test(mobileNumber1))) {
				mobileNumberInput.classList.add('error-fields');
				prop.push('Invalid Mobile No');

			} else
				mobileNumberInput.classList.remove('error-fields');
		} else {
			mobileNumberInput.classList.remove('error-fields');
		}
	}
	let emailId = document.getElementById("EmailId");
	if (emailId.value === null || emailId.value === '' || emailId.value === undefined) {
		emailId.classList.add('error-fields');
		prop.push('Please enter required email id field');
		flag = 1
	} else {
		var EmailInput = document.getElementById("EmailId");
		var emailId1 = EmailInput.value;
		if (emailId1 != null && emailId1 != "") {
			EmailInput.classList.remove('error-fields');

			if (!(/^[a-zA-Z0-9.]+@([a-zA-Z]+\.)+[a-zA-Z]{2,}$/.test(emailId1))) {
				EmailInput.classList.add('error-fields');
				prop.push('Invalid Email Id')

			} else {
				EmailInput.classList.remove('error-fields');


			}
		}
	}

	let nationality = document.getElementsByClassName("nationality");
	if (nationality[0].value === null || nationality[0].value === "" || nationality[0].value === undefined) {
		nationality[0].classList.add('error-fields');
		prop.push('Please enter required nationality field');
		flag = 1
	} else {
		for (var i = 0; i < nationality.length; i++) {
			var nationality1 = nationality[i].value;
			var nameRegex = /^[\p{Script=Hiragana}\p{Script=Katakana}\p{Script=Han}A-Za-z\s]+$/u;
			if (nationality1 != null && nationality1 != "") {
				nationality[i].classList.remove('error-fields');
				if (!nameRegex.test(nationality1)) {
					nationality[i].classList.add('error-fields');
					prop.push('Please enter a valid Nationality containing only alphabets , spaces and japanese characters.');

				} else {
					nationality[i].classList.remove('error-fields');
				}
			} else {
				nationality[i].classList.remove('error-fields');
			}
		}
	}
	return flag;
}
function validateDob(prop) {
	let dateInputs = document.querySelectorAll(".requiredatepicker-input");
	console.log("DDDDDDDD" + flagerroronsubmit)
	if (flagerroronsubmit == 0) {
		dateInputs[0].classList.remove('error-fields');
	}
	let dateValue1 = dateInputs[0];
	let flag1 = 0
	let dateValue = dateValue1.value.trim(); // Remove leading/trailing whitespace
	if (dateValue !== '') {
		// Check if the date format is yyyy/mm/dd
		const dateRegex = /^\d{4}\/\d{2}\/\d{2}$/;
		if (!dateValue.match(dateRegex)) {
			dateValue1.classList.add('error-fields');
			prop.push('Invalid date format. Please use yyyy/mm/dd format.');
			flag1 = 1
		}
		if (flag1 == 0) {
			// Parse the date components
			const [year, month, day] = dateValue.split('/').map(Number);

			// Check if it's a valid date
			const isValidDate = !isNaN(year) && !isNaN(month) && !isNaN(day) &&
				month >= 1 && month <= 12 &&
				day >= 1 && day <= new Date(year, month, 0).getDate();
			year !== 0 && year !== 0000 && month !== 0 && day !== 0; // Ensure year, month, and day are not zero

			if (!isValidDate) {
				dateValue1.classList.add('error-fields');
				prop.push('Invalid date.');
				flag1 = 1
			}
			let y = new Date()
			console.log(y.getFullYear() + "/" + y.getUTCMonth() + "/" + y.getUTCDate())
			if (new Date(dateValue) > new Date()) {
				flag1 = 3
			} else if (parseFloat(calculateExperience(dateValue, y, 2)) < 18
				|| parseFloat(calculateExperience(dateValue, y, 2)) > 80) {
				flag1 = 4
			}
			if (flag1 == 3) {
				dateValue1.classList.add("error-fields")
				prop.push("Please enter a valid DOB.")
			} else if (flag1 == 4) {
				dateValue1.classList.add("error-fields")
				prop.push("Please enter a valid DOB. Age of the employeee must be 18 to 80 years.")
			}
			if (flag1 == 0) {

				// Check your date range conditions here, e.g., minimum and maximum dates
				// Example:
				const minDate = new Date(1900, 0, 1); // January 1, 2020
				const maxDate = new Date(2099, 11, 31); // December 31, 2023
				const inputDate = new Date(year, month - 1, day); // Subtract 1 from month because months are 0-indexed
				if (inputDate < minDate || inputDate > maxDate) {
					dateValue1.classList.add('error-fields');
					prop.push('Date is outside the allowed range.');
					flag1 = 1
				}
				if (flag1 == 0) {
					dateValue1.classList.remove('error-fields');
				}
			}
		}
	}
}

function validateDOB(prop) {
	let flag1 = 0
	let dates = document.getElementById("dob");
	console.log("DDDDDDDD" + flagerroronsubmit)
	if (flagerroronsubmit == 0) {
		dates.classList.remove('error-fields');
	}
	if (dates != null) {
		let x = dates.value
		if (new Date(x) > new Date()) {
			flag1 = 1
		} else if (parseFloat(calculateExperience(x, new Date(), 2)) < 18 || parseFloat(calculateExperience(x, new Date(), 2)) > 80) {
			flag1 = 2
		}
	}
	if (flag1 == 1) {
		dates.classList.add("error-fields")
		prop.push("Please enter a valid DOB.")
	} else if (flag1 == 2) {
		dates.classList.add("error-fields")
		prop.push("Please enter a valid DOB. Age of the employeee must be 18 to 80 years.")
	} else if (flag1 == 0) {
		dates.classList.remove("error-fields")
	}
}

for (let x = 0; x < document.getElementsByClassName("datef").length; x++) {
	document.getElementsByClassName("datef")[x].addEventListener("change", function(event) {
		datevald(event);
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
		multierror()
		if (inp.getAttribute('id') == 'pastReleaseDate' || inp.getAttribute('id') == 'pastDateOfJoining') {
			updateTotalExperience()
		}
	} else {
		inp.value = "";
		multierror()

		if (inp.getAttribute('id') == 'pastReleaseDate' || inp.getAttribute('id') == 'pastDateOfJoining')
			updateTotalExperience()
	}
}

