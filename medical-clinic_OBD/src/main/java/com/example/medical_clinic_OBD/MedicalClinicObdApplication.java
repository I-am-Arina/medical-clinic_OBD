package com.example.medical_clinic_OBD;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;

@SpringBootApplication
@EntityScan(basePackages = "com.example.medicalclinic.model")
public class MedicalClinicObdApplication {

	public static void main(String[] args) {
		SpringApplication.run(MedicalClinicObdApplication.class, args);
	}

}
