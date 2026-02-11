package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public abstract class ovn {
    private final owz a;
    public final fcyh b;
    public oxe c;
    public ouc d;
    public final ory e;
    public final oxu f;
    public volatile boolean g;
    public volatile int h;
    public final fduf i;
    public final fdvc j;
    public final fdue k;
    public osi l;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ovn(fcyh fcyhVar, oux ouxVar) {
        ouc oucVar;
        osd osdVarA;
        fcyhVar.getClass();
        this.b = fcyhVar;
        this.c = new ovi();
        ouc oucVar2 = ouc.a;
        osd osdVarA2 = ouxVar != null ? ouxVar.a() : null;
        if (osdVarA2 != null) {
            oucVar = new ouc(osdVarA2);
        } else {
            oucVar = ouc.a;
            oucVar.getClass();
        }
        this.d = oucVar;
        ory oryVar = new ory();
        if (ouxVar != null && (osdVarA = ouxVar.a()) != null) {
            oryVar.c(osdVarA.f);
        }
        this.e = oryVar;
        oxu oxuVar = new oxu();
        this.f = oxuVar;
        this.a = new owz(null);
        this.i = fdvf.a(false);
        this.j = oryVar.c;
        this.k = fdun.d(0, 64, 2);
        oxuVar.a(new fdae() { // from class: ovh
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                fdue fdueVar = this.a.k;
                fctx fctxVar = fctx.a;
                fdueVar.h(fctxVar);
                return fctxVar;
            }
        });
    }

    public abstract Object a(ovg ovgVar, fcxy fcxyVar);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final oqx b() {
        ouc oucVar = this.d;
        int i = oucVar.d;
        int i2 = oucVar.e;
        List list = oucVar.b;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            fcva.y(arrayList, ((oxd) it.next()).c);
        }
        return new oqx(i, i2, arrayList);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object c(oux ouxVar, fcxy fcxyVar) throws Throwable {
        Object objA = this.a.a(new ovl(this, ouxVar, null), fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object d(int i) {
        fduf fdufVar;
        Object objC;
        Object objC2;
        do {
            fdufVar = this.i;
            objC = fdufVar.c();
            ((Boolean) objC).booleanValue();
        } while (!fdufVar.g(objC, true));
        this.g = true;
        this.h = i;
        if (ovs.a(2)) {
            ovs.b(2, "Accessing item index[" + i + ']');
        }
        osi osiVar = this.l;
        if (osiVar != null) {
            osiVar.a(this.d.h(i));
        }
        ouc oucVar = this.d;
        if (i < 0 || i >= oucVar.f()) {
            throw new IndexOutOfBoundsException("Index: " + i + ", Size: " + oucVar.f());
        }
        int i2 = i - oucVar.d;
        Object objI = null;
        if (i2 >= 0 && i2 < oucVar.c) {
            objI = oucVar.i(i2);
        }
        do {
            objC2 = fdufVar.c();
            ((Boolean) objC2).booleanValue();
        } while (!fdufVar.g(objC2, false));
        return objI;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e() {
        if (ovs.a(3)) {
            ovs.b(3, "Refresh signal received");
        }
        this.c.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v5, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(List list, int i, int i2, boolean z, orq orqVar, osi osiVar, fcxy fcxyVar) throws Throwable {
        ovm ovmVar;
        ouc oucVar;
        osi osiVar2;
        if (fcxyVar instanceof ovm) {
            ovmVar = (ovm) fcxyVar;
            int i3 = ovmVar.g;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                ovmVar.g = i3 - Integer.MIN_VALUE;
            } else {
                ovmVar = new ovm(this, fcxyVar);
            }
        }
        Object obj = ovmVar.e;
        Object obj2 = fcyl.a;
        int i4 = ovmVar.g;
        if (i4 == 0) {
            fctl.b(obj);
            if (z && orqVar == null) {
                throw new IllegalArgumentException("Cannot dispatch LoadStates in PagingDataPresenter without source LoadStates set.");
            }
            this.g = false;
            oucVar = new ouc(list, i, i2);
            ouc oucVar2 = this.d;
            oucVar2.getClass();
            this.d = oucVar;
            this.l = osiVar;
            ovg ovfVar = new ovf(oucVar, oucVar2);
            ovmVar.a = list;
            ovmVar.h = orqVar;
            ovmVar.j = osiVar;
            ovmVar.i = oucVar;
            ovmVar.b = i;
            ovmVar.c = i2;
            ovmVar.d = z;
            ovmVar.g = 1;
            if (a(ovfVar, ovmVar) == obj2) {
                return obj2;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z = ovmVar.d;
            i2 = ovmVar.c;
            i = ovmVar.b;
            ouc oucVar3 = ovmVar.i;
            osiVar = ovmVar.j;
            orqVar = ovmVar.h;
            Object obj3 = ovmVar.a;
            fctl.b(obj);
            oucVar = oucVar3;
            list = obj3;
        }
        if (ovs.a(3)) {
            StringBuilder sb = new StringBuilder("Presenting data (\n                            |   first item: ");
            oxd oxdVar = (oxd) fcva.P(list);
            sb.append(oxdVar != null ? fcva.P(oxdVar.c) : null);
            sb.append("\n                            |   last item: ");
            oxd oxdVar2 = (oxd) fcva.T(list);
            sb.append(oxdVar2 != null ? fcva.T(oxdVar2.c) : null);
            sb.append("\n                            |   placeholdersBefore: ");
            sb.append(i);
            sb.append("\n                            |   placeholdersAfter: ");
            sb.append(i2);
            sb.append("\n                            |   hintReceiver: ");
            sb.append(osiVar);
            sb.append("\n                            |   sourceLoadStates: ");
            sb.append(orqVar);
            sb.append("\n                        ");
            ovs.b(3, fdgn.c(sb.toString().concat("|)"), "|"));
        }
        if (z) {
            ory oryVar = this.e;
            orqVar.getClass();
            oryVar.c(orqVar);
        }
        if (oucVar.f() == 0 && (osiVar2 = this.l) != null) {
            int i5 = oucVar.c / 2;
            osiVar2.a(new oxg(i5, i5, oucVar.b(), oucVar.c()));
        }
        return fctx.a;
    }
}
