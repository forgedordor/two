package com.google.android.apps.messaging.shared;

import android.content.Intent;
import defpackage.aiix;
import defpackage.aypn;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class NoConfirmationSmsSendService extends aiix {
    public aypn a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public NoConfirmationSmsSendService() {
        setIntentRedelivery(true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.app.IntentService
    protected final void onHandleIntent(Intent intent) {
        this.a.b(null, intent);
    }
}
