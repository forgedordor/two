package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fdor {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final fdou a(fdjx fdjxVar, fcyh fcyhVar, int i, fdat fdatVar) {
        return c(fdjxVar, fcyhVar, i, 1, fdjz.a, fdatVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:29:0x001f */
    /* JADX DEBUG: Multi-variable search result rejected for r5v5, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(fdos fdosVar, fdae fdaeVar, fcxy fcxyVar) throws Throwable {
        fdop fdopVar;
        if (fcxyVar instanceof fdop) {
            fdopVar = (fdop) fcxyVar;
            int i = fdopVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                fdopVar.c = i - Integer.MIN_VALUE;
            } else {
                fdopVar = new fdop(fcxyVar);
            }
        }
        Object obj = fdopVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = fdopVar.c;
        try {
            if (i2 == 0) {
                fctl.b(obj);
                if (fdopVar.u().get(fdlr.c) != fdosVar) {
                    throw new IllegalStateException("awaitClose() can only be invoked from the producer context");
                }
                fdopVar.a = fdaeVar;
                fdopVar.c = 1;
                fdiu fdiuVar = new fdiu(fcym.c(fdopVar), 1);
                fdiuVar.B();
                fdosVar.b.d(new fdoq(fdiuVar));
                fdaeVar = fdaeVar;
                if (fdiuVar.m() == fcylVar) {
                    return fcylVar;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Object obj2 = fdopVar.a;
                fctl.b(obj);
                fdaeVar = obj2;
            }
            fdaeVar.invoke();
            return fctx.a;
        } catch (Throwable th) {
            fdaeVar.invoke();
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final fdou c(fdjx fdjxVar, fcyh fcyhVar, int i, int i2, fdjz fdjzVar, fdat fdatVar) {
        fdos fdosVar = new fdos(fdjn.b(fdjxVar, fcyhVar), fdod.a(i, i2, 4));
        fdjzVar.a(fdatVar, fdosVar, fdosVar);
        return fdosVar;
    }
}
