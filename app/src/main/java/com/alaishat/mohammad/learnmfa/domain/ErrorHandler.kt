package com.alaishat.mohammad.learnmfa.domain
/**
 * Created by Mohammad Al-Aishat on Feb/11/2025.
 * Learn MFA Project.
 */
interface ErrorHandler {
    fun exceptionToDomainErrorModel(
        exception: Throwable,
        alternativeDomainErrorModel: DomainErrorModel? = null,
    ): DomainErrorModel
}
