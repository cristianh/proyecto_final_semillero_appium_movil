# language: es

Característica: Agregar productos

  Antecedentes: Login exitoso app
    Dado que el usuario abre la aplicacion swaglaps
    Cuando ingrese el usuario y password

  @AddProducts
  Escenario: Agregar varios productos al carrito de compras
    Cuando agregue productos al carrito de compras:
      | Sauce Labs Backpack   |
      | Sauce Labs Bike Light |
      | Sauce Labs Bolt T-Shirt |
    Entonces visualizo todos los productos seleccionado en el carrito



  @DeleteProducts
  Escenario: Eliminar un producto del carrito de compras
    Dado que el usuario esta en la pagina de la lista de productos del carrito
    Cuando agregue productos al carrito de compras:
      | Sauce Labs Backpack      |
      | Sauce Labs Bike Light    |
      | Sauce Labs Fleece Jacket |
    Y elimine "Sauce Labs Bike Light" de la lista
    Entonces no se debe visualizar el producto en la lista del carrito