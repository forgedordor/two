package defpackage;

import j$.time.Duration;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class aidb extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ aidc c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aidb(aidc aidcVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = aidcVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((aidb) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0051, code lost:
    
        if (r7.d(r6) == r0) goto L18;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0048  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object obj2;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        if (i == 0) {
            fctl.b(obj);
            aidc aidcVar = this.c;
            Duration durationOfMillis = Duration.ofMillis(aidcVar.a.f().toEpochMilli());
            durationOfMillis.getClass();
            this.a = durationOfMillis;
            this.b = 1;
            Object objC = aidcVar.c(durationOfMillis, this);
            obj2 = durationOfMillis;
            if (objC != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            fctl.b(obj);
            if (i == 2) {
                aidc aidcVar2 = this.c;
                this.b = 3;
            }
            return fctx.a;
        }
        Object obj3 = this.a;
        fctl.b(obj);
        obj2 = obj3;
        aidc aidcVar3 = this.c;
        obj2.getClass();
        this.a = null;
        this.b = 2;
        if (aidcVar3.b((Duration) obj2, this) != fcylVar) {
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new aidb(this.c, fcxyVar);
    }
}
