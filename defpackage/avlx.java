package defpackage;

import j$.time.Instant;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class avlx extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ avmg c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public avlx(avmg avmgVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = avmgVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((avlx) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x004f, code lost:
    
        if (r3.g((j$.time.Instant) r1, true, r5) == r0) goto L14;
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
            Instant instant = Instant.EPOCH;
            instant.getClass();
            this.a = objF;
            this.b = 1;
            obj = avmgVar.f(instant, this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            fctl.b(obj);
            return fctx.a;
        }
        objF = this.a;
        fctl.b(obj);
        int iIntValue = ((Number) obj).intValue();
        avmg avmgVar2 = this.c;
        avmgVar2.h("Bugle.Contacts.Sync.Work.Full.Contacts.Count", iIntValue);
        objF.getClass();
        this.a = null;
        this.b = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new avlx(this.c, fcxyVar);
    }
}
