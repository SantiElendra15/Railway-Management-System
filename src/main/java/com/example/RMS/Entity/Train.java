package com.example.RMS.Entity;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Train {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int Tid;
	@Column
	private int trainnumber;
	@Column
	private String trainname;
	@Column
	private String source;
	@Column
	private String destination;
	
	
	
	public Train() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	
	public Train(int Tid, int trainnumber, String trainname, String source, String destination,
			List<Passenger> passenger) {
		super();
		this.Tid = Tid;
		this.trainnumber = trainnumber;
		this.trainname = trainname;
		this.source = source;
		this.destination = destination;
		this.passenger = passenger;
	}



	@Override
	public String toString() {
		return "Train [Tid=" + Tid + ", trainnumber=" + trainnumber + ", trainname=" + trainname + ", source="
				+ source + ", destination=" + destination + ", passenger=" + passenger + "]";
	}

	

	public int getTid() {
		return Tid;
	}



	public void setTid(int Tid) {
		this.Tid = Tid;
	}



	public int getTrainnumber() {
		return trainnumber;
	}



	public void setTrainnumber(int trainnumber) {
		this.trainnumber = trainnumber;
	}



	public String getTrainname() {
		return trainname;
	}



	public void setTrainname(String trainname) {
		this.trainname = trainname;
	}



	public String getSource() {
		return source;
	}



	public void setSource(String source) {
		this.source = source;
	}



	public String getDestination() {
		return destination;
	}



	public void setDestination(String destination) {
		this.destination = destination;
	}



	public List<Passenger> getPassenger() {
		return passenger;
	}



	public void setPassenger(List<Passenger> passenger) {
		this.passenger = passenger;
	}



	@OneToMany(mappedBy="t",cascade=CascadeType.ALL)
	@JsonIgnoreProperties("t")
	List<Passenger> passenger;
}
