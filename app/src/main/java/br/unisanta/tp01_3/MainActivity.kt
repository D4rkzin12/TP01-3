package br.unisanta.tp01_3

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val btnCalcular = findViewById<Button>(R.id.btn_calcular)
        val edtTensao = findViewById<EditText>(R.id.edt_tensao)
        val edtCorrente = findViewById<EditText>(R.id.edt_corrente)
        val edtResistencia = findViewById<EditText>(R.id.edt_resistencia)
        val txtResultado = findViewById<TextView>(R.id.txt_resultado)

        btnCalcular.setOnClickListener {
            val tensaoTexto = edtTensao.text.toString()
            val correnteTexto = edtCorrente.text.toString()
            val resistenciaTexto = edtResistencia.text.toString()

            val temTensao = tensaoTexto.isNotEmpty()
            val temCorrente = correnteTexto.isNotEmpty()
            val temResistencia = resistenciaTexto.isNotEmpty()


            if (temTensao && temResistencia && !temCorrente) {

                val tensao = tensaoTexto.toDouble()
                val resistencia = resistenciaTexto.toDouble()

                if (resistencia == 0.0) {
                    txtResultado.text = "A resistência não pode ser zero."
                    return@setOnClickListener
                }

                val corrente = tensao / resistencia

                txtResultado.text = "Corrente = %.2f A".format(corrente)
            }


            else if (temTensao && temCorrente && !temResistencia) {

                val tensao = tensaoTexto.toDouble()
                val corrente = correnteTexto.toDouble()

                if (corrente == 0.0) {
                    txtResultado.text = "A corrente não pode ser zero."
                    return@setOnClickListener
                }

                val resistencia = tensao / corrente

                txtResultado.text = "Resistência = %.2f Ω".format(resistencia)
            }


            else if (temResistencia && temCorrente && !temTensao) {

                val resistencia = resistenciaTexto.toDouble()
                val corrente = correnteTexto.toDouble()

                val tensao = resistencia * corrente

                txtResultado.text = "Tensão = %.2f V".format(tensao)
            }


            else if (!temTensao && !temCorrente && !temResistencia) {

                txtResultado.text = "Informe dois valores."
            }


            else if (temTensao && temCorrente && temResistencia) {

                txtResultado.text = "Informe somente dois valores."
            }


            else {

                txtResultado.text = "Informe mais um valor."
        }
    }
}
}