package defpackage;

import android.os.Bundle;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class ecbs implements eccr {
    final /* synthetic */ Bundle a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ecbs(Bundle bundle) {
        this.a = bundle;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eccr
    public final void a(ecdj ecdjVar) {
        if (ecdjVar instanceof ecbi) {
            ecbw.H(ecdjVar, this.a);
            ((ecbi) ecdjVar).a();
        }
    }
}
