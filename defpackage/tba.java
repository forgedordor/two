package defpackage;

import j$.time.Duration;
import java.util.UUID;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class tba extends fcyz implements fdap {
    int a;
    final /* synthetic */ tbe b;
    final /* synthetic */ dbww c;
    final /* synthetic */ UUID d;
    final /* synthetic */ fcsf e;
    final /* synthetic */ Duration f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tba(tbe tbeVar, dbww dbwwVar, UUID uuid, fcsf fcsfVar, Duration duration, fcxy fcxyVar) {
        super(1, fcxyVar);
        this.b = tbeVar;
        this.c = dbwwVar;
        this.d = uuid;
        this.e = fcsfVar;
        this.f = duration;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x003c, code lost:
    
        if (r1.c(r2, r3, r6, r5) == r0) goto L13;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i != 0) {
            if (i == 1) {
            }
            return fctx.a;
        }
        tbe tbeVar = this.b;
        dbww dbwwVar = this.c;
        UUID uuid = this.d;
        this.a = 1;
        obj = tbeVar.c(dbwwVar, uuid, this);
        if (obj != fcylVar) {
        }
        return fcylVar;
        tbe tbeVar2 = this.b;
        tag tagVar = (tag) obj;
        tbe.g(this.e, tagVar.c);
        tbn tbnVar = (tbn) tbeVar2.h.b();
        Duration duration = this.f;
        duration.getClass();
        UUID uuid2 = this.d;
        this.a = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdap
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return new tba(this.b, this.c, this.d, this.e, this.f, (fcxy) obj).b(fctx.a);
    }
}
