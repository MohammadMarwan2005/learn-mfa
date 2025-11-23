package com.alaishat.mohammad.learnmfa.domain

import com.alaishat.mohammad.learnmfa.domain.DomainErrorModel

/**
 * Created by Mohammad Al-Aishat on Jan/16/2025.
 * Learn MFA Project.
 */
sealed class Resource<out R> {
    data class Success<out T>(val data: T) : Resource<T>()
    data class Error(val error: DomainErrorModel) : Resource<Nothing>()
}
