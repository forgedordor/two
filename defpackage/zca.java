package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class zca extends fcyz implements fdat {
    int a;
    final /* synthetic */ zcb b;
    final /* synthetic */ ajlt c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zca(zcb zcbVar, ajlt ajltVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = zcbVar;
        this.c = ajltVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((zca) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0066, code lost:
    
        if (r6 != r0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0087, code lost:
    
        if (r6 == r0) goto L20;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Collection collectionB;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i == 0) {
            zcb zcbVar = this.b;
            if (zcbVar.b.a()) {
                ajlt ajltVar = this.c;
                if (ajltVar instanceof ytm) {
                    List list = ((ytm) ajltVar).a;
                    collectionB = new ArrayList(fcva.p(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        collectionB.add(((ajlt) it.next()).b());
                    }
                } else {
                    collectionB = fcva.b(ajltVar.b());
                }
                eiju eijuVarP = ((ajmh) zcbVar.a.b()).p(ekfv.a(collectionB));
                eijuVarP.getClass();
                this.a = 1;
                obj = fdxs.c(eijuVarP, this);
            } else {
                eiju eijuVarO = ((ajmh) zcbVar.a.b()).o(this.c.b());
                eijuVarO.getClass();
                this.a = 2;
                obj = fdxs.c(eijuVarO, this);
            }
            return fcylVar;
        }
        if (i != 1) {
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new zca(this.b, this.c, fcxyVar);
    }
}
