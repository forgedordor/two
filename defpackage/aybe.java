package defpackage;

import android.content.ContentUris;
import android.content.Context;
import android.net.Uri;
import android.provider.Telephony;
import com.google.android.apps.messaging.shared.datamodel.action.common.Action;
import com.google.android.ims.rcsservice.businessinfo.BusinessInfoDatabaseConstants;
import j$.util.Optional;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class aybe {
    public final fcsu A;
    public final fcsu B;
    public final fcsu C;
    public final fcsu D;
    public final fcsu E;
    public final fcsu F;
    public final fcsu G;
    public final fdjx H;
    public final fcyh I;
    public final fcyh J;
    public final fcsu K;
    public final fcsu L;
    public final cmoq M;
    public final cqjy N;
    public final fcsu O;
    public final fcsu P;
    public final fcsu Q;
    public final aqoe R;
    public final fcsu S;
    private final fcsu V;
    private final cogw W;
    private final crny X;
    private final fcsu Y;
    private final cmum Z;
    private final cggg aa;
    private final fcsu ab;
    private final fcsu ac;
    private final fcsu ad;
    private final fdjx ae;
    private final fcyh af;
    private final fcsu ag;
    private final fcsu ah;
    private final byeq ai;
    public final Action c;
    public final Context d;
    public final fcsu e;
    public final fcsu f;
    public final fcsu g;
    public final fcsu h;
    public final fcsu i;
    public final bbdl j;
    public final cmqj k;
    public final cmuq l;
    public final fcsu m;
    public final cmos n;
    public final fcsu o;
    public final crtq p;
    public final cmop q;
    public final axkf r;
    public final ayqe s;
    public final bxlc t;
    public final bbfn u;
    public final ceae v;
    public final bxkp w;
    public final bydb x;
    public final fcsu y;
    public final Optional z;
    public static final cqce a = cqce.g("BugleDataModel", "ReceiveMmsMessageAction");
    private static final eksp T = eksp.c("BugleDataModel");
    public static final ekrg b = ekrg.c("com/google/android/apps/messaging/shared/datamodel/action/ReceiveMmsMessageAsyncAction");
    private static final eksp U = eksp.c("BugleNotifications");

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aybe(Action action, Context context, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, bbdl bbdlVar, cogw cogwVar, cmqj cmqjVar, crny crnyVar, cmuq cmuqVar, fcsu fcsuVar7, fcsu fcsuVar8, cmos cmosVar, cmum cmumVar, fcsu fcsuVar9, crtq crtqVar, cmop cmopVar, axkf axkfVar, ayqe ayqeVar, cggg cgggVar, bxlc bxlcVar, bbfn bbfnVar, ceae ceaeVar, bxkp bxkpVar, byeq byeqVar, bydb bydbVar, fcsu fcsuVar10, Optional optional, fcsu fcsuVar11, fcsu fcsuVar12, fcsu fcsuVar13, fcsu fcsuVar14, fcsu fcsuVar15, fcsu fcsuVar16, fcsu fcsuVar17, fcsu fcsuVar18, fcsu fcsuVar19, fcsu fcsuVar20, fdjx fdjxVar, fcyh fcyhVar, fdjx fdjxVar2, fcyh fcyhVar2, fcyh fcyhVar3, fcsu fcsuVar21, fcsu fcsuVar22, fcsu fcsuVar23, cmoq cmoqVar, cqjy cqjyVar, fcsu fcsuVar24, fcsu fcsuVar25, fcsu fcsuVar26, fcsu fcsuVar27, aqoe aqoeVar, fcsu fcsuVar28) {
        this.c = action;
        this.d = context;
        this.e = fcsuVar;
        this.f = fcsuVar2;
        this.g = fcsuVar3;
        this.h = fcsuVar4;
        this.i = fcsuVar5;
        this.V = fcsuVar6;
        this.j = bbdlVar;
        this.W = cogwVar;
        this.k = cmqjVar;
        this.X = crnyVar;
        this.l = cmuqVar;
        this.m = fcsuVar7;
        this.Y = fcsuVar8;
        this.n = cmosVar;
        this.Z = cmumVar;
        this.o = fcsuVar9;
        this.p = crtqVar;
        this.q = cmopVar;
        this.r = axkfVar;
        this.s = ayqeVar;
        this.aa = cgggVar;
        this.t = bxlcVar;
        this.u = bbfnVar;
        this.v = ceaeVar;
        this.w = bxkpVar;
        this.ai = byeqVar;
        this.x = bydbVar;
        this.y = fcsuVar10;
        this.z = optional;
        this.A = fcsuVar11;
        this.B = fcsuVar12;
        this.C = fcsuVar13;
        this.ab = fcsuVar14;
        this.ac = fcsuVar15;
        this.D = fcsuVar16;
        this.E = fcsuVar17;
        this.F = fcsuVar18;
        this.G = fcsuVar19;
        this.ad = fcsuVar20;
        this.H = fdjxVar;
        this.I = fcyhVar;
        this.ae = fdjxVar2;
        this.J = fcyhVar2;
        this.af = fcyhVar3;
        this.ag = fcsuVar21;
        this.K = fcsuVar22;
        this.L = fcsuVar23;
        this.M = cmoqVar;
        this.N = cqjyVar;
        this.O = fcsuVar24;
        this.P = fcsuVar25;
        this.ah = fcsuVar26;
        this.Q = fcsuVar27;
        this.R = aqoeVar;
        this.S = fcsuVar28;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final Object E(byte[] bArr, fcxy fcxyVar) {
        Object objA = fdin.a(eicg.a(this.af), new aybd(null, this, bArr), fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v6, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object n(alqm alqmVar, fcxy fcxyVar) throws Throwable {
        axzt axztVar;
        Object obj;
        aybe aybeVar;
        if (fcxyVar instanceof axzt) {
            axztVar = (axzt) fcxyVar;
            int i = axztVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                axztVar.d = i - Integer.MIN_VALUE;
            } else {
                axztVar = new axzt(this, fcxyVar);
            }
        }
        Object obj2 = axztVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = axztVar.d;
        if (i2 == 0) {
            fctl.b(obj2);
            eiju eijuVarE = ((avpc) this.ac.b()).e(alqmVar);
            eijuVarE.getClass();
            axztVar.a = alqmVar;
            axztVar.e = this;
            axztVar.d = 1;
            Object objC = fdxs.c(eijuVarE, axztVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
            obj = objC;
            aybeVar = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aybe aybeVar2 = axztVar.e;
            Object obj3 = axztVar.a;
            fctl.b(obj2);
            aybeVar = aybeVar2;
            alqmVar = obj3;
            obj = obj2;
        }
        obj.getClass();
        ekgb ekgbVarR = ekgb.r(alqmVar);
        ekgbVarR.getClass();
        return new axzs(aybeVar, (Optional) obj, ekgbVarR);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object o(List list, fcxy fcxyVar) throws Throwable {
        axzu axzuVar;
        ekgb ekgbVar;
        aybe aybeVar;
        if (fcxyVar instanceof axzu) {
            axzuVar = (axzu) fcxyVar;
            int i = axzuVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                axzuVar.c = i - Integer.MIN_VALUE;
            } else {
                axzuVar = new axzu(this, fcxyVar);
            }
        }
        Object objC = axzuVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = axzuVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            ekgb ekgbVarB = ekfv.b(new fdeq(fcva.ax(list), true, new fdap() { // from class: axzq
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj) {
                    alqm alqmVar = (alqm) obj;
                    cqce cqceVar = aybe.a;
                    alqmVar.getClass();
                    return Boolean.valueOf(alqmVar.n() != null);
                }
            }));
            if (ekgbVarB.isEmpty()) {
                Optional optionalEmpty = Optional.empty();
                ekgb ekgbVar2 = ekoe.a;
                ekgbVar2.getClass();
                return new axzs(this, optionalEmpty, ekgbVar2);
            }
            eiju eijuVarK = ((avpc) this.ac.b()).k(ekgbVarB);
            axzuVar.e = (ekoe) ekgbVarB;
            axzuVar.d = this;
            axzuVar.c = 1;
            objC = fdxs.c(eijuVarK, axzuVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
            ekgbVar = ekgbVarB;
            aybeVar = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aybeVar = axzuVar.d;
            ekgbVar = axzuVar.e;
            fctl.b(objC);
        }
        objC.getClass();
        return new axzs(aybeVar, (Optional) objC, ekfv.a(ekgbVar));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object p(fcxy fcxyVar) throws Throwable {
        axzw axzwVar;
        if (fcxyVar instanceof axzw) {
            axzwVar = (axzw) fcxyVar;
            int i = axzwVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                axzwVar.c = i - Integer.MIN_VALUE;
            } else {
                axzwVar = new axzw(this, fcxyVar);
            }
        }
        Object objA = axzwVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = axzwVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            fcyh fcyhVarA = eicg.a(this.af);
            axzv axzvVar = new axzv(null, this);
            axzwVar.c = 1;
            objA = fdin.a(fcyhVarA, axzvVar, axzwVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        return Boolean.valueOf(!((Boolean) objA).booleanValue());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0102, code lost:
    
        if (defpackage.fdin.a(r4, r11, r6) == r7) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0156, code lost:
    
        if (E(r11, r6) != r7) goto L46;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x02cc A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01ce A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01fa A[Catch: lj -> 0x0212, TryCatch #0 {lj -> 0x0212, blocks: (B:68:0x01f6, B:70:0x01fa, B:71:0x020a, B:72:0x0211), top: B:108:0x01f6 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x020a A[Catch: lj -> 0x0212, TryCatch #0 {lj -> 0x0212, blocks: (B:68:0x01f6, B:70:0x01fa, B:71:0x020a, B:72:0x0211), top: B:108:0x01f6 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(Context context, byte[] bArr, int i, String str, fcxy fcxyVar) throws Throwable {
        ayaz ayazVar;
        Context context2;
        String str2;
        byte[] bArr2;
        int i2;
        lh lhVar;
        int iA;
        ll llVar;
        int i3;
        String str3;
        byte[] bArr3;
        fdci fdciVar;
        int i4;
        byte[] bArrF;
        byte[] bArrK;
        lh lhVar2;
        fdci fdciVar2;
        Object obj;
        String[] strArr;
        lh lhVar3;
        byte[] bArr4;
        int i5;
        Uri uri;
        lh lhVar4;
        cmny cmnyVar;
        String strB;
        if (fcxyVar instanceof ayaz) {
            ayazVar = (ayaz) fcxyVar;
            int i6 = ayazVar.i;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                ayazVar.i = i6 - Integer.MIN_VALUE;
            } else {
                ayazVar = new ayaz(this, fcxyVar);
            }
        }
        ayaz ayazVar2 = ayazVar;
        Object objA = ayazVar2.g;
        Object obj2 = fcyl.a;
        switch (ayazVar2.i) {
            case 0:
                fctl.b(objA);
                lh lhVarA = new ls(bArr, this.Z.a(i).v()).a();
                if (lhVarA == null) {
                    a.n("Invalid PUSH data");
                    ayazVar2.i = 1;
                    if (E(bArr, ayazVar2) != obj2) {
                        return null;
                    }
                } else {
                    if (this.M.f()) {
                        fcyh fcyhVarA = eicg.a(this.J);
                        ayav ayavVar = new ayav(null, this, bArr, lhVarA);
                        context2 = context;
                        ayazVar2.a = context2;
                        ayazVar2.b = bArr;
                        str2 = str;
                        ayazVar2.c = str2;
                        ayazVar2.d = lhVarA;
                        ayazVar2.e = i;
                        ayazVar2.i = 2;
                        break;
                    } else {
                        context2 = context;
                        str2 = str;
                    }
                    bArr2 = bArr;
                    i2 = i;
                    lhVar = lhVarA;
                    iA = lhVar.a();
                    fdci fdciVar3 = new fdci();
                    if (iA == 130) {
                        if (iA == 134 || iA == 136) {
                            cqbd cqbdVarE = a.e();
                            cqbdVarE.I("Received unsupported WAP Push.");
                            cqbdVarE.y(BusinessInfoDatabaseConstants.BusinessInfoPropertiesTableConstants.Columns.TYPE, iA);
                            cqbdVarE.r();
                            ayazVar2.a = lhVar;
                            ayazVar2.b = fdciVar3;
                            ayazVar2.c = null;
                            ayazVar2.d = null;
                            ayazVar2.e = i2;
                            ayazVar2.i = 3;
                            break;
                        } else {
                            cqbd cqbdVarB = a.b();
                            cqbdVarB.I("Received unrecognized WAP Push.");
                            cqbdVarB.y(BusinessInfoDatabaseConstants.BusinessInfoPropertiesTableConstants.Columns.TYPE, iA);
                            cqbdVarB.r();
                        }
                        lhVar2 = lhVar;
                        fdciVar2 = fdciVar3;
                        if (fdciVar2.a != null) {
                            return null;
                        }
                        fcyh fcyhVarA2 = eicg.a(this.J);
                        ayay ayayVar = new ayay(null, this, fdciVar2);
                        ayazVar2.a = lhVar2;
                        ayazVar2.b = null;
                        ayazVar2.c = null;
                        ayazVar2.d = null;
                        ayazVar2.j = null;
                        ayazVar2.e = i2;
                        ayazVar2.i = 7;
                        objA = fdin.a(fcyhVarA2, ayayVar, ayazVar2);
                        if (objA != obj2) {
                            lhVar4 = lhVar2;
                            cmnyVar = (cmny) objA;
                            lg lgVarC = lhVar4.a.c(137);
                            strB = lgVarC == null ? lgVarC.b() : null;
                            if (cmnyVar != null && strB != null) {
                                cmnyVar.r = ((alrj) this.C.b()).u(strB, i2);
                            }
                            return cmnyVar;
                        }
                    } else {
                        lhVar.getClass();
                        llVar = (ll) lhVar;
                        if (this.Z.a(i2).b.getBoolean("enabledTransID", false) && (bArrF = llVar.f()) != null && bArrF[bArrF.length - 1] == 61 && (bArrK = llVar.a.k(152)) != null) {
                            llVar.e(eomt.b(bArrF, bArrK));
                        }
                        fcyh fcyhVarA3 = eicg.a(this.J);
                        ayaw ayawVar = new ayaw(null, this, context2, llVar);
                        ayazVar2.a = bArr2;
                        ayazVar2.b = str2;
                        ayazVar2.c = lhVar;
                        ayazVar2.d = fdciVar3;
                        ayazVar2.j = llVar;
                        ayazVar2.e = i2;
                        ayazVar2.f = iA;
                        ayazVar2.i = 4;
                        Object objA2 = fdin.a(fcyhVarA3, ayawVar, ayazVar2);
                        if (objA2 != obj2) {
                            byte[] bArr5 = bArr2;
                            i3 = iA;
                            objA = objA2;
                            str3 = str2;
                            bArr3 = bArr5;
                            fdciVar = fdciVar3;
                            i4 = i2;
                            strArr = (String[]) objA;
                            if (strArr != null) {
                                try {
                                    fcyh fcyhVarA4 = eicg.a(this.J);
                                    lh lhVar5 = lhVar;
                                    try {
                                        ayax ayaxVar = new ayax(null, this, lhVar5, i4, str3);
                                        lhVar = lhVar5;
                                        ayazVar2.a = bArr3;
                                        ayazVar2.b = lhVar;
                                        ayazVar2.c = fdciVar;
                                        ayazVar2.d = null;
                                        ayazVar2.j = null;
                                        ayazVar2.e = i4;
                                        ayazVar2.f = i3;
                                        ayazVar2.i = 5;
                                        objA = fdin.a(fcyhVarA4, ayaxVar, ayazVar2);
                                    } catch (lj e) {
                                        e = e;
                                        lhVar = lhVar5;
                                        lhVar3 = lhVar;
                                        i5 = i3;
                                        bArr4 = bArr3;
                                        cqbd cqbdVarB2 = a.b();
                                        cqbdVarB2.I("Failed to save the data from PUSH.");
                                        cqbdVarB2.y(BusinessInfoDatabaseConstants.BusinessInfoPropertiesTableConstants.Columns.TYPE, i5);
                                        cqbdVarB2.s(e);
                                        ayazVar2.a = lhVar3;
                                        ayazVar2.b = fdciVar;
                                        ayazVar2.c = null;
                                        ayazVar2.d = null;
                                        ayazVar2.j = null;
                                        ayazVar2.e = i4;
                                        ayazVar2.i = 6;
                                        if (E(bArr4, ayazVar2) != obj2) {
                                        }
                                        return obj2;
                                    }
                                } catch (lj e2) {
                                    e = e2;
                                }
                                if (objA != obj2) {
                                    lhVar3 = lhVar;
                                    fdciVar2 = fdciVar;
                                    try {
                                        uri = (Uri) objA;
                                    } catch (lj e3) {
                                        e = e3;
                                        fdciVar = fdciVar2;
                                        i5 = i3;
                                        bArr4 = bArr3;
                                        cqbd cqbdVarB22 = a.b();
                                        cqbdVarB22.I("Failed to save the data from PUSH.");
                                        cqbdVarB22.y(BusinessInfoDatabaseConstants.BusinessInfoPropertiesTableConstants.Columns.TYPE, i5);
                                        cqbdVarB22.s(e);
                                        ayazVar2.a = lhVar3;
                                        ayazVar2.b = fdciVar;
                                        ayazVar2.c = null;
                                        ayazVar2.d = null;
                                        ayazVar2.j = null;
                                        ayazVar2.e = i4;
                                        ayazVar2.i = 6;
                                        if (E(bArr4, ayazVar2) != obj2) {
                                            i2 = i4;
                                            lhVar2 = lhVar3;
                                            fdciVar2 = fdciVar;
                                            if (fdciVar2.a != null) {
                                            }
                                        }
                                        return obj2;
                                    }
                                    if (uri != null) {
                                        throw new lj("failed to persist pdu");
                                    }
                                    fdciVar2.a = ContentUris.withAppendedId(Telephony.Mms.CONTENT_URI, ContentUris.parseId(uri));
                                    i2 = i4;
                                    lhVar2 = lhVar3;
                                    if (fdciVar2.a != null) {
                                    }
                                }
                            } else {
                                cqce cqceVar = a;
                                cqbd cqbdVarE2 = cqceVar.e();
                                cqbdVarE2.I("Received WAP Push is a dup.");
                                cqbdVarE2.C("dups", strArr);
                                cqbdVarE2.r();
                                if (cqceVar.t(2)) {
                                    byte[] bArrF2 = llVar.f();
                                    String str4 = bArrF2 != null ? new String(bArrF2, fdfy.a) : "NULL";
                                    cqbd cqbdVarD = cqceVar.d();
                                    cqbdVarD.I("Dup WAP Push url:");
                                    cqbdVarD.I(str4);
                                    cqbdVarD.r();
                                }
                                i2 = i4;
                                lhVar2 = lhVar;
                                fdciVar2 = fdciVar;
                                if (fdciVar2.a != null) {
                                }
                            }
                        }
                    }
                }
                return obj2;
            case 1:
                fctl.b(objA);
                return null;
            case 2:
                i2 = ayazVar2.e;
                lhVar = (lh) ayazVar2.d;
                String str5 = (String) ayazVar2.c;
                bArr2 = (byte[]) ayazVar2.b;
                context2 = (Context) ayazVar2.a;
                fctl.b(objA);
                str2 = str5;
                iA = lhVar.a();
                fdci fdciVar32 = new fdci();
                if (iA == 130) {
                }
                return obj2;
            case 3:
                i2 = ayazVar2.e;
                obj = ayazVar2.b;
                fdciVar2 = (fdci) obj;
                lhVar2 = (lh) ayazVar2.a;
                fctl.b(objA);
                if (fdciVar2.a != null) {
                }
                break;
            case 4:
                int i7 = ayazVar2.f;
                int i8 = ayazVar2.e;
                ll llVar2 = ayazVar2.j;
                fdci fdciVar4 = (fdci) ayazVar2.d;
                lh lhVar6 = (lh) ayazVar2.c;
                String str6 = (String) ayazVar2.b;
                bArr3 = (byte[]) ayazVar2.a;
                fctl.b(objA);
                llVar = llVar2;
                fdciVar = fdciVar4;
                str3 = str6;
                i4 = i8;
                lhVar = lhVar6;
                i3 = i7;
                strArr = (String[]) objA;
                if (strArr != null) {
                }
                break;
            case 5:
                i5 = ayazVar2.f;
                i4 = ayazVar2.e;
                fdci fdciVar5 = (fdci) ayazVar2.c;
                lhVar3 = (lh) ayazVar2.b;
                bArr4 = (byte[]) ayazVar2.a;
                try {
                    fctl.b(objA);
                    bArr3 = bArr4;
                    i3 = i5;
                    fdciVar2 = fdciVar5;
                    uri = (Uri) objA;
                    if (uri != null) {
                    }
                } catch (lj e4) {
                    e = e4;
                    fdciVar = fdciVar5;
                    cqbd cqbdVarB222 = a.b();
                    cqbdVarB222.I("Failed to save the data from PUSH.");
                    cqbdVarB222.y(BusinessInfoDatabaseConstants.BusinessInfoPropertiesTableConstants.Columns.TYPE, i5);
                    cqbdVarB222.s(e);
                    ayazVar2.a = lhVar3;
                    ayazVar2.b = fdciVar;
                    ayazVar2.c = null;
                    ayazVar2.d = null;
                    ayazVar2.j = null;
                    ayazVar2.e = i4;
                    ayazVar2.i = 6;
                    if (E(bArr4, ayazVar2) != obj2) {
                    }
                    return obj2;
                }
                break;
            case 6:
                i2 = ayazVar2.e;
                obj = ayazVar2.b;
                fdciVar2 = (fdci) obj;
                lhVar2 = (lh) ayazVar2.a;
                fctl.b(objA);
                if (fdciVar2.a != null) {
                }
                break;
            case 7:
                i2 = ayazVar2.e;
                lhVar4 = (lh) ayazVar2.a;
                fctl.b(objA);
                cmnyVar = (cmny) objA;
                lg lgVarC2 = lhVar4.a.c(137);
                if (lgVarC2 == null) {
                }
                if (cmnyVar != null) {
                    cmnyVar.r = ((alrj) this.C.b()).u(strB, i2);
                }
                return cmnyVar;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
