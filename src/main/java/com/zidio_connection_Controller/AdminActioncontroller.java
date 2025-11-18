package com.zidio_connection_Controller;

import com.zidio_connection_DTO.AdminActionDTO;
import com.zidio_connection_Entity.AdminActionLog;
import com.zidio_connection_Service.AdminActionService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminActioncontroller {

    @Autowired
    public AdminActionService adminService;

    @PostMapping("/action")
    public ResponseEntity<AdminActionLog>perform(@RequestBody AdminActionDTO dto) {
        return ResponseEntity.ok(adminService.performanceAction(dto));
    }

    @GetMapping("/logs/admin/(adminId}")
    public ResponseEntity<List<AdminActionLog>>logsByAdmin(@PathVariable String adminId){
        return ResponseEntity.ok(adminService.getActionAdmin(adminId));
    }

    @GetMapping("/logs/user/{userId}")
    public ResponseEntity<List<AdminActionLog>>logsByUser(@PathVariable String userId){
        return ResponseEntity.ok(adminService.getActionByUser(userId));
    }
}

