package defpackage;

import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.animation.Animation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dovq extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ dovr c;
    final /* synthetic */ CharSequence d;
    final /* synthetic */ dpyb e;
    private /* synthetic */ Object f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dovq(dovr dovrVar, CharSequence charSequence, dpyb dpybVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = dovrVar;
        this.d = charSequence;
        this.e = dpybVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dovq) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v17, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x018f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x00c4 -> B:28:0x00c7). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        ArrayList arrayList;
        Collection arrayList2;
        dpxz dpxzVarD;
        Iterator it;
        fcyl fcylVar = fcyl.a;
        if (this.b != 0) {
            Object obj2 = this.a;
            arrayList2 = (Collection) this.f;
            fctl.b(obj);
            Iterator it2 = obj2;
            fcva.y(arrayList2, (Iterable) obj);
            it = it2;
            if (it.hasNext()) {
                fdkf fdkfVar = (fdkf) it.next();
                this.f = arrayList2;
                this.a = it;
                this.b = 1;
                obj = fdkfVar.c(this);
                it2 = it;
                if (obj == fcylVar) {
                    return fcylVar;
                }
                fcva.y(arrayList2, (Iterable) obj);
                it = it2;
                if (it.hasNext()) {
                    HashSet hashSet = new HashSet();
                    arrayList = new ArrayList();
                    for (Object obj3 : (List) arrayList2) {
                        if (hashSet.add(((dovz) obj3).b())) {
                            arrayList.add(obj3);
                        }
                    }
                    if (arrayList != null || arrayList.isEmpty()) {
                        dovr dovrVar = this.c;
                        fdeh[] fdehVarArr = dovr.a;
                        dovrVar.i();
                        dpyb dpybVar = this.e;
                        dpxzVarD = dpybVar.d();
                        if (dpxzVarD == null) {
                            CharSequence charSequence = this.d;
                            dpxz dpxzVar = true != fdgn.H(charSequence) ? dpxzVarD : null;
                            if (dpxzVar != null) {
                                dovrVar.n(dpxzVar, charSequence);
                            } else {
                                dovrVar.h(dpybVar);
                            }
                        }
                    } else {
                        dovr dovrVar2 = this.c;
                        CharSequence charSequence2 = this.d;
                        List listAo = fcva.ao(arrayList);
                        fdeh[] fdehVarArr2 = dovr.a;
                        RecyclerView recyclerView = dovrVar2.h.n;
                        dowh dowhVarB = dovrVar2.b();
                        int visibility = recyclerView.getVisibility();
                        dowhVarB.g = fdgn.x(charSequence2.toString()).toString();
                        if (visibility == 0) {
                            dowhVarB.F(listAo);
                        } else {
                            dowhVarB.h = listAo;
                            dowhVarB.p();
                        }
                        if (recyclerView.o == null) {
                            recyclerView.getContext();
                            recyclerView.ao(new LinearLayoutManager(1));
                        }
                        if (fdbq.f(recyclerView.n, dovrVar2.b())) {
                            recyclerView.aj(0);
                        } else {
                            recyclerView.al(dovrVar2.b());
                        }
                        if (recyclerView.getVisibility() != 0) {
                            recyclerView.setVisibility(0);
                            recyclerView.startAnimation((Animation) dovrVar2.l.a());
                        }
                        dovrVar2.p(dovh.b);
                    }
                    return fctx.a;
                }
            }
        } else {
            fctl.b(obj);
            fdjx fdjxVar = (fdjx) this.f;
            dovr dovrVar3 = this.c;
            fdeh[] fdehVarArr3 = dovr.a;
            if (!dovrVar3.h.h.hasFocus()) {
                arrayList = null;
                if (arrayList != null) {
                    dovr dovrVar4 = this.c;
                    fdeh[] fdehVarArr4 = dovr.a;
                    dovrVar4.i();
                    dpyb dpybVar2 = this.e;
                    dpxzVarD = dpybVar2.d();
                    if (dpxzVarD == null) {
                    }
                }
                return fctx.a;
            }
            CharSequence charSequence3 = this.d;
            dpyb dpybVar3 = this.e;
            String string = charSequence3.toString();
            List list = dowx.b;
            ArrayList arrayList3 = new ArrayList(fcva.p(list, 10));
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                arrayList3.add(fdil.c(fdjxVar, null, new dovp((dowx) it3.next(), dovrVar3, dpybVar3, string, null), 3));
            }
            fdeh[] fdehVarArr5 = dovr.a;
            dowh dowhVarB2 = dovrVar3.b();
            String string2 = fdgn.x(charSequence3.toString()).toString();
            String str = dowhVarB2.g;
            if (str == null || !fdbq.f(str, string2)) {
                dowhVarB2.g = string2;
                List list2 = dowhVarB2.h;
                ArrayList arrayList4 = new ArrayList();
                for (Object obj4 : list2) {
                    if (fdgn.T(((dovz) obj4).b(), charSequence3)) {
                        arrayList4.add(obj4);
                    }
                }
                dowhVarB2.F(arrayList4);
            }
            arrayList2 = new ArrayList();
            it = arrayList3.iterator();
            if (it.hasNext()) {
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        dovq dovqVar = new dovq(this.c, this.d, this.e, fcxyVar);
        dovqVar.f = obj;
        return dovqVar;
    }
}
