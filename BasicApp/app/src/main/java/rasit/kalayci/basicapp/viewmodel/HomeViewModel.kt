package rasit.kalayci.basicapp.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import rasit.kalayci.basicapp.model.UserData
import rasit.kalayci.basicapp.model.UserRepository

class HomeViewModel : ViewModel() {

    val userRepository : UserRepository = UserRepository()

private val _userData = MutableLiveData<UserData>()
    val userData: LiveData<UserData> =_userData
    private val _isLoading = MutableLiveData(false)
    val isLoading: LiveData<Boolean> = _isLoading


    fun getUserData(){
        _isLoading.postValue(true)
        viewModelScope.launch {
            val userResult = userRepository.fetchUserData()
            _userData.postValue(userResult)
            _isLoading.postValue(false)
        }

    }



}
