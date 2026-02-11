package com.google.android.gms.contactkeys.internal;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.contactkeys.internal.IContactKeyStatusCallback;
import defpackage.dcjb;
import defpackage.defr;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class InternalContactKeyClient$updateE2eeContactKeyRemoteVerificationStateForPackage$1$callback$1 extends IContactKeyStatusCallback.Stub {
    final /* synthetic */ defr<Void> $completionSource;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    InternalContactKeyClient$updateE2eeContactKeyRemoteVerificationStateForPackage$1$callback$1(defr<Void> defrVar) {
        this.$completionSource = defrVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.gms.contactkeys.internal.IContactKeyStatusCallback
    public void onResult(Status status) {
        status.getClass();
        dcjb.a(status, this.$completionSource);
    }
}
