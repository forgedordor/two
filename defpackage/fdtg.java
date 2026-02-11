package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final /* synthetic */ class fdtg {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final fduj a(fdpl fdplVar, fdjx fdjxVar, fdus fdusVar, int i) {
        fduq fduqVarC = c(fdplVar, i);
        int i2 = fduqVarC.b;
        int i3 = fduqVarC.d;
        fcyh fcyhVar = fduqVarC.c;
        fdpl fdplVar2 = fduqVarC.a;
        fdue fdueVarD = fdun.d(i, i2, i3);
        d(fdjxVar, fcyhVar, fdplVar2, fdueVarD, fdusVar, fdun.a);
        return new fdug(fdueVarD);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final fdvc b(fdpl fdplVar, fdjx fdjxVar, fdus fdusVar, Object obj) {
        fduq fduqVarC = c(fdplVar, 1);
        fcyh fcyhVar = fduqVarC.c;
        fdpl fdplVar2 = fduqVarC.a;
        fduf fdufVarA = fdvf.a(obj);
        d(fdjxVar, fcyhVar, fdplVar2, fdufVarA, fdusVar, obj);
        return new fduh(fdufVarA);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final fduq c(fdpl fdplVar, int i) {
        fdvt fdvtVar;
        fdpl fdplVarF;
        boolean z = fdkb.a;
        int i2 = fdoa.e;
        boolean z2 = fdplVar instanceof fdvt;
        int iF = fddu.f(i, fdnz.a) - i;
        if (!z2 || (fdplVarF = (fdvtVar = (fdvt) fdplVar).f()) == null) {
            return new fduq(fdplVar, iF, 1, fcyi.a);
        }
        int i3 = fdvtVar.b;
        if (i3 != -3 && i3 != -2 && i3 != 0) {
            iF = i3;
        } else if (fdvtVar.c == 1) {
            if (i3 == 0) {
                iF = 0;
            }
        } else if (i == 0) {
            iF = 1;
        }
        return new fduq(fdplVarF, iF, fdvtVar.c, fdvtVar.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final void d(fdjx fdjxVar, fcyh fcyhVar, fdpl fdplVar, fdue fdueVar, fdus fdusVar, Object obj) {
        fdin.c(fdjxVar, fcyhVar, fdbq.f(fdusVar, fdur.a) ? fdjz.a : fdjz.d, new fdtf(fdusVar, fdplVar, fdueVar, obj, null));
    }
}
