# language: es

  Característica: Inicio sesion app swaglans

    @LoginSuccess
    Escenario: Login exitoso app
      Dado que el usuario abre la aplicacion swaglaps
      Cuando ingrese el usuario y password
      Entonces visualizo el titulo en el home

