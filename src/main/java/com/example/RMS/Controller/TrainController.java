package com.example.RMS.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.RMS.Entity.Train;
import com.example.RMS.Service.TrainServiceimpl;

@RestController
@RequestMapping("/tms")
public class TrainController {
	@Autowired
	private TrainServiceimpl ts;
	
	@PostMapping("/addtrain")
	public String addTrain(@RequestBody Train t) {
		// TODO Auto-generated method stub
		ts.addTrain(t);
		return "inserted";
	}

	@PostMapping("/atr2pass/{Tid}/{pid}")
	public String assignTrainToPassenger(@PathVariable("Tid") int Tid,@PathVariable("pid") int pid) {
		// TODO Auto-generated method stub
		ts.assignTrainToPassenger(Tid, pid);
		return "Assignment done";
	}
	
	@GetMapping("/trains")
	public List<Train> getAllTrains() {
		// TODO Auto-generated method stub
		return ts.getAllTrains();
	}

	@GetMapping("/trainid/{Tid}")
	public Train getTrainById(@PathVariable int Tid) {
		// TODO Auto-generated method stub
		return 	ts.getTrainById(Tid);
	}

	@PutMapping("/update/{Tid}")
	public String updateTrain(@RequestBody Train t, @PathVariable int Tid) {
		// TODO Auto-generated method stub
		ts.updateTrain(t, Tid);
		return "updated";
		
	}

	@DeleteMapping("/delete/{Tid}")
	public String deleteTrain(@PathVariable int Tid) {
		// TODO Auto-generated method stub
		ts.deleteTrain(Tid);
		return "deleted";
	}

}
