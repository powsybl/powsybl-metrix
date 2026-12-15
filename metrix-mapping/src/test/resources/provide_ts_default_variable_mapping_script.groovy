provideTsGenerators {
    filter {
        generator.id=="FSSV.O11_G"
    }
}
provideTsLoads {
    filter {
        load.id=="FSSV.O11_L"
    }
}
provideTsHvdcLines {
    filter {
        hvdcLine.id=="HVDC1"
    }
}
provideTsBreakers {
    filter {
        breaker.id=="FTDPRA1_FTDPRA1  FVERGE1  1_SC5_0"
    }
}
provideTsPhaseTapChangers {
    filter {
        twoWindingsTransformer.id=="FP.AND1  FTDPRA1  1"
    }
}
provideTsRatioTapChangers {
    filter {
        twoWindingsTransformer.id=="FP.AND1  FTDPRA1  1"
    }
}
provideTsLccConverterStations {
    filter {
        lccConverterStation.id=="FVALDI1_FVALDI1_HVDC1"
    }
}
provideTsVscConverterStations {
    filter {
        vscConverterStation.id=="FSSV.O1_FSSV.O1_HVDC1"
    }
}

