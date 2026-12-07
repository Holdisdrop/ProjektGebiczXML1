package com.example.projekt2

import android.R
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.GridLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.util.Collections
import java.util.Random

class MainActivity : AppCompatActivity() {
    var liczbaKostek: EditText? = null
    var losuj: Button? = null
    var rosnaco: Button? = null
    var malejaco: Button? = null
    var wyniki: TextView? = null
    var grid: GridLayout? = null
    var kostki: ArrayList<Int?> = ArrayList<Int?>()
    protected override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        liczbaKostek = findViewById(R.id.editTextLiczbaKostek)
        losuj = findViewById(R.id.buttonLosuj)
        rosnaco = findViewById(R.id.buttonRosnaco)
        malejaco = findViewById(R.id.buttonMalejaco)
        wyniki = findViewById(R.id.textViewWyniki)
        grid = findViewById(R.id.gridKostki)

        losuj!!.setOnClickListener(View.OnClickListener { v: View? ->
            kostki.clear()
            grid!!.removeAllViews()
            val ile = liczbaKostek!!.getText().toString().toInt()
            val r = Random()

            for (i in 0..<ile) {
                val liczba = r.nextInt(6) + 1
                kostki.add(liczba)
            }
            pokazWyniki()
        })

        rosnaco!!.setOnClickListener(View.OnClickListener { v: View? ->
            Collections.sort<Int?>(kostki)
            pokazWyniki()
        })

        malejaco!!.setOnClickListener(View.OnClickListener { v: View? ->
            Collections.sort<Int?>(kostki, Collections.reverseOrder<Int?>())
            pokazWyniki()
        })
    }

    fun pokazWyniki() {
        grid!!.removeAllViews()
        grid!!.setColumnCount(kostki.size)
        var tekst = ""

        for (i in kostki.indices) {
            val liczba: Int = kostki.get(i)!!
            val kostka = TextView(this)
            kostka.setText(liczba.toString())
            kostka.setTextSize(40f)
            kostka.setGravity(Gravity.CENTER)
            grid!!.addView(kostka)
            tekst += liczba.toString() + " "
        }
        wyniki!!.setText(tekst)
    }
}
