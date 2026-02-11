package defpackage;

import android.os.Bundle;

/* compiled from: PG */
/* loaded from: classes.dex */
final class dq extends dx {
    final /* synthetic */ ea a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dq(ea eaVar) {
        this.a = eaVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dx
    public final void a() {
        ea eaVar = this.a;
        eaVar.ad.a();
        lwu.c(eaVar);
        Bundle bundle = eaVar.h;
        eaVar.ad.b(bundle != null ? bundle.getBundle("registryState") : null);
    }
}
