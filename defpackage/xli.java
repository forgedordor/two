package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class xli extends fcyz implements fdax {
    /* synthetic */ Object a;
    /* synthetic */ Object b;
    /* synthetic */ Object c;
    /* synthetic */ Object d;
    /* synthetic */ Object e;
    final /* synthetic */ xlm f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xli(xlm xlmVar, fcxy fcxyVar) {
        super(6, fcxyVar);
        this.f = xlmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdax
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        xli xliVar = new xli(this.f, (fcxy) obj6);
        xliVar.a = (dipg) obj;
        xliVar.b = (Integer) obj2;
        xliVar.c = (cljh) obj3;
        xliVar.d = (aoer) obj4;
        xliVar.e = (aoff) obj5;
        return xliVar.b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0018  */
    /* JADX WARN: Type inference failed for: r2v0, types: [aoer, java.lang.Object] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        boolean z;
        fctl.b(obj);
        Object obj2 = this.a;
        Object obj3 = this.b;
        Object obj4 = this.c;
        ?? r2 = this.d;
        Object obj5 = this.e;
        if (r2 == 0 || !r2.v()) {
            z = false;
            if (!((aqtu) this.f.m.b()).a() ? !((cljh) obj4).b() : !((aoff) obj5).a()) {
                z = true;
            }
        }
        xlm xlmVar = this.f;
        fcsu fcsuVar = xlmVar.i;
        return new djjn((dipg) obj2, z, ((Boolean) fcsuVar.b()).booleanValue() ? new djis(new xlb(xlmVar), new xlc(xlmVar), new xld(xlmVar)) : null, new xle(xlmVar), new xlf(xlmVar), new xlg(xlmVar), ((Boolean) fcsuVar.b()).booleanValue() ? new xlh(xlmVar) : null, obj3 != null ? new djjm(((Number) obj3).intValue(), new xla(xlmVar)) : null);
    }
}
