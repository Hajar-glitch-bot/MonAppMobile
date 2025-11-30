package com.example.monappmobile.iterator

class ProductCollection(private val products: List<String>) {
    fun createIterator(): ProductIterator {
        return ProductIterator(products)
    }
}