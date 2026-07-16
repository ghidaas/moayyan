package org.example.moayyan.components.shared.TranslatorService

import java.util.Locale
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.context.MessageSource
import org.springframework.stereotype.Service

@Service
class TranslatorService() {

    @Autowired
    lateinit var messageSource: MessageSource
    fun get(key: String): Pair<String, String> {
        val ar = messageSource.getMessage(key, null, key, Locale.forLanguageTag("ar")) ?: key
        val en = messageSource.getMessage(key, null, key, Locale.ENGLISH) ?: key
        return Pair(ar, en)
    }

    fun get(key: String, vararg args: Any): Pair<String, String> {
        val ar = messageSource.getMessage(key, args, key, Locale.forLanguageTag("ar")) ?: key
        val en = messageSource.getMessage(key, args, key, Locale.ENGLISH) ?: key
        return Pair(ar, en)
    }
}