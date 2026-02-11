package defpackage;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class llo implements lkb {
    public final lmw a;
    public final fdjx b;
    public final lkl d;
    public final lmq f;
    private final ljs g;
    private int j;
    private fdlr k;
    private final fdpl h = new fdui(new lkt(this, null));
    private final feav i = new feaz();
    public final llp c = new llp();
    public final fctc e = fctd.a(new fdae() { // from class: lkd
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Object, lmg] */
        @Override // defpackage.fdae
        public final Object invoke() throws IOException {
            llx llxVar = (llx) this.a.a;
            final File canonicalFile = ((File) llxVar.d.invoke()).getCanonicalFile();
            synchronized (llx.b) {
                String absolutePath = canonicalFile.getAbsolutePath();
                Set set = llx.a;
                if (set.contains(absolutePath)) {
                    throw new IllegalStateException(a.a(absolutePath, "There are multiple DataStores active for the same file: ", ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled)."));
                }
                absolutePath.getClass();
                set.add(absolutePath);
            }
            canonicalFile.getClass();
            return new lma(canonicalFile, llxVar.e, llxVar.c.invoke(canonicalFile), new fdae() { // from class: llv
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdae
                public final Object invoke() {
                    File file = canonicalFile;
                    synchronized (llx.b) {
                        llx.a.remove(file.getAbsolutePath());
                    }
                    return fctx.a;
                }
            });
        }
    });
    private final fctc l = fctd.a(new fdae() { // from class: lke
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.fdae
        public final Object invoke() {
            return this.a.d().b();
        }
    });

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public llo(lmw lmwVar, List list, ljs ljsVar, fdjx fdjxVar) {
        this.a = lmwVar;
        this.g = ljsVar;
        this.b = fdjxVar;
        this.d = new lkl(this, list);
        this.f = new lmq(fdjxVar, new fdap() { // from class: lkf
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                llo lloVar = this.a;
                Throwable th = (Throwable) obj;
                if (th != null) {
                    lloVar.c.b(new lmf(th));
                }
                if (lloVar.e.b()) {
                    lloVar.d().a();
                }
                return fctx.a;
            }
        }, new fdat() { // from class: lkg
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdat
            public final Object a(Object obj, Object obj2) {
                lmh lmhVar = (lmh) obj;
                Throwable cancellationException = (Throwable) obj2;
                lmhVar.getClass();
                if (cancellationException == null) {
                    cancellationException = new CancellationException("DataStore scope was cancelled before updateData could complete");
                }
                lmhVar.b.a(cancellationException);
                return fctx.a;
            }
        }, new lll(this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final Object m(fdat fdatVar, fcyh fcyhVar, fcxy fcxyVar) {
        return c().a(new llj(this, fcyhVar, fdatVar, null), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.lkb
    public final Object a(fdat fdatVar, fcxy fcxyVar) {
        lnc lncVar = (lnc) fcxyVar.u().get(lnb.a);
        if (lncVar != null) {
            lncVar.a(this);
        }
        return fdin.a(new lnc(lncVar, this), new llk(this, fdatVar, null), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.lkb
    public final fdpl b() {
        return this.h;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final lmg c() {
        return (lmg) this.l.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final lmx d() {
        return (lmx) this.e.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(fcxy fcxyVar) throws Throwable {
        lku lkuVar;
        feav feavVar;
        if (fcxyVar instanceof lku) {
            lkuVar = (lku) fcxyVar;
            int i = lkuVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                lkuVar.c = i - Integer.MIN_VALUE;
            } else {
                lkuVar = new lku(this, fcxyVar);
            }
        }
        Object obj = lkuVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = lkuVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            feav feavVar2 = this.i;
            lkuVar.d = (feaz) feavVar2;
            lkuVar.c = 1;
            if (feavVar2.b(lkuVar) == fcylVar) {
                return fcylVar;
            }
            feavVar = feavVar2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            feavVar = lkuVar.d;
            fctl.b(obj);
        }
        try {
            int i3 = this.j - 1;
            this.j = i3;
            if (i3 == 0) {
                fdlr fdlrVar = this.k;
                if (fdlrVar != null) {
                    fdlrVar.t(null);
                }
                this.k = null;
            }
            feavVar.d();
            return fctx.a;
        } catch (Throwable th) {
            feavVar.d();
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:22:0x004d */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00b2, code lost:
    
        if (r9 != r1) goto L30;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r10v11, types: [fdjc, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r9v13, types: [fdjc] */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v26 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(lmh lmhVar, fcxy fcxyVar) throws Throwable {
        lkw lkwVar;
        fdjc fdjcVar;
        llo lloVar;
        ?? r10;
        lmh lmhVar2;
        Object objM;
        ?? r9;
        if (fcxyVar instanceof lkw) {
            lkwVar = (lkw) fcxyVar;
            int i = lkwVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                lkwVar.d = i - Integer.MIN_VALUE;
            } else {
                lkwVar = new lkw(this, fcxyVar);
            }
        }
        Object objA = lkwVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = lkwVar.d;
        if (i2 == 0) {
            fctl.b(objA);
            r10 = lmhVar.b;
            try {
                lmv lmvVarA = this.c.a();
                if (lmvVarA instanceof ljt) {
                    fdat fdatVar = lmhVar.a;
                    fcyh fcyhVar = lmhVar.d;
                    lkwVar.a = r10;
                    lkwVar.d = 1;
                    objM = m(fdatVar, fcyhVar, lkwVar);
                    if (objM == fcylVar) {
                    }
                    Object obj = r10;
                    objA = objM;
                    r9 = obj;
                } else {
                    if (!(lmvVarA instanceof lmk) && !(lmvVarA instanceof lmz)) {
                        if (lmvVarA instanceof lmf) {
                            throw ((lmf) lmvVarA).a;
                        }
                        throw new fctg();
                    }
                    if (lmvVarA != lmhVar.c) {
                        throw ((lmk) lmvVarA).a;
                    }
                    lkwVar.a = lmhVar;
                    lkwVar.e = this;
                    lkwVar.f = (fdjd) r10;
                    lkwVar.d = 2;
                    if (h(lkwVar) != fcylVar) {
                        lloVar = this;
                        lmhVar2 = lmhVar;
                        fdat fdatVar2 = lmhVar2.a;
                        fcyh fcyhVar2 = lmhVar2.d;
                        lkwVar.a = r10;
                        lkwVar.e = null;
                        lkwVar.f = null;
                        lkwVar.d = 3;
                        objM = lloVar.m(fdatVar2, fcyhVar2, lkwVar);
                    }
                }
                return fcylVar;
            } catch (Throwable th) {
                th = th;
                lmhVar = r10;
                objA = fctl.a(th);
                r9 = lmhVar;
                fdje.b(r9, objA);
                return fctx.a;
            }
        }
        try {
            if (i2 == 1) {
                fdjcVar = (fdjc) lkwVar.a;
            } else if (i2 == 2) {
                fdjd fdjdVar = lkwVar.f;
                lloVar = lkwVar.e;
                lmh lmhVar3 = (lmh) lkwVar.a;
                fctl.b(objA);
                r10 = fdjdVar;
                lmhVar2 = lmhVar3;
                fdat fdatVar22 = lmhVar2.a;
                fcyh fcyhVar22 = lmhVar2.d;
                lkwVar.a = r10;
                lkwVar.e = null;
                lkwVar.f = null;
                lkwVar.d = 3;
                objM = lloVar.m(fdatVar22, fcyhVar22, lkwVar);
            } else {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fdjcVar = (fdjc) lkwVar.a;
            }
            fctl.b(objA);
            r9 = fdjcVar;
        } catch (Throwable th2) {
            th = th2;
            objA = fctl.a(th);
            r9 = lmhVar;
            fdje.b(r9, objA);
            return fctx.a;
        }
        fdje.b(r9, objA);
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(fcxy fcxyVar) throws Throwable {
        lkx lkxVar;
        feav feavVar;
        if (fcxyVar instanceof lkx) {
            lkxVar = (lkx) fcxyVar;
            int i = lkxVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                lkxVar.c = i - Integer.MIN_VALUE;
            } else {
                lkxVar = new lkx(this, fcxyVar);
            }
        }
        Object obj = lkxVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = lkxVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            feav feavVar2 = this.i;
            lkxVar.d = (feaz) feavVar2;
            lkxVar.c = 1;
            if (feavVar2.b(lkxVar) == fcylVar) {
                return fcylVar;
            }
            feavVar = feavVar2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            feavVar = lkxVar.d;
            fctl.b(obj);
        }
        try {
            int i3 = this.j + 1;
            this.j = i3;
            if (i3 == 1) {
                this.k = fdil.d(this.b, null, null, new lkz(this, null), 3);
            }
            feavVar.d();
            return fctx.a;
        } catch (Throwable th) {
            feavVar.d();
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0059, code lost:
    
        if (r2.b(r0) == r1) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(fcxy fcxyVar) throws Throwable {
        lla llaVar;
        int iIntValue;
        int i;
        Throwable th;
        if (fcxyVar instanceof lla) {
            llaVar = (lla) fcxyVar;
            int i2 = llaVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                llaVar.d = i2 - Integer.MIN_VALUE;
            } else {
                llaVar = new lla(this, fcxyVar);
            }
        }
        Object objD = llaVar.b;
        fcyl fcylVar = fcyl.a;
        int i3 = llaVar.d;
        try {
            if (i3 == 0) {
                fctl.b(objD);
                lmg lmgVarC = c();
                llaVar.d = 1;
                objD = lmgVarC.d();
                if (objD != fcylVar) {
                }
                return fcylVar;
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i = llaVar.a;
                try {
                    fctl.b(objD);
                    return fctx.a;
                } catch (Throwable th2) {
                    th = th2;
                    this.c.b(new lmk(th, i));
                    throw th;
                }
            }
            fctl.b(objD);
            lkl lklVar = this.d;
            llaVar.a = iIntValue;
            llaVar.d = 2;
        } catch (Throwable th3) {
            i = iIntValue;
            th = th3;
            this.c.b(new lmk(th, i));
            throw th;
        }
        iIntValue = ((Number) objD).intValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x008a, code lost:
    
        if (r9 != r1) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a0, code lost:
    
        if (r9 != r1) goto L37;
     */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(boolean z, fcxy fcxyVar) throws Throwable {
        llb llbVar;
        Object objA;
        fcti fctiVar;
        if (fcxyVar instanceof llb) {
            llbVar = (llb) fcxyVar;
            int i = llbVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                llbVar.e = i - Integer.MIN_VALUE;
            } else {
                llbVar = new llb(this, fcxyVar);
            }
        }
        Object objD = llbVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = llbVar.e;
        if (i2 == 0) {
            fctl.b(objD);
            objA = this.c.a();
            if (objA instanceof lmz) {
                throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
            }
            lmg lmgVarC = c();
            llbVar.b = objA;
            llbVar.a = z;
            llbVar.e = 1;
            objD = lmgVarC.d();
            if (objD != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                fctl.b(objD);
                fctiVar = (fcti) objD;
                lmv lmvVar = (lmv) fctiVar.a;
                if (((Boolean) fctiVar.b).booleanValue()) {
                }
                return lmvVar;
            }
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objD);
            fctiVar = (fcti) objD;
            lmv lmvVar2 = (lmv) fctiVar.a;
            if (((Boolean) fctiVar.b).booleanValue()) {
                this.c.b(lmvVar2);
            }
            return lmvVar2;
        }
        z = llbVar.a;
        objA = llbVar.b;
        fctl.b(objD);
        int iIntValue = ((Number) objD).intValue();
        boolean z2 = objA instanceof ljt;
        int i3 = z2 ? ((ljt) objA).c : -1;
        if (z2 && iIntValue == i3) {
            return objA;
        }
        if (z) {
            lmg lmgVarC2 = c();
            llc llcVar = new llc(this, null);
            llbVar.b = null;
            llbVar.e = 2;
            objD = lmgVarC2.a(llcVar, llbVar);
        } else {
            lmg lmgVarC3 = c();
            lld lldVar = new lld(this, i3, null);
            llbVar.b = null;
            llbVar.e = 3;
            objD = lmgVarC3.b(lldVar, llbVar);
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object j(fcxy fcxyVar) {
        return d().c(new lmy(null), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0088 A[Catch: ljr -> 0x0073, TryCatch #1 {ljr -> 0x0073, blocks: (B:19:0x0053, B:56:0x00e4, B:22:0x005a, B:53:0x00c9, B:30:0x006f, B:40:0x0088, B:42:0x008e, B:37:0x007c, B:50:0x00b8), top: B:80:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0119 A[Catch: all -> 0x013f, TryCatch #4 {all -> 0x013f, blocks: (B:62:0x0109, B:64:0x0119, B:65:0x011e), top: B:85:0x0109 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x011e A[Catch: all -> 0x013f, TRY_LEAVE, TryCatch #4 {all -> 0x013f, blocks: (B:62:0x0109, B:64:0x0119, B:65:0x011e), top: B:85:0x0109 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(boolean z, fcxy fcxyVar) {
        lle lleVar;
        fdci fdciVar;
        Object objA;
        ljr ljrVar;
        fdci fdciVar2;
        ljr ljrVar2;
        llg llgVar;
        fdcg fdcgVar;
        fdci fdciVar3;
        Object objD;
        boolean z2;
        int i;
        Object obj;
        if (fcxyVar instanceof lle) {
            lleVar = (lle) fcxyVar;
            int i2 = lleVar.g;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                lleVar.g = i2 - Integer.MIN_VALUE;
            } else {
                lleVar = new lle(this, fcxyVar);
            }
        }
        Object objD2 = lleVar.e;
        Object obj2 = fcyl.a;
        try {
        } catch (ljr e) {
            e = e;
        }
        switch (lleVar.g) {
            case 0:
                fctl.b(objD2);
                if (z) {
                    lleVar.a = true;
                    lleVar.g = 1;
                    objD2 = j(lleVar);
                    if (objD2 != obj2) {
                        int iHashCode = objD2 == null ? objD2.hashCode() : 0;
                        lmg lmgVarC = c();
                        lleVar.b = objD2;
                        lleVar.a = z;
                        lleVar.d = iHashCode;
                        lleVar.g = 2;
                        objD = lmgVarC.d();
                        if (objD != obj2) {
                            int i3 = iHashCode;
                            z2 = z;
                            i = i3;
                            obj = objD2;
                            objD2 = objD;
                            try {
                                return new ljt(obj, i, ((Number) objD2).intValue());
                            } catch (ljr e2) {
                                e = e2;
                                z = z2;
                                fdciVar = new fdci();
                                ljs ljsVar = this.g;
                                lleVar.b = e;
                                lleVar.h = fdciVar;
                                lleVar.c = fdciVar;
                                lleVar.a = z;
                                lleVar.g = 5;
                                objA = ljsVar.a(e);
                                if (objA != obj2) {
                                    ljrVar = e;
                                    objD2 = objA;
                                    fdciVar2 = fdciVar;
                                    fdciVar2.a = objD2;
                                    fdcg fdcgVar2 = new fdcg();
                                    try {
                                        llgVar = new llg(fdciVar, this, fdcgVar2, null);
                                        lleVar.b = ljrVar;
                                        lleVar.h = fdciVar;
                                        lleVar.c = fdcgVar2;
                                        lleVar.g = 6;
                                        if ((!z ? llgVar.invoke(lleVar) : c().a(new lkv(llgVar, null), lleVar)) != obj2) {
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        ljrVar2 = ljrVar;
                                        fcsw.a(ljrVar2, th);
                                        throw ljrVar2;
                                    }
                                }
                                return obj2;
                            }
                        }
                    }
                } else {
                    lmg lmgVarC2 = c();
                    lleVar.a = false;
                    lleVar.g = 3;
                    objD2 = lmgVarC2.d();
                    if (objD2 != obj2) {
                        int iIntValue = ((Number) objD2).intValue();
                        lmg lmgVarC3 = c();
                        fdat llfVar = new llf(this, iIntValue, null);
                        lleVar.a = z;
                        lleVar.g = 4;
                        objD2 = lmgVarC3.b(llfVar, lleVar);
                        if (objD2 == obj2) {
                        }
                        return (ljt) objD2;
                    }
                }
                return obj2;
            case 1:
                z = lleVar.a;
                fctl.b(objD2);
                if (objD2 == null) {
                }
                lmg lmgVarC4 = c();
                lleVar.b = objD2;
                lleVar.a = z;
                lleVar.d = iHashCode;
                lleVar.g = 2;
                objD = lmgVarC4.d();
                if (objD != obj2) {
                }
                return obj2;
            case 2:
                i = lleVar.d;
                z2 = lleVar.a;
                obj = lleVar.b;
                try {
                    fctl.b(objD2);
                    return new ljt(obj, i, ((Number) objD2).intValue());
                } catch (ljr e3) {
                    e = e3;
                    z = z2;
                    fdciVar = new fdci();
                    ljs ljsVar2 = this.g;
                    lleVar.b = e;
                    lleVar.h = fdciVar;
                    lleVar.c = fdciVar;
                    lleVar.a = z;
                    lleVar.g = 5;
                    objA = ljsVar2.a(e);
                    if (objA != obj2) {
                    }
                    return obj2;
                }
            case 3:
                z = lleVar.a;
                fctl.b(objD2);
                int iIntValue2 = ((Number) objD2).intValue();
                lmg lmgVarC32 = c();
                fdat llfVar2 = new llf(this, iIntValue2, null);
                lleVar.a = z;
                lleVar.g = 4;
                objD2 = lmgVarC32.b(llfVar2, lleVar);
                if (objD2 == obj2) {
                }
                return (ljt) objD2;
            case 4:
                boolean z3 = lleVar.a;
                fctl.b(objD2);
                return (ljt) objD2;
            case 5:
                z = lleVar.a;
                fdci fdciVar4 = (fdci) lleVar.c;
                fdci fdciVar5 = lleVar.h;
                ljrVar = (ljr) lleVar.b;
                fctl.b(objD2);
                fdciVar2 = fdciVar4;
                fdciVar = fdciVar5;
                fdciVar2.a = objD2;
                fdcg fdcgVar22 = new fdcg();
                llgVar = new llg(fdciVar, this, fdcgVar22, null);
                lleVar.b = ljrVar;
                lleVar.h = fdciVar;
                lleVar.c = fdcgVar22;
                lleVar.g = 6;
                if ((!z ? llgVar.invoke(lleVar) : c().a(new lkv(llgVar, null), lleVar)) != obj2) {
                    fdcgVar = fdcgVar22;
                    fdciVar3 = fdciVar;
                    Object obj3 = fdciVar3.a;
                    return new ljt(obj3, obj3 != null ? obj3.hashCode() : 0, fdcgVar.a);
                }
                return obj2;
            case 6:
                fdcgVar = (fdcg) lleVar.c;
                fdciVar3 = lleVar.h;
                ljrVar2 = (ljr) lleVar.b;
                try {
                    fctl.b(objD2);
                    Object obj32 = fdciVar3.a;
                    return new ljt(obj32, obj32 != null ? obj32.hashCode() : 0, fdcgVar.a);
                } catch (Throwable th2) {
                    th = th2;
                    fcsw.a(ljrVar2, th);
                    throw ljrVar2;
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(Object obj, boolean z, fcxy fcxyVar) throws Throwable {
        llm llmVar;
        fdcg fdcgVar;
        if (fcxyVar instanceof llm) {
            llmVar = (llm) fcxyVar;
            int i = llmVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                llmVar.c = i - Integer.MIN_VALUE;
            } else {
                llmVar = new llm(this, fcxyVar);
            }
        }
        Object obj2 = llmVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = llmVar.c;
        if (i2 == 0) {
            fctl.b(obj2);
            fdcg fdcgVar2 = new fdcg();
            lmx lmxVarD = d();
            lln llnVar = new lln(fdcgVar2, this, obj, z, null);
            llmVar.d = fdcgVar2;
            llmVar.c = 1;
            if (lmxVarD.d(llnVar, llmVar) == fcylVar) {
                return fcylVar;
            }
            fdcgVar = fdcgVar2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fdcgVar = llmVar.d;
            fctl.b(obj2);
        }
        return new Integer(fdcgVar.a);
    }
}
