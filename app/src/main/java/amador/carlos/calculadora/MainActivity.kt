package amador.carlos.calculadora

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import org.w3c.dom.Text

class MainActivity : AppCompatActivity() {

    lateinit var campoNumero1: EditText
    lateinit var campoNumero2: EditText
    lateinit var botonRestar: Button
    lateinit var botonSumar: Button
    lateinit var botonMultiplicar: Button
    lateinit var botonDividir: Button
    lateinit var campoRespuesta: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        campoNumero1 = findViewById(R.id.campoNum1)
        campoNumero2 = findViewById(R.id.campoNum2)
        botonSumar = findViewById(R.id.botonSumar)
        botonDividir = findViewById(R.id.botonDividir)
        botonMultiplicar = findViewById(R.id.botonMultiplicar)
        botonRestar = findViewById(R.id.botonRestar)
        campoRespuesta = findViewById(R.id.resultado)

        botonSumar.setOnClickListener {
            if (campoNumero1.text.toString().isEmpty() || campoNumero2.text.toString().isEmpty()){
                Toast.makeText(this, "Uno de los campos esta vacio.", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            var num1 = campoNumero1.text.toString().toDouble()
            var num2 = campoNumero2.text.toString().toDouble()
            var res = num1 + num2
            campoRespuesta.setText("$res")
        }

        botonRestar.setOnClickListener {
            if (campoNumero1.text.toString().isEmpty() || campoNumero2.text.toString().isEmpty()){
                Toast.makeText(this, "Uno de los campos esta vacio.", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            var num1 = campoNumero1.text.toString().toDouble()
            var num2 = campoNumero2.text.toString().toDouble()
            var res = num1 - num2
            campoRespuesta.setText("$res")
        }

        botonMultiplicar.setOnClickListener {
            if (campoNumero1.text.toString().isEmpty() || campoNumero2.text.toString().isEmpty()){
                Toast.makeText(this, "Uno de los campos esta vacio.", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
                var num1 = campoNumero1.text.toString().toDouble()
                var num2 = campoNumero2.text.toString().toDouble()
                var res = num1 * num2
                campoRespuesta.setText("$res")
        }

        botonDividir.setOnClickListener {
            if (campoNumero1.text.toString().isEmpty() || campoNumero2.text.toString().isEmpty()){
                Toast.makeText(this, "Uno de los campos esta vacio.", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            var num1 = campoNumero1.text.toString().toDouble()
            var num2 = campoNumero2.text.toString().toDouble()
            if (num2 == 0.0){
                Toast.makeText(this, "No se puede dividir entre 0.", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            var res = num1 / num2
            campoRespuesta.setText("$res")

        }
    }
}