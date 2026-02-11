package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class vgd implements vdy {
    public final fdjx a;
    public final fduf b;
    private final fdjx c;
    private final ahax d;
    private final List e;
    private final fdpl f;
    private final Set g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public vgd(fdjx fdjxVar, Context context, fdjx fdjxVar2, cqky cqkyVar, ahax ahaxVar, List list) {
        fdjxVar.getClass();
        context.getClass();
        fdjxVar2.getClass();
        cqkyVar.getClass();
        ahaxVar.getClass();
        this.a = fdjxVar;
        this.c = fdjxVar2;
        this.d = ahaxVar;
        this.e = list;
        fduf fdufVarA = fdvf.a(false);
        this.b = fdufVarA;
        auvw.k(fdjxVar2, null, null, new vfw(this, cqkyVar, null), 3);
        this.f = new vgc(fdufVarA, context, this);
        this.g = fcwm.b(zqx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.vdy
    public final Set a() {
        return this.g;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.vdy
    public final fdpl b() {
        return this.f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v5, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r4v3, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x005d -> B:19:0x005f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(fcxy fcxyVar) throws Throwable {
        vfz vfzVar;
        final ArrayList arrayList;
        Iterator it;
        if (fcxyVar instanceof vfz) {
            vfzVar = (vfz) fcxyVar;
            int i = vfzVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                vfzVar.e = i - Integer.MIN_VALUE;
            } else {
                vfzVar = new vfz(this, fcxyVar);
            }
        }
        Object objC = vfzVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = vfzVar.e;
        if (i2 == 0) {
            fctl.b(objC);
            List list = this.e;
            arrayList = new ArrayList();
            it = list.iterator();
            if (it.hasNext()) {
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj = vfzVar.b;
            Object obj2 = vfzVar.a;
            fctl.b(objC);
            Iterator it2 = obj;
            ArrayList arrayList2 = obj2;
            xtt xttVar = (xtt) objC;
            it = it2;
            arrayList = arrayList2;
            if (xttVar != null) {
                arrayList2.add(xttVar);
                it = it2;
                arrayList = arrayList2;
            }
            if (it.hasNext()) {
                fdpl fdplVarA = ((xtr) it.next()).a();
                vfzVar.a = arrayList;
                vfzVar.b = it;
                vfzVar.e = 1;
                objC = fdtc.c(fdplVarA, vfzVar);
                it2 = it;
                arrayList2 = arrayList;
                if (objC == fcylVar) {
                    return fcylVar;
                }
                xtt xttVar2 = (xtt) objC;
                it = it2;
                arrayList = arrayList2;
                if (xttVar2 != null) {
                }
                if (it.hasNext()) {
                    this.d.b(new fdap() { // from class: vfu
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj3) {
                            final ahat ahatVar = (ahat) obj3;
                            ahatVar.getClass();
                            return new zyv(arrayList, new fdae() { // from class: vfv
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdae
                                public final Object invoke() {
                                    ahatVar.a();
                                    return fctx.a;
                                }
                            });
                        }
                    });
                    return fctx.a;
                }
            }
        }
    }
}
