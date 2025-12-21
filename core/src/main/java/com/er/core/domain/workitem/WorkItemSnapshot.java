package com.er.core.domain.workitem;

import com.er.core.domain.user.Actor;
import com.er.core.domain.workitem.phase.Phase;
import lombok.Builder;
import lombok.NonNull;
import lombok.Value;

import java.time.Instant;

@Builder
@Value
public class WorkItemSnapshot {
    @NonNull
    String id;
    @NonNull
    Phase phase;
    @NonNull
    Instant createdAt;
    @NonNull
    Actor createdBy;
}
