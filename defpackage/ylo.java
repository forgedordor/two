package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.MessageId;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class ylo extends fcyz implements fdat {
    int a;
    final /* synthetic */ ylw b;
    final /* synthetic */ ajlt c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ylo(ylw ylwVar, ajlt ajltVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = ylwVar;
        this.c = ajltVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ylo) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x003c, code lost:
    
        if (r4.a(r1, r3) == r0) goto L16;
     */
    /* JADX WARN: Type inference failed for: r4v15, types: [java.lang.Object, vvx] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i != 0) {
            if (i != 1) {
                ((vwg) this.b.g.b()).c(vwd.a);
            }
            return fctx.a;
        }
        ylw ylwVar = this.b;
        fdpl fdplVarB = ylwVar.f.b(this.c);
        this.a = 1;
        obj = fdtc.a(fdplVarB, this);
        if (obj != fcylVar) {
        }
        return fcylVar;
        if (((Boolean) obj).booleanValue()) {
            ylw ylwVar2 = this.b;
            ajlt ajltVar = this.c;
            ?? r4 = ylwVar2.d.get();
            MessageId messageIdB = ajltVar.b();
            this.a = 2;
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new ylo(this.b, this.c, fcxyVar);
    }
}
