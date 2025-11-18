package com.zidio_connection_Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.zidio_connection_DTO.JobseekersDTO;
import com.zidio_connection_Entity.Jobseeker;
import com.zidio_connection_Service.JobseekersService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/jobseekers")
@RequiredArgsConstructor
public class JobseekersController {

    @Autowired
    private JobseekersService jobSeekerService;

    @PostMapping("/profile/{userId}")
    public ResponseEntity<Jobseeker>createAndUpdatePropfile(@PathVariable Long userId, @RequestBody JobseekersDTO dto){
        return ResponseEntity.ok(jobSeekerService.createAndUpdateProfile(userId, dto));
    }

    @GetMapping("/profile/{userId}")
    public ResponseEntity<Jobseeker>getJobseekersProfile(@PathVariable Long userId){
        return ResponseEntity.ok(jobSeekerService.getJobseekersProfile(userId));
    }

}
