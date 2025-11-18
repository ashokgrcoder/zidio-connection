package com.zidio_connection_Service;

import com.zidio_connection_DTO.RecruiterDTO;
import com.zidio_connection_Entity.Recruiter;
import com.zidio_connection_Repository.RecruiterRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RecruiterService {

    @Autowired
    private RecruiterRepository recruiterRepo;
    public Recruiter createOrUpdateRecruiterProfile(Long userID, RecruiterDTO dto) {
        Recruiter recruiter = new Recruiter();

        recruiter.setRecruiterName(dto.getRecruiterName());
        recruiter.setRecruiterName(dto.getRecruiterName());
        recruiter.setCompanyName(dto.getCompanyName());
        recruiter.setCompanyWebsite(dto.getCompanyWebsite());
        recruiter.setRecruiterCompanyEmail(dto.getRecruiterCompanyEmail());
        recruiter.setRecruiterPhone(dto.getRecruiterPhone());
        recruiter.setCompanyLocation(dto.getCompanyLocation());

        return recruiterRepo.save(recruiter);
    }
//    public Recruiter Update(Long userId,RecruiterDTO dto) {
//        Recruiter recruiter = new Recruiter();
//        recruiter.setCompanyName(dto.getCompanyName());
//        recruiter.setCompanyLocation(dto.getCompanyLocation());
//        recruiter.setCompanyWebsite(dto.getCompanyWebsite());
//        recruiter.setRecruiterPhone(dto.getRecruiterPhone());
//
//        recruiterRepo.save(recruiter);
//    }

    public Recruiter getRecruiterProfile(Long userId) {
        return recruiterRepo.findByuserId(userId).orElseThrow(() -> new RuntimeException("Recruiter not found"));
    }
    };
