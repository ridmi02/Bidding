package com.customer;

public class customer {
		
		private int id;
		private String UfirstName;
		private String UlastName;
		private String Ucontactno;
		private String AccType;
		private String Uemail;
		private String Upassword;

		public customer(int id, String ufirstName, String ulastName, String ucontactno, String accType, String uemail,
				String upassword) {
			
			this.id = id;
			this.UfirstName = ufirstName;
			this.UlastName = ulastName;
			this.Ucontactno = ucontactno;
			this.AccType = accType;
			this.Uemail = uemail;
			this.Upassword = upassword;
		}
		
		public String getAccType() {
			return AccType;
		}
		public void setAccType(String accType) {
			this.AccType = accType;
		}
		
		public String getUcontactno() {
			return Ucontactno;
		}
		public void setUcontactno(String ucontactno) {
			Ucontactno = ucontactno;
		}
		public int getId() {
			return id;
		}
		public void setId(int id) {
			this.id = id;
		}
		public String getUfirstName() {
			return UfirstName;
		}
		public void setUfirstName(String ufirstName) {
			UfirstName = ufirstName;
		}
		public String getUlastName() {
			return UlastName;
		}
		public void setUlastName(String ulastName) {
			UlastName = ulastName;
		}
		public String getUemail() {
			return Uemail;
		}
		public void setUemail(String uemail) {
			Uemail = uemail;
		}
		public String getUpassword() {
			return Upassword;
		}
		public void setUpassword(String upassword) {
			Upassword = upassword;
		}
		
		

	}



