package com.google.android.gms.contactkeys.internal;

import android.app.PendingIntent;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.contactkeys.internal.IContactKeyIntentCallback;
import defpackage.dcjb;
import defpackage.defr;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class InternalContactKeyClient$getScanQrCodeIntent$1$callback$1 extends IContactKeyIntentCallback.Stub {
    final /* synthetic */ defr<PendingIntent> $completionSource;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    InternalContactKeyClient$getScanQrCodeIntent$1$callback$1(defr<PendingIntent> defrVar) {
        this.$completionSource = defrVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.gms.contactkeys.internal.IContactKeyIntentCallback
    public void onResult(Status status, PendingIntent pendingIntent) {
        status.getClass();
        pendingIntent.getClass();
        dcjb.b(status, pendingIntent, this.$completionSource);
    }
}
