package com.google.android.gms.auth.api.credentials.internal;

import com.google.android.gms.auth.api.credentials.Credential;
import com.google.android.gms.auth.api.credentials.internal.ICredentialsCallbacks;
import com.google.android.gms.common.api.Status;

/* compiled from: PG */
/* loaded from: classes3.dex */
public class AbstractCredentialsCallbacks extends ICredentialsCallbacks.Stub {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.gms.auth.api.credentials.internal.ICredentialsCallbacks
    public void onCredentialResult(Status status, Credential credential) {
        throw new UnsupportedOperationException();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.gms.auth.api.credentials.internal.ICredentialsCallbacks
    public void onStatusResult(Status status) {
        throw new UnsupportedOperationException();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.gms.auth.api.credentials.internal.ICredentialsCallbacks
    public void onStringResult(Status status, String str) {
        throw new UnsupportedOperationException();
    }
}
