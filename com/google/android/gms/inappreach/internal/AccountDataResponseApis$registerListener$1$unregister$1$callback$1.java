package com.google.android.gms.inappreach.internal;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.IStatusCallback;
import defpackage.dcjb;
import defpackage.defr;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class AccountDataResponseApis$registerListener$1$unregister$1$callback$1 extends IStatusCallback.Stub {
    final /* synthetic */ defr<Boolean> $completionSource;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    AccountDataResponseApis$registerListener$1$unregister$1$callback$1(defr<Boolean> defrVar) {
        this.$completionSource = defrVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.gms.common.api.internal.IStatusCallback
    public void onResult(Status status) {
        status.getClass();
        dcjb.b(status, true, this.$completionSource);
    }
}
