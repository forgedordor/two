package defpackage;

import android.net.Uri;
import com.google.android.ims.rcsservice.businessinfo.BasePaymentResult;
import j$.time.Duration;
import j$.util.Optional;
import java.io.OutputStream;
import java.util.concurrent.Executor;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dmng implements dmlz {
    public static final ekrg a = ekrg.c("com/google/android/libraries/compose/cameragallery/ui/camera/inapp/CameraManagerImpl");
    public static final Duration b = eoob.d(500);
    public final Executor c;
    public final fdjx d;
    public final fdjx e;
    public final dmra f;
    public final dndk g;
    public final dolm h;
    public final dmnj i;
    public final dmmb j;
    public final fdue k;
    public final dmrt l;
    public final fdvc m;
    public final vun n;
    private final Executor o;
    private final dnzt p;
    private fdlr q;
    private fdlr r;
    private final dmnd s;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dmng(Executor executor, fdjx fdjxVar, fdjx fdjxVar2, Executor executor2, dmra dmraVar, dndk dndkVar, dolm dolmVar, dnzt dnztVar, dmru dmruVar, dmnj dmnjVar, dmmb dmmbVar, Optional optional) {
        executor.getClass();
        fdjxVar.getClass();
        fdjxVar2.getClass();
        executor2.getClass();
        dmraVar.getClass();
        dndkVar.getClass();
        dolmVar.getClass();
        dmruVar.getClass();
        optional.getClass();
        this.c = executor;
        this.d = fdjxVar;
        this.e = fdjxVar2;
        this.o = executor2;
        this.f = dmraVar;
        this.g = dndkVar;
        this.h = dolmVar;
        this.p = dnztVar;
        this.i = dmnjVar;
        this.j = dmmbVar;
        this.n = (vun) fdct.b(optional);
        this.k = fdun.e(0, 0, 0, 7);
        dmrm dmrmVar = dmmbVar.f;
        this.l = dmrmVar != null ? dmruVar.a(dmrmVar) : null;
        this.m = fdtg.b(lut.a(dmraVar.d()), fdjxVar, fdur.b, null);
        this.s = new dmnd(this);
        if (dmmbVar.g.a) {
            dmraVar.i(5);
        } else {
            dmraVar.i(1);
        }
        dmraVar.u();
        dmraVar.k(executor2);
        dmraVar.g(dmmbVar.c);
        dmraVar.v();
        dmraVar.w();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final dmbx t(dmbu dmbuVar) {
        int i;
        int i2;
        dmrt dmrtVar;
        String str;
        dmrk dmrkVar;
        dmra dmraVar = this.f;
        azg azgVarC = dmraVar.c();
        if (fdbq.f(azgVarC, azg.a)) {
            i2 = 3;
        } else {
            if (!fdbq.f(azgVarC, azg.b)) {
                i = 1;
                boolean z = dmraVar.a() == 1;
                dmrtVar = this.l;
                if (dmrtVar != null || (dmrkVar = (dmrk) dmrtVar.f.c()) == null) {
                    str = null;
                } else {
                    String str2 = dmrkVar.a;
                    if (!fdbq.f(str2, "no_effect")) {
                        str = str2;
                    }
                }
                return new dmbx(dmbuVar, i, 1, z, null, str, 16);
            }
            i2 = 2;
        }
        i = i2;
        boolean z2 = dmraVar.a() == 1;
        dmrtVar = this.l;
        if (dmrtVar != null) {
            str = null;
        }
        return new dmbx(dmbuVar, i, 1, z2, null, str, 16);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final Object u(doig doigVar, fcxy fcxyVar) {
        return fdin.a(this.e.hE(), new dmmr(this, doigVar, null), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void v(lvj lvjVar, fdae fdaeVar) {
        dmra dmraVar = this.f;
        dmraVar.r();
        fdaeVar.invoke();
        dmraVar.e(lvjVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final Object w(int i, fcxy fcxyVar) {
        Object objA;
        return (dmnj.a() && (objA = fdin.a(this.e.hE(), new dmmt(this, i, null), fcxyVar)) == fcyl.a) ? objA : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dmlz
    public final Duration a() {
        return this.j.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dmlz
    public final Duration b() {
        return this.j.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dmlz
    public final Object c(lvj lvjVar, jfw jfwVar, fcxy fcxyVar) {
        if (jfwVar.a == null) {
            throw new IllegalArgumentException("PreviewView cannot be null during bind.");
        }
        lvjVar.P().c(this.s);
        try {
            v(lvjVar, new fdae() { // from class: dmme
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdae
                public final Object invoke() {
                    ekrg ekrgVar = dmng.a;
                    return fctx.a;
                }
            });
            this.f.m(jfwVar);
        } catch (IllegalStateException e) {
            Object objFO = this.k.fO(new dmlt(e), fcxyVar);
            if (objFO == fcyl.a) {
                return objFO;
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0066, code lost:
    
        if (r8 != r1) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0080, code lost:
    
        if (r8.fO(r2, r0) != r1) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.dmlz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(fcxy fcxyVar) throws Throwable {
        dmmg dmmgVar;
        if (fcxyVar instanceof dmmg) {
            dmmgVar = (dmmg) fcxyVar;
            int i = dmmgVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dmmgVar.c = i - Integer.MIN_VALUE;
            } else {
                dmmgVar = new dmmg(this, fcxyVar);
            }
        }
        Object objA = dmmgVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dmmgVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            fdlr fdlrVar = this.r;
            if (fdlrVar != null) {
                fdlrVar.t(null);
            }
            this.r = null;
            if (this.p.b()) {
                fdue fdueVar = this.k;
                dmlv dmlvVar = dmlv.a;
                dmmgVar.c = 1;
                if (fdueVar.fO(dmlvVar, dmmgVar) != fcylVar) {
                }
            } else {
                fdue fdueVar2 = this.k;
                dmls dmlsVar = dmls.a;
                dmmgVar.c = 3;
            }
            return fcylVar;
        }
        if (i2 == 1) {
            fctl.b(objA);
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objA);
                return fctx.a;
            }
            fctl.b(objA);
            Uri uri = (Uri) objA;
            if (uri != null) {
                fdil.d(this.e, null, null, new dmmh(this, uri, null), 3);
            }
            fdue fdueVar22 = this.k;
            dmls dmlsVar2 = dmls.a;
            dmmgVar.c = 3;
        }
        dnzt dnztVar = this.p;
        dmmgVar.c = 2;
        objA = dnztVar.a(dmmgVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:32:0x008c */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:93:0x0020 */
    /* JADX DEBUG: Multi-variable search result rejected for r11v0, resolved type: dmbu */
    /* JADX DEBUG: Multi-variable search result rejected for r11v1, resolved type: fdci */
    /* JADX DEBUG: Multi-variable search result rejected for r11v2, resolved type: fdci */
    /* JADX DEBUG: Multi-variable search result rejected for r11v39, resolved type: fdci */
    /* JADX DEBUG: Multi-variable search result rejected for r11v7, resolved type: fdci */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0192, code lost:
    
        if (r11.fO(r2, r0) != r1) goto L65;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0181 A[PHI: r12
      0x0181: PHI (r12v32 java.lang.Object) = (r12v29 java.lang.Object), (r12v1 java.lang.Object) binds: [B:61:0x017f, B:13:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x019f A[Catch: all -> 0x00a5, TryCatch #1 {all -> 0x00a5, blocks: (B:21:0x0057, B:77:0x01b6, B:69:0x019b, B:71:0x019f, B:74:0x01a4, B:75:0x01a5, B:37:0x00a1, B:50:0x00eb, B:47:0x00d4), top: B:93:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01b6 A[Catch: all -> 0x00a5, PHI: r2 r11
      0x01b6: PHI (r2v22 fdci) = (r2v13 fdci), (r2v24 fdci) binds: [B:76:0x01b4, B:21:0x0057] A[DONT_GENERATE, DONT_INLINE]
      0x01b6: PHI (r11v36 'e' java.lang.Exception) = (r11v24 'e' java.lang.Exception), (r11v41 'e' java.lang.Exception) binds: [B:76:0x01b4, B:21:0x0057] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #1 {all -> 0x00a5, blocks: (B:21:0x0057, B:77:0x01b6, B:69:0x019b, B:71:0x019f, B:74:0x01a4, B:75:0x01a5, B:37:0x00a1, B:50:0x00eb, B:47:0x00d4), top: B:93:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01eb A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0210  */
    /* JADX WARN: Type inference failed for: r11v42, types: [fdci] */
    /* JADX WARN: Type inference failed for: r11v55 */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    @Override // defpackage.dmlz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(dmbu dmbuVar, fcxy fcxyVar) throws Throwable {
        dmmi dmmiVar;
        fcyh fcyhVarPlus;
        dmmj dmmjVar;
        dmbu dmbuVar2;
        Uri uri;
        dmbx dmbxVarT;
        fdci fdciVar;
        Uri uri2;
        Object objE;
        Uri uri3;
        dmbx dmbxVar;
        fdci fdciVar2;
        fdci fdciVar3;
        dmbx dmbxVar2;
        Uri uri4;
        fcyh fcyhVarPlus2;
        dmmj dmmjVar2;
        dmbx dmbxVar3;
        Uri uri5;
        fdue fdueVar;
        dmlt dmltVar;
        fcyh fcyhVarPlus3;
        dmmj dmmjVar3;
        if (fcxyVar instanceof dmmi) {
            dmmiVar = (dmmi) fcxyVar;
            int i = dmmiVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                dmmiVar.e = i - Integer.MIN_VALUE;
            } else {
                dmmiVar = new dmmi(this, fcxyVar);
            }
        }
        Object objU = dmmiVar.c;
        Object obj = fcyl.a;
        ?? r2 = dmmiVar.e;
        try {
            try {
            } catch (Throwable th) {
                th = th;
                dmbuVar = r2;
                fcyhVarPlus = this.e.hE().plus(fdmk.a);
                dmmjVar = new dmmj(dmbuVar, null);
                dmmiVar.a = th;
                dmmiVar.b = null;
                dmmiVar.f = null;
                dmmiVar.g = null;
                dmmiVar.e = 9;
                if (fdin.a(fcyhVarPlus, dmmjVar, dmmiVar) != obj) {
                    throw th;
                }
                return obj;
            }
        } catch (Throwable th2) {
            th = th2;
            fcyhVarPlus = this.e.hE().plus(fdmk.a);
            dmmjVar = new dmmj(dmbuVar, null);
            dmmiVar.a = th;
            dmmiVar.b = null;
            dmmiVar.f = null;
            dmmiVar.g = null;
            dmmiVar.e = 9;
            if (fdin.a(fcyhVarPlus, dmmjVar, dmmiVar) != obj) {
            }
            return obj;
        }
        switch (r2) {
            case 0:
                fctl.b(objU);
                doig doigVarA = dogh.a(dmly.b);
                dmmiVar.a = dmbuVar;
                dmmiVar.e = 1;
                objU = u(doigVarA, dmmiVar);
                dmbuVar2 = dmbuVar;
                if (objU != obj) {
                    uri = (Uri) objU;
                    dmbxVarT = t(dmbuVar2);
                    fdciVar = new fdci();
                    try {
                        dndk dndkVar = this.g;
                        dmmiVar.a = uri;
                        dmmiVar.b = dmbxVarT;
                        dmmiVar.f = fdciVar;
                        dmmiVar.g = fdciVar;
                        dmmiVar.e = 2;
                        objE = dndkVar.e(uri, dmmiVar);
                        if (objE != obj) {
                            uri3 = uri;
                            objU = objE;
                            dmbxVar = dmbxVarT;
                            fdciVar2 = fdciVar;
                            fdciVar2.a = objU;
                            dmmiVar.a = uri3;
                            dmmiVar.b = dmbxVar;
                            dmmiVar.f = fdciVar;
                            dmmiVar.g = null;
                            dmmiVar.e = 3;
                            if (w(1, dmmiVar) != obj) {
                                fdciVar3 = fdciVar;
                                dmbxVar2 = dmbxVar;
                                uri4 = uri3;
                                OutputStream outputStream = (OutputStream) fdciVar3.a;
                                dmmiVar.a = uri4;
                                dmmiVar.b = dmbxVar2;
                                dmmiVar.f = fdciVar3;
                                dmmiVar.e = 4;
                                fdiu fdiuVar = new fdiu(fcym.c(dmmiVar), 1);
                                fdiuVar.B();
                                dmra dmraVar = this.f;
                                baz bazVar = new baz();
                                bazVar.a(fdbq.f(dmraVar.c(), azg.a));
                                dmraVar.q(new bbb(outputStream, bazVar), this.c, new dmml(fdiuVar));
                                objU = fdiuVar.m();
                                if (objU != obj) {
                                    uri2 = uri4;
                                    fcyhVarPlus2 = this.e.hE().plus(fdmk.a);
                                    dmmjVar2 = new dmmj(fdciVar3, null);
                                    dmmiVar.a = uri2;
                                    dmmiVar.b = dmbxVar2;
                                    dmmiVar.f = null;
                                    dmmiVar.e = 5;
                                    if (fdin.a(fcyhVarPlus2, dmmjVar2, dmmiVar) != obj) {
                                        dmbxVar3 = dmbxVar2;
                                        uri5 = uri2;
                                        fcyh fcyhVarHE = this.e.hE();
                                        dmmk dmmkVar = new dmmk(this, uri5, dmbxVar3, null);
                                        dmmiVar.a = null;
                                        dmmiVar.b = null;
                                        dmmiVar.e = 10;
                                        objU = fdin.a(fcyhVarHE, dmmkVar, dmmiVar);
                                        if (objU != obj) {
                                            fdue fdueVar2 = this.k;
                                            dmlw dmlwVar = new dmlw((dojw) objU);
                                            dmmiVar.e = 11;
                                            break;
                                        }
                                    }
                                }
                            }
                        }
                    } catch (Exception e) {
                        e = e;
                        uri2 = uri;
                        if (!(e instanceof bbg)) {
                        }
                        dmmiVar.a = fdciVar;
                        dmmiVar.b = e;
                        dmmiVar.f = null;
                        dmmiVar.g = null;
                        dmmiVar.e = 6;
                        if (f(uri2, dmmiVar) != obj) {
                        }
                        return obj;
                    }
                }
                return obj;
            case 1:
                dmbu dmbuVar3 = (dmbu) dmmiVar.a;
                fctl.b(objU);
                dmbuVar2 = dmbuVar3;
                uri = (Uri) objU;
                dmbxVarT = t(dmbuVar2);
                fdciVar = new fdci();
                dndk dndkVar2 = this.g;
                dmmiVar.a = uri;
                dmmiVar.b = dmbxVarT;
                dmmiVar.f = fdciVar;
                dmmiVar.g = fdciVar;
                dmmiVar.e = 2;
                objE = dndkVar2.e(uri, dmmiVar);
                if (objE != obj) {
                }
                return obj;
            case 2:
                fdciVar2 = dmmiVar.g;
                fdciVar = dmmiVar.f;
                dmbxVar = (dmbx) dmmiVar.b;
                uri3 = (Uri) dmmiVar.a;
                try {
                    fctl.b(objU);
                    fdciVar2.a = objU;
                    dmmiVar.a = uri3;
                    dmmiVar.b = dmbxVar;
                    dmmiVar.f = fdciVar;
                    dmmiVar.g = null;
                    dmmiVar.e = 3;
                    if (w(1, dmmiVar) != obj) {
                    }
                } catch (Exception e2) {
                    e = e2;
                    uri2 = uri3;
                    if (!(e instanceof bbg)) {
                        throw e;
                    }
                    dmmiVar.a = fdciVar;
                    dmmiVar.b = e;
                    dmmiVar.f = null;
                    dmmiVar.g = null;
                    dmmiVar.e = 6;
                    if (f(uri2, dmmiVar) != obj) {
                    }
                    return obj;
                }
                return obj;
            case 3:
                fdciVar3 = dmmiVar.f;
                dmbxVar2 = (dmbx) dmmiVar.b;
                uri4 = (Uri) dmmiVar.a;
                try {
                    fctl.b(objU);
                    OutputStream outputStream2 = (OutputStream) fdciVar3.a;
                    dmmiVar.a = uri4;
                    dmmiVar.b = dmbxVar2;
                    dmmiVar.f = fdciVar3;
                    dmmiVar.e = 4;
                    fdiu fdiuVar2 = new fdiu(fcym.c(dmmiVar), 1);
                    fdiuVar2.B();
                    dmra dmraVar2 = this.f;
                    baz bazVar2 = new baz();
                    bazVar2.a(fdbq.f(dmraVar2.c(), azg.a));
                    dmraVar2.q(new bbb(outputStream2, bazVar2), this.c, new dmml(fdiuVar2));
                    objU = fdiuVar2.m();
                    if (objU != obj) {
                    }
                } catch (Exception e3) {
                    fdciVar = fdciVar3;
                    e = e3;
                    uri2 = uri4;
                    if (!(e instanceof bbg) && !(e instanceof IllegalStateException)) {
                        throw e;
                    }
                    dmmiVar.a = fdciVar;
                    dmmiVar.b = e;
                    dmmiVar.f = null;
                    dmmiVar.g = null;
                    dmmiVar.e = 6;
                    if (f(uri2, dmmiVar) != obj) {
                        fdueVar = this.k;
                        dmltVar = new dmlt(e);
                        dmmiVar.a = fdciVar;
                        dmmiVar.b = null;
                        dmmiVar.e = 7;
                        if (fdueVar.fO(dmltVar, dmmiVar) != obj) {
                        }
                    }
                    return obj;
                }
                return obj;
            case 4:
                fdciVar3 = dmmiVar.f;
                dmbxVar2 = (dmbx) dmmiVar.b;
                uri2 = (Uri) dmmiVar.a;
                try {
                    fctl.b(objU);
                    fcyhVarPlus2 = this.e.hE().plus(fdmk.a);
                    dmmjVar2 = new dmmj(fdciVar3, null);
                    dmmiVar.a = uri2;
                    dmmiVar.b = dmbxVar2;
                    dmmiVar.f = null;
                    dmmiVar.e = 5;
                    if (fdin.a(fcyhVarPlus2, dmmjVar2, dmmiVar) != obj) {
                    }
                } catch (Exception e4) {
                    fdciVar = fdciVar3;
                    e = e4;
                    if (!(e instanceof bbg)) {
                    }
                    dmmiVar.a = fdciVar;
                    dmmiVar.b = e;
                    dmmiVar.f = null;
                    dmmiVar.g = null;
                    dmmiVar.e = 6;
                    if (f(uri2, dmmiVar) != obj) {
                    }
                    return obj;
                }
                return obj;
            case 5:
                dmbxVar3 = (dmbx) dmmiVar.b;
                uri5 = (Uri) dmmiVar.a;
                fctl.b(objU);
                fcyh fcyhVarHE2 = this.e.hE();
                dmmk dmmkVar2 = new dmmk(this, uri5, dmbxVar3, null);
                dmmiVar.a = null;
                dmmiVar.b = null;
                dmmiVar.e = 10;
                objU = fdin.a(fcyhVarHE2, dmmkVar2, dmmiVar);
                if (objU != obj) {
                }
                return obj;
            case 6:
                e = (Exception) dmmiVar.b;
                fdciVar = (fdci) dmmiVar.a;
                fctl.b(objU);
                fdueVar = this.k;
                dmltVar = new dmlt(e);
                dmmiVar.a = fdciVar;
                dmmiVar.b = null;
                dmmiVar.e = 7;
                if (fdueVar.fO(dmltVar, dmmiVar) != obj) {
                    dmbuVar = fdciVar;
                    fctx fctxVar = fctx.a;
                    fcyhVarPlus3 = this.e.hE().plus(fdmk.a);
                    dmmjVar3 = new dmmj(dmbuVar, null);
                    dmmiVar.a = fctxVar;
                    dmmiVar.e = 8;
                    if (fdin.a(fcyhVarPlus3, dmmjVar3, dmmiVar) == obj) {
                        return fctxVar;
                    }
                }
                return obj;
            case 7:
                fdci fdciVar4 = (fdci) dmmiVar.a;
                fctl.b(objU);
                dmbuVar = fdciVar4;
                fctx fctxVar2 = fctx.a;
                fcyhVarPlus3 = this.e.hE().plus(fdmk.a);
                dmmjVar3 = new dmmj(dmbuVar, null);
                dmmiVar.a = fctxVar2;
                dmmiVar.e = 8;
                if (fdin.a(fcyhVarPlus3, dmmjVar3, dmmiVar) == obj) {
                    return obj;
                }
                break;
            case 8:
                fctx fctxVar3 = (fctx) dmmiVar.a;
                fctl.b(objU);
                return fctxVar3;
            case 9:
                Throwable th3 = (Throwable) dmmiVar.a;
                fctl.b(objU);
                throw th3;
            case 10:
                fctl.b(objU);
                fdue fdueVar22 = this.k;
                dmlw dmlwVar2 = new dmlw((dojw) objU);
                dmmiVar.e = 11;
                break;
            case 11:
                fctl.b(objU);
                return fctx.a;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dmlz
    public final Object f(Uri uri, fcxy fcxyVar) {
        Object objA = fdin.a(this.e.hE(), new dmmq(this, uri, null), fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dmlz
    public final Object g(dmrk dmrkVar, fcxy fcxyVar) {
        Object objA;
        dmrt dmrtVar = this.l;
        return (dmrtVar == null || (objA = dmrtVar.a(dmrkVar, new dmmu(this), fcxyVar)) != fcyl.a) ? fctx.a : objA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dmlz
    public final Object h(dmbu dmbuVar, fcxy fcxyVar) throws Throwable {
        fdlr fdlrVar = this.r;
        if (fdlrVar != null) {
            fdlrVar.t(null);
        }
        Object objS = s(dmbuVar, fcxyVar);
        return objS == fcyl.a ? objS : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dmlz
    public final fduj i() {
        return new fdug(this.k);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dmlz
    public final fdvc j() {
        fdvc fdvcVar;
        dmrt dmrtVar = this.l;
        return (dmrtVar == null || (fdvcVar = dmrtVar.n) == null) ? fdvf.a(new dmrw(null)) : fdvcVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dmlz
    public final fdvc k() {
        return this.m;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dmlz
    public final void l(lvj lvjVar, final azg azgVar) {
        if (this.f.s(azgVar)) {
            v(lvjVar, new fdae() { // from class: dmmf
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdae
                public final Object invoke() {
                    this.a.f.g(azgVar);
                    return fctx.a;
                }
            });
        } else {
            ((ekrd) a.j().h("com/google/android/libraries/compose/cameragallery/ui/camera/inapp/CameraManagerImpl", "setCamera", BasePaymentResult.ERROR_REQUEST_FAILED, "CameraManagerImpl.kt")).t("Attempted to set camera to CameraSelector: %s when this camera does not exist on this device.", azgVar);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dmlz
    public final void m(lvj lvjVar, final int i) {
        if (this.j.g.a) {
            return;
        }
        v(lvjVar, new fdae() { // from class: dmmd
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                this.a.f.i(i);
                return fctx.a;
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dmlz
    public final void n(int i) {
        this.f.j(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dmlz
    public final void o(float f) {
        this.f.x(f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dmlz
    public final void p(lvj lvjVar) {
        azg azgVarC = this.f.c();
        azg azgVar = azg.a;
        if (fdbq.f(azgVarC, azgVar)) {
            azgVar = azg.b;
        } else if (!fdbq.f(azgVarC, azg.b)) {
            azgVar = null;
        }
        if (azgVar != null) {
            l(lvjVar, azgVar);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // defpackage.dmlz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(dmbu dmbuVar, dnzg dnzgVar, fcxy fcxyVar) throws Throwable {
        dmmv dmmvVar;
        dmmx dmmxVar;
        dmbu dmbuVar2;
        dnzt dnztVar;
        dnzg dnzgVar2;
        dmbu dmbuVar3;
        fdue fdueVar;
        dmlu dmluVar;
        dmbu dmbuVar4;
        if (fcxyVar instanceof dmmv) {
            dmmvVar = (dmmv) fcxyVar;
            int i = dmmvVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dmmvVar.c = i - Integer.MIN_VALUE;
            } else {
                dmmvVar = new dmmv(this, fcxyVar);
            }
        }
        Object obj = dmmvVar.a;
        Object obj2 = fcyl.a;
        int i2 = dmmvVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            dnzt dnztVar2 = this.p;
            if (dnztVar2.b()) {
                ((ekrd) a.h().h("com/google/android/libraries/compose/cameragallery/ui/camera/inapp/CameraManagerImpl", "startGifRecording", 426, "CameraManagerImpl.kt")).q("Attempted to start GIF recording when already recording.");
                return fctx.a;
            }
            dmmxVar = new dmmx(this);
            doig doigVarA = dogh.a(dogt.a);
            dmbuVar2 = dmbuVar;
            dmmvVar.d = dmbuVar2;
            dmmvVar.f = dnzgVar;
            dmmvVar.e = dnztVar2;
            dmmvVar.g = dmmxVar;
            dmmvVar.c = 1;
            Object objU = u(doigVarA, dmmvVar);
            if (objU != obj2) {
                dnztVar = dnztVar2;
                obj = objU;
                dnzgVar2 = dnzgVar;
            }
            return obj2;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                dmbuVar4 = dmmvVar.d;
                fctl.b(obj);
                this.r = fdil.d(this.d, null, null, new dmmy(this, dmbuVar4, null), 3);
                return fctx.a;
            }
            dmbuVar3 = dmmvVar.d;
            fctl.b(obj);
            fdueVar = this.k;
            dmluVar = dmlu.a;
            dmmvVar.d = dmbuVar3;
            dmmvVar.c = 3;
            if (fdueVar.fO(dmluVar, dmmvVar) != obj2) {
                dmbuVar4 = dmbuVar3;
                this.r = fdil.d(this.d, null, null, new dmmy(this, dmbuVar4, null), 3);
                return fctx.a;
            }
            return obj2;
        }
        dmmxVar = dmmvVar.g;
        dnzt dnztVar3 = dmmvVar.e;
        dnzg dnzgVar3 = dmmvVar.f;
        dmbuVar2 = dmmvVar.d;
        fctl.b(obj);
        dnztVar = dnztVar3;
        dnzgVar2 = dnzgVar3;
        dmmx dmmxVar2 = dmmxVar;
        dmmb dmmbVar = this.j;
        dmmvVar.d = dmbuVar2;
        dmmvVar.f = null;
        dmmvVar.e = null;
        dmmvVar.g = null;
        dmmvVar.c = 2;
        Object objA = fdin.a(dnztVar.b.hE(), new dnzr(dnztVar, (Uri) obj, dmmbVar.e, dnzgVar2, dmmxVar2, null), dmmvVar);
        if (objA != obj2) {
            objA = fctx.a;
        }
        if (objA != obj2) {
            dmbuVar3 = dmbuVar2;
            fdueVar = this.k;
            dmluVar = dmlu.a;
            dmmvVar.d = dmbuVar3;
            dmmvVar.c = 3;
            if (fdueVar.fO(dmluVar, dmmvVar) != obj2) {
            }
        }
        return obj2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x008b, code lost:
    
        if (w(4, r2) != r3) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00d4, code lost:
    
        if (defpackage.eooa.a(r9, r2) != r3) goto L43;
     */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.dmlz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object r(dmbu dmbuVar, fcxy fcxyVar) throws Throwable {
        dmmm dmmmVar;
        dmbx dmbxVarT;
        fdci fdciVar;
        Object obj;
        dmbx dmbxVar;
        boolean zA;
        fdci fdciVar2;
        boolean z;
        if (fcxyVar instanceof dmmm) {
            dmmmVar = (dmmm) fcxyVar;
            int i = dmmmVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                dmmmVar.e = i - Integer.MIN_VALUE;
            } else {
                dmmmVar = new dmmm(this, fcxyVar);
            }
        }
        Object obj2 = dmmmVar.c;
        Object obj3 = fcyl.a;
        int i2 = dmmmVar.e;
        if (i2 == 0) {
            fctl.b(obj2);
            fdci fdciVar3 = new fdci();
            fdciVar3.a = null;
            dmra dmraVar = this.f;
            if (dmraVar.t()) {
                dmraVar.p();
                fdlr fdlrVar = this.q;
                if (fdlrVar != null) {
                    dmmmVar.e = 1;
                    if (fdlrVar.o(dmmmVar) != obj3) {
                    }
                }
                dmmmVar.e = 2;
            } else {
                dmbxVarT = t(dmbuVar);
                doig doigVarA = dogh.a(dmly.a);
                dmmmVar.f = fdciVar3;
                dmmmVar.g = dmbxVarT;
                dmmmVar.e = 3;
                Object objU = u(doigVarA, dmmmVar);
                if (objU != obj3) {
                    fdciVar = fdciVar3;
                    obj2 = objU;
                    Uri uri = (Uri) obj2;
                    dmmmVar.f = fdciVar;
                    dmmmVar.g = dmbxVarT;
                    dmmmVar.a = uri;
                    dmmmVar.e = 4;
                    if (w(3, dmmmVar) != obj3) {
                    }
                }
            }
            return obj3;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                fctl.b(obj2);
                return fctx.a;
            }
            if (i2 == 3) {
                dmbxVarT = dmmmVar.g;
                fdciVar = dmmmVar.f;
                fctl.b(obj2);
                Uri uri2 = (Uri) obj2;
                dmmmVar.f = fdciVar;
                dmmmVar.g = dmbxVarT;
                dmmmVar.a = uri2;
                dmmmVar.e = 4;
                if (w(3, dmmmVar) != obj3) {
                    dmbx dmbxVar2 = dmbxVarT;
                    obj = uri2;
                    dmbxVar = dmbxVar2;
                    zA = dmnj.a();
                    if (zA) {
                    }
                    fdciVar2 = fdciVar;
                    z = zA;
                    Uri uri3 = (Uri) obj;
                    this.q = fdpy.d(new fdrc(new fdtm(new fdpb(new dmnc(this, uri3, null)), new dmmo(this, fdciVar2, uri3, dmbxVar, z, null)), new dmmp(this, fdciVar2, null)), this.d);
                    return fctx.a;
                }
                return obj3;
            }
            if (i2 != 4) {
                if (i2 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                boolean z2 = dmmmVar.b;
                obj = dmmmVar.a;
                dmbx dmbxVar3 = dmmmVar.g;
                fdciVar2 = dmmmVar.f;
                fctl.b(obj2);
                dmbxVar = dmbxVar3;
                z = z2;
                Uri uri32 = (Uri) obj;
                this.q = fdpy.d(new fdrc(new fdtm(new fdpb(new dmnc(this, uri32, null)), new dmmo(this, fdciVar2, uri32, dmbxVar, z, null)), new dmmp(this, fdciVar2, null)), this.d);
                return fctx.a;
            }
            obj = dmmmVar.a;
            dmbx dmbxVar4 = dmmmVar.g;
            fdci fdciVar4 = dmmmVar.f;
            fctl.b(obj2);
            dmbxVar = dmbxVar4;
            fdciVar = fdciVar4;
            zA = dmnj.a();
            if (zA) {
                Duration duration = b;
                dmmmVar.f = fdciVar;
                dmmmVar.g = dmbxVar;
                dmmmVar.a = obj;
                dmmmVar.b = true;
                dmmmVar.e = 5;
            }
            fdciVar2 = fdciVar;
            z = zA;
            Uri uri322 = (Uri) obj;
            this.q = fdpy.d(new fdrc(new fdtm(new fdpb(new dmnc(this, uri322, null)), new dmmo(this, fdciVar2, uri322, dmbxVar, z, null)), new dmmp(this, fdciVar2, null)), this.d);
            return fctx.a;
        }
        fctl.b(obj2);
        dmmmVar.e = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x008f, code lost:
    
        if (r10.fO(r11, r0) == r1) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00ba, code lost:
    
        if (r10.fO(r2, r0) != r1) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object s(dmbu dmbuVar, fcxy fcxyVar) throws Throwable {
        dmne dmneVar;
        Uri uri;
        if (fcxyVar instanceof dmne) {
            dmneVar = (dmne) fcxyVar;
            int i = dmneVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dmneVar.c = i - Integer.MIN_VALUE;
            } else {
                dmneVar = new dmne(this, fcxyVar);
            }
        }
        Object objA = dmneVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dmneVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            this.r = null;
            if (!this.p.b()) {
                ((ekrd) a.h().h("com/google/android/libraries/compose/cameragallery/ui/camera/inapp/CameraManagerImpl", "stopGifRecordingInternal", 459, "CameraManagerImpl.kt")).q("Attempted to stop GIF recording when not currently recording.");
                return fctx.a;
            }
            fdue fdueVar = this.k;
            dmlv dmlvVar = dmlv.a;
            dmneVar.d = dmbuVar;
            dmneVar.c = 1;
            if (fdueVar.fO(dmlvVar, dmneVar) != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 == 4) {
                        fctl.b(objA);
                        fdue fdueVar2 = this.k;
                        dmlw dmlwVar = new dmlw((dojw) objA);
                        dmneVar.c = 5;
                    } else if (i2 != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }
                fctl.b(objA);
                return fctx.a;
            }
            dmbuVar = dmneVar.d;
            fctl.b(objA);
            uri = (Uri) objA;
            if (uri != null) {
                fdue fdueVar3 = this.k;
                dmlt dmltVar = new dmlt(new NullPointerException("GifRecorder did not return valid outputUri."));
                dmneVar.d = null;
                dmneVar.c = 3;
            } else {
                dmbx dmbxVarT = t(dmbuVar);
                fcyh fcyhVarHE = this.e.hE();
                dmnf dmnfVar = new dmnf(this, uri, dmbxVarT, null);
                dmneVar.d = null;
                dmneVar.c = 4;
                objA = fdin.a(fcyhVarHE, dmnfVar, dmneVar);
                if (objA != fcylVar) {
                    fdue fdueVar22 = this.k;
                    dmlw dmlwVar2 = new dmlw((dojw) objA);
                    dmneVar.c = 5;
                }
            }
            return fcylVar;
        }
        dmbuVar = dmneVar.d;
        fctl.b(objA);
        dnzt dnztVar = this.p;
        dmneVar.d = dmbuVar;
        dmneVar.c = 2;
        objA = dnztVar.a(dmneVar);
        if (objA != fcylVar) {
            uri = (Uri) objA;
            if (uri != null) {
            }
        }
        return fcylVar;
    }
}
