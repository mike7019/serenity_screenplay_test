package com.co.serenity.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class LoginUI {

    public static final Target TXT_USERNAME = Target.the("username field")
            .locatedBy("//input[@id='LoginPanel0_Username']");
    public static final Target TXT_PASSWORD = Target.the("password field")
            .locatedBy("//input[@id='LoginPanel0_Password']");
    public static final Target BTN_LOGIN = Target.the("login button")
            .locatedBy("//button[@id='LoginPanel0_LoginButton']");

}
