package com.toyza.service.interfaces;

import java.util.UUID;

public interface StaffAssignmentService {
    UUID findLeastBusyOnlineStaff();
}
