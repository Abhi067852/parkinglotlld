package org.parking.model;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.parking.enums.GateType;

@Getter
@RequiredArgsConstructor
public abstract class Gate {
    protected final String id;
    public abstract GateType getGateType();
}
