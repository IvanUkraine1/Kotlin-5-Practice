package com.practice.marketplace

class AddProductAction {
    fun execute(cart: Cart, product: Product) {
        cart.addProduct(product)
    }
}
