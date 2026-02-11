package defpackage;

import j$.time.Instant;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class xsb implements akcy {
    final /* synthetic */ xsi a;
    final /* synthetic */ xsc b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public xsb(xsi xsiVar, xsc xscVar) {
        this.a = xsiVar;
        this.b = xscVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.akcy
    public final Instant a() {
        Instant instantF = this.b.d.f();
        instantF.getClass();
        return instantF;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.akcy
    public final Integer b() {
        xsi xsiVar = this.a;
        if (xsiVar != null) {
            return Integer.valueOf(xsiVar.a);
        }
        return null;
    }
}
