package com.example.demo;


import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DoctorController {
	@PostMapping("addDoctor/getAppointment")
	String addEmployee(@RequestBody Doctor d) {

		DoctorService ds = new DoctorService();
		String msg = ds.saveDoctor(d);
		return msg;

	}
}

class DoctorService {
	String saveDoctor(Doctor d) {

		if (d.getAge() > 18) {
			return d.getName() + "     u r  added";

		}

		return d.getName() + "   u r not eligible";

	}

}
