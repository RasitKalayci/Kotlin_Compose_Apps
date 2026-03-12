package rasit.kalayci.calculator.ui.theme

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import org.mozilla.javascript.Context
import org.mozilla.javascript.Scriptable

class CalculatorViewModel : ViewModel() {
    private val _equationText = MutableLiveData("")
    val equationText: LiveData<String> = _equationText

    private val _resultText = MutableLiveData("")
    val resultText: LiveData<String> = _resultText




    fun onButtonPress(btn: String){
        _equationText.value?.let{
            if (btn == "AC"){
                _equationText.value = ""
                _resultText.value = ""
                return
            }
            if (btn == "C"){
                if (it.isNotEmpty()){
                    _equationText.value = it.substring(0,it.length-1)}
                return
            }
            if (btn == "="){
                _equationText.value = _resultText.value
                return
            }
            _equationText.value = it + btn

            try {
                _resultText.value = calculatorResult(_equationText.value!!)
            }catch (e: Exception){
                _resultText.value = ""


            }

        }

    }

    fun calculatorResult(equation: String): String{
        val context : Context = Context.enter()
        context.optimizationLevel= -1
        val scriptable : Scriptable = context.initStandardObjects()
        var finalresult =context.evaluateString(scriptable,equation,"Javascript",1,null).toString()
            if (finalresult.endsWith(".0")){
                return finalresult.replace(".0","")
            }
return finalresult



    }
}