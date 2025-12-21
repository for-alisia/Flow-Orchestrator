package com.er.core.domain.user;

import lombok.Builder;
import lombok.NonNull;
import lombok.Value;


@Builder
@Value
public class Assignee {
    @NonNull
    String id;
}
