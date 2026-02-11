package defpackage;

import com.google.android.gms.wearable.internal.SendMessageResponse;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class detv extends deto {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public detv(dcgq dcgqVar) {
        super(dcgqVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.gms.wearable.internal.AbstractWearableCallbacks, com.google.android.gms.wearable.internal.IWearableCallbacks
    public final void onSendMessage(SendMessageResponse sendMessageResponse) {
        a(new desr(detm.a(sendMessageResponse.a), sendMessageResponse.b));
    }
}
