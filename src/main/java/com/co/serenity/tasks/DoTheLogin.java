package com.co.serenity.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static com.co.serenity.userinterfaces.LoginUI.*;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class DoTheLogin implements Task {

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(TXT_USERNAME, isVisible()).forNoMoreThan(10).seconds(),
                Enter.theValue("admin").into(TXT_USERNAME),
                Enter.theValue("serenity").into(TXT_PASSWORD),
                Click.on(BTN_LOGIN)
        );
    }

    public static DoTheLogin onTheWebsite(){
        return new DoTheLogin();
    }

}
