package defpackage;

import android.content.Context;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dsdu implements dsdm {
    public static final eksp a = eksp.c("GnpSdk");
    public final dxmn b;
    public final eygg c;
    public final Context d;
    public final diep e;
    public final dxml f;
    public final dxml g;
    public final dxml h;
    public final dxml i;
    private final fcyh j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dsdu(dxmn dxmnVar, eygg eyggVar, fcyh fcyhVar, Context context, Map map, diep diepVar) {
        dxmnVar.getClass();
        eyggVar.getClass();
        fcyhVar.getClass();
        context.getClass();
        diepVar.getClass();
        this.b = dxmnVar;
        this.c = eyggVar;
        this.j = fcyhVar;
        this.d = context;
        this.e = diepVar;
        Object obj = map.get("GK_ONEOFF_SYNC");
        if (obj == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        this.f = (dxml) obj;
        Object obj2 = map.get("GK_PERIODIC_SYNC");
        if (obj2 == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        this.g = (dxml) obj2;
        Object obj3 = map.get("GK_STORAGE_CLEANUP");
        if (obj3 == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        this.h = (dxml) obj3;
        this.i = (dxml) map.get("GK_PERMISSIONS_STATE_LOGGING");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dsdm
    public final Object a(fcxy fcxyVar) {
        Object objA = fdin.a(this.j, new dsdq(this, null), fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dsdm
    public final Object b(fcxy fcxyVar) {
        Object objA = fdin.a(this.j, new dsdr(this, null), fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(fcxy fcxyVar) throws Throwable {
        dsds dsdsVar;
        if (fcxyVar instanceof dsds) {
            dsdsVar = (dsds) fcxyVar;
            int i = dsdsVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dsdsVar.c = i - Integer.MIN_VALUE;
            } else {
                dsdsVar = new dsds(this, fcxyVar);
            }
        }
        dsds dsdsVar2 = dsdsVar;
        Object objB = dsdsVar2.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dsdsVar2.c;
        if (i2 == 0) {
            fctl.b(objB);
            if (fbdp.a.get().g()) {
                dxmn dxmnVar = this.b;
                dxml dxmlVar = this.f;
                dsdsVar2.c = 1;
                objB = dxmm.b(dxmnVar, dxmlVar, null, null, dsdsVar2, 14);
                if (objB == fcylVar) {
                    return fcylVar;
                }
            }
            return fctx.a;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        fctl.b(objB);
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x007a, code lost:
    
        if (r10 == r0) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(fcxy fcxyVar) throws Throwable {
        dsdt dsdtVar;
        dxml dxmlVar;
        if (fcxyVar instanceof dsdt) {
            dsdtVar = (dsdt) fcxyVar;
            int i = dsdtVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dsdtVar.c = i - Integer.MIN_VALUE;
            } else {
                dsdtVar = new dsdt(this, fcxyVar);
            }
        }
        dsdt dsdtVar2 = dsdtVar;
        Object objB = dsdtVar2.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dsdtVar2.c;
        if (i2 == 0) {
            fctl.b(objB);
            dxmn dxmnVar = this.b;
            dxml dxmlVar2 = this.g;
            dsdtVar2.c = 1;
            objB = dxmm.b(dxmnVar, dxmlVar2, null, null, dsdtVar2, 14);
            if (objB != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objB);
                return fctx.a;
            }
            fctl.b(objB);
            dxmlVar = this.i;
            if (dxmlVar != null && dske.a) {
                dxmn dxmnVar2 = this.b;
                dsdtVar2.c = 3;
                objB = dxmm.b(dxmnVar2, dxmlVar, null, null, dsdtVar2, 14);
            }
            return fctx.a;
        }
        fctl.b(objB);
        dxmn dxmnVar3 = this.b;
        dxml dxmlVar3 = this.h;
        dsdtVar2.c = 2;
        objB = dxmm.b(dxmnVar3, dxmlVar3, null, null, dsdtVar2, 14);
        if (objB != fcylVar) {
            dxmlVar = this.i;
            if (dxmlVar != null) {
                dxmn dxmnVar22 = this.b;
                dsdtVar2.c = 3;
                objB = dxmm.b(dxmnVar22, dxmlVar, null, null, dsdtVar2, 14);
            }
            return fctx.a;
        }
        return fcylVar;
    }
}
