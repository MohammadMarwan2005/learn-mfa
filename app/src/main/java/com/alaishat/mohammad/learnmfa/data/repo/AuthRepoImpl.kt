package com.alaishat.mohammad.learnmfa.data.repo

import android.app.Activity
import android.content.Context
import androidx.credentials.CredentialManager
import androidx.credentials.CustomCredential
import androidx.credentials.GetCredentialRequest
import androidx.credentials.exceptions.GetCredentialException
import com.alaishat.mohammad.learnmfa.R
import com.alaishat.mohammad.learnmfa.data.api.ErrorHandlerImpl
import com.alaishat.mohammad.learnmfa.domain.DomainErrorModel
import com.alaishat.mohammad.learnmfa.domain.Resource
import com.alaishat.mohammad.learnmfa.domain.repo.AuthRepo
//import com.google.android.libraries.identity.googleid.GetGoogleIdOption
//import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential
//import com.google.android.libraries.identity.googleid.GoogleIdTokenParsingException
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.GoogleAuthProvider
import kotlinx.coroutines.tasks.await

/**
 * Created by Mohammad Al-Aishat on Feb/11/2025.
 * Learn MFA Project.
 */
class AuthRepoImpl(
    private val context: Context,
    private val errorHandler: ErrorHandlerImpl,
) : AuthRepo {

    companion object {
        // Web client ID from google-services.json (client_type 3)
        private const val WEB_CLIENT_ID = "903324607334-e4voqgdbl1okagnq9k663dh808vl3pru.apps.googleusercontent.com"
    }

    override suspend fun signInWithGoogle(activity: Activity): Resource<Unit> {
        return try {
            val credentialManager = CredentialManager.create(context)

            // Configure Google Sign-In option
            val googleIdOption = GetGoogleIdOption.Builder()
                .setFilterByAuthorizedAccounts(false)
                .setServerClientId(WEB_CLIENT_ID)
                .build()

            // Build the credential request
            val request = GetCredentialRequest.Builder()
                .addCredentialOption(googleIdOption)
                .build()

            // Get the credential
            val result = credentialManager.getCredential(
                request = request,
                context = activity
            )

            // Extract Google ID token
            val credential = result.credential
            val googleIdTokenCredential = when (credential) {
                is CustomCredential -> {
                    if (credential.type == GoogleIdTokenCredential.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL) {
                        GoogleIdTokenCredential.createFrom(credential.data)
                    } else {
                        throw Exception("Unexpected credential type")
                    }
                }
                else -> {
                    throw Exception("Unexpected credential type")
                }
            }

            // Authenticate with Firebase
            val idToken = googleIdTokenCredential.idToken
            val firebaseCredential = GoogleAuthProvider.getCredential(idToken, null)
            val authResult = FirebaseAuth.getInstance()
                .signInWithCredential(firebaseCredential)
                .await()

            if (authResult.user != null) {
                Resource.Success(Unit)
            } else {
                Resource.Error(
                    DomainErrorModel(
                        message = "Google Sign-In failed",
                        messageId = R.string.google_sign_in_failed,
                        code = DomainErrorModel.UNKNOWN_ERROR_CODE
                    )
                )
            }
        } catch (e: GetCredentialException) {
            // Handle credential manager exceptions
            when {
                e.message?.contains("USER_CANCELED") == true -> {
                    Resource.Error(
                        DomainErrorModel(
                            message = "Sign-in was cancelled",
                            messageId = R.string.sign_in_cancelled,
                            code = DomainErrorModel.UNKNOWN_ERROR_CODE
                        )
                    )
                }
                else -> {
                    Resource.Error(errorHandler.exceptionToDomainErrorModel(e))
                }
            }
        } catch (e: GoogleIdTokenParsingException) {
            Resource.Error(
                DomainErrorModel(
                    message = "Failed to parse Google ID token",
                    messageId = R.string.google_sign_in_failed,
                    code = DomainErrorModel.UNKNOWN_ERROR_CODE
                )
            )
        } catch (e: Exception) {
            Resource.Error(errorHandler.exceptionToDomainErrorModel(e))
        }
    }
}
