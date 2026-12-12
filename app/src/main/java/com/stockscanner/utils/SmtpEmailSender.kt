package com.stockscanner.utils

import android.util.Log
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.util.Properties
import javax.inject.Inject
import javax.inject.Singleton
import javax.mail.Authenticator
import javax.mail.Message
import javax.mail.PasswordAuthentication
import javax.mail.Session
import javax.mail.Transport
import javax.mail.internet.InternetAddress
import javax.mail.internet.MimeMessage

sealed class SmtpResult {
    data object Success : SmtpResult()
    data class Error(val message: String) : SmtpResult()
}

@Singleton
class SmtpEmailSender @Inject constructor() {

    suspend fun sendOtpEmail(
        recipientEmail: String,
        otpCode: String,
        config: SmtpConfig
    ): SmtpResult = withContext(Dispatchers.IO) {
        val cleanEmail = config.senderEmail.trim()
        val cleanPassword = config.senderPassword.replace(" ", "").trim()

        if (cleanEmail.isBlank() || cleanPassword.isBlank()) {
            return@withContext SmtpResult.Error("SMTP Sender Email or App Password is missing.")
        }

        // Try primary send
        var result = attemptSend(cleanEmail, cleanPassword, recipientEmail, otpCode, config.host, config.port)

        // Fallback retry if primary attempt failed for Gmail
        if (result is SmtpResult.Error && config.host == "smtp.gmail.com") {
            val fallbackPort = if (config.port == "465") "587" else "465"
            Log.w("SmtpEmailSender", "Primary SMTP send on port ${config.port} failed. Retrying on fallback port $fallbackPort...")
            val fallbackResult = attemptSend(cleanEmail, cleanPassword, recipientEmail, otpCode, config.host, fallbackPort)
            if (fallbackResult is SmtpResult.Success) {
                result = fallbackResult
            }
        }

        result
    }

    private fun attemptSend(
        senderEmail: String,
        senderPassword: String,
        recipientEmail: String,
        otpCode: String,
        host: String,
        port: String
    ): SmtpResult {
        return try {
            val props = Properties().apply {
                put("mail.smtp.host", host)
                put("mail.smtp.port", port)
                put("mail.smtp.auth", "true")
                put("mail.smtp.connectiontimeout", "15000")
                put("mail.smtp.timeout", "15000")
                put("mail.smtp.writetimeout", "15000")
                put("mail.smtp.ssl.trust", host)

                if (port == "465") {
                    put("mail.smtp.ssl.enable", "true")
                    put("mail.smtp.socketFactory.port", "465")
                    put("mail.smtp.socketFactory.class", "javax.net.ssl.SSLSocketFactory")
                    put("mail.smtp.socketFactory.fallback", "false")
                } else {
                    put("mail.smtp.starttls.enable", "true")
                    put("mail.smtp.starttls.required", "true")
                    put("mail.smtp.ssl.protocols", "TLSv1.2 TLSv1.3")
                }
            }

            val session = Session.getInstance(props, object : Authenticator() {
                override fun getPasswordAuthentication(): PasswordAuthentication {
                    return PasswordAuthentication(senderEmail, senderPassword)
                }
            })

            val message = MimeMessage(session).apply {
                setFrom(InternetAddress(senderEmail, "flow"))
                addRecipient(Message.RecipientType.TO, InternetAddress(recipientEmail.trim()))
                subject = "Your Verification Code: $otpCode"
                setText(
                    """
                    Hello,

                    Your verification code for flow account creation is:

                    $otpCode

                    Please enter this code in the app to complete your registration.

                    Thank you!
                    """.trimIndent()
                )
            }

            Transport.send(message)
            Log.d("SmtpEmailSender", "Successfully sent OTP email to $recipientEmail via port $port")
            SmtpResult.Success
        } catch (e: Exception) {
            Log.e("SmtpEmailSender", "Failed to send email via port $port: ${e.message}", e)
            SmtpResult.Error(e.localizedMessage ?: "Failed to send email via SMTP (port $port).")
        }
    }
}
