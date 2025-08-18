package com.pm.patientservice.service;

import com.pm.patientservice.dto.PatientRequestDto;
import com.pm.patientservice.dto.PatientResponseDto;
import java.util.List;
import java.util.UUID;

public interface PatientService {
    List<PatientResponseDto> findAll();
    PatientResponseDto createPatient(PatientRequestDto patientRequest);
    PatientResponseDto updatePatient(UUID id, PatientRequestDto patientRequest);
    void deletePatient(UUID id);
}
