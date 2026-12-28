package com.dhupkholastrikers.fundmanagement;

import android.os.CancellationSignal;

import androidx.credentials.Credential;
import androidx.credentials.CredentialManager;
import androidx.credentials.CredentialManagerCallback;
import androidx.credentials.CustomCredential;
import androidx.credentials.GetCredentialRequest;
import androidx.credentials.GetCredentialResponse;
import androidx.credentials.exceptions.GetCredentialException;
import androidx.core.content.ContextCompat;

import com.getcapacitor.Plugin;
import com.getcapacitor.PluginCall;
import com.getcapacitor.PluginMethod;
import com.getcapacitor.JSObject;
import com.getcapacitor.annotation.CapacitorPlugin;

import com.google.android.libraries.identity.googleid.GetGoogleIdOption;
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential;

import java.util.concurrent.Executor;

@CapacitorPlugin(name = "GoogleCredential")
public class GoogleCredentialPlugin extends Plugin {

    @PluginMethod
    public void signIn(PluginCall call) {
        try {
            GetGoogleIdOption googleIdOption =
                new GetGoogleIdOption.Builder()
                    .setServerClientId(
                        getContext().getString(R.string.default_web_client_id)
                    )
                    .setFilterByAuthorizedAccounts(false)
                    .setAutoSelectEnabled(false)
                    .build();

            GetCredentialRequest request =
                new GetCredentialRequest.Builder()
                    .addCredentialOption(googleIdOption)
                    .build();

            CredentialManager credentialManager =
                CredentialManager.create(getContext());

            Executor executor =
                ContextCompat.getMainExecutor(getContext());

            credentialManager.getCredentialAsync(
                getActivity(),
                request,
                new CancellationSignal(),
                executor,
                new CredentialManagerCallback<GetCredentialResponse, GetCredentialException>() {
                    @Override
                    public void onResult(GetCredentialResponse result) {
                        try {
                            Credential credential = result.getCredential();

                            if (credential instanceof CustomCredential
                                && credential.getType().equals(
                                    GoogleIdTokenCredential.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL
                                )) {

                                GoogleIdTokenCredential googleCredential =
                                    GoogleIdTokenCredential.createFrom(
                                        ((CustomCredential) credential).getData()
                                    );

                                JSObject response = new JSObject();
                                response.put("idToken", googleCredential.getIdToken());
                                call.resolve(response);

                            } else {
                                call.reject("Google ID Token পাওয়া যায়নি।");
                            }

                        } catch (Exception e) {
                            call.reject("Google credential পড়তে সমস্যা: " + e.getMessage());
                        }
                    }

                    @Override
                    public void onError(GetCredentialException e) {
                        call.reject("Google Sign-in ব্যর্থ: " + e.getMessage());
                    }
                }
            );

        } catch (Exception e) {
            call.reject("Google Sign-in শুরু করা যায়নি: " + e.getMessage());
        }
    }
}
