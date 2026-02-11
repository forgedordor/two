package defpackage;

import android.telephony.SubscriptionManager;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final /* synthetic */ class crnz implements ejxr {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ejxr
    public final Object get() {
        return Integer.valueOf(SubscriptionManager.getDefaultSmsSubscriptionId());
    }
}
