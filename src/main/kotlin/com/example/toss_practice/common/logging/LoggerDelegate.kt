package com.example.toss_practice.common.logging

import io.github.oshai.kotlinlogging.KLogger
import io.github.oshai.kotlinlogging.KotlinLogging
import kotlin.properties.ReadOnlyProperty
import kotlin.reflect.KProperty

fun logger(): ReadOnlyProperty<Any, KLogger> = LoggerDelegate()

private class LoggerDelegate : ReadOnlyProperty<Any, KLogger> {
    override fun getValue(thisRef: Any, property: KProperty<*>): KLogger =
        KotlinLogging.logger(thisRef.javaClass.name)
}