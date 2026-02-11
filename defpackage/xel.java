package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class xel extends fcyz implements fdat {
    int a;
    final /* synthetic */ boolean b;
    final /* synthetic */ xfi c;
    final /* synthetic */ asgk d;
    Object e;
    private /* synthetic */ Object f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xel(fcxy fcxyVar, boolean z, xfi xfiVar, asgk asgkVar) {
        super(2, fcxyVar);
        this.b = z;
        this.c = xfiVar;
        this.d = asgkVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((xel) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00de  */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v22, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.util.List] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcww fcwwVar;
        List list;
        ?? r4;
        fcww fcwwVar2;
        boolean z;
        xfi xfiVar;
        dnuy dnuyVar;
        fcww fcwwVar3;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        boolean z2 = false;
        if (i == 0) {
            fctl.b(obj);
            if (this.b) {
                xfi xfiVar2 = this.c;
                xfiVar2.t = fdje.a(vvy.a);
                fcww fcwwVar4 = new fcww((byte[]) null);
                fcwwVar4.add(xfiVar2.e(dpxe.b));
                return fcva.a(fcwwVar4);
            }
            fcwwVar = new fcww((byte[]) null);
            if (this.d.a() || !crbf.e()) {
                list = fcwwVar;
                xfiVar = this.c;
                fcwwVar.add(xfiVar.e(dpxe.b));
                fcwwVar.add(xfiVar.e(dpxe.c));
                fcwwVar.add(xfiVar.e(dpxe.f));
                if (this.d.a() && crbf.e()) {
                    dnuyVar = xfiVar.p;
                    if (dnuyVar != null) {
                        this.f = list;
                        this.e = fcwwVar;
                        this.a = 2;
                        Object objA = dnuyVar.a(this);
                        if (objA != fcylVar) {
                            fcwwVar3 = fcwwVar;
                            obj = objA;
                            if (!((Boolean) obj).booleanValue()) {
                            }
                        }
                        return fcylVar;
                    }
                    if (z2) {
                    }
                }
                return fcva.a(list);
            }
            dnuy dnuyVar2 = this.c.p;
            if (dnuyVar2 != null) {
                this.f = fcwwVar;
                this.e = fcwwVar;
                this.a = 1;
                Object objA2 = dnuyVar2.a(this);
                if (objA2 != fcylVar) {
                    r4 = fcwwVar;
                    obj = objA2;
                    fcwwVar2 = r4;
                }
                return fcylVar;
            }
            r4 = fcwwVar;
            z = false;
            if (z) {
                fcwwVar.add(this.c.e(dpxe.i));
            }
            list = r4;
            xfiVar = this.c;
            fcwwVar.add(xfiVar.e(dpxe.b));
            fcwwVar.add(xfiVar.e(dpxe.c));
            fcwwVar.add(xfiVar.e(dpxe.f));
            if (this.d.a()) {
                dnuyVar = xfiVar.p;
                if (dnuyVar != null) {
                }
                if (z2) {
                }
            }
            return fcva.a(list);
        }
        if (i != 1) {
            ?? r0 = this.e;
            list = (List) this.f;
            fctl.b(obj);
            fcwwVar3 = r0;
            if (!((Boolean) obj).booleanValue()) {
                fcwwVar = fcwwVar3;
                z2 = true;
            } else {
                fcwwVar = fcwwVar3;
            }
            if (z2) {
                fcwwVar.add(this.c.e(dpxe.i));
            }
            return fcva.a(list);
        }
        ?? r1 = this.e;
        r4 = (List) this.f;
        fctl.b(obj);
        fcwwVar2 = r1;
        if (((Boolean) obj).booleanValue()) {
            fcwwVar = fcwwVar2;
            z = true;
            if (z) {
            }
            list = r4;
            xfiVar = this.c;
            fcwwVar.add(xfiVar.e(dpxe.b));
            fcwwVar.add(xfiVar.e(dpxe.c));
            fcwwVar.add(xfiVar.e(dpxe.f));
            if (this.d.a()) {
            }
            return fcva.a(list);
        }
        fcwwVar = fcwwVar2;
        z = false;
        if (z) {
        }
        list = r4;
        xfiVar = this.c;
        fcwwVar.add(xfiVar.e(dpxe.b));
        fcwwVar.add(xfiVar.e(dpxe.c));
        fcwwVar.add(xfiVar.e(dpxe.f));
        if (this.d.a()) {
        }
        return fcva.a(list);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        xel xelVar = new xel(fcxyVar, this.b, this.c, this.d);
        xelVar.f = obj;
        return xelVar;
    }
}
