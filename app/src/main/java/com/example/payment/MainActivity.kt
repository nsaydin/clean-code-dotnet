package com.example.payment

import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView

class MainActivity : AppCompatActivity() {

    private lateinit var cardPaymentOption: CardView
    private lateinit var garantiPayOption: CardView
    private lateinit var bkmExpressOption: CardView
    private lateinit var expandedInfo: LinearLayout
    private lateinit var arrowIcon: ImageView
    
    private var isExpanded = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        
        initializeViews()
        setupClickListeners()
    }

    private fun initializeViews() {
        cardPaymentOption = findViewById(R.id.cardPaymentOption)
        garantiPayOption = findViewById(R.id.garantiPayOption)
        bkmExpressOption = findViewById(R.id.bkmExpressOption)
        expandedInfo = findViewById(R.id.expandedInfo)
        
        // Get arrow icon from the info section
        val infoSection = garantiPayOption.findViewById<LinearLayout>(R.id.infoSection)
        arrowIcon = infoSection?.findViewById(R.id.arrowIcon) ?: run {
            // If arrowIcon is not found, we'll handle it in the click listener
            ImageView(this)
        }
    }

    private fun setupClickListeners() {
        // Card Payment Option Click
        cardPaymentOption.setOnClickListener {
            onPaymentOptionSelected("Kart ile ödeme")
        }

        // Garanti Pay Option Click
        garantiPayOption.setOnClickListener {
            onPaymentOptionSelected("GarantiPay ile Ödeme")
        }

        // BKM Express Option Click
        bkmExpressOption.setOnClickListener {
            onPaymentOptionSelected("BKM Express ile Ödeme")
        }

        // More Info Click Listener - Toggle expanded info
        val moreInfoText = garantiPayOption.findViewById<View>(R.id.moreInfoText)
        moreInfoText?.setOnClickListener {
            toggleExpandedInfo()
        }
        
        // Alternative: Add click listener to the entire info section
        setupInfoSectionClickListener()
    }

    private fun setupInfoSectionClickListener() {
        // Find the info section and set up click listener for expanding/collapsing
        garantiPayOption.findViewById<LinearLayout>(R.id.infoSection)?.setOnClickListener {
            toggleExpandedInfo()
        }
    }

    private fun toggleExpandedInfo() {
        if (isExpanded) {
            // Collapse
            expandedInfo.visibility = View.GONE
            arrowIcon.rotation = 0f
            isExpanded = false
        } else {
            // Expand
            expandedInfo.visibility = View.VISIBLE
            arrowIcon.rotation = 180f
            isExpanded = true
        }
    }

    private fun onPaymentOptionSelected(paymentMethod: String) {
        // Handle payment option selection
        Toast.makeText(this, "$paymentMethod seçildi", Toast.LENGTH_SHORT).show()
        
        // Here you would typically navigate to the next screen or start payment process
        when (paymentMethod) {
            "Kart ile ödeme" -> {
                // Navigate to card payment screen
                handleCardPayment()
            }
            "GarantiPay ile Ödeme" -> {
                // Navigate to Garanti Pay
                handleGarantiPay()
            }
            "BKM Express ile Ödeme" -> {
                // Navigate to BKM Express
                handleBkmExpress()
            }
        }
    }

    private fun handleCardPayment() {
        // Implement card payment logic
        Toast.makeText(this, "Kart ödeme sayfasına yönlendiriliyor...", Toast.LENGTH_LONG).show()
        // Example: startActivity(Intent(this, CardPaymentActivity::class.java))
    }

    private fun handleGarantiPay() {
        // Implement Garanti Pay logic
        Toast.makeText(this, "GarantiPay uygulamasına yönlendiriliyor...", Toast.LENGTH_LONG).show()
        // Example: Open Garanti Pay app or web intent
    }

    private fun handleBkmExpress() {
        // Implement BKM Express logic
        Toast.makeText(this, "BKM Express'e yönlendiriliyor...", Toast.LENGTH_LONG).show()
        // Example: Open BKM Express app or web intent
    }
}