package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class jrg {
    public final int a;
    public float b;
    private final fdat c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public jrg(int i, fdat fdatVar) {
        this.a = i;
        this.c = fdatVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int a(int i) {
        return fddu.i(i - fdcu.b(this.b), 0, this.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(float f, fcxy fcxyVar) throws Throwable {
        jrf jrfVar;
        if (fcxyVar instanceof jrf) {
            jrfVar = (jrf) fcxyVar;
            int i = jrfVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                jrfVar.c = i - Integer.MIN_VALUE;
            } else {
                jrfVar = new jrf(this, fcxyVar);
            }
        }
        Object objA = jrfVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = jrfVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            fdat fdatVar = this.c;
            Float f2 = new Float(f);
            jrfVar.c = 1;
            objA = fdatVar.a(f2, jrfVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        this.b += ((Number) objA).floatValue();
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object c(float f, fcxy fcxyVar) throws Throwable {
        Object objB = b(f - this.b, fcxyVar);
        return objB == fcyl.a ? objB : fctx.a;
    }
}
