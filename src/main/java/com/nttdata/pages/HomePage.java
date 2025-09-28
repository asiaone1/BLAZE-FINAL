package com.nttdata.pages;

import net.serenitybdd.annotations.DefaultUrl;
import net.serenitybdd.core.annotations.findby.By;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;

@DefaultUrl("https://www.demoblaze.com/")
public class HomePage extends PageObject {

    // SIGN UP

    public static final Target ITM_SIGN_UP = Target.the("Item para ir a Registrarse")
            .located(By.id("signin2"));

    // LOG IN

    public static final Target ITM_LOG_IN = Target.the("Item para Iniciar Sesión")
            .located(By.id("login2"));

    //Ingresar el log in
    public static final Target ITM_LOG_IN2 = Target.the("Item para ejecutar la cuenta e iniciar sesión")
            .located(By.xpath("//button[text()='Log in']"));

    // LOG OUT
    public static final Target ITM_LOG_OUT = Target.the("Item para Cerrar Sesión")
            .located(By.id("logout2"));

    //Seleccionar el celular
    public static final Target IMG_CELULAR = Target.the("Seleccionar el celular")
            .located(By.xpath("//a[@href='prod.html?idp_=1']"));

    //Agregar al carrito
    public static final Target ITM_ADD_CART = Target.the("Agregar al carrito")
            .located(By.xpath("//a[text()='Add to cart']"));

    //INGRESAR A CART
    public static final Target ITM_CART = Target.the("Ingresar a cart")
            .located(By.xpath("//*[@id=\"navbarExample\"]/ul/li[4]/a"));

    //Darle al boton de place order
    public static final Target ITM_PLACE_ORDER = Target.the("Ingresar para agregar el orden")
            .located(By.xpath("//*[@id=\"page-wrapper\"]/div/div[2]/button"));

    //Salir del Ok
    public static final Target ITM_OK = Target.the("Finalizar la compra")
            .located(By.xpath("//*[@id=\"orderModal\"]/div/div/div[3]/button[2]"));

}
