package com.stockscanner.utils

import org.junit.Assert.assertEquals
import org.junit.Test

class SmtpConfigTest {

    @Test
    fun `test default SMTP sender credentials and password cleaning`() {
        val defaultEmail = UserSessionManager.DEFAULT_SENDER_EMAIL
        val defaultPassword = UserSessionManager.DEFAULT_SENDER_PASSWORD

        assertEquals("marketflowwwwww@gmail.com", defaultEmail)
        assertEquals("dccmuagjmvorchna", defaultPassword)

        val cleanPassword = defaultPassword.replace(" ", "").trim()
        assertEquals("dccmuagjmvorchna", cleanPassword)
    }

    @Test
    fun `test SmtpConfig default values`() {
        val config = SmtpConfig()
        assertEquals("marketflowwwwww@gmail.com", config.senderEmail)
        assertEquals("dccmuagjmvorchna", config.senderPassword)
        assertEquals("smtp.gmail.com", config.host)
        assertEquals("465", config.port)
    }
}
