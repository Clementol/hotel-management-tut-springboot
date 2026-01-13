package com.github.Clementol.hostpital_management.dto;

import com.github.Clementol.hostpital_management.entity.type.BloaddGroupType;

public record BloodGroupStats(BloaddGroupType bloodGroupType, Long count) {
}
