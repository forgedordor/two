package defpackage;

import android.telephony.TelephonyManager;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class crpc extends crnh {
    private final TelephonyManager a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public crpc(crpb crpbVar, crot crotVar, int i) {
        super(crpbVar.a(i));
        this.a = crotVar.a(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.crnh, defpackage.crou
    public final int b() {
        return this.a.getSimCarrierId();
    }
}
