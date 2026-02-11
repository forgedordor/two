package defpackage;

import com.google.android.gms.phenotype.internal.IFlagUpdateListener;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class ddzl extends IFlagUpdateListener.Stub {
    final /* synthetic */ dcib a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ddzl(dcib dcibVar) {
        this.a = dcibVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.gms.phenotype.internal.IFlagUpdateListener
    public final void onFlagUpdate(byte[] bArr) {
        this.a.b(new ddzk(bArr));
    }
}
