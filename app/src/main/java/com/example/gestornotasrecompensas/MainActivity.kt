package com.example.gestornotasrecompensas

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    lateinit var  miimagen: ImageView
    lateinit var  titulonotas : EditText
    lateinit var  nota: EditText
    lateinit var  Guardar: Button

     var Diccionario: MutableMap<String, String> = mutableMapOf()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        miimagen=findViewById(R.id.imageView)
        titulonotas=findViewById(R.id.editTextTextTituloNota)
        nota=findViewById(R.id.editTextText2)
        Guardar=findViewById(R.id.button)

        val pref = getSharedPreferences("SesionUsuario", MODE_PRIVATE)
        pref.edit().putInt("TituloNotas", 100).apply()


        Guardar.setOnClickListener {
            var titulo=titulonotas.toString()
            val escribirnotas=nota.toString();

            if(titulo.isEmpty() && escribirnotas.isEmpty() ){
                GuardarNotas(titulo,escribirnotas)

                // pasar a la otra intent


                val intent = Intent(this, ResultMainActivity::class.java)
                intent.putExtra("titulo", titulo)
                startActivity(intent)



            }

        }

    }
    fun GuardarNotas(titulo : String , nota : String){
        if(titulo.isEmpty()&& nota.isEmpty()){
            Diccionario.put(titulo,nota)

        }

    }
}