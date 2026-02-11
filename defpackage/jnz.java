package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class jnz {
    private static final hpt a = new hsg(jnw.a);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(jfh jfhVar, jle jleVar, fdat fdatVar, fcxy fcxyVar) throws Throwable {
        jny jnyVar;
        if (fcxyVar instanceof jny) {
            jnyVar = (jny) fcxyVar;
            int i = jnyVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                jnyVar.b = i - Integer.MIN_VALUE;
            } else {
                jnyVar = new jny(fcxyVar);
            }
        }
        Object obj = jnyVar.a;
        Object obj2 = fcyl.a;
        int i2 = jnyVar.b;
        if (i2 == 0) {
            fctl.b(obj);
            if (jleVar != null) {
                jnyVar.b = 2;
                throw null;
            }
            jnyVar.b = 1;
            if (jfhVar.n(fdatVar, jnyVar) == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(obj);
                throw new fcta();
            }
            fctl.b(obj);
        }
        throw new fcta();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(ffv ffvVar, fdat fdatVar, fcxy fcxyVar) throws Throwable {
        jnx jnxVar;
        if (fcxyVar instanceof jnx) {
            jnxVar = (jnx) fcxyVar;
            int i = jnxVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                jnxVar.b = i - Integer.MIN_VALUE;
            } else {
                jnxVar = new jnx(fcxyVar);
            }
        }
        Object obj = jnxVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = jnxVar.b;
        if (i2 == 0) {
            fctl.b(obj);
            if (!ffvVar.s.C) {
                throw new IllegalArgumentException("establishTextInputSession called from an unattached node");
            }
            jfh jfhVarF = jbg.f(ffvVar);
            jle jleVar = (jle) jbg.d(ffvVar).D.h(a);
            jnxVar.b = 1;
            if (a(jfhVarF, jleVar, fdatVar, jnxVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
        }
        throw new fcta();
    }
}
