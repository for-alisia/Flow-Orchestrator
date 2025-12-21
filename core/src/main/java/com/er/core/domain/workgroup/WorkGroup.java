package com.er.core.domain.workgroup;

import lombok.Builder;
import lombok.NonNull;
import lombok.Value;

@Builder
@Value
public class WorkGroup {
    @NonNull
    String id;
}
