package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class osd extends osg {
    public static final osd a;
    public final orr b;
    public final List c;
    public final int d;
    public final int e;
    public final orq f;
    public final orq g = null;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        List listB = fcva.b(oxd.a);
        oro oroVar = oro.b;
        oro oroVar2 = oro.a;
        a = new osd(orr.a, listB, 0, 0, new orq(oroVar, oroVar2, oroVar2));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public osd(orr orrVar, List list, int i, int i2, orq orqVar) {
        this.b = orrVar;
        this.c = list;
        this.d = i;
        this.e = i2;
        this.f = orqVar;
        if (orrVar != orr.c && i < 0) {
            throw new IllegalArgumentException("Prepend insert defining placeholdersBefore must be > 0, but was " + i);
        }
        if (orrVar != orr.b && i2 < 0) {
            throw new IllegalArgumentException("Append insert defining placeholdersAfter must be > 0, but was " + i2);
        }
        if (orrVar == orr.a && list.isEmpty()) {
            throw new IllegalArgumentException("Cannot create a REFRESH Insert event with no TransformablePages as this could permanently stall pagination. Note that this check does not prevent empty LoadResults and is instead usually an indication of an internal error in Paging itself.");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r12v5, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r13v8, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r4v8, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r6v11, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r7v9, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r8v7, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r9v7, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0071 -> B:18:0x008e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x00b7 -> B:23:0x00bf). Please report as a decompilation issue!!! */
    @Override // defpackage.osg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fdat fdatVar, fcxy fcxyVar) throws Throwable {
        osc oscVar;
        ArrayList arrayList;
        Iterator it;
        osd osdVar;
        orr orrVar;
        fdat fdatVar2;
        if (fcxyVar instanceof osc) {
            oscVar = (osc) fcxyVar;
            int i = oscVar.j;
            if ((i & Integer.MIN_VALUE) != 0) {
                oscVar.j = i - Integer.MIN_VALUE;
            } else {
                oscVar = new osc(this, fcxyVar);
            }
        }
        Object obj = oscVar.h;
        fcyl fcylVar = fcyl.a;
        int i2 = oscVar.j;
        if (i2 == 0) {
            fctl.b(obj);
            orr orrVar2 = this.b;
            List list = this.c;
            arrayList = new ArrayList(fcva.p(list, 10));
            it = list.iterator();
            osdVar = this;
            orrVar = orrVar2;
            fdatVar2 = fdatVar;
            if (it.hasNext()) {
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj2 = oscVar.g;
            Object obj3 = oscVar.f;
            Object obj4 = oscVar.e;
            Object obj5 = oscVar.d;
            int[] iArr = oscVar.n;
            oxd oxdVar = oscVar.m;
            Object obj6 = oscVar.c;
            Object obj7 = oscVar.b;
            orr orrVar3 = oscVar.l;
            osd osdVar2 = oscVar.k;
            Object obj8 = oscVar.a;
            fctl.b(obj);
            oxd oxdVar2 = oxdVar;
            Iterator it2 = obj4;
            orr orrVar4 = orrVar3;
            ArrayList arrayList2 = obj5;
            osd osdVar3 = osdVar2;
            ArrayList arrayList3 = obj2;
            fdat fdatVar3 = obj8;
            ArrayList arrayList4 = obj3;
            Iterator it3 = obj6;
            ArrayList arrayList5 = obj7;
            arrayList4.add(obj);
            fdatVar2 = fdatVar3;
            Iterator it4 = it3;
            ArrayList arrayList6 = arrayList5;
            ArrayList arrayList7 = arrayList2;
            oxd oxdVar3 = oxdVar2;
            ArrayList arrayList8 = arrayList3;
            if (it2.hasNext()) {
                Object next = it2.next();
                oscVar.a = fdatVar2;
                oscVar.k = osdVar3;
                oscVar.l = orrVar4;
                oscVar.b = arrayList6;
                oscVar.c = it4;
                oscVar.m = oxdVar3;
                oscVar.n = iArr;
                oscVar.d = arrayList7;
                oscVar.e = it2;
                oscVar.f = arrayList7;
                oscVar.g = arrayList8;
                oscVar.j = 1;
                Object objA = fdatVar2.a(next, oscVar);
                if (objA == fcylVar) {
                    return fcylVar;
                }
                oxdVar2 = oxdVar3;
                arrayList5 = arrayList6;
                ArrayList arrayList9 = arrayList7;
                it3 = it4;
                fdatVar3 = fdatVar2;
                obj = objA;
                arrayList2 = arrayList9;
                arrayList3 = arrayList8;
                arrayList4 = arrayList9;
                arrayList4.add(obj);
                fdatVar2 = fdatVar3;
                Iterator it42 = it3;
                ArrayList arrayList62 = arrayList5;
                ArrayList arrayList72 = arrayList2;
                oxd oxdVar32 = oxdVar2;
                ArrayList arrayList82 = arrayList3;
                if (it2.hasNext()) {
                    int i3 = oxdVar32.d;
                    List list2 = oxdVar32.e;
                    arrayList82.add(new oxd(iArr, arrayList72, i3));
                    it = it42;
                    arrayList = arrayList62;
                    orrVar = orrVar4;
                    osdVar = osdVar3;
                    if (it.hasNext()) {
                        int i4 = osdVar.d;
                        int i5 = osdVar.e;
                        orq orqVar = osdVar.f;
                        orq orqVar2 = osdVar.g;
                        return new osd(orrVar, arrayList, i4, i5, orqVar);
                    }
                    oxd oxdVar4 = (oxd) it.next();
                    iArr = oxdVar4.b;
                    List list3 = oxdVar4.c;
                    arrayList72 = new ArrayList(fcva.p(list3, 10));
                    it2 = list3.iterator();
                    oxdVar32 = oxdVar4;
                    osdVar3 = osdVar;
                    orrVar4 = orrVar;
                    arrayList62 = arrayList;
                    it42 = it;
                    arrayList82 = arrayList62;
                    if (it2.hasNext()) {
                    }
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof osd)) {
            return false;
        }
        osd osdVar = (osd) obj;
        if (this.b != osdVar.b || !fdbq.f(this.c, osdVar.c) || this.d != osdVar.d || this.e != osdVar.e || !fdbq.f(this.f, osdVar.f)) {
            return false;
        }
        orq orqVar = osdVar.g;
        return fdbq.f(null, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return ((((((((this.b.hashCode() * 31) + this.c.hashCode()) * 31) + this.d) * 31) + this.e) * 31) + this.f.hashCode()) * 31;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        List list = this.c;
        Iterator it = list.iterator();
        int size = 0;
        while (it.hasNext()) {
            size += ((oxd) it.next()).c.size();
        }
        int i = this.d;
        String strValueOf = i != -1 ? String.valueOf(i) : "none";
        int i2 = this.e;
        String strValueOf2 = i2 != -1 ? String.valueOf(i2) : "none";
        StringBuilder sb = new StringBuilder("PageEvent.Insert for ");
        sb.append(this.b);
        sb.append(", with ");
        sb.append(size);
        sb.append(" items (\n                    |   first item: ");
        oxd oxdVar = (oxd) fcva.P(list);
        sb.append(oxdVar != null ? fcva.P(oxdVar.c) : null);
        sb.append("\n                    |   last item: ");
        oxd oxdVar2 = (oxd) fcva.T(list);
        sb.append(oxdVar2 != null ? fcva.T(oxdVar2.c) : null);
        sb.append("\n                    |   placeholdersBefore: ");
        sb.append(strValueOf);
        sb.append("\n                    |   placeholdersAfter: ");
        sb.append(strValueOf2);
        sb.append("\n                    |   sourceLoadStates: ");
        sb.append(this.f);
        sb.append("\n                    ");
        return fdgn.c(sb.toString().concat("|)"), "|");
    }
}
