package com.skd.carrymechanics.carry;

import net.minecraftforge.common.capabilities.Capability;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CarryMechanicsAccess {
    public static final Logger LOGGER = LoggerFactory.getLogger("CarryMechanics");

    public static Capability<CarryDataHolder> getCapability() {
        return CarryDataCapability.CARRY_DATA;
    }
}
