package com.example.lapauapp

object OrderCalculator {

    const val DELIVERY_FEE_PERCENT  = 0.10
    const val DONATION_PERCENT      = 0.05
    const val SERVICE_FEE_PERCENT   = 0.06
    const val SST_PERCENT           = 0.08
    const val FREE_DELIVERY_MINIMUM = 30.0
    const val ITEMS_PER_MEAL        = 3     // ← every 3 items = 1 meal funded

    fun calculate(cartItems: List<CartItem>): OrderSummary {

        val subtotal = cartItems.sumOf { it.totalPrice }

        val isFreeDelivery = subtotal >= FREE_DELIVERY_MINIMUM
        val deliveryFee    = if (isFreeDelivery) 0.0
        else subtotal * DELIVERY_FEE_PERCENT

        val donationAmount = subtotal * DONATION_PERCENT
        val serviceFee     = subtotal * SERVICE_FEE_PERCENT
        val sstAmount      = (subtotal + serviceFee) * SST_PERCENT
        val totalAmount    = subtotal + deliveryFee + serviceFee + sstAmount

        // ── Total quantity of all items ───────────────────────
        val totalQuantity  = cartItems.sumOf { it.quantity }

        // ── Every 3 items = 1 meal funded ─────────────────────
        val mealsFromOrder = totalQuantity / ITEMS_PER_MEAL

        return OrderSummary(
            subtotal       = subtotal,
            deliveryFee    = deliveryFee,
            serviceFee     = serviceFee,
            donationAmount = donationAmount,
            sstAmount      = sstAmount,
            totalAmount    = totalAmount,
            isFreeDelivery = isFreeDelivery,
            mealsFromOrder = mealsFromOrder
        )
    }
}