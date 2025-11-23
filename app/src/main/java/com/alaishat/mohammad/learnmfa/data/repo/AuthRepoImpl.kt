package com.alaishat.mohammad.learnmfa.data.repo

import com.alaishat.mohammad.learnmfa.domain.repo.AuthRepo
import com.alaishat.mohammad.learnmfa.domain.Resource

/**
 * Created by Mohammad Al-Aishat on Feb/11/2025.
 * Learn MFA Project.
 */
class AuthRepoImpl: AuthRepo {
    override suspend fun signInWithGoogle(): Resource<Unit> {
        // TODO: Implement Google Sign-In
        return Resource.Success(Unit)
    }
}
