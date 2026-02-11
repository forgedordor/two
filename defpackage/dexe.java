package defpackage;

import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dexe implements dfhz {
    final /* synthetic */ dexn a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dexe(dexn dexnVar) {
        this.a = dexnVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dfhz
    public final void a(dgyx dgyxVar, long j, String str) {
        dexn dexnVar = this.a;
        ConcurrentHashMap concurrentHashMap = dexnVar.e;
        Long lValueOf = Long.valueOf(j);
        dgzn dgznVar = (dgzn) concurrentHashMap.get(lValueOf);
        if (dgznVar == null) {
            dhja.q("Session %d not found: %s", lValueOf, dgyxVar.c());
        } else {
            dexnVar.k.b(dgznVar, str);
            dexnVar.s(dgyxVar, j, str, dgznVar);
        }
    }
}
