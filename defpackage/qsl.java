package defpackage;

import android.content.Context;

/* compiled from: PG */
/* loaded from: classes.dex */
final class qsl extends fcyz implements fdat {
    Object a;
    int b;
    int c;
    final /* synthetic */ fdau d;
    final /* synthetic */ Context e;
    final /* synthetic */ qrz f;
    final /* synthetic */ String g = "fonts/";
    final /* synthetic */ String h = "__LottieInternalDefaultCacheKey__";
    final /* synthetic */ hox i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qsl(fdau fdauVar, Context context, qrz qrzVar, hox hoxVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.d = fdauVar;
        this.e = context;
        this.f = qrzVar;
        this.i = hoxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((qsl) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Duplicate block (B:38:0x00a8) to fix multi-entry loop: BACK_EDGE: B:38:0x00a8 -> B:12:0x0027 */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0059, code lost:
    
        if (((java.lang.Boolean) r14).booleanValue() == false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0090, code lost:
    
        if (r14 == r1) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ba A[ADDED_TO_REGION] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0090 -> B:45:0x0093). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        int i;
        Object obj2;
        hox hoxVar;
        Object th;
        qsl qslVar;
        fcyl fcylVar = fcyl.a;
        int i2 = this.c;
        if (i2 == 0) {
            fctl.b(obj);
            i = 0;
            obj2 = null;
            if (!((Boolean) qsm.a(this.i).a.a()).booleanValue()) {
            }
            hoxVar = this.i;
            if (!qsm.a(hoxVar).f()) {
                qsm.a(hoxVar).e((Throwable) obj2);
            }
            return fctx.a;
        }
        if (i2 != 1) {
            int i3 = this.b;
            Object obj3 = this.a;
            try {
                fctl.b(obj);
                qslVar = this;
            } catch (Throwable th2) {
                i = i3 + 1;
                obj2 = th2;
            }
            try {
            } catch (Throwable th3) {
                th = th3;
                Object obj4 = th;
                i = i3 + 1;
                obj2 = obj4;
                if (!((Boolean) qsm.a(this.i).a.a()).booleanValue()) {
                }
                hoxVar = this.i;
                if (!qsm.a(hoxVar).f()) {
                }
                return fctx.a;
            }
            qsm.a(qslVar.i).d((qnm) obj);
            int i4 = i3;
            obj2 = obj3;
            i = i4;
            if (!((Boolean) qsm.a(this.i).a.a()).booleanValue()) {
                if (i != 0) {
                    fdau fdauVar = this.d;
                    Integer num = new Integer(i);
                    obj2.getClass();
                    this.a = obj2;
                    this.b = i;
                    this.c = 1;
                    obj = fdauVar.a(num, obj2, this);
                    if (obj == fcylVar) {
                    }
                } else {
                    Object obj5 = obj2;
                    i3 = i;
                    obj3 = obj5;
                    try {
                    } catch (Throwable th4) {
                        th = th4;
                        Object obj42 = th;
                        i = i3 + 1;
                        obj2 = obj42;
                        if (!((Boolean) qsm.a(this.i).a.a()).booleanValue()) {
                        }
                        hoxVar = this.i;
                        if (!qsm.a(hoxVar).f()) {
                        }
                        return fctx.a;
                    }
                    Context context = this.e;
                    qrz qrzVar = this.f;
                    String strC = qsm.c(null);
                    String strC2 = qsm.c(this.g);
                    String str = ".ttf";
                    if (!fdgn.H(".ttf")) {
                        if (!fdgn.t(".ttf", ".")) {
                            str = "..ttf";
                        }
                    }
                    String str2 = str;
                    String str3 = this.h;
                    this.a = obj3;
                    this.b = i3;
                    this.c = 2;
                    qslVar = this;
                    obj = qsm.b(context, qrzVar, strC, strC2, str2, str3, qslVar);
                }
                return fcylVar;
            }
            hoxVar = this.i;
            if (!qsm.a(hoxVar).f() && obj2 != null) {
                qsm.a(hoxVar).e((Throwable) obj2);
            }
            return fctx.a;
        }
        i = this.b;
        obj2 = this.a;
        fctl.b(obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new qsl(this.d, this.e, this.f, this.i, fcxyVar);
    }
}
