package defpackage;

import java.util.concurrent.TimeUnit;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class egjd implements eyif {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static ehwk a(fcsu fcsuVar) {
        ehwk ehwkVar = ehwk.a;
        ehwa ehwaVar = new ehwa();
        ehwaVar.c(3L, TimeUnit.DAYS);
        ehwc ehwcVar = new ehwc();
        ehwcVar.a = ehwe.ON_CHARGER;
        ehwcVar.b(4L, TimeUnit.DAYS);
        ehwaVar.b(ehwcVar.a());
        return ehwj.a(ehwaVar.a(), fcsuVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcsu
    public final /* bridge */ /* synthetic */ Object b() {
        throw null;
    }
}
