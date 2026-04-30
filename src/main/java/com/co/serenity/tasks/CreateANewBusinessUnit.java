package com.co.serenity.tasks;

import com.co.serenity.interactions.SelectFromDropdown;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static com.co.serenity.userinterfaces.BusinessUnitUI.*;
import static com.co.serenity.userinterfaces.DashboardUI.BTN_BUSINESS_UNITS;
import static com.co.serenity.userinterfaces.DashboardUI.BTN_MEETING;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class CreateANewBusinessUnit implements Task {

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(BTN_MEETING, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(BTN_MEETING),
                Click.on(BTN_BUSINESS_UNITS),
                Click.on(BTN_NEW_BUSINESS_UNIT),
                Enter.theValue("Manager").into(TXT_BUSINESS_NAME),
                Click.on(DIV_PARENT_UNIT),
                SelectFromDropdown.list(LST_PARENT_UNIT),
                Click.on(BTN_SAVE)

        );
    }

    public static CreateANewBusinessUnit onTheSite() {
        return new CreateANewBusinessUnit();
    }
}
