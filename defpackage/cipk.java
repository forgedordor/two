package defpackage;

import java.util.concurrent.TimeUnit;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cipk implements eyif {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static ehwk a(fcsu fcsuVar) {
        fcsuVar.getClass();
        ehwk ehwkVar = ehwk.a;
        ehwa ehwaVar = new ehwa();
        ehwaVar.c(3L, TimeUnit.HOURS);
        ehwc ehwcVar = new ehwc();
        ehwcVar.a = ehwe.ON_NETWORK_CONNECTED;
        ehwaVar.b(ehwcVar.a());
        return ehwj.a(ehwaVar.a(), fcsuVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcsu
    public final /* bridge */ /* synthetic */ Object b() {
        throw null;
    }
}
