package defpackage;

import java.util.concurrent.CancellationException;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class dgv {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final float a(fcyh fcyhVar) {
        icv icvVar = (icv) fcyhVar.get(icv.b);
        float fA = icvVar != null ? icvVar.a() : 1.0f;
        if (fA < 0.0f) {
            dgd.b("negative scale factor");
        }
        return fA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:72:? */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:53:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r26v1, types: [fdap] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(final deb debVar, final ddw ddwVar, long j, final fdap fdapVar, fcxy fcxyVar) throws Throwable {
        dgu dguVar;
        fdci fdciVar;
        deb debVar2;
        fdci fdciVar2;
        ddw ddwVar2;
        Object obj;
        ddy ddyVar;
        ddy ddyVar2;
        fdap fdapVar2;
        ddw ddwVar3;
        if (fcxyVar instanceof dgu) {
            dguVar = (dgu) fcxyVar;
            int i = dguVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                dguVar.d = i - Integer.MIN_VALUE;
            } else {
                dguVar = new dgu(fcxyVar);
            }
        }
        dgu dguVar2 = dguVar;
        Object obj2 = dguVar2.c;
        fcyl fcylVar = fcyl.a;
        int i2 = dguVar2.d;
        if (i2 != 0) {
            if (i2 == 1) {
                fdciVar2 = dguVar2.f;
                obj = dguVar2.b;
                ?? r3 = dguVar2.a;
                debVar2 = dguVar2.e;
                ddwVar3 = r3;
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fdciVar2 = dguVar2.f;
                obj = dguVar2.b;
                ?? r32 = dguVar2.a;
                debVar2 = dguVar2.e;
                ddwVar3 = r32;
            }
            try {
                fctl.b(obj2);
                ddwVar2 = ddwVar3;
            } catch (CancellationException e) {
                e = e;
                ddyVar = (ddy) fdciVar2.a;
                if (ddyVar != null) {
                }
                ddyVar2 = (ddy) fdciVar2.a;
                if (ddyVar2 != null) {
                    debVar2.d = false;
                }
                throw e;
            }
        } else {
            fctl.b(obj2);
            final Object objC = ddwVar.c(0L);
            final deh dehVarB = ddwVar.b(0L);
            final fdci fdciVar3 = new fdci();
            try {
                if (j == Long.MIN_VALUE) {
                    try {
                        final float fA = a(dguVar2.u());
                        try {
                            fdap fdapVar3 = new fdap() { // from class: dgn
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdap
                                public final Object invoke(Object obj3) {
                                    long jLongValue = ((Long) obj3).longValue();
                                    ddw ddwVar4 = ddwVar;
                                    dib dibVarF = ddwVar4.f();
                                    ddwVar4.g();
                                    final deb debVar3 = debVar;
                                    ddy ddyVar3 = new ddy(objC, dibVarF, dehVarB, jLongValue, jLongValue, new fdae() { // from class: dgs
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // defpackage.fdae
                                        public final Object invoke() {
                                            debVar3.d = false;
                                            return fctx.a;
                                        }
                                    });
                                    dgv.e(ddyVar3, jLongValue, fA, ddwVar4, debVar3, fdapVar);
                                    fdciVar3.a = ddyVar3;
                                    return fctx.a;
                                }
                            };
                            fdciVar = fdciVar3;
                            dguVar2.e = debVar;
                            dguVar2.a = ddwVar;
                            dguVar2.b = fdapVar;
                            dguVar2.f = fdciVar;
                            dguVar2.d = 1;
                            if (k(ddwVar, fdapVar3, dguVar2) != fcylVar) {
                            }
                            return fcylVar;
                        } catch (CancellationException e2) {
                            e = e2;
                            fdciVar = fdciVar3;
                            debVar2 = debVar;
                            fdciVar2 = fdciVar;
                            ddyVar = (ddy) fdciVar2.a;
                            if (ddyVar != null) {
                                ddyVar.e();
                            }
                            ddyVar2 = (ddy) fdciVar2.a;
                            if (ddyVar2 != null && ddyVar2.d == debVar2.b) {
                                debVar2.d = false;
                            }
                            throw e;
                        }
                    } catch (CancellationException e3) {
                        e = e3;
                    }
                } else {
                    fdciVar = fdciVar3;
                    dib dibVarF = ddwVar.f();
                    ddwVar.g();
                    ddy ddyVar3 = new ddy(objC, dibVarF, dehVarB, j, j, new fdae() { // from class: dgo
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdae
                        public final Object invoke() {
                            debVar.d = false;
                            return fctx.a;
                        }
                    });
                    e(ddyVar3, j, a(dguVar2.u()), ddwVar, debVar, fdapVar);
                    fdciVar.a = ddyVar3;
                }
                debVar2 = debVar;
                ddwVar2 = ddwVar;
                obj = fdapVar;
                fdciVar2 = fdciVar;
            } catch (CancellationException e4) {
                e = e4;
            }
        }
        do {
            Object obj3 = fdciVar2.a;
            obj3.getClass();
            if (!((ddy) obj3).d()) {
                return fctx.a;
            }
            final float fA2 = a(dguVar2.u());
            final fdci fdciVar4 = fdciVar2;
            final ?? r26 = obj;
            final ddw ddwVar4 = ddwVar2;
            final deb debVar3 = debVar2;
            try {
                fdapVar2 = new fdap() { // from class: dgp
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj4) {
                        long jLongValue = ((Long) obj4).longValue();
                        Object obj5 = fdciVar4.a;
                        obj5.getClass();
                        dgv.e((ddy) obj5, jLongValue, fA2, ddwVar4, debVar3, r26);
                        return fctx.a;
                    }
                };
                fdciVar2 = fdciVar4;
                ddwVar2 = ddwVar4;
                debVar2 = debVar3;
                obj = r26;
                dguVar2.e = debVar2;
                dguVar2.a = ddwVar2;
                dguVar2.b = obj;
                dguVar2.f = fdciVar2;
                dguVar2.d = 2;
            } catch (CancellationException e5) {
                e = e5;
                fdciVar2 = fdciVar4;
                debVar2 = debVar3;
                ddyVar = (ddy) fdciVar2.a;
                if (ddyVar != null) {
                }
                ddyVar2 = (ddy) fdciVar2.a;
                if (ddyVar2 != null) {
                }
                throw e;
            }
        } while (k(ddwVar2, fdapVar2, dguVar2) != fcylVar);
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final Object c(float f, float f2, float f3, ddz ddzVar, final fdat fdatVar, fcxy fcxyVar) throws Throwable {
        final dib dibVar = diu.a;
        Float f4 = new Float(f);
        Float f5 = new Float(f2);
        Float f6 = new Float(f3);
        fdap fdapVar = dibVar.a;
        deh dehVarC = (deh) fdapVar.invoke(f6);
        if (dehVarC == null) {
            dehVarC = ((deh) fdapVar.invoke(f4)).c();
        }
        deh dehVar = dehVarC;
        Object objB = b(new deb(dibVar, f4, dehVar, 56), new dgw(ddzVar, dibVar, f4, f5, dehVar), Long.MIN_VALUE, new fdap() { // from class: dgq
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                ddy ddyVar = (ddy) obj;
                fdatVar.a(ddyVar.a(), dibVar.b.invoke(ddyVar.c));
                return fctx.a;
            }
        }, fcxyVar);
        fcyl fcylVar = fcyl.a;
        if (objB != fcylVar) {
            objB = fctx.a;
        }
        return objB == fcylVar ? objB : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final Object d(deb debVar, Object obj, ddz ddzVar, boolean z, fdap fdapVar, fcxy fcxyVar) throws Throwable {
        Object objB = b(debVar, new dgw(ddzVar, debVar.e, debVar.a(), obj, debVar.a), z ? debVar.b : Long.MIN_VALUE, fdapVar, fcxyVar);
        return objB == fcyl.a ? objB : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void e(ddy ddyVar, long j, float f, ddw ddwVar, deb debVar, fdap fdapVar) {
        long jA = f == 0.0f ? ddwVar.a() : (long) ((j - ddyVar.a) / f);
        ddyVar.d = j;
        ddyVar.b.b(ddwVar.c(jA));
        ddyVar.c = ddwVar.b(jA);
        if (ddwVar.d(jA)) {
            ddyVar.e = ddyVar.d;
            ddyVar.e();
        }
        f(ddyVar, debVar);
        fdapVar.invoke(ddyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void f(ddy ddyVar, deb debVar) {
        debVar.c(ddyVar.a());
        deh dehVar = debVar.a;
        deh dehVar2 = ddyVar.c;
        int iB = dehVar.b();
        for (int i = 0; i < iB; i++) {
            dehVar.e(i, dehVar2.a(i));
        }
        debVar.c = ddyVar.e;
        debVar.b = ddyVar.d;
        debVar.d = ddyVar.d();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final Object g(deb debVar, dep depVar, boolean z, fdap fdapVar, fcxy fcxyVar) throws Throwable {
        Object objB = b(debVar, new deo(depVar, debVar.e, debVar.a(), debVar.a), z ? debVar.b : Long.MIN_VALUE, fdapVar, fcxyVar);
        return objB == fcyl.a ? objB : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ Object h(float f, float f2, ddz ddzVar, fdat fdatVar, fcxy fcxyVar, int i) {
        if ((i & 8) != 0) {
            ddzVar = dea.b(0.0f, 0.0f, null, 7);
        }
        return c(f, f2, 0.0f, ddzVar, fdatVar, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ Object j(deb debVar, Object obj, ddz ddzVar, boolean z, fdap fdapVar, fcxy fcxyVar, int i) {
        if ((i & 2) != 0) {
            ddzVar = dea.b(0.0f, 0.0f, null, 7);
        }
        ddz ddzVar2 = ddzVar;
        boolean z2 = ((i & 4) == 0) & z;
        if ((i & 8) != 0) {
            fdapVar = new fdap() { // from class: dgt
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj2) {
                    return fctx.a;
                }
            };
        }
        return d(debVar, obj, ddzVar2, z2, fdapVar, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final Object k(ddw ddwVar, final fdap fdapVar, fcxy fcxyVar) {
        return ddwVar.e() ? dfe.a(fdapVar, fcxyVar) : hos.c(new fdap() { // from class: dgr
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                Long l = (Long) obj;
                l.longValue();
                return fdapVar.invoke(l);
            }
        }, fcxyVar);
    }
}
