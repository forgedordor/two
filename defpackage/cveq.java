package defpackage;

import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cveq implements ehaw {
    final /* synthetic */ cveu a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cveq(cveu cveuVar) {
        this.a = cveuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ehaw
    public final /* bridge */ /* synthetic */ egyk a() {
        return crxn.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ehaw
    public final ListenableFuture b() {
        cveu cveuVar = this.a;
        return eicj.d(cveuVar.i, new cvep(cveuVar, null));
    }
}
