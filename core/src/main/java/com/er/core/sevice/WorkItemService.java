package com.er.core.sevice;

import com.er.core.domain.user.Actor;
import com.er.core.domain.workitem.WorkItemSnapshot;
import com.er.core.domain.workitem.phase.Phase;

import java.time.Instant;

public class WorkItemService {
    public WorkItemSnapshot getWorkItem() {
        return WorkItemSnapshot.builder()
                .id("1a")
                .phase(Phase.PLANNED)
                .createdAt(Instant.now())
                .createdBy(
                        Actor.builder()
                                .id("Actor1")
                                .build())
                .build();
    }
}
