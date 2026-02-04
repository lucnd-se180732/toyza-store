package com.toyza.service.impl;

import com.toyza.exception.BusinessException;
import com.toyza.repository.ConversationRepository;
import com.toyza.service.interfaces.StaffAssignmentService;
import com.toyza.websocket.StaffPresenceTracker;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class StaffAssignmentServiceFallbackImpl implements StaffAssignmentService {

    private final StaffPresenceTracker presenceTracker;
    private final ConversationRepository conversationRepository;

    @Override
    public UUID findLeastBusyOnlineStaff() {

        Set<UUID> onlineStaff = presenceTracker.getOnlineStaffIds();

        if (onlineStaff.isEmpty()) {
            throw new BusinessException("No staff online");
        }

        return conversationRepository
                .findLeastBusyStaffIds(
                        onlineStaff,
                        PageRequest.of(0, 1)
                )
                .stream()
                .findFirst()
                .orElseThrow(() -> new BusinessException("No staff available"));
    }
}

