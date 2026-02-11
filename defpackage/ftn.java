package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class ftn {
    private final feav a = new feaz();
    private final hox b = new hpl(null, hsi.a);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void c(ftl ftlVar) {
        this.b.b(ftlVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ftl a() {
        return (ftl) this.b.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r8v0, resolved type: java.lang.String */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(String str, int i, fcxy fcxyVar) throws Throwable {
        ftm ftmVar;
        feav feavVar;
        String str2;
        Throwable th;
        feav feavVar2;
        if (fcxyVar instanceof ftm) {
            ftmVar = (ftm) fcxyVar;
            int i2 = ftmVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ftmVar.c = i2 - Integer.MIN_VALUE;
            } else {
                ftmVar = new ftm(this, fcxyVar);
            }
        }
        Object obj = ftmVar.a;
        fcyl fcylVar = fcyl.a;
        int i3 = ftmVar.c;
        try {
            try {
                if (i3 == 0) {
                    fctl.b(obj);
                    feavVar = this.a;
                    ftmVar.d = str;
                    ftmVar.f = i;
                    ftmVar.e = (feaz) feavVar;
                    ftmVar.c = 1;
                    str2 = str;
                    if (feavVar.b(ftmVar) != fcylVar) {
                    }
                    return fcylVar;
                }
                if (i3 != 1) {
                    if (i3 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    feavVar2 = ftmVar.e;
                    try {
                        fctl.b(obj);
                        c(null);
                        feavVar2.d();
                        return obj;
                    } catch (Throwable th2) {
                        th = th2;
                        c(null);
                        throw th;
                    }
                }
                feaz feazVar = ftmVar.e;
                i = ftmVar.f;
                String str3 = ftmVar.d;
                fctl.b(obj);
                feavVar = feazVar;
                str2 = str3;
                ftmVar.d = str2;
                ftmVar.f = i;
                ftmVar.e = (feaz) feavVar;
                ftmVar.c = 2;
                fdiu fdiuVar = new fdiu(fcym.c(ftmVar), 1);
                fdiuVar.B();
                c(new ftl(str2, i, fdiuVar));
                Object objM = fdiuVar.m();
                if (objM != fcylVar) {
                    feav feavVar3 = feavVar;
                    obj = objM;
                    feavVar2 = feavVar3;
                    c(null);
                    feavVar2.d();
                    return obj;
                }
                return fcylVar;
            } catch (Throwable th3) {
                th = th3;
                c(null);
                throw th;
            }
        } catch (Throwable th4) {
            str.d();
            throw th4;
        }
    }
}
