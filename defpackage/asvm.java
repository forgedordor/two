package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class asvm extends fcyz implements fdat {
    Object a;
    Object b;
    Object c;
    int d;
    final /* synthetic */ List e;
    final /* synthetic */ asvn f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public asvm(List list, asvn asvnVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.e = list;
        this.f = asvnVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((asvm) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x004f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0043 -> B:11:0x0044). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Iterator it;
        LinkedHashMap linkedHashMap;
        fcyl fcylVar = fcyl.a;
        if (this.d != 0) {
            ?? r1 = this.c;
            ?? r2 = this.b;
            ?? r3 = this.a;
            fctl.b(obj);
            LinkedHashMap linkedHashMap2 = r1;
            Iterator it2 = r2;
            obj.getClass();
            linkedHashMap2.putAll((Map) obj);
            linkedHashMap = r3;
            it = it2;
            if (it.hasNext()) {
                eiju eijuVarA = this.f.a.a((List) it.next());
                this.a = linkedHashMap;
                this.b = it;
                this.c = linkedHashMap;
                this.d = 1;
                obj = fdxs.c(eijuVarA, this);
                if (obj == fcylVar) {
                    return fcylVar;
                }
                r3 = linkedHashMap;
                linkedHashMap2 = linkedHashMap;
                it2 = it;
                obj.getClass();
                linkedHashMap2.putAll((Map) obj);
                linkedHashMap = r3;
                it = it2;
                if (it.hasNext()) {
                    return linkedHashMap;
                }
            }
        } else {
            fctl.b(obj);
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            it = this.e.iterator();
            linkedHashMap = linkedHashMap3;
            if (it.hasNext()) {
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new asvm(this.e, this.f, fcxyVar);
    }
}
