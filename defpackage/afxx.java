package defpackage;

import java.util.concurrent.Executor;
import java.util.function.BiConsumer;
import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class afxx extends aivg {
    public final fcsu a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public afxx(fcsu fcsuVar, afxr afxrVar, Executor executor, fcsu fcsuVar2) {
        super(fcsuVar, afxrVar, executor);
        fcsuVar.getClass();
        executor.getClass();
        this.a = fcsuVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002c A[PHI: r4
      0x002c: PHI (r4v6 int) = (r4v0 int), (r4v1 int), (r4v2 int), (r4v3 int) binds: [B:11:0x002a, B:16:0x0033, B:22:0x003c, B:28:0x0046] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0039 A[PHI: r5
      0x0039: PHI (r5v4 int) = (r5v0 int), (r5v1 int), (r5v2 int) binds: [B:19:0x0037, B:25:0x0041, B:31:0x004b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ void d(afxx afxxVar, int i, int i2, int i3, int i4) {
        enux enuxVar = (enux) enuy.a.createBuilder();
        enuxVar.copyOnWrite();
        enuy enuyVar = (enuy) enuxVar.instance;
        enuyVar.c = i - 1;
        int i5 = 1;
        enuyVar.b |= 1;
        if ((i4 & 2) != 0) {
            i2 = -1;
        }
        if (i2 == 0) {
            i5 = 15;
        } else if (i2 == 1) {
            i5 = 2;
        } else {
            int i6 = 3;
            if (i2 != 2) {
                if (i2 == 3) {
                    i5 = 4;
                } else {
                    i6 = 5;
                    if (i2 == 4) {
                        i5 = i6;
                    } else {
                        int i7 = 6;
                        if (i2 == 5) {
                            i5 = i7;
                        } else {
                            i6 = 7;
                            if (i2 != 6) {
                                i7 = 8;
                                if (i2 != 7) {
                                    i6 = 9;
                                    if (i2 != 8) {
                                        i7 = 10;
                                        if (i2 != 9) {
                                            if (i2 >= 10 && i2 < 20) {
                                                i5 = 11;
                                            } else if (i2 >= 20 && i2 < 50) {
                                                i5 = 12;
                                            } else if (i2 >= 50 && i2 < 100) {
                                                i5 = 13;
                                            } else if (i2 >= 100) {
                                                i5 = 14;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        if ((i4 & 4) != 0) {
            i3 = -1;
        }
        enuxVar.copyOnWrite();
        enuy enuyVar2 = (enuy) enuxVar.instance;
        enuyVar2.d = i5 - 1;
        enuyVar2.b |= 2;
        enuxVar.copyOnWrite();
        enuy enuyVar3 = (enuy) enuxVar.instance;
        enuyVar3.b = 4 | enuyVar3.b;
        enuyVar3.e = i3;
        evsn evsnVarBuild = enuxVar.build();
        evsnVarBuild.getClass();
        final enuy enuyVar4 = (enuy) evsnVarBuild;
        afxxVar.e(new fdap() { // from class: afxt
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                envg envgVar = (envg) obj;
                envgVar.getClass();
                enuw enuwVar = envgVar.a;
                enuwVar.copyOnWrite();
                envf envfVar = (envf) enuwVar.instance;
                envf envfVar2 = envf.a;
                envfVar.c = enuyVar4;
                envfVar.b = 1;
                return fctx.a;
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void e(final fdap fdapVar) {
        k(new Supplier() { // from class: afxs
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Supplier
            public final Object get() {
                enuw enuwVar = (enuw) envf.a.createBuilder();
                enuwVar.getClass();
                envg envgVar = new envg(enuwVar);
                fdapVar.invoke(envgVar);
                evsn evsnVarBuild = envgVar.a.build();
                evsnVarBuild.getClass();
                return (envf) evsnVarBuild;
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aivg
    public final BiConsumer a() {
        return new afxw(afxv.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(int i) {
        d(this, 8, 0, i, 2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(int i, envd envdVar) {
        enuz enuzVar = (enuz) enva.a.createBuilder();
        enuzVar.copyOnWrite();
        enva envaVar = (enva) enuzVar.instance;
        envaVar.d = i - 1;
        envaVar.b |= 2;
        enuzVar.copyOnWrite();
        enva envaVar2 = (enva) enuzVar.instance;
        envaVar2.c = envdVar.e;
        envaVar2.b |= 1;
        evsn evsnVarBuild = enuzVar.build();
        evsnVarBuild.getClass();
        final enva envaVar3 = (enva) evsnVarBuild;
        e(new fdap() { // from class: afxu
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                envg envgVar = (envg) obj;
                envgVar.getClass();
                enuw enuwVar = envgVar.a;
                enuwVar.copyOnWrite();
                envf envfVar = (envf) enuwVar.instance;
                envf envfVar2 = envf.a;
                envfVar.c = envaVar3;
                envfVar.b = 2;
                return fctx.a;
            }
        });
    }
}
