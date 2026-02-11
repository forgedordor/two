package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import j$.util.DesugarCollections;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class ajcf extends fcyz implements fdat {
    Object a;
    Object b;
    int c;
    final /* synthetic */ ajcg d;
    final /* synthetic */ int e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ajcf(ajcg ajcgVar, int i, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.d = ajcgVar;
        this.e = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ajcf) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ba  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        efwo efwoVar;
        String str;
        String str2;
        efwo efwoVar2;
        ajcn ajcnVar;
        ajcn ajcnVar2;
        int iIntValue;
        int iA;
        fcyl fcylVar = fcyl.a;
        int i = this.c;
        if (i == 0) {
            fctl.b(obj);
            ajcg ajcgVar = this.d;
            int i2 = this.e;
            this.c = 1;
            obj = ajcgVar.a(i2, this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            if (i == 2) {
                efwoVar = (efwo) this.a;
                fctl.b(obj);
                str = ((egbe) obj).b().c;
                str.getClass();
                if (!fdbq.f(str, "pseudonymous")) {
                    ajcg ajcgVar2 = this.d;
                    this.a = efwoVar;
                    this.b = str;
                    this.c = 3;
                    Object objB = ajcgVar2.b.b(this);
                    if (objB != fcylVar) {
                        efwo efwoVar3 = efwoVar;
                        str2 = str;
                        obj = objB;
                        efwoVar2 = efwoVar3;
                        ajcnVar = (ajcn) ((Map) obj).get(new Integer(efwoVar2.a()));
                        if (ajcnVar != null) {
                        }
                    }
                    return fcylVar;
                }
                return fctx.a;
            }
            if (i == 3) {
                str2 = (String) this.b;
                efwoVar2 = (efwo) this.a;
                fctl.b(obj);
                ajcnVar = (ajcn) ((Map) obj).get(new Integer(efwoVar2.a()));
                if (ajcnVar != null) {
                    ajcg ajcgVar3 = this.d;
                    this.a = str2;
                    this.b = ajcnVar;
                    this.c = 4;
                    Object objC = ajcgVar3.b.c(this);
                    if (objC != fcylVar) {
                        ajcnVar2 = ajcnVar;
                        obj = objC;
                        iIntValue = ((Number) obj).intValue();
                        ajcg ajcgVar4 = this.d;
                        ajcd ajcdVar = ajcgVar4.d;
                        iA = ajcdVar.a();
                        if (iA >= iIntValue) {
                        }
                    }
                    return fcylVar;
                }
                return fctx.a;
            }
            ajcnVar2 = (ajcn) this.b;
            str2 = (String) this.a;
            fctl.b(obj);
            iIntValue = ((Number) obj).intValue();
            ajcg ajcgVar42 = this.d;
            ajcd ajcdVar2 = ajcgVar42.d;
            iA = ajcdVar2.a();
            if (iA >= iIntValue) {
                int iA2 = ajcdVar2.a() - 3;
                Map mapUnmodifiableMap = DesugarCollections.unmodifiableMap(ajcnVar2.c);
                mapUnmodifiableMap.getClass();
                for (Map.Entry entry : mapUnmodifiableMap.entrySet()) {
                    int iF = fddu.f(iA2, iIntValue);
                    Integer num = (Integer) entry.getKey();
                    ajcp ajcpVar = (ajcp) entry.getValue();
                    num.getClass();
                    int iIntValue2 = num.intValue();
                    if (iF <= iIntValue2 && iIntValue2 <= iA) {
                        ajch ajchVar = ajcgVar42.c;
                        int iIntValue3 = num.intValue();
                        ajcpVar.getClass();
                        ajchVar.a(iIntValue3, str2, ajcnVar2, ajcpVar);
                    }
                }
                ajcgVar42.b.e(this.e, 0);
                return fctx.a;
            }
            return fctx.a;
        }
        fctl.b(obj);
        efwo efwoVar4 = (efwo) obj;
        if (efwoVar4 != null) {
            ListenableFuture listenableFutureC = this.d.a.c(efwoVar4);
            this.a = efwoVar4;
            this.c = 2;
            Object objC2 = fdxs.c(listenableFutureC, this);
            if (objC2 != fcylVar) {
                efwoVar = efwoVar4;
                obj = objC2;
                str = ((egbe) obj).b().c;
                str.getClass();
                if (!fdbq.f(str, "pseudonymous")) {
                }
            }
            return fcylVar;
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new ajcf(this.d, this.e, fcxyVar);
    }
}
