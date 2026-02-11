package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class dus extends fcyz implements fdat {
    Object a;
    int b;
    /* synthetic */ Object c;
    final /* synthetic */ fdci d;
    final /* synthetic */ duu e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dus(fdci fdciVar, duu duuVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.d = fdciVar;
        this.e = duuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dus) c((fdap) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0036 -> B:22:0x004a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0043 -> B:20:0x0045). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fdap fdapVar;
        Object obj2;
        fcyl fcylVar = fcyl.a;
        if (this.b == 0) {
            fctl.b(obj);
            fdapVar = (fdap) this.c;
            fdci fdciVar = this.d;
            obj2 = fdciVar.a;
            if (obj2 instanceof dth) {
            }
            return fctx.a;
        }
        Object obj3 = this.a;
        fdapVar = (fdap) this.c;
        fctl.b(obj);
        Object obj4 = obj3;
        dti dtiVar = (dti) obj;
        Object obj5 = obj4;
        ((fdci) obj5).a = dtiVar;
        fdci fdciVar2 = this.d;
        obj2 = fdciVar2.a;
        if (!(obj2 instanceof dth) || (obj2 instanceof dte)) {
            return fctx.a;
        }
        dtiVar = null;
        dtf dtfVar = obj2 instanceof dtf ? (dtf) obj2 : null;
        if (dtfVar != null) {
            fdapVar.invoke(dtfVar);
        }
        fdoa fdoaVar = this.e.h;
        obj5 = fdciVar2;
        if (fdoaVar != null) {
            this.c = fdapVar;
            this.a = fdciVar2;
            this.b = 1;
            obj = fdoaVar.i(this);
            obj4 = fdciVar2;
            if (obj == fcylVar) {
                return fcylVar;
            }
            dti dtiVar2 = (dti) obj;
            Object obj52 = obj4;
        }
        ((fdci) obj52).a = dtiVar2;
        fdci fdciVar22 = this.d;
        obj2 = fdciVar22.a;
        if (obj2 instanceof dth) {
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        dus dusVar = new dus(this.d, this.e, fcxyVar);
        dusVar.c = obj;
        return dusVar;
    }
}
