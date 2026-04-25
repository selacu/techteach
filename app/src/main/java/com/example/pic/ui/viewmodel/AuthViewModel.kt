package com.example.pic.ui.viewmodel

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.pic.data.database.AppDatabase
import com.example.pic.data.entity.EnrolledClass
import com.example.pic.data.entity.QuizResult
import com.example.pic.data.entity.User
import com.example.pic.data.repository.Repository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

data class AuthUiState(
    val currentUser: User? = null,
    val isLoggedIn: Boolean = false,
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val successMessage: String? = null,
    val enrolledClassCount: Int = 0,
    val enrolledClasses: List<EnrolledClass> = emptyList(),
    val quizResults: List<QuizResult> = emptyList(),
    val quizResultCount: Int = 0,
    val favoriteCount: Int = 0,
    val favoriteArticleIds: List<Int> = emptyList()
)

class AuthViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: Repository
    private val TAG = "AuthViewModel"
    
    init {
        val database = AppDatabase.getDatabase(application)
        repository = Repository(
            database.languageDao(), 
            database.articleDao(), 
            database.userDao(),
            database.enrolledClassDao(),
            database.quizResultDao(),
            database.favoriteDao()
        )
    }
    
    private val _uiState = MutableStateFlow(AuthUiState())
    val uiState: StateFlow<AuthUiState> = _uiState.asStateFlow()
    
    fun login(username: String, password: String) {
        Log.d(TAG, "login called with username: $username")
        
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                errorMessage = null,
                successMessage = null
            )
            
            try {
                if (username.isBlank()) {
                    _uiState.value = _uiState.value.copy(
                        errorMessage = "请输入用户名"
                    )
                    return@launch
                }
                
                if (password.isBlank()) {
                    _uiState.value = _uiState.value.copy(
                        errorMessage = "请输入密码"
                    )
                    return@launch
                }
                
                _uiState.value = _uiState.value.copy(
                    isLoading = true
                )
                
                val user = withContext(Dispatchers.IO) {
                    repository.login(username, password)
                }
                
                if (user != null) {
                    _uiState.value = _uiState.value.copy(
                        currentUser = user,
                        isLoggedIn = true,
                        isLoading = false,
                        successMessage = "登录成功"
                    )
                    Log.d(TAG, "login successful")
                } else {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        errorMessage = "用户名或密码错误"
                    )
                    Log.d(TAG, "login failed: user not found")
                }
            } catch (e: Exception) {
                Log.e(TAG, "login error: ${e.message}", e)
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = "登录失败: ${e.message}"
                )
            }
        }
    }
    
    fun register(username: String, password: String, confirmPassword: String, nickname: String? = null) {
        Log.d(TAG, "register called with username: $username, nickname: $nickname")
        
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                errorMessage = null,
                successMessage = null
            )
            
            try {
                if (username.isBlank()) {
                    _uiState.value = _uiState.value.copy(
                        errorMessage = "请输入用户名"
                    )
                    return@launch
                }
                
                if (username.length < 3) {
                    _uiState.value = _uiState.value.copy(
                        errorMessage = "用户名至少需要3个字符"
                    )
                    return@launch
                }
                
                if (password.isBlank()) {
                    _uiState.value = _uiState.value.copy(
                        errorMessage = "请输入密码"
                    )
                    return@launch
                }
                
                if (password.length < 6) {
                    _uiState.value = _uiState.value.copy(
                        errorMessage = "密码至少需要6个字符"
                    )
                    return@launch
                }
                
                if (confirmPassword.isBlank()) {
                    _uiState.value = _uiState.value.copy(
                        errorMessage = "请确认密码"
                    )
                    return@launch
                }
                
                if (password != confirmPassword) {
                    _uiState.value = _uiState.value.copy(
                        errorMessage = "两次输入的密码不一致"
                    )
                    return@launch
                }
                
                _uiState.value = _uiState.value.copy(
                    isLoading = true
                )
                
                Log.d(TAG, "Starting registration process...")
                
                val success = withContext(Dispatchers.IO) {
                    repository.register(username, password, nickname)
                }
                
                if (success) {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        successMessage = "注册成功，请登录"
                    )
                    Log.d(TAG, "registration successful")
                } else {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        errorMessage = "用户名已存在"
                    )
                    Log.d(TAG, "registration failed: username already exists")
                }
            } catch (e: Exception) {
                Log.e(TAG, "registration error: ${e.message}", e)
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = "注册失败: ${e.message ?: "未知错误"}"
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
    
    fun loadEnrolledClasses() {
        val currentUser = _uiState.value.currentUser ?: return
        
        viewModelScope.launch {
            repository.getEnrolledClassesByUserId(currentUser.id).collect { classes ->
                _uiState.value = _uiState.value.copy(
                    enrolledClasses = classes
                )
            }
        }
        
        viewModelScope.launch {
            repository.getEnrolledClassCountByUserId(currentUser.id).collect { count ->
                _uiState.value = _uiState.value.copy(
                    enrolledClassCount = count
                )
            }
        }
    }
    
    fun enrollClass(className: String, languageName: String, price: Double, onSuccess: () -> Unit) {
        val currentUser = _uiState.value.currentUser ?: return
        
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(
                isLoading = true,
                errorMessage = null,
                successMessage = null
            )
            
            try {
                val success = withContext(Dispatchers.IO) {
                    repository.enrollClass(currentUser.id, className, languageName, price)
                }
                
                if (success) {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        successMessage = "报名成功！"
                    )
                    onSuccess()
                } else {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        errorMessage = "您已报名过该班级"
                    )
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = "报名失败: ${e.message}"
                )
            }
        }
    }
    
    fun loadQuizResults() {
        val currentUser = _uiState.value.currentUser ?: return
        
        viewModelScope.launch {
            repository.getQuizResultsByUserId(currentUser.id).collect { results ->
                _uiState.value = _uiState.value.copy(
                    quizResults = results
                )
            }
        }
        
        viewModelScope.launch {
            repository.getQuizResultCountByUserId(currentUser.id).collect { count ->
                _uiState.value = _uiState.value.copy(
                    quizResultCount = count
                )
            }
        }
    }
    
    fun saveQuizResult(languageName: String, score: Int, totalQuestions: Int, correctAnswers: Int) {
        val currentUser = _uiState.value.currentUser ?: return
        
        viewModelScope.launch {
            val quizResult = QuizResult(
                userId = currentUser.id,
                languageName = languageName,
                score = score,
                totalQuestions = totalQuestions,
                correctAnswers = correctAnswers
            )
            
            try {
                withContext(Dispatchers.IO) {
                    repository.insertQuizResult(quizResult)
                }
                _uiState.value = _uiState.value.copy(
                    successMessage = "成绩已保存"
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    errorMessage = "保存成绩失败: ${e.message}"
                )
            }
        }
    }
    
    fun loadFavorites() {
        val currentUser = _uiState.value.currentUser ?: return
        
        viewModelScope.launch {
            repository.getFavoriteCountByUserId(currentUser.id).collect { count ->
                _uiState.value = _uiState.value.copy(
                    favoriteCount = count
                )
            }
        }
        
        viewModelScope.launch {
            repository.getFavoriteArticleIdsByUserId(currentUser.id).collect { ids ->
                _uiState.value = _uiState.value.copy(
                    favoriteArticleIds = ids
                )
            }
        }
    }
    
    suspend fun toggleFavorite(articleId: Int): Boolean {
        val currentUser = _uiState.value.currentUser ?: return false
        
        return try {
            withContext(Dispatchers.IO) {
                val result = repository.toggleFavorite(currentUser.id, articleId)
                loadFavorites()
                result
            }
        } catch (e: Exception) {
            Log.e(TAG, "toggleFavorite error: ${e.message}", e)
            false
        }
    }
    
    suspend fun isFavorite(articleId: Int): Boolean {
        val currentUser = _uiState.value.currentUser ?: return false
        
        return try {
            withContext(Dispatchers.IO) {
                repository.isFavorite(currentUser.id, articleId)
            }
        } catch (e: Exception) {
            Log.e(TAG, "isFavorite error: ${e.message}", e)
            false
        }
    }
}
