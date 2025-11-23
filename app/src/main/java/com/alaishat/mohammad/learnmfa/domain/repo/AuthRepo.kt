package com.alaishat.mohammad.learnmfa.domain.repo

import com.alaishat.mohammad.learnmfa.domain.Resource

/**
 * Created by Mohammad Al-Aishat on Feb/11/2025.
 * Learn MFA Project.
 */
interface AuthRepo {
    suspend fun signInWithGoogle(): Resource<Unit>
}