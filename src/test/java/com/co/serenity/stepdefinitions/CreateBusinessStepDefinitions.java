package com.co.serenity.stepdefinitions;

import com.co.serenity.tasks.CreateANewBusinessUnit;
import io.cucumber.java.en.*;
import net.serenitybdd.screenplay.actors.OnStage;

public class CreateBusinessStepDefinitions {

    @When("Tatiana attempts create a new business unit")
    public void tatianaAttemptsCreateANewBusinessUnit() {
        OnStage.theActorCalled("Tatiana").attemptsTo(
                CreateANewBusinessUnit.onTheSite()
        );
    }

    @Then("she will see the business unit created on screen")
    public void sheWillSeeTheBusinessUnitCreatedOnScreen() {
        //TODO
    }

}
