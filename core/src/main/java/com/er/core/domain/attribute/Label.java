package com.er.core.domain.attribute;

import lombok.Builder;
import lombok.NonNull;
import lombok.Value;

@Builder
@Value
public class Label {
    @NonNull
    String id;
}
