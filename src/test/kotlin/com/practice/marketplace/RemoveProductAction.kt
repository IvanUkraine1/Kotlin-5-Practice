package com.practice.marketplace

class RemoveProductAction {
    fun execute(cart: Cart, product: Product) {
        cart.removeProduct(product)
    }
}
