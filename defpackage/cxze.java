package defpackage;

import android.content.Context;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cxze {
    public static final cxzf a = new cxzf();
    private static final ekrg f = ekrg.c("com/google/android/apps/messaging/ui/debug/cloudstore/analysisui/data/CmsServerData");
    public final axky b;
    public final Context c;
    public final fcyh d;
    public final fdkf e;
    private final fdjx g;

    /* compiled from: PG */
    public interface a {
        cpmc fr();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cxze(axky axkyVar, Context context, fcyh fcyhVar, fdjx fdjxVar) {
        axkyVar.getClass();
        context.getClass();
        fcyhVar.getClass();
        fdjxVar.getClass();
        this.b = axkyVar;
        this.c = context;
        this.d = fcyhVar;
        this.g = fdjxVar;
        this.e = fdin.b(fdjxVar, eicg.a(fcyi.a), fdjz.b, new cxzx(null, this));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static /* synthetic */ Object b(cxze cxzeVar, fdap fdapVar, fcxy fcxyVar) {
        long j = fdhi.a;
        return cxzeVar.a(5, fdhk.f(1, fdhl.d), fdapVar, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:22:0x0056 */
    /* JADX DEBUG: Multi-variable search result rejected for r11v1, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r11v3, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r11v6, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r11v7, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00b5, code lost:
    
        if (defpackage.fdkj.d(r9, r1) == r3) goto L42;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0078 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00cd A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ce A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00b5 -> B:18:0x0046). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(int i, long j, fdap fdapVar, fcxy fcxyVar) throws Throwable {
        cxzw cxzwVar;
        cxzw cxzwVar2;
        fdap fdapVar2;
        long j2;
        cxzw cxzwVar3;
        int i2;
        int i3;
        Object objInvoke;
        Object obj;
        long j3;
        int i4;
        fbtf e;
        fdap fdapVar3;
        if (fcxyVar instanceof cxzw) {
            cxzwVar = (cxzw) fcxyVar;
            int i5 = cxzwVar.g;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                cxzwVar.g = i5 - Integer.MIN_VALUE;
            } else {
                cxzwVar = new cxzw(this, fcxyVar);
            }
        }
        Object obj2 = cxzwVar.e;
        fcyl fcylVar = fcyl.a;
        int i6 = cxzwVar.g;
        if (i6 == 0) {
            fctl.b(obj2);
            int i7 = i - 1;
            if (i7 >= 0) {
                j2 = j;
                cxzwVar3 = cxzwVar;
                i2 = 0;
                fdapVar2 = fdapVar;
                i3 = i7;
                cxzwVar3.b = fdapVar2;
                cxzwVar3.a = j2;
                cxzwVar3.c = i2;
                cxzwVar3.d = i3;
                cxzwVar3.g = 1;
                Object objInvoke2 = fdapVar2.invoke(cxzwVar3);
                if (objInvoke2 != fcylVar) {
                }
            } else {
                cxzwVar2 = cxzwVar;
                fdapVar2 = fdapVar;
                cxzwVar2.b = null;
                cxzwVar2.g = 3;
                objInvoke = fdapVar2.invoke(cxzwVar2);
                if (objInvoke == fcylVar) {
                }
            }
        } else if (i6 == 1) {
            i3 = cxzwVar.d;
            i4 = cxzwVar.c;
            j3 = cxzwVar.a;
            obj = cxzwVar.b;
            try {
                fctl.b(obj2);
                return obj2;
            } catch (fbtf e2) {
                e = e2;
                ekrw ekrwVarJ = f.j();
                ekrwVarJ.X(eksq.a, "BugleCms");
                ((ekrd) ((ekrd) ekrwVarJ).g(e).h("com/google/android/apps/messaging/ui/debug/cloudstore/analysisui/data/CmsServerData", "retryGrpcExceptions-dWUq8MI", 159, "CmsServerData.kt")).r("Retrying RPC failure. Attempt %s", i4);
                cxzwVar.b = obj;
                cxzwVar.a = j3;
                cxzwVar.c = i4;
                cxzwVar.d = i3;
                cxzwVar.g = 2;
                fdapVar3 = obj;
            }
        } else {
            if (i6 != 2) {
                if (i6 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(obj2);
                return obj2;
            }
            i3 = cxzwVar.d;
            i4 = cxzwVar.c;
            j3 = cxzwVar.a;
            Object obj3 = cxzwVar.b;
            fctl.b(obj2);
            fdapVar3 = obj3;
            cxzwVar2 = cxzwVar;
            fdapVar2 = fdapVar3;
            if (i4 != i3) {
                i2 = i4 + 1;
                j2 = j3;
                cxzwVar3 = cxzwVar2;
                try {
                } catch (fbtf e3) {
                    e = e3;
                    int i8 = i2;
                    obj = fdapVar2;
                    cxzwVar = cxzwVar3;
                    j3 = j2;
                    i4 = i8;
                    ekrw ekrwVarJ2 = f.j();
                    ekrwVarJ2.X(eksq.a, "BugleCms");
                    ((ekrd) ((ekrd) ekrwVarJ2).g(e).h("com/google/android/apps/messaging/ui/debug/cloudstore/analysisui/data/CmsServerData", "retryGrpcExceptions-dWUq8MI", 159, "CmsServerData.kt")).r("Retrying RPC failure. Attempt %s", i4);
                    cxzwVar.b = obj;
                    cxzwVar.a = j3;
                    cxzwVar.c = i4;
                    cxzwVar.d = i3;
                    cxzwVar.g = 2;
                    fdapVar3 = obj;
                }
                cxzwVar3.b = fdapVar2;
                cxzwVar3.a = j2;
                cxzwVar3.c = i2;
                cxzwVar3.d = i3;
                cxzwVar3.g = 1;
                Object objInvoke22 = fdapVar2.invoke(cxzwVar3);
                return objInvoke22 != fcylVar ? fcylVar : objInvoke22;
            }
            cxzwVar2.b = null;
            cxzwVar2.g = 3;
            objInvoke = fdapVar2.invoke(cxzwVar2);
            if (objInvoke == fcylVar) {
                return objInvoke;
            }
        }
    }
}
