package com.co.serenity.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class BusinessUnitUI {

    public static final Target BTN_NEW_BUSINESS_UNIT = Target.the("meetings button")
            .locatedBy("//div[@data-action='add']");
    public static final Target TXT_BUSINESS_NAME = Target.the("meetings button")
            .locatedBy("//input[@name='Name']");
    public static final Target DIV_PARENT_UNIT = Target.the("meetings button")
            .locatedBy("//div[@id='s2id_Serenity_Pro_Meeting_BusinessUnitDialog7_ParentUnitId']");
    public static final Target LST_PARENT_UNIT = Target.the("meetings button")
            .locatedBy("//ul[@id='select2-results-1']");
    public static final Target BTN_SAVE = Target.the("meetings button")
            .locatedBy("//div[@data-action='save-and-close']");

}
