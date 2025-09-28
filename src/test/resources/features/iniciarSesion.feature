@HU02-IniciarSesionYComprar
Feature: Iniciar sesión en la página web Demo Blaze y comprar celular

  @ESC01 @HappyPath @IniciarSesion
  Scenario Outline: Iniciar sesión con credenciales válidas.
    Given el actor ingresa a la página web de Demon Blaze
    And selecciona el item Log in para el registro de usuario
    When se logea ingresando nombre de usuario "<usuario>"  y contrasenia "<contrasenia>"
    Then se inicia sesión de manera exitosa
    And pausa para inspección

    Examples:
      | usuario    | contrasenia |
      | Pepe123232 | Pepe123232  |

  @ESC02 @AgregarCarrito
  Scenario: Agregar al carrito el celular seleccionado
    Given el actor este logeado
    And selecciona el celular
    When lo agrega el carrito
    Then el celular esta en el carrito

  @ESC03 @ComprarCelular
  Scenario Outline: Ordenar el celular
    Given el actor ingresa a la página web de Demon Blaze
    And selecciona el item cart para ordenar
    And selecciona el lugar para ordenar
    When se ingresa name "<name>" country "<country>" city "<city>" credit card "<creditCard>" month "<month>" year "<year>"
    Then se realizo la compra
    And pausa para inspección
    And el actor ingresa a la página web de Demon Blaze
    And el actor se dirige al carrito para verificar que todo esté vacío
    And pausa para inspección

    Examples:
      | name      | country | city     | creditCard | month | year |
      | Alejandro | Peru    | Trujillo | 1231-2312  | 08    | 1999 |

