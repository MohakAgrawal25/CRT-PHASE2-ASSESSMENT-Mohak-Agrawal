export async function loadUsers() {
	const userList = document.getElementById("user-list");
	const error = document.getElementById("error");

	try {
		const response = await fetch("/api/users");

		if (!response.ok) {
			throw new Error("Failed to load users");
		}

		const users = await response.json();

		userList.innerHTML = "";
		error.textContent = "";

		users.forEach((user) => {
			const li = document.createElement("li");
			li.textContent = user.name;
			userList.appendChild(li);
		});
	} catch (err) {
		userList.innerHTML = "";
		error.textContent = err.message;
	}
}
