package com.example.RMS.Entity;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Passenger {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int pid;
	@Column
	private String pname;
	@Column
	private String gender;
	@Column
	private String email;
	@Column
	private long phno;
	
	
	public Passenger() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
	public int getPid() {
		return pid;
	}



	public void setPid(int pid) {
		this.pid = pid;
	}



	public String getPname() {
		return pname;
	}



	public void setPname(String pname) {
		this.pname = pname;
	}



	public String getGender() {
		return gender;
	}



	public void setGender(String gender) {
		this.gender = gender;
	}



	public String getEmail() {
		return email;
	}



	public void setEmail(String email) {
		this.email = email;
	}



	public long getPhno() {
		return phno;
	}



	public void setPhno(long phno) {
		this.phno = phno;
	}



	public Train getT() {
		return t;
	}



	public void setT(Train t) {
		this.t = t;
	}



	@Override
	public String toString() {
		return "Passenger [pid=" + pid + ", pname=" + pname + ", gender=" + gender + ", email=" + email + ", phno="
				+ phno + ", t=" + t + "]";
	}



	public Passenger(int pid, String pname, String gender, String email, long phno, Train t) {
		super();
		this.pid = pid;
		this.pname = pname;
		this.gender = gender;
		this.email = email;
		this.phno = phno;
		this.t = t;
	}



	@ManyToOne
	@JoinColumn(name="Tid")
	@JsonIgnoreProperties("passenger")
	Train t;
	
}
