package com.example.wellnes_heroe

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdView
import com.google.android.gms.ads.*
import com.google.android.gms.ads.interstitial.InterstitialAd
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback

class MainActivity : AppCompatActivity() {

    // initialize interstitial ads
    private var mInterstitialAd : InterstitialAd? = null


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // INITIALIZE Admob ads
        MobileAds.initialize(this)

        //load the banner Ad
        val adView = findViewById<AdView>(R.id.adview)
        val adRequest = AdRequest.Builder().build()
        adView.loadAd(adRequest)

        val adView1 = findViewById<AdView>(R.id.adview1)
        val adRequest1 = AdRequest.Builder().build()
        adView1.loadAd(adRequest1)

        loadInterstitialAd()


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // viewing the content of healthy recipes
        val healthy_recipes = findViewById<Button>(R.id.healthy_recipes)
        healthy_recipes.setOnClickListener {
            val intent_healthy_recipes = Intent(applicationContext, HealthyRecipes::class.java)
            startActivity(intent_healthy_recipes)

            // display the ad
            showInterstitialAd()
        }

        //view the content of nutrition advice
        val nutrition_advice = findViewById<Button>(R.id.nutrition_advice)
        nutrition_advice.setOnClickListener {
            val intent_nutrition_advice = Intent(applicationContext, NutritionActivity::class.java)
            startActivity(intent_nutrition_advice)
        }

        //view the content of the meditation
        val meditation = findViewById<Button>(R.id.meditation)
        meditation.setOnClickListener {
            val meditation_intent = Intent(applicationContext, MeditationActivity::class.java)
            startActivity(meditation_intent)
        }

        //view content of the weekly goals
        val weekly_goals = findViewById<Button>(R.id.weekly_goals)
        weekly_goals.setOnClickListener {
            val intent_weekly_goals = Intent(applicationContext, WeeklyGoals::class.java)
            startActivity(intent_weekly_goals)
        }




    }

    // function to load the interstitial ad
    fun loadInterstitialAd(){
        val adRequest = AdRequest.Builder().build()
        InterstitialAd.load(
            this,
            "ca-app-pub-3940256099942544/1033173712", // this is the test id
            adRequest,
            object : InterstitialAdLoadCallback() {
                override fun onAdLoaded(ad: InterstitialAd) {
                    mInterstitialAd = ad
                }

                override fun onAdFailedToLoad(error: LoadAdError) {
                    mInterstitialAd = null
                }
            }
        )
    }

    //function to help display the ad
    fun showInterstitialAd() {
        if (mInterstitialAd != null) {
            mInterstitialAd?.show(this)
        }
    }


}