package com.er.core.domain;

import lombok.Builder;
import lombok.Getter;
import lombok.NonNull;
import lombok.ToString;

@Getter
@ToString
@Builder
public class WorkItem {
    @NonNull
    private final String id;
    @NonNull
    private String state;

    void changeState(@NonNull String newState) {
        this.state = newState;
    }
}
