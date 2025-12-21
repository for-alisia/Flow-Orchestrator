package com.er.core.domain.workitem;

import com.er.core.domain.user.Actor;
import lombok.Builder;
import lombok.NonNull;
import lombok.Value;

import java.time.Instant;

@Builder
@Value
public class WorkItemEvent {
    @NonNull
    String type;
    @NonNull
    Instant modifiedAt;
    @NonNull
    Actor modifiedBy;
    String toPhase;
    String toStep;
}
