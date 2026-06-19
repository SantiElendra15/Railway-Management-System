package com.example.RMS.Service;

import java.util.List;

import com.example.RMS.Entity.Train;



public interface TrainService {

	String addTrain(Train t);
	String assignTrainToPassenger(int Tid,int Pid);
	List<Train> getAllTrains();
	Train getTrainById(int Tid);
	String updateTrain(Train t,int Tid);
	String deleteTrain(int Tid);
}
