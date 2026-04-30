package com.co.serenity.interactions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

public class SelectFromDropdown implements Interaction {

    private Target element;

    public SelectFromDropdown(Target element) {
        this.element = element;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        //Se utilizó Java API Streams para aplicar la funcion x.getText() y evitar StaleElementReferenceException
        List<WebElement> options = element.resolveFor(actor)
                .findElements(By.tagName("li")).stream()
                .filter(x -> x.getText().equals("Technology"))
                .toList();

        options.get(0).click();

    }

    public static SelectFromDropdown list(Target element){
        return new SelectFromDropdown(element);
    }
}
