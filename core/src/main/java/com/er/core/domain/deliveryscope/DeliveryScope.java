package com.er.core.domain.deliveryscope;

import lombok.Builder;
import lombok.NonNull;
import lombok.Value;

@Builder
@Value
public class DeliveryScope {
    @NonNull
    String id;
}
