package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class gun {
    private final feav a = new feaz();
    private final hox b = new hpl(null, hsi.a);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void e(guk gukVar) {
        this.b.b(gukVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final guk a() {
        return (guk) this.b.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r8v0, resolved type: gul */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(gul gulVar, fcxy fcxyVar) throws Throwable {
        gum gumVar;
        feav feavVar;
        gul gulVar2;
        Throwable th;
        feav feavVar2;
        if (fcxyVar instanceof gum) {
            gumVar = (gum) fcxyVar;
            int i = gumVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                gumVar.c = i - Integer.MIN_VALUE;
            } else {
                gumVar = new gum(this, fcxyVar);
            }
        }
        Object obj = gumVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = gumVar.c;
        try {
            try {
                if (i2 == 0) {
                    fctl.b(obj);
                    feavVar = this.a;
                    gumVar.e = gulVar;
                    gumVar.f = (feaz) feavVar;
                    gumVar.c = 1;
                    gulVar2 = gulVar;
                    if (feavVar.b(gumVar) != fcylVar) {
                    }
                    return fcylVar;
                }
                if (i2 != 1) {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    gum gumVar2 = gumVar.d;
                    feavVar2 = gumVar.f;
                    gul gulVar3 = gumVar.e;
                    try {
                        fctl.b(obj);
                        e(null);
                        feavVar2.d();
                        return obj;
                    } catch (Throwable th2) {
                        th = th2;
                        e(null);
                        throw th;
                    }
                }
                feaz feazVar = gumVar.f;
                gul gulVar4 = gumVar.e;
                fctl.b(obj);
                feavVar = feazVar;
                gulVar2 = gulVar4;
                gumVar.e = gulVar2;
                gumVar.f = (feaz) feavVar;
                gumVar.d = gumVar;
                gumVar.c = 2;
                fdiu fdiuVar = new fdiu(fcym.c(gumVar), 1);
                fdiuVar.B();
                e(new guk(gulVar2, fdiuVar));
                Object objM = fdiuVar.m();
                if (objM == fcylVar) {
                    gumVar.getClass();
                }
                if (objM != fcylVar) {
                    feav feavVar3 = feavVar;
                    obj = objM;
                    feavVar2 = feavVar3;
                    e(null);
                    feavVar2.d();
                    return obj;
                }
                return fcylVar;
            } catch (Throwable th3) {
                th = th3;
                e(null);
                throw th;
            }
        } catch (Throwable th4) {
            gulVar.d();
            throw th4;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object c(String str, String str2, boolean z, int i, fcxy fcxyVar) {
        return b(new gul(str, str2, z, i), fcxyVar);
    }
}
