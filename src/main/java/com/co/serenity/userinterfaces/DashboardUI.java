package com.co.serenity.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class DashboardUI {

    public static final Target TXT_DASHBOARD = Target.the("Dashboard UI")
            .locatedBy("//h1");
    public static final Target BTN_MEETING = Target.the("meetings button")
            .locatedBy("//a[@href='#nav_menu1_3_1']");
    public static final Target BTN_BUSINESS_UNITS = Target.the("meetings button")
            .locatedBy("//a[@href='/Meeting/BusinessUnit']");

}
