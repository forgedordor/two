package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import j$.util.DesugarCollections;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dnli extends fcyz implements fdat {
    int a;
    final /* synthetic */ dnlv b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dnli(dnlv dnlvVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = dnlvVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dnli) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0081  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        dnjw dnjwVar;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i == 0) {
            ListenableFuture listenableFutureA = this.b.a.a();
            listenableFutureA.getClass();
            this.a = 1;
            obj = fdxs.c(listenableFutureA, this);
            if (obj == fcylVar) {
                return fcylVar;
            }
        }
        dnlv dnlvVar = this.b;
        dnnj dnnjVar = (dnnj) obj;
        Map mapUnmodifiableMap = DesugarCollections.unmodifiableMap(dnnjVar.b);
        mapUnmodifiableMap.getClass();
        dnlvVar.c.putAll(mapUnmodifiableMap);
        Map mapUnmodifiableMap2 = DesugarCollections.unmodifiableMap(dnnjVar.c);
        mapUnmodifiableMap2.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap(fcwa.a(mapUnmodifiableMap2.size()));
        for (Map.Entry entry : mapUnmodifiableMap2.entrySet()) {
            Object key = entry.getKey();
            dnng dnngVar = (dnng) entry.getValue();
            dnngVar.getClass();
            String str = dnngVar.c;
            dnjz dnjzVar = null;
            if (str == null) {
                dnjwVar = null;
            } else {
                if (str.length() == 0) {
                    str = null;
                }
                if (str != null) {
                    fctc fctcVar = dnjw.a;
                    dnjwVar = (dnjw) Enum.valueOf(dnjw.class, str);
                }
            }
            String str2 = dnngVar.d;
            if (str2 != null) {
                if (str2.length() == 0) {
                    str2 = null;
                }
                if (str2 != null) {
                    fctc fctcVar2 = dnjz.a;
                    dnjzVar = (dnjz) Enum.valueOf(dnjz.class, str2);
                }
            }
            linkedHashMap.put(key, new dnlh(dnjwVar, dnjzVar));
        }
        dnlvVar.d.putAll(linkedHashMap);
        dnlvVar.b = true;
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new dnli(this.b, fcxyVar);
    }
}
