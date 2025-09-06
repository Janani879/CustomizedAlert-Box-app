package com.example.customisedalertbox

import android.app.Dialog
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.Toast

class MainActivity : AppCompatActivity() {
    lateinit var dialog:Dialog
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)
        dialog=Dialog(this)
        dialog.setContentView(R.layout.customizedlayout)
        dialog.window?.setBackgroundDrawable(getDrawable(R.drawable.backgroundalertbox))
        var click=findViewById<Button>(R.id.ClickMe)
        var feedbac=dialog.findViewById<Button>(R.id.button)
        var good=dialog.findViewById<Button>(R.id.button2)
        good.setOnClickListener {
            dialog.dismiss()
        }
        feedbac.setOnClickListener {
            Toast.makeText(this,"Thank you for the feedback",Toast.LENGTH_SHORT).show()
        }
        click.setOnClickListener {
            dialog.show()
        }

    }
}