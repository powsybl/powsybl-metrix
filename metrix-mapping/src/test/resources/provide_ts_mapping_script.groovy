provideTsGenerators {
    filter {
        generator.id=="FSSV.O11_G"
    }
    variables targetP, minP, maxP, targetQ, voltageRegulatorOn, isRegulating, targetV, disconnected
}
provideTsLoads {
    filter {
        load.id=="FSSV.O11_L"
    }
    variables p0, fixedActivePower, variableActivePower, q0, fixedReactivePower, variableReactivePower
}
provideTsHvdcLines {
    filter {
        hvdcLine.id=="HVDC1"
    }
    variables activePowerSetpoint, minP, maxP, nominalV
}
provideTsBreakers {
    filter {
        breaker.id=="FTDPRA1_FTDPRA1  FVERGE1  1_SC5_0"
    }
    variables open
}
provideTsTransformers {
    filter {
        twoWindingsTransformer.id=="FP.AND1  FTDPRA1  1"
    }
    variables ratedU1, ratedU2
}
provideTsPhaseTapChangers {
    filter {
        twoWindingsTransformer.id=="FP.AND1  FTDPRA1  1"
    }
    variables phaseTapPosition, regulationMode, phaseRegulating, targetDeadband
}
provideTsRatioTapChangers {
    filter {
        twoWindingsTransformer.id=="FP.AND1  FTDPRA1  1"
    }
    variables ratioTapPosition, loadTapChangingCapabilities, ratioRegulating, targetV
}
provideTsLccConverterStations {
    filter {
        lccConverterStation.id=="FVALDI1_FVALDI1_HVDC1"
    }
    variables powerFactor
}
provideTsVscConverterStations {
    filter {
        vscConverterStation.id=="FSSV.O1_FSSV.O1_HVDC1"
    }
    variables voltageSetpoint, voltageRegulatorOn, isRegulating, reactivePowerSetpoint
}
provideTsLines {
    filter {
        line.id=="FP.AND1  FVERGE1  1"
    }
    variables disconnected
}
