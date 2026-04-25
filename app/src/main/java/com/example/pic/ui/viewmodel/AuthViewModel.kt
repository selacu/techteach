package com.example.pic.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.pic.data.database.AppDatabase
import com.example.pic.data.entity.User
import com.example.pic.data.repository.Repository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class AuthUiState(
    val currentUser: User? = null,
    val isLoggedIn: Boolean = false,
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val successMessage: String? = null
)

class AuthViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: Repository
    
    init {
        val database = AppDatabase.getDatabase(application)
        repository = Repository(database.languageDao(), database.articleDao(), database.userDao())
    }
    
    private val _uiState = MutableStateFlow(AuthUiState())
    val uiState: StateFlow<AuthUiState> = _uiState.asStateFlow()
    
    fun login(username: String, password: String) {
        _uiState.value = _uiState.value.copy(
            errorMessage = null,
            successMessage = null
        )
        
        if (username.isBlank()) {
            _uiState.value = _uiState.value.copy(
                errorMessage = "请输入用户名"
            )
            return
        }
        
        if (password.isBlank()) {
            _uiState.value = _uiState.value.copy(
                errorMessage = "请输入密码"
            )
            return
        }
        
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isLoading = true
            )
            
            try {
                val user = repository.login(username, password)
                if (user != null) {
                    _uiState.value = _uiState.value.copy(
                        currentUser = user,
                        isLoggedIn = true,
                        isLoading = false,
                        successMessage = "登录成功"
                    )
                } else {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        errorMessage = "用户名或密码错误"
                    )
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = "登录失败: ${e.message}"
                )
            }
        }
    }
    
    fun register(username: String, password: String, confirmPassword: String, nickname: String? = null) {
        _uiState.value = _uiState.value.copy(
            errorMessage = null,
            successMessage = null
        )
        
        if (username.isBlank()) {
            _uiState.value = _uiState.value.copy(
                errorMessage = "请输入用户名"
            )
            return
        }
        
        if (username.length < 3) {
            _uiState.value = _uiState.value.copy(
                errorMessage = "用户名至少需要3个字符"
            )
            return
        }
        
        if (password.isBlank()) {
            _uiState.value = _uiState.value.copy(
                errorMessage = "请输入密码"
            )
            return
        }
        
        if (password.length < 6) {
            _uiState.value = _uiState.value.copy(
                errorMessage = "密码至少需要6个字符"
            )
            return
        }
        
        if (confirmPassword.isBlank()) {
            _uiState.value = _uiState.value.copy(
                errorMessage = "请确认密码"
            )
            return
        }
        
        if (password != confirmPassword) {
            _uiState.value = _uiState.value.copy(
                errorMessage = "两次输入的密码不一致"
            )
            return
        }
        
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isLoading = true
            )
            
            try {
                val success = repository.register(username, password, nickname)
                if (success) {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        successMessage = "注册成功，请登录"
                    )
                } else {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        errorMessage = "用户名已存在"
                    )
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = "注册失败: ${e.message}"
                )
            }
        }
    }
    
    fun logout() {
        _uiState.value = AuthUiState(
            currentUser = null,
            isLoggedIn = false,
            isLoading = false,
            errorMessage = null,
            successMessage = "已退出登录"
        )
    }
    
    fun clearMessages() {
        _uiState.value = _uiState.value.copy(
            errorMessage = null,
            successMessage = null
        )
    }
    
    fun updateUserInfo(nickname: String? = null, email: String? = null, phone: String? = null) {
        val currentUser = _uiState.value.currentUser ?: return
        
        viewModelScope.launch {
            val updatedUser = currentUser.copy(
                nickname = nickname ?: currentUser.nickname,
                email = email ?: currentUser.email,
                phone = phone ?: currentUser.phone
            )
            
            try {
                repository.updateUser(updatedUser)
                _uiState.value = _uiState.value.copy(
                    currentUser = updatedUser,
                    successMessage = "个人信息更新成功"
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    errorMessage = "更新失败: ${e.message}"
                )
            }
        }
    }
}
