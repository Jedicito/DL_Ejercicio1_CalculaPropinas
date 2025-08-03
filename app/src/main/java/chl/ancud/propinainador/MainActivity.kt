package chl.ancud.propinainador

import android.os.Bundle
import android.widget.RatingBar
import androidx.activity.ComponentActivity
import chl.ancud.propinainador.databinding.ActivityMainBinding
import chl.ancud.propinainador.utils.CalculadoraUtils.calcularPropina
import chl.ancud.propinainador.utils.CalculadoraUtils.limpiarCampos

class MainActivity : ComponentActivity() {

    private lateinit var mainBinding: ActivityMainBinding


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        var montoPropina: Double

        mainBinding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(mainBinding.root)

        var ratingActual: Float = mainBinding.rbPropina.rating

        mainBinding.rbPropina.onRatingBarChangeListener =
            RatingBar.OnRatingBarChangeListener{
                ratingBar, rating, fromUser ->
                if (fromUser) {
                    if (rating == 1.0f && ratingActual == 1.0f) {
                        ratingBar.rating = 0.0f
                        ratingActual = 0.0f
                        mainBinding.tvPorcentajePropina.text = "0%"
                    }
                    else {
                        ratingActual = rating
                        mainBinding.tvPorcentajePropina.text = when (rating) {
                            1f -> "10%"
                            2f -> "15%"
                            3f -> "20%"
                            4f -> "25%"
                            5f -> "30%"
                            else -> "0%"
                        }
                    }
                }
            }

        mainBinding.btCalcular.setOnClickListener {
            montoPropina = calcularPropina(mainBinding)
            mainBinding.tvTotal.text = montoPropina.toString()
        }

        mainBinding.btLimpiar.setOnClickListener {
            limpiarCampos(mainBinding)
        }

    }
}
