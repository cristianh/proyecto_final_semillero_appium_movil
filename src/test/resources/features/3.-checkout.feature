# language: es

Característica: Realizar checkout a los productos seleccionados

  Antecedentes: Login exitoso app
    Dado que el usuario abre la aplicacion swaglaps
    Cuando ingrese el usuario y password

  @CheckOutProducts
  Escenario: Checkout pago productos
    Cuando agregue productos al carrito de compras:
      | Sauce Labs Backpack   |
      | Sauce Labs Bike Light |
      | Sauce Labs Bolt T-Shirt |
    Cuando ingrese a la pagina de checkout
    Y ingrese la información personal
    Y valide los productos seleccionados
    Entonces se debe visializar el mensaje "Your order has been dispatched, and will arrive just as fast as the pony can get there!" la pantalla de confirmación del pedido