package chl.ancud.propinainador.utils

import chl.ancud.propinainador.databinding.ActivityMainBinding

object CalculadoraUtils {

    fun calcularPropina(mainBinding: ActivityMainBinding): Double {
        if (mainBinding.etSubTotalNumero.text.isNullOrEmpty()) {
            return 0.0
        }
        else {
            var subTotal: Double = mainBinding.etSubTotalNumero.text.toString().toDouble()
            var ratingPropina: Float = mainBinding.rbPropina.rating
            var montoPropina: Double = when (ratingPropina) {
                1f -> subTotal * (10.0 / 100)
                2f -> subTotal * (15.0 / 100)
                3f -> subTotal * (20.0 / 100)
                4f -> subTotal * (25.0 / 100)
                5f -> subTotal * (30.0 / 100)
                else -> 0.0
            }
            var switchPersonalizado: Boolean = mainBinding.swPersonalizado.isChecked
            if (switchPersonalizado) montoPropina =
                mainBinding.etPropinaPersonalizadaNumero.text.toString().toDouble()

            return subTotal + montoPropina
        }
    }

    fun limpiarCampos(mainBinding: ActivityMainBinding) {
        mainBinding.etSubTotalNumero.text.clear()
        mainBinding.rbPropina.rating = 0.0f
        mainBinding.tvPorcentajePropina.text = "0%"
        mainBinding.swPersonalizado.isChecked = false
        mainBinding.etPropinaPersonalizadaNumero.text.clear()
    }

}
