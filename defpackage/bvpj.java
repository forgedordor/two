package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bvpj {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(int i, fdap fdapVar, fcxy fcxyVar) throws Throwable {
        bvpg bvpgVar;
        Throwable th;
        bvpk bvpkVar;
        if (fcxyVar instanceof bvpg) {
            bvpgVar = (bvpg) fcxyVar;
            int i2 = bvpgVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bvpgVar.c = i2 - Integer.MIN_VALUE;
            } else {
                bvpgVar = new bvpg(this, fcxyVar);
            }
        }
        Object obj = bvpgVar.a;
        fcyl fcylVar = fcyl.a;
        int i3 = bvpgVar.c;
        if (i3 == 0) {
            fctl.b(obj);
            bvpk bvpkVar2 = new bvpk(i);
            try {
                bvpgVar.d = bvpkVar2;
                bvpgVar.c = 1;
                Object objInvoke = fdapVar.invoke(bvpgVar);
                return objInvoke == fcylVar ? fcylVar : objInvoke;
            } catch (Throwable th2) {
                th = th2;
                bvpkVar = bvpkVar2;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bvpkVar = bvpgVar.d;
            try {
                fctl.b(obj);
                return obj;
            } catch (Throwable th3) {
                th = th3;
            }
        }
        throw bvpkVar.initCause(th);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj, int i, fdat fdatVar, fcxy fcxyVar) throws Throwable {
        bvph bvphVar;
        Throwable th;
        bvpk bvpkVar;
        if (fcxyVar instanceof bvph) {
            bvphVar = (bvph) fcxyVar;
            int i2 = bvphVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bvphVar.c = i2 - Integer.MIN_VALUE;
            } else {
                bvphVar = new bvph(this, fcxyVar);
            }
        }
        Object obj2 = bvphVar.a;
        Object obj3 = fcyl.a;
        int i3 = bvphVar.c;
        if (i3 == 0) {
            fctl.b(obj2);
            bvpk bvpkVar2 = new bvpk(i);
            try {
                bvphVar.d = bvpkVar2;
                bvphVar.c = 1;
                Object objA = fdatVar.a(obj, bvphVar);
                return objA == obj3 ? obj3 : objA;
            } catch (Throwable th2) {
                th = th2;
                bvpkVar = bvpkVar2;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bvpkVar = bvphVar.d;
            try {
                fctl.b(obj2);
                return obj2;
            } catch (Throwable th3) {
                th = th3;
            }
        }
        throw bvpkVar.initCause(th);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(int i, fdap fdapVar, fcxy fcxyVar) throws Throwable {
        bvpi bvpiVar;
        Throwable th;
        bvpk bvpkVar;
        if (fcxyVar instanceof bvpi) {
            bvpiVar = (bvpi) fcxyVar;
            int i2 = bvpiVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bvpiVar.c = i2 - Integer.MIN_VALUE;
            } else {
                bvpiVar = new bvpi(this, fcxyVar);
            }
        }
        Object obj = bvpiVar.a;
        fcyl fcylVar = fcyl.a;
        int i3 = bvpiVar.c;
        if (i3 == 0) {
            fctl.b(obj);
            bvpk bvpkVar2 = new bvpk(i);
            try {
                bvpiVar.d = bvpkVar2;
                bvpiVar.c = 1;
                if (fdapVar.invoke(bvpiVar) == fcylVar) {
                    return fcylVar;
                }
            } catch (Throwable th2) {
                th = th2;
                bvpkVar = bvpkVar2;
                throw bvpkVar.initCause(th);
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bvpkVar = bvpiVar.d;
            try {
                fctl.b(obj);
            } catch (Throwable th3) {
                th = th3;
                throw bvpkVar.initCause(th);
            }
        }
        return fctx.a;
    }
}
