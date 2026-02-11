package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bvpo {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Object obj, int i, fdat fdatVar, fcxy fcxyVar) throws Throwable {
        bvpl bvplVar;
        Throwable th;
        bvpp bvppVar;
        if (fcxyVar instanceof bvpl) {
            bvplVar = (bvpl) fcxyVar;
            int i2 = bvplVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bvplVar.c = i2 - Integer.MIN_VALUE;
            } else {
                bvplVar = new bvpl(this, fcxyVar);
            }
        }
        Object obj2 = bvplVar.a;
        Object obj3 = fcyl.a;
        int i3 = bvplVar.c;
        if (i3 == 0) {
            fctl.b(obj2);
            bvpp bvppVar2 = new bvpp(i);
            try {
                bvplVar.d = bvppVar2;
                bvplVar.c = 1;
                Object objA = fdatVar.a(obj, bvplVar);
                return objA == obj3 ? obj3 : objA;
            } catch (Throwable th2) {
                th = th2;
                bvppVar = bvppVar2;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bvppVar = bvplVar.d;
            try {
                fctl.b(obj2);
                return obj2;
            } catch (Throwable th3) {
                th = th3;
            }
        }
        throw bvppVar.initCause(th);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(int i, fdap fdapVar, fcxy fcxyVar) throws Throwable {
        bvpm bvpmVar;
        Throwable th;
        bvpp bvppVar;
        if (fcxyVar instanceof bvpm) {
            bvpmVar = (bvpm) fcxyVar;
            int i2 = bvpmVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bvpmVar.c = i2 - Integer.MIN_VALUE;
            } else {
                bvpmVar = new bvpm(this, fcxyVar);
            }
        }
        Object obj = bvpmVar.a;
        fcyl fcylVar = fcyl.a;
        int i3 = bvpmVar.c;
        if (i3 == 0) {
            fctl.b(obj);
            bvpp bvppVar2 = new bvpp(i);
            try {
                bvpmVar.d = bvppVar2;
                bvpmVar.c = 1;
                if (fdapVar.invoke(bvpmVar) == fcylVar) {
                    return fcylVar;
                }
            } catch (Throwable th2) {
                th = th2;
                bvppVar = bvppVar2;
                throw bvppVar.initCause(th);
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bvppVar = bvpmVar.d;
            try {
                fctl.b(obj);
            } catch (Throwable th3) {
                th = th3;
                throw bvppVar.initCause(th);
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Object obj, int i, fdat fdatVar, fcxy fcxyVar) throws Throwable {
        bvpn bvpnVar;
        Throwable th;
        bvpp bvppVar;
        if (fcxyVar instanceof bvpn) {
            bvpnVar = (bvpn) fcxyVar;
            int i2 = bvpnVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bvpnVar.c = i2 - Integer.MIN_VALUE;
            } else {
                bvpnVar = new bvpn(this, fcxyVar);
            }
        }
        Object obj2 = bvpnVar.a;
        Object obj3 = fcyl.a;
        int i3 = bvpnVar.c;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bvppVar = bvpnVar.d;
            try {
                fctl.b(obj2);
                return fctx.a;
            } catch (Throwable th2) {
                th = th2;
                throw bvppVar.initCause(th);
            }
        }
        fctl.b(obj2);
        bvpp bvppVar2 = new bvpp(i);
        try {
            bvpnVar.d = bvppVar2;
            bvpnVar.c = 1;
            if (fdatVar.a(obj, bvpnVar) == obj3) {
                return obj3;
            }
            return fctx.a;
        } catch (Throwable th3) {
            th = th3;
            bvppVar = bvppVar2;
            throw bvppVar.initCause(th);
        }
    }
}
