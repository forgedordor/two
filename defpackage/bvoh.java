package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class bvoh extends fcyz implements fdat {
    Object a;
    Object b;
    Object c;
    Object d;
    Object e;
    int f;
    final /* synthetic */ List g;
    final /* synthetic */ bvoq h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bvoh(List list, bvoq bvoqVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.g = list;
        this.h = bvoqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((bvoh) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003c A[Catch: all -> 0x0014, TryCatch #0 {all -> 0x0014, blocks: (B:5:0x0010, B:16:0x005f, B:11:0x0036, B:13:0x003c, B:18:0x0067, B:20:0x006c, B:31:0x0094, B:23:0x0073, B:24:0x0077, B:26:0x007d, B:28:0x008c, B:30:0x0090, B:10:0x0024), top: B:38:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0067 A[Catch: all -> 0x0014, TryCatch #0 {all -> 0x0014, blocks: (B:5:0x0010, B:16:0x005f, B:11:0x0036, B:13:0x003c, B:18:0x0067, B:20:0x006c, B:31:0x0094, B:23:0x0073, B:24:0x0077, B:26:0x007d, B:28:0x008c, B:30:0x0090, B:10:0x0024), top: B:38:0x0004 }] */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x005e -> B:16:0x005f). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object obj2;
        ArrayList<Boolean> arrayList;
        Iterator it;
        eieu eieuVar;
        fcyl fcylVar = fcyl.a;
        try {
            if (this.f != 0) {
                ?? r1 = this.e;
                ?? r2 = this.d;
                ?? r3 = this.c;
                ?? r4 = this.b;
                obj2 = this.a;
                fctl.b(obj);
                ArrayList arrayList2 = r1;
                Iterator it2 = r2;
                eieu eieuVar2 = r4;
                arrayList2.add((Boolean) obj);
                arrayList = r3;
                it = it2;
                eieuVar = eieuVar2;
                if (it.hasNext()) {
                    eiju eijuVarB = ((bvoq) obj2).e.b((bvks) it.next());
                    this.a = obj2;
                    this.b = eieuVar;
                    this.c = arrayList;
                    this.d = it;
                    this.e = arrayList;
                    this.f = 1;
                    obj = fdxs.c(eijuVarB, this);
                    if (obj == fcylVar) {
                        return fcylVar;
                    }
                    r3 = arrayList;
                    arrayList2 = arrayList;
                    it2 = it;
                    eieuVar2 = eieuVar;
                    arrayList2.add((Boolean) obj);
                    arrayList = r3;
                    it = it2;
                    eieuVar = eieuVar2;
                    if (it.hasNext()) {
                        int i = 0;
                        if (!(arrayList instanceof Collection) || !arrayList.isEmpty()) {
                            for (Boolean bool : arrayList) {
                                bool.getClass();
                                if (bool.booleanValue() && (i = i + 1) < 0) {
                                    fcva.l();
                                }
                            }
                        }
                        Integer num = new Integer(i);
                        fczl.a(eieuVar, null);
                        return num;
                    }
                }
            } else {
                fctl.b(obj);
                List list = this.g;
                bvoq bvoqVar = this.h;
                eieu eieuVarH = eiiy.h("GaiaDevicePairingManagerImpl#deleteDesktopsByIds");
                obj2 = bvoqVar;
                arrayList = new ArrayList(fcva.p(list, 10));
                it = list.iterator();
                eieuVar = eieuVarH;
                if (it.hasNext()) {
                }
            }
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new bvoh(this.g, this.h, fcxyVar);
    }
}
