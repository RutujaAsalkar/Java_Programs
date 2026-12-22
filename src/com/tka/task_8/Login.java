package com.tka.task_8;



public class Login {
	
	private String UserName;
	private int password;
	
	public Login() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Login(String userName, int password) {
		super();
		setUserName(userName);
		setPassword(password);
	}

	public String getUserName() {
		return UserName;
	}

	public void setUserName(String userName) {
		UserName = userName;
	}

	public int getPassword() {
		return password;
	}

	public void setPassword(int password) {
		this.password = password;
	}

	@Override
	public String toString() {
		return "Login [UserName=" + getUserName() + ", password=" + getPassword() + "]";
	}
	
	
	
	
	

}
