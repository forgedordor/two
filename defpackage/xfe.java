package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class xfe extends fcyz implements fdat {
    int a;
    final /* synthetic */ asgk b;
    final /* synthetic */ xfi c;
    Object d;
    private /* synthetic */ Object e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xfe(fcxy fcxyVar, asgk asgkVar, xfi xfiVar) {
        super(2, fcxyVar);
        this.b = asgkVar;
        this.c = xfiVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((xfe) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:21:0x005b */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b9  */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.lang.Object] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcww fcwwVar;
        List list;
        fcww fcwwVar2;
        boolean z;
        xfi xfiVar;
        dnuy dnuyVar;
        ?? r0;
        List list2;
        fcww fcwwVar3;
        fcww fcwwVar4;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        boolean z2 = false;
        if (i == 0) {
            fctl.b(obj);
            fcwwVar = new fcww((byte[]) null);
            if (this.b.a() || !crbf.e()) {
                list = fcwwVar;
                xfiVar = this.c;
                fcwwVar.add(xfiVar.e(dpxe.b));
                fcwwVar.add(xfiVar.e(dpxe.c));
                fcwwVar.add(xfiVar.e(dpxe.f));
                if (this.b.a() && crbf.e()) {
                    dnuyVar = xfiVar.p;
                    fcwwVar4 = fcwwVar;
                    if (dnuyVar != null) {
                        this.e = list;
                        this.d = fcwwVar;
                        this.a = 2;
                        obj = dnuyVar.a(this);
                        if (obj != fcylVar) {
                            r0 = fcwwVar;
                            list2 = list;
                            if (!((Boolean) obj).booleanValue()) {
                            }
                            fcwwVar4 = r0;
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
                this.e = fcwwVar;
                this.d = fcwwVar;
                this.a = 1;
                obj = dnuyVar2.a(this);
                if (obj != fcylVar) {
                    list = fcwwVar;
                    fcwwVar3 = fcwwVar;
                }
                return fcylVar;
            }
            list = fcwwVar;
            fcwwVar2 = fcwwVar;
            z = false;
            fcwwVar = fcwwVar2;
            if (z) {
                fcwwVar.add(this.c.e(dpxe.i));
            }
            xfiVar = this.c;
            fcwwVar.add(xfiVar.e(dpxe.b));
            fcwwVar.add(xfiVar.e(dpxe.c));
            fcwwVar.add(xfiVar.e(dpxe.f));
            if (this.b.a()) {
                dnuyVar = xfiVar.p;
                fcwwVar4 = fcwwVar;
                if (dnuyVar != null) {
                }
                if (z2) {
                }
            }
            return fcva.a(list);
        }
        if (i != 1) {
            r0 = this.d;
            list2 = (List) this.e;
            fctl.b(obj);
            if (!((Boolean) obj).booleanValue()) {
                list = list2;
                z2 = true;
            } else {
                list = list2;
            }
            fcwwVar4 = r0;
            if (z2) {
                fcwwVar4.add(this.c.e(dpxe.i));
            }
            return fcva.a(list);
        }
        ?? r1 = this.d;
        list = (List) this.e;
        fctl.b(obj);
        fcwwVar3 = r1;
        fcwwVar2 = fcwwVar3;
        if (((Boolean) obj).booleanValue()) {
            z = true;
            fcwwVar = fcwwVar3;
        } else {
            z = false;
            fcwwVar = fcwwVar2;
        }
        if (z) {
        }
        xfiVar = this.c;
        fcwwVar.add(xfiVar.e(dpxe.b));
        fcwwVar.add(xfiVar.e(dpxe.c));
        fcwwVar.add(xfiVar.e(dpxe.f));
        if (this.b.a()) {
        }
        return fcva.a(list);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        xfe xfeVar = new xfe(fcxyVar, this.b, this.c);
        xfeVar.e = obj;
        return xfeVar;
    }
}
