package defpackage;

import j$.time.Instant;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class ajvg implements akcy {
    final /* synthetic */ cidt a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ajvg(cidt cidtVar) {
        this.a = cidtVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.akcy
    public final Instant a() {
        evvp evvpVar = this.a.d;
        if (evvpVar == null) {
            evvpVar = evvp.a;
        }
        return evwz.d(evvpVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.akcy
    public final Integer b() {
        cidt cidtVar = this.a;
        if ((cidtVar.b & 1) != 0) {
            return Integer.valueOf(cidtVar.c);
        }
        return null;
    }
}
