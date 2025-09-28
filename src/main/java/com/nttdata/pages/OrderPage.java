package com.nttdata.pages;

import net.serenitybdd.core.annotations.findby.By;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;

public class OrderPage extends PageObject {

    public static final Target INP_NAME = Target.the("Campo de texto para el nombre")
            .located(By.xpath("//*[@id=\"name\"]"));

    public static final Target INP_COUNTRY = Target.the("Campo de texto para el pais")
            .located(By.xpath("//*[@id=\"country\"]"));

    public static final Target INP_CITY = Target.the("Campo de texto para la ciudad")
            .located(By.xpath("//*[@id=\"city\"]"));

    public static final Target INP_CRECARD= Target.the("Campo de texto para la tarjeta de credito")
            .located(By.xpath("//*[@id=\"card\"]"));

    public static final Target INP_MONTH = Target.the("Campo de texto para el mes")
            .located(By.xpath("//*[@id=\"month\"]"));

    public static final Target INP_YEAR= Target.the("Campo de texto para el año")
            .located(By.xpath("//*[@id=\"year\"]"));

    public static final Target BTN_PURCHASE = Target.the("Botón de comprar").
            located(By.xpath("//*[@id=\"orderModal\"]/div/div/div[3]/button[2]"));

}
