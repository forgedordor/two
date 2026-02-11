package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class afqk extends fcyz implements fdat {
    int a;
    final /* synthetic */ afqm b;
    final /* synthetic */ dzub c;
    final /* synthetic */ fhaz d;
    final /* synthetic */ vvw e;
    private /* synthetic */ Object f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public afqk(afqm afqmVar, dzub dzubVar, fhaz fhazVar, vvw vvwVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = afqmVar;
        this.c = dzubVar;
        this.d = fhazVar;
        this.e = vvwVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((afqk) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x008b, code lost:
    
        if (defpackage.fdpy.a(r12, r11) == r0) goto L14;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fdjx fdjxVar;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            fdjxVar = (fdjx) this.f;
            wrd wrdVar = (wrd) this.b.q.b();
            this.f = fdjxVar;
            this.a = 1;
            if (wrdVar.e(this) != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            fctl.b(obj);
            afqm afqmVar = this.b;
            afqmVar.p.f(this.c, afxy.f, null, dzua.SUCCESS);
            ((eksl) afqm.a.e()).q("Done sending message individually.");
            return fctx.a;
        }
        fdjxVar = (fdjx) this.f;
        fctl.b(obj);
        afqm afqmVar2 = this.b;
        List listC = afqmVar2.i.a().c();
        afxx.d((afxx) afqmVar2.o.b(), 10, 0, listC.size(), 2);
        fdpl fdplVarA = ejap.a(new fdtr(new fdui(new afqe(ejap.a(new fdpr(listC), new afqh(afqmVar2, null)), new afqi(null), null))), new afqj(fdjxVar, afqmVar2, this.d, this.e, null));
        this.f = null;
        this.a = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        afqk afqkVar = new afqk(this.b, this.c, this.d, this.e, fcxyVar);
        afqkVar.f = obj;
        return afqkVar;
    }
}
