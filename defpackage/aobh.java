package defpackage;

import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class aobh extends fcyz implements fdat {
    int a;
    final /* synthetic */ aobn b;
    final /* synthetic */ anty c;
    Object d;
    Object e;
    Object f;
    final /* synthetic */ int g;
    private /* synthetic */ Object h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aobh(fcxy fcxyVar, aobn aobnVar, anty antyVar, int i) {
        super(2, fcxyVar);
        this.b = aobnVar;
        this.c = antyVar;
        this.g = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((aobh) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0066, code lost:
    
        if (r13 != r0) goto L13;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00ef  */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v9, types: [java.util.List] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x00e4 -> B:23:0x00e5). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        ekgb ekgbVarZ;
        ArrayList arrayList;
        Iterator it;
        ArrayList arrayList2;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        boolean z = false;
        if (i == 0) {
            fctl.b(obj);
            bsbo bsboVarE = ParticipantsTable.e();
            bsboVarE.A("updateAllEligibleProfileSendingStates");
            bsboVarE.e(aobj.a);
            bsboVarE.s();
            ekgbVarZ = bsboVarE.b().z();
            if (ekgbVarZ == null) {
                return false;
            }
            eiju eijuVarB = ((aofc) this.b.f.b()).a().b();
            eijuVarB.getClass();
            this.h = ekgbVarZ;
            this.a = 1;
            obj = fdxs.c(eijuVarB, this);
        } else if (i != 1) {
            ?? r1 = this.f;
            ?? r4 = this.e;
            ?? r5 = this.d;
            ?? r6 = (List) this.h;
            fctl.b(obj);
            arrayList = r6;
            ArrayList arrayList3 = r1;
            Iterator it2 = r4;
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            arrayList3.add(bool);
            arrayList2 = r5;
            it = it2;
            if (it.hasNext()) {
                List list = (List) it.next();
                aobn aobnVar = this.b;
                fdkf fdkfVarA = ejaa.a(aobnVar.c, aobnVar.h, new aobi(this.c, list, arrayList, this.g, aobnVar, null));
                this.h = arrayList;
                this.d = arrayList2;
                this.e = it;
                this.f = arrayList2;
                this.a = 2;
                obj = fdkfVarA.c(this);
                if (obj != fcylVar) {
                    r5 = arrayList2;
                    arrayList3 = arrayList2;
                    it2 = it;
                    Boolean bool2 = (Boolean) obj;
                    bool2.booleanValue();
                    arrayList3.add(bool2);
                    arrayList2 = r5;
                    it = it2;
                    if (it.hasNext()) {
                        if ((arrayList2 instanceof Collection) && arrayList2.isEmpty()) {
                            z = true;
                        } else {
                            Iterator it3 = arrayList2.iterator();
                            while (it3.hasNext()) {
                                if (!((Boolean) it3.next()).booleanValue()) {
                                    break;
                                }
                            }
                            z = true;
                        }
                        return Boolean.valueOf(z);
                    }
                }
                return fcylVar;
            }
        } else {
            ekgbVarZ = (ekgb) this.h;
            fctl.b(obj);
        }
        obj.getClass();
        Iterable iterable = (Iterable) obj;
        ArrayList arrayList4 = new ArrayList(fcva.p(iterable, 10));
        Iterator it4 = iterable.iterator();
        while (it4.hasNext()) {
            arrayList4.add(((aoer) it4.next()).h());
        }
        List listAa = fcva.aa(ekgbVarZ, (int) ((Number) this.b.d.b()).longValue());
        ArrayList arrayList5 = new ArrayList(fcva.p(listAa, 10));
        arrayList = arrayList4;
        it = listAa.iterator();
        arrayList2 = arrayList5;
        if (it.hasNext()) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        aobh aobhVar = new aobh(fcxyVar, this.b, this.c, this.g);
        aobhVar.h = obj;
        return aobhVar;
    }
}
