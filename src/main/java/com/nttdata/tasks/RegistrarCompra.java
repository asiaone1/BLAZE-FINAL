package com.nttdata.tasks;

import com.nttdata.pages.OrderPage;
import com.nttdata.pages.RegisterPage;
import lombok.AllArgsConstructor;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;


@AllArgsConstructor
public class RegistrarCompra implements Task {
    private final String name;
    private final String country;
    private final String city;
    private final String creditCard;
    private final String month;
    private final String year;

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Enter.theValue(name).into(OrderPage.INP_NAME),
                Enter.theValue(country).into(OrderPage.INP_COUNTRY),
                Enter.theValue(city).into(OrderPage.INP_CITY),
                Enter.theValue(creditCard).into(OrderPage.INP_CRECARD),
                Enter.theValue(month).into(OrderPage.INP_MONTH),
                Enter.theValue(year).into(OrderPage.INP_YEAR),
                Click.on(OrderPage.BTN_PURCHASE)
        );
    }

    public static Performable withData(String name, String country, String city, String creditCard, String month, String year) {
        return new RegistrarCompra(name, country, city, creditCard, month, year);
    }
}
