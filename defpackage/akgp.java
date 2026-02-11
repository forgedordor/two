package defpackage;

import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class akgp extends fcyz implements fdat {
    int a;
    final /* synthetic */ akgw b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public akgp(akgw akgwVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = akgwVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((akgp) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002d, code lost:
    
        if (r4 == r0) goto L17;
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
            return Optional.of(obj);
        }
        akgw akgwVar = this.b;
        this.a = 1;
        obj = akgwVar.e.invoke(this);
        if (obj != fcylVar) {
        }
        return fcylVar;
        awpx awpxVar = (awpx) obj;
        if (awpxVar == null) {
            return Optional.empty();
        }
        akgw akgwVar2 = this.b;
        this.a = 2;
        obj = akgwVar2.d.h(awpxVar, this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new akgp(this.b, fcxyVar);
    }
}
