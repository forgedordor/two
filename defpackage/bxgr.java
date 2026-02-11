package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bxgr {
    private static final cqce b = cqce.g("Bugle", "MediaResourceManager");
    public final Executor a;
    private final Executor c;

    /* compiled from: PG */
    public interface a {
        void iT();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bxgr(Context context) {
        ((a) ehli.a(context, a.class)).iT();
        this.c = cqdp.a("MediaLoading", 10, 10);
        this.a = Executors.newSingleThreadExecutor(new cqcj("MediaBackgroundThread", 1));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void c(bxgp bxgpVar, boolean z, bxgk bxgkVar, bxfw bxfwVar) {
        if (bxgpVar != null) {
            cqaz.k(!z);
            bxgz bxgzVar = bxgpVar.a;
            cqaz.k(bxgzVar.n() > 0);
            if (bxfwVar != null) {
                try {
                    bxfwVar.fV(bxfwVar, bxgzVar, bxgpVar.b);
                } finally {
                    bxgpVar.a.q();
                    bxgpVar.a();
                }
            }
            return;
        }
        if (!z) {
            cqaz.k(bxfwVar == null || !bxfwVar.i());
            cqbd cqbdVarD = b.d();
            cqbdVarD.I("media request not processed, no longer bound.");
            cqbdVarD.D("key", bxgkVar.f());
            cqbdVarD.r();
            return;
        }
        cqbd cqbdVarE = b.e();
        cqbdVarE.I("Asynchronous media loading failed.");
        cqbdVarE.A("key", bxgkVar.f());
        cqbdVarE.r();
        if (bxfwVar != null) {
            bxfwVar.fU(bxfwVar);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final bxgp f(bxgk bxgkVar) {
        bxgz bxgzVarH;
        ArrayList arrayList = new ArrayList();
        bxgz bxgzVarG = bxgkVar.a() == 0 ? g(bxgkVar) : null;
        if (bxgzVarG == null) {
            bxgzVarH = h(bxgkVar, arrayList);
        } else if (bxgzVarG.k()) {
            bxgk bxgkVarL = bxgzVarG.l();
            cqaz.l(bxgkVarL);
            bxgzVarG.q();
            bxgzVarH = h(bxgkVarL, arrayList);
        } else {
            bxgzVarH = bxgzVarG;
        }
        return new bxgp(this, bxgzVarH, bxgzVarG != null, arrayList);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static bxgz g(bxgk bxgkVar) {
        bxgi bxgiVarC;
        bxgz bxgzVarB;
        if (bxgkVar.b() != 3 || (bxgiVarC = bxgkVar.c()) == null || (bxgzVarB = bxgiVarC.b(bxgkVar.f())) == null) {
            return null;
        }
        return bxgzVarB;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final bxgz h(bxgk bxgkVar, List list) {
        bxgz bxgzVarE = bxgkVar.e(list);
        cqaz.l(bxgzVarE);
        bxgzVarE.p();
        if (bxgzVarE.h() && bxgkVar.a() == 0) {
            cqaz.k(true);
            bxgi bxgiVarC = bxgkVar.c();
            if (bxgiVarC != null) {
                bxgiVarC.a(bxgkVar.f(), bxgzVarE);
                cqbd cqbdVarD = b.d();
                cqbdVarD.I("added media resource to");
                cqbdVarD.I(bxgiVarC.a);
                cqbdVarD.D("key", bxgkVar.f());
                cqbdVarD.r();
            }
        }
        return bxgzVarE;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final /* synthetic */ bxgo a(bxfw bxfwVar, bxgk bxgkVar) {
        if (bxfwVar != null && !bxfwVar.i()) {
            return new bxgo(false, null);
        }
        try {
            return new bxgo(false, f(bxgkVar));
        } catch (Exception | OutOfMemoryError e) {
            b.s("Media Request Failed.", e);
            return new bxgo(true, null);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Not initialized variable reg: 1, insn: 0x001b: MOVE (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]) (LINE:28), block:B:12:0x001b */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final bxgz b(bxgk bxgkVar) throws Throwable {
        Throwable e;
        bxgp bxgpVarF;
        bxgp bxgpVar;
        cqaz.h();
        bxgp bxgpVar2 = null;
        try {
            try {
                bxgpVarF = f(bxgkVar);
                try {
                    bxgz bxgzVar = bxgpVarF.a;
                    cqaz.k(bxgzVar.n() > 0);
                    bxgpVarF.a();
                    return bxgzVar;
                } catch (Exception e2) {
                    e = e2;
                    cqbd cqbdVarE = b.e();
                    cqbdVarE.I("Synchronous media loading failed.");
                    cqbdVarE.A("key", bxgkVar.f());
                    cqbdVarE.s(e);
                    if (bxgpVarF != null) {
                        bxgpVarF.a();
                    }
                    return null;
                } catch (OutOfMemoryError e3) {
                    e = e3;
                    cqbd cqbdVarE2 = b.e();
                    cqbdVarE2.I("Synchronous media loading failed.");
                    cqbdVarE2.A("key", bxgkVar.f());
                    cqbdVarE2.s(e);
                    if (bxgpVarF != null) {
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                bxgpVar2 = bxgpVar;
                if (bxgpVar2 != null) {
                    bxgpVar2.a();
                }
                throw th;
            }
        } catch (Exception e4) {
            e = e4;
            e = e;
            bxgpVarF = null;
            cqbd cqbdVarE22 = b.e();
            cqbdVarE22.I("Synchronous media loading failed.");
            cqbdVarE22.A("key", bxgkVar.f());
            cqbdVarE22.s(e);
            if (bxgpVarF != null) {
            }
            return null;
        } catch (OutOfMemoryError e5) {
            e = e5;
            e = e;
            bxgpVarF = null;
            cqbd cqbdVarE222 = b.e();
            cqbdVarE222.I("Synchronous media loading failed.");
            cqbdVarE222.A("key", bxgkVar.f());
            cqbdVarE222.s(e);
            if (bxgpVarF != null) {
            }
            return null;
        } catch (Throwable th2) {
            th = th2;
            if (bxgpVar2 != null) {
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(bxgk bxgkVar) {
        e(bxgkVar, this.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(final bxgk bxgkVar, Executor executor) {
        bxgp bxgpVar;
        final bxfw bxfwVar = bxgkVar instanceof bxfw ? (bxfw) bxgkVar : null;
        if (bxfwVar == null || bxfwVar.i()) {
            if (bxgkVar.a() == 0) {
                if (bxgkVar.f() == null) {
                    cqaz.c("mediaRequest with cache policy has no key!");
                } else {
                    bxgz bxgzVarG = g(bxgkVar);
                    if (bxgzVarG != null && !bxgzVarG.k()) {
                        bxgpVar = new bxgp(this, bxgzVarG, true, new ArrayList());
                    }
                }
                bxgpVar = null;
            } else {
                bxgpVar = null;
            }
            if (bxgpVar == null) {
                new bxgs(new ejxr() { // from class: bxgm
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejxr
                    public final Object get() {
                        return this.a.a(bxfwVar, bxgkVar);
                    }
                }, new ejvr() { // from class: bxgn
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejvr
                    public final Object apply(Object obj) {
                        bxgo bxgoVar = (bxgo) obj;
                        bxgr.c(bxgoVar.b, bxgoVar.a, bxgkVar, bxfwVar);
                        return null;
                    }
                }).executeOnExecutor(executor, new Void[0]);
                return;
            }
            try {
                c(f(bxgkVar), false, bxgkVar, bxfwVar);
            } catch (Exception | OutOfMemoryError e) {
                b.s("Media Request Failed.", e);
                c(null, true, bxgkVar, bxfwVar);
            }
        }
    }
}
