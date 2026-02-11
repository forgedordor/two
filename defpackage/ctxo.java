package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class ctxo extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ fdce c;
    final /* synthetic */ ctxr d;
    final /* synthetic */ fdce e;
    final /* synthetic */ List f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ctxo(fdce fdceVar, ctxr ctxrVar, fdce fdceVar2, List list, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = fdceVar;
        this.d = ctxrVar;
        this.e = fdceVar2;
        this.f = list;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ctxo) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0086  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        boolean z = false;
        if (i == 0) {
            fctl.b(obj);
            obj2 = this.c;
            ctxr ctxrVar = this.d;
            if (ctxrVar.i.a()) {
                if (this.e.a) {
                    List list = this.f;
                    this.a = obj2;
                    this.b = 1;
                    Object objD = ctxrVar.d(list, this);
                    if (objD != fcylVar) {
                        obj4 = obj2;
                        obj = objD;
                        obj6 = obj4;
                        if (!((Boolean) obj).booleanValue()) {
                        }
                        z = true;
                        obj5 = obj6;
                    }
                }
                obj5 = obj2;
            } else {
                List list2 = this.f;
                ArrayList arrayList = new ArrayList(fcva.p(list2, 10));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(auvw.e(((ctxe) it.next()).b));
                }
                this.a = obj2;
                this.b = 2;
                Object objA = fdii.a(arrayList, this);
                if (objA != fcylVar) {
                    obj3 = obj2;
                    obj = objA;
                    List list3 = (List) obj;
                    ctxg.b(list3);
                    obj5 = obj3;
                    if (this.e.a) {
                    }
                }
            }
            return fcylVar;
        }
        if (i != 1) {
            Object obj7 = this.a;
            fctl.b(obj);
            obj3 = obj7;
            List list32 = (List) obj;
            ctxg.b(list32);
            obj5 = obj3;
            if (this.e.a) {
                obj6 = obj3;
                obj5 = obj3;
                if (ctxg.a(list32)) {
                    z = true;
                    obj5 = obj6;
                }
            }
        } else {
            Object obj8 = this.a;
            fctl.b(obj);
            obj4 = obj8;
            obj6 = obj4;
            if (!((Boolean) obj).booleanValue()) {
                obj2 = obj4;
                obj5 = obj2;
            }
            z = true;
            obj5 = obj6;
        }
        ((fdce) obj5).a = z;
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new ctxo(this.c, this.d, this.e, this.f, fcxyVar);
    }
}
