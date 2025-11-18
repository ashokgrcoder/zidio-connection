package com.zidio_connection_Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.zidio_connection_DTO.JobseekersDTO;
import com.zidio_connection_Entity.Jobseeker;
import com.zidio_connection_Repository.JobseekersRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class JobseekersService {

    @Autowired
    private JobseekersRepository jobseekerRepo;


    public Jobseeker createAndUpdateProfile(Long userId, JobseekersDTO dto) {

        Jobseeker emp = new Jobseeker();

        emp.setUserId(userId);
        emp.setUserName(dto.getUserName());
        emp.setUserEmail(dto.getUserEmail());
        emp.setCollageName(dto.getCollageName());
        emp.setUniversityName(dto.getUniversityName());
        emp.setCourseName(dto.getCourseName());
        emp.setPassoutYear(dto.getPassoutYear());
        emp.setSkills(dto.getSkills());
        emp.setResumeUrl(dto.getResumeUrl());
//        emp.setCertificateImage(dto.getCertificateImage());

        return jobseekerRepo.save(emp);
    }

    public Jobseeker getJobseekersProfile(Long userId) {

        return jobseekerRepo.findByuserId(userId).orElseThrow(() -> new RuntimeException("Jobseeker is not found"));
    }

}