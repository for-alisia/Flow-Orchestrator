package com.er.core.domain.workitem.phase;

import java.util.EnumSet;
import java.util.List;

import static com.er.core.domain.workitem.phase.PhaseFlag.WIP;

public enum Phase {
    PLANNED,
    ACTIVE(WIP),
    DONE,
    CANCELLED;

    private final EnumSet<PhaseFlag> flags;

    Phase(PhaseFlag... flags) {
        this.flags = flags.length == 0
                ? EnumSet.noneOf(PhaseFlag.class)
                : EnumSet.copyOf(List.of(flags));
    }

    public boolean has(PhaseFlag flag) {
        return flags.contains(flag);
    }
}
