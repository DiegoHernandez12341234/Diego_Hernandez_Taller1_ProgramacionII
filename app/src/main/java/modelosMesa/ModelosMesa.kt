package modelosMesa

class ItemMenu {
    val nombre: String
    val precio: Int

    constructor(nombre: String, precio: Int) {
        this.nombre = nombre
        this.precio = precio
    }
}

class ItemMesa {
    val itemMenu: ItemMenu
    var cantidad: Int

    constructor(itemMenu: ItemMenu, cantidad: Int) {
        this.itemMenu = itemMenu
        this.cantidad = cantidad
    }

    fun calcularSubtotal(): Int {
        return itemMenu.precio * cantidad
    }
}

class CuentaMesa {
    private val _items: MutableList<ItemMesa> = mutableListOf()
    var aceptaPropina: Boolean = true

    constructor(mesa: Int) // Implementación sólo mencionada, por si el restaurante se expande.

    fun agregarItem(itemMenu: ItemMenu, cantidad: Int) {
        actualizarCantidad(itemMenu, cantidad)
    }
    fun agregarItem(itemMesa: ItemMesa) {
        actualizarCantidad(itemMesa.itemMenu, itemMesa.cantidad)
    }
    fun actualizarCantidad(itemMenu: ItemMenu, cantidad: Int) {
        val itemEncontrado = _items.firstOrNull {
            it.itemMenu == itemMenu
        }

        if(itemEncontrado == null) {
            _items.add(ItemMesa(itemMenu, cantidad))
        } else {
            itemEncontrado.cantidad = cantidad
        }
    }
    fun calcularSubtotal(itemMenu: ItemMenu): Int {
        return _items.firstOrNull {
            it.itemMenu == itemMenu
        }?.calcularSubtotal() ?: 0
    }

    fun calcularTotalSinPropina(): Int {
        return _items.sumOf { it.calcularSubtotal() }
    }
    fun calcularPropina(): Int {
        if(!aceptaPropina) return 0

        return (calcularTotalSinPropina() * 0.1).toInt()
    }
    fun calcularTotalConPropina(): Int {
        return calcularTotalSinPropina() + calcularPropina()
    }
}