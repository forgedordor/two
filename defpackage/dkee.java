package defpackage;

import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dkee implements fdat {
    final /* synthetic */ dkeg a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dkee(dkeg dkegVar) {
        this.a = dkegVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        hml hmlVar = (hml) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && hmlVar.I()) {
            hmlVar.s();
        } else {
            dkeg dkegVar = this.a;
            hmlVar.v(1436262370);
            ArrayList arrayList = new ArrayList();
            for (Object obj3 : dkegVar.d) {
                if (((dkdi) obj3).b == 1) {
                    arrayList.add(obj3);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                fcva.y(arrayList2, ((dkdi) it.next()).a);
            }
            String str = dkegVar.a;
            hmlVar.o();
            dkef.b(str, arrayList2, hmlVar, 0);
        }
        return fctx.a;
    }
}
