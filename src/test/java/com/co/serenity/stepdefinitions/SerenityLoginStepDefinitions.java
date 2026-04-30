package com.co.serenity.stepdefinitions;

import com.co.serenity.questions.isDashboardSeen;
import com.co.serenity.tasks.DoTheLogin;
import io.cucumber.java.en.*;
import net.serenitybdd.screenplay.GivenWhenThen;
import net.serenitybdd.screenplay.actions.Open;
import net.serenitybdd.screenplay.actors.OnStage;

public class SerenityLoginStepDefinitions {

    @Given("that Tatiana was on the website")
    public void thatTatianaWasOnTheWebsite() {
        OnStage.theActorCalled("Tatiana").wasAbleTo(Open.url("https://demo.serenity.is/Account/Login/?ReturnUrl=%2F"));
    }
    @When("she attempts to login with credentials")
    public void sheAttemptsToLoginWithCredentials() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                DoTheLogin.onTheWebsite()
        );
    }
    @Then("she will see the dashboard on the screen")
    public void sheWillSeeTheDashboardOnTheScreen() {
        OnStage.theActorInTheSpotlight().should(
                GivenWhenThen.seeThat(isDashboardSeen.onTheSite())
        );
    }

}
