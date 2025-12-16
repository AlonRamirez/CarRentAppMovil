package com.example.carrentv1.Screens

import org.json.JSONArray
import org.json.JSONObject

fun getGooglePayRequest(totalPrice: String): JSONObject {

    val tokenizationSpec = JSONObject().apply {
        put("type", "PAYMENT_GATEWAY")
        put(
            "parameters",
            JSONObject().apply {
                put("gateway", "example") // TEST
                put("gatewayMerchantId", "exampleMerchantId")
            }
        )
    }

    val allowedCardNetworks = JSONArray(listOf("VISA", "MASTERCARD"))
    val allowedAuthMethods = JSONArray(listOf("PAN_ONLY", "CRYPTOGRAM_3DS"))

    val cardPaymentMethod = JSONObject().apply {
        put("type", "CARD")
        put(
            "parameters",
            JSONObject().apply {
                put("allowedAuthMethods", allowedAuthMethods)
                put("allowedCardNetworks", allowedCardNetworks)
                put("billingAddressRequired", true)
            }
        )
        put("tokenizationSpecification", tokenizationSpec)
    }

    val transactionInfo = JSONObject().apply {
        put("totalPrice", totalPrice)
        put("totalPriceStatus", "FINAL")
        put("currencyCode", "MXN")
    }

    val merchantInfo = JSONObject().apply {
        put("merchantName", "CarRent App")
    }

    return JSONObject().apply {
        put("apiVersion", 2)
        put("apiVersionMinor", 0)
        put("allowedPaymentMethods", JSONArray().put(cardPaymentMethod))
        put("transactionInfo", transactionInfo)
        put("merchantInfo", merchantInfo)
    }
}