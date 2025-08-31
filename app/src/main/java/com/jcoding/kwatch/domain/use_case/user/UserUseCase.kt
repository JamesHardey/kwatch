package com.jcoding.kwatch.domain.use_case.user

data class UserUseCase(
    val saveUserUseCase: SaveUserUseCase,
    val getUserUseCase: GetUserUseCase,
    val updateUserUseCase: UpdateUserUseCase,
    val addFavoriteUseCase: AddFavoriteUseCase,
    val getFavoriteUseCase: GetFavoriteUseCase,
    val userSignOutUseCase: UserSignOutUseCase,
    val clearUserUseCase: ClearUserUseCase,
)
