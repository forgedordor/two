package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dxrf extends fcyz implements fdat {
    int a;
    final /* synthetic */ dxrh b;
    final /* synthetic */ List c;
    final /* synthetic */ String d;
    final /* synthetic */ evfy e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dxrf(dxrh dxrhVar, List list, String str, evfy evfyVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = dxrhVar;
        this.c = list;
        this.d = str;
        this.e = evfyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dxrf) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0038, code lost:
    
        if (r10 == r0) goto L16;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        dxrf dxrfVar;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i != 0) {
            if (i == 1) {
                dxrfVar = this;
            }
            return (dxft) obj;
        }
        dxrh dxrhVar = this.b;
        List list = this.c;
        String str = this.d;
        evfy evfyVar = this.e;
        this.a = 1;
        obj = dxrhVar.g(list, str, evfyVar, false, this);
        dxrfVar = this;
        if (obj != fcylVar) {
        }
        return fcylVar;
        dxft dxftVar = (dxft) obj;
        if (!(dxftVar instanceof dxqm)) {
            return dxftVar;
        }
        dxrh dxrhVar2 = dxrfVar.b;
        List list2 = dxrfVar.c;
        String str2 = dxrfVar.d;
        evfy evfyVar2 = dxrfVar.e;
        dxrfVar.a = 2;
        obj = dxrhVar2.g(list2, str2, evfyVar2, true, dxrfVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new dxrf(this.b, this.c, this.d, this.e, fcxyVar);
    }
}
