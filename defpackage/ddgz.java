package defpackage;

import com.google.android.gms.inappreach.internal.IOnAccountMessagesListener;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class ddgz extends IOnAccountMessagesListener.Stub {
    final /* synthetic */ dcib a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ddgz(dcib dcibVar) {
        this.a = dcibVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.gms.inappreach.internal.IOnAccountMessagesListener
    public final void onAccountMessages(byte[] bArr) {
        this.a.b(new ddgy(bArr));
    }
}
