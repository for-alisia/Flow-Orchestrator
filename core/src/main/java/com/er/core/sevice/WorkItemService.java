package com.er.core.sevice;

import com.er.core.domain.WorkItem;

public class WorkItemService {
    public WorkItem getWorkItem() {
        return WorkItem.builder()
                .id("1a")
                .state("Opened")
                .build();
    }
}
