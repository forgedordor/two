package defpackage;

import j$.time.Instant;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class avma extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ avmg c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public avma(avmg avmgVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = avmgVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((avma) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0077, code lost:
    
        if (r2.g((j$.time.Instant) r1, false, r4) != r0) goto L19;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Exception {
        Object objF;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        if (i == 0) {
            fctl.b(obj);
            avmg avmgVar = this.c;
            objF = ((cogw) avmgVar.c.b()).f();
            cmfo cmfoVar = (cmfo) avmgVar.d.b();
            this.a = objF;
            this.b = 1;
            obj = cmfoVar.c(this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i == 1) {
            objF = this.a;
            fctl.b(obj);
        } else {
            if (i != 2) {
                fctl.b(obj);
                return fctx.a;
            }
            objF = this.a;
            fctl.b(obj);
            int iIntValue = ((Number) obj).intValue();
            avmg avmgVar2 = this.c;
            avmgVar2.h("Bugle.Contacts.Sync.Work.Incremental.Contacts.Count", iIntValue);
            objF.getClass();
            this.a = null;
            this.b = 3;
        }
        evvp evvpVar = ((avde) obj).h;
        if (evvpVar == null) {
            evvpVar = evvp.a;
        }
        evvpVar.getClass();
        avmg avmgVar3 = this.c;
        Instant instantD = evxd.d(evvpVar);
        this.a = objF;
        this.b = 2;
        obj = avmgVar3.f(instantD, this);
        if (obj != fcylVar) {
            int iIntValue2 = ((Number) obj).intValue();
            avmg avmgVar22 = this.c;
            avmgVar22.h("Bugle.Contacts.Sync.Work.Incremental.Contacts.Count", iIntValue2);
            objF.getClass();
            this.a = null;
            this.b = 3;
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new avma(this.c, fcxyVar);
    }
}
