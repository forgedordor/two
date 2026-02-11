package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fdyf {
    public static final fdzi a = new fdzi("UNDEFINED");
    public static final fdzi b = new fdzi("REUSABLE_CLAIMED");

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007d A[Catch: all -> 0x0097, DONT_GENERATE, TryCatch #0 {all -> 0x0097, blocks: (B:13:0x003c, B:15:0x004a, B:17:0x0050, B:28:0x0080, B:18:0x005c, B:20:0x006c, B:25:0x0077, B:27:0x007d, B:34:0x008d, B:37:0x0096, B:36:0x0093, B:23:0x0072), top: B:47:0x003c, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(fcxy fcxyVar, Object obj) {
        if (!(fcxyVar instanceof fdye)) {
            fcxyVar.w(obj);
            return;
        }
        fdye fdyeVar = (fdye) fcxyVar;
        Object objB = fdji.b(obj);
        fdjq fdjqVar = fdyeVar.a;
        if (c(fdjqVar, fdyeVar.u())) {
            fdyeVar.c = objB;
            fdyeVar.e = 1;
            b(fdjqVar, fdyeVar.u(), fdyeVar);
            return;
        }
        boolean z = fdkb.a;
        ThreadLocal threadLocal = fdmw.a;
        fdkw fdkwVarA = fdmw.a();
        if (fdkwVarA.q()) {
            fdyeVar.c = objB;
            fdyeVar.e = 1;
            fdkwVarA.o(fdyeVar);
            return;
        }
        fdkwVarA.p(true);
        try {
            fdlr fdlrVar = (fdlr) fdyeVar.u().get(fdlr.c);
            if (fdlrVar == null || fdlrVar.v()) {
                fcxy fcxyVar2 = fdyeVar.b;
                Object obj2 = fdyeVar.d;
                fcyh fcyhVarU = fcxyVar2.u();
                Object objB2 = fdzp.b(fcyhVarU, obj2);
                fdnc fdncVarC = objB2 != fdzp.a ? fdjn.c(fcxyVar2, fcyhVarU, objB2) : null;
                try {
                    fcxyVar2.w(obj);
                } finally {
                    if (fdncVarC == null || fdncVarC.W()) {
                        fdzp.c(fcyhVarU, objB2);
                    }
                }
            } else {
                fdyeVar.w(fctl.a(fdlrVar.p()));
            }
            while (fdkwVarA.s()) {
            }
        } catch (Throwable th) {
            try {
                fdyeVar.K(th);
            } finally {
                fdkwVarA.n(true);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void b(fdjq fdjqVar, fcyh fcyhVar, Runnable runnable) {
        try {
            fdjqVar.a(fcyhVar, runnable);
        } catch (Throwable th) {
            throw new fdkl(th, fdjqVar, fcyhVar);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean c(fdjq fdjqVar, fcyh fcyhVar) throws fdkl {
        try {
            return fdjqVar.ey(fcyhVar);
        } catch (Throwable th) {
            throw new fdkl(th, fdjqVar, fcyhVar);
        }
    }
}
