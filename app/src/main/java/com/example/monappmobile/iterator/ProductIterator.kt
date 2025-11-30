package com.example.monappmobile.iterator

class ProductIterator(private val items: List<String>) {
    private var index = 0

    fun hasNext(): Boolean = index < items.size

    fun next(): String {
        return if (hasNext()) items[index++] else ""
    }
}