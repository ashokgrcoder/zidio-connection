package com.zidio_connection_Repository;

import com.zidio_connection_Entity.AdminActionLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AdminActionRepository extends JpaRepository<AdminActionLog, Long> {
    List<AdminActionLog>findByAdminId(String adminId);
    List<AdminActionLog> findByTargetUserId(String targetUserId);

}
