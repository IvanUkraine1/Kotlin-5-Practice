package com.practice.marketplace

class Cart {

    val products = mutableListOf<Product>()

    fun addProduct(product: Product) {
        products.add(product)
    }

    fun removeProduct(product: Product) {
        products.remove(product)
    }

    fun totalPrice(): Double {
        return products.sumOf { it.price }
    }

    operator fun plus(product: Product): Cart {
        addProduct(product)
        return this
    }

    operator fun minus(product: Product): Cart {
        removeProduct(product)
        return this
    }
}
