package com.co.serenity.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

import static com.co.serenity.userinterfaces.DashboardUI.TXT_DASHBOARD;

public class isDashboardSeen implements Question<Boolean> {

    @Override
    public Boolean answeredBy(Actor actor) {
        return TXT_DASHBOARD.resolveFor(actor).isVisible();
    }

    public static Question<Boolean> onTheSite() {
        return new isDashboardSeen();
    }
}
