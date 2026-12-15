package com.sufra.report;

import java.util.List;

/**
 * The orders export from the Sufra app for 7 December 2026: one line per order,
 * id,phone,name,zone,subtotalPiastres,status. It is messy on purpose. Do not change it.
 */
public final class SampleData {

    private SampleData() {
    }

    public static List<String> lines() {
        return List.of(
                "SF-2001,01012345678,Aya Hassan,NEAR,23000,DELIVERED",
                "SF-2002,01198765432,Karim Nabil,MID,42000,DELIVERED",
                "SF-2003,01255501234,Mona Adel,FAR,30000,DELIVERED",
                "SF-2004,01012345678,Aya H.,MID,18500,DELIVERED",
                "SF-2005,01544433322,Omar Fathy,FAR,27500,OUT",
                "SF-2002,01198765432,Karim Nabil,MID,42000,DELIVERED",
                "SF-2006,01099988877,Salma Ali,NEAR,29999,DELIVERED",
                "SF-2007,0101234567,Youssef Kamal,NEAR,12000,DELIVERED",
                "SF-2008,01255501234,mona adel,NEAR,30001,DELIVERED",
                "SF-2009,01133344455,Hany Samir,MIDD,15000,DELIVERED",
                "SF-2010,01099988877,Salma Ali,FAR,24000,PREPARING",
                "SF-2011,01277766655,Nour Tarek,MID,39500,DELIVERED",
                "SF-2012,01544433322,Omar Fathy,NEAR,0,DELIVERED",
                "SF-2013,01188877766,Dina Magdy,FAR,26000,DELIVERED",
                "SF-2014,01012345678,Aya Hassan,NEAR,9000,PLACED",
                "SF-2015,01198765432,Karim Nabil,FAR,38000,DELIVERED",
                "SF-2016,01066655544,Rania Fouad,NEAR,DELIVERED");
    }
}
