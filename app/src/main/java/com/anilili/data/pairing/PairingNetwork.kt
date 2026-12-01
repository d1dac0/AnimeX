package com.anilili.data.pairing

import android.net.nsd.NsdManager
import java.net.Inet4Address
import java.net.NetworkInterface

/**
 * Every address this device could be reached on, with the interface that owns it.
 *
 * A list rather than a single answer on purpose: a television with Ethernet *and* Wi-Fi up has two,
 * and printing only the first is how you end up telling someone to type an address that their phone
 * cannot route to.
 */
internal fun localPairingAddresses(): List<Pair<String, String>> = runCatching {
    NetworkInterface.getNetworkInterfaces()
        .asSequence()
        .filter { runCatching { it.isUp && !it.isLoopback }.getOrDefault(false) }
        .flatMap { iface ->
            iface.inetAddresses.asSequence()
                .filter { it is Inet4Address && it.isSiteLocalAddress }
                .map { iface.name to it.hostAddress.orEmpty() }
        }
        .filter { it.second.isNotBlank() }
        .toList()
}.getOrDefault(emptyList())

/** The first address, for the headline instruction. */
internal fun localPairingAddress(): String? = localPairingAddresses().firstOrNull()?.second

/**
 * NsdManager reports failures as bare ints. Naming them is the difference between a viewer's photo
 * being useful and being a screenshot of the number 3.
 */
internal fun nsdErrorName(errorCode: Int): String = when (errorCode) {
    NsdManager.FAILURE_INTERNAL_ERROR -> "INTERNAL_ERROR"
    NsdManager.FAILURE_ALREADY_ACTIVE -> "ALREADY_ACTIVE"
    NsdManager.FAILURE_MAX_LIMIT -> "MAX_LIMIT"
    else -> "code $errorCode"
}
