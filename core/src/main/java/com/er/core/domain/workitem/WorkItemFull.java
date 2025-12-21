package com.er.core.domain.workitem;

import lombok.Builder;
import lombok.NonNull;
import lombok.Value;

import java.util.List;

@Value
@Builder
public class WorkItemFull {
    @NonNull
    WorkItemSnapshot workItemSnapshot;
    @NonNull
    List<WorkItemEvent> workItemEventList;
}
