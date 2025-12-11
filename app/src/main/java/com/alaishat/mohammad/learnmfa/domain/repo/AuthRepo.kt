package com.alaishat.mohammad.learnmfa.domain.repo

import android.app.Activity
import com.alaishat.mohammad.learnmfa.domain.Resource

/**
 * Created by Mohammad Al-Aishat on Feb/11/2025.
 * Learn MFA Project.
 */
interface AuthRepo {
    suspend fun register(email: String, password: String): Resource<Unit>
    suspend fun login(email: String, password: String): Resource<Unit>
    suspend fun signInWithGoogle(activity: Activity): Resource<Unit>
}