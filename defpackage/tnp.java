package defpackage;

import j$.util.Optional;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class tnp implements tnq {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/cloudstore/cmsrpc/deviceonboarding/CreatePairingDelegate");
    public final fcsu b;
    public final fcsu c;
    public final fcsu d;
    private final cecr e;
    private final fcsu f;
    private final fcsu g;
    private final fdjx h;
    private final fcyh i;
    private final fcsu j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public tnp(fcsu fcsuVar, cecr cecrVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fdjx fdjxVar, fcyh fcyhVar, fcsu fcsuVar6, fcsu fcsuVar7, aoou aoouVar) {
        fcsuVar.getClass();
        cecrVar.getClass();
        fcsuVar2.getClass();
        fcsuVar4.getClass();
        fdjxVar.getClass();
        fcyhVar.getClass();
        fcsuVar6.getClass();
        fcsuVar7.getClass();
        aoouVar.getClass();
        this.b = fcsuVar;
        this.e = cecrVar;
        this.f = fcsuVar2;
        this.g = fcsuVar3;
        this.c = fcsuVar4;
        this.d = fcsuVar5;
        this.h = fdjxVar;
        this.i = fcyhVar;
        this.j = fcsuVar7;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final ewyb l(epmr epmrVar) {
        int iOrdinal = epmrVar.ordinal();
        return iOrdinal != 0 ? iOrdinal != 2 ? ewyb.UNKNOWN_EVENT_TYPE : ewyb.CREATE_GAIA_PAIRING_CLIENT_FINISHED : ewyb.CREATE_GAIA_PAIRING_CLIENT_INIT;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.tnq
    public final eiju a(String str, long j, evqs evqsVar, epms epmsVar) {
        return auvw.c(this.h, fcyi.a, fdjz.a, new tnl(this, epmsVar, str, j, evqsVar, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(exuy exuyVar, String str, String str2, epmr epmrVar, int i, int i2, fcxy fcxyVar) throws Throwable {
        tnb tnbVar;
        byte[] bArrK;
        if (fcxyVar instanceof tnb) {
            tnbVar = (tnb) fcxyVar;
            int i3 = tnbVar.e;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                tnbVar.e = i3 - Integer.MIN_VALUE;
            } else {
                tnbVar = new tnb(this, fcxyVar);
            }
        }
        Object objF = tnbVar.c;
        fcyl fcylVar = fcyl.a;
        int i4 = tnbVar.e;
        if (i4 == 0) {
            fctl.b(objF);
            fcsu fcsuVar = this.b;
            bArrK = ((ceco) fcsuVar.b()).k(exuyVar);
            ceco cecoVar = (ceco) fcsuVar.b();
            tnbVar.f = str;
            tnbVar.g = str2;
            tnbVar.h = epmrVar;
            tnbVar.i = bArrK;
            tnbVar.a = i;
            tnbVar.b = i2;
            tnbVar.e = 1;
            objF = cecoVar.f(tnbVar);
            if (objF == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i2 = tnbVar.b;
            i = tnbVar.a;
            bArrK = tnbVar.i;
            epmrVar = tnbVar.h;
            str2 = tnbVar.g;
            str = tnbVar.f;
            fctl.b(objF);
        }
        String str3 = str;
        String str4 = str2;
        epnh epnhVar = (epnh) objF;
        if (epnhVar != null) {
            return ceco.r((ceco) this.b.b(), str3, str4, epnhVar, l(epmrVar), 3, 32);
        }
        ((ceco) this.b.b()).q(str3, str4, l(epmrVar), new Integer(i), new Integer(i2), 3);
        epng epngVar = (epng) epni.a.createBuilder();
        epngVar.getClass();
        exuy exuyVar2 = (exuy) evsn.parseFrom(exuy.a, bArrK);
        exuyVar2.getClass();
        epnj.h(exuyVar2, epngVar);
        epnj.i(epngVar);
        epnj.f(str3, epngVar);
        epnj.g(exmt.OK, epngVar);
        epnj.c(i, epngVar);
        epnj.b(i2, epngVar);
        return Optional.of(epnj.a(epngVar));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(fcxy fcxyVar) throws Throwable {
        tnd tndVar;
        if (fcxyVar instanceof tnd) {
            tndVar = (tnd) fcxyVar;
            int i = tndVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                tndVar.c = i - Integer.MIN_VALUE;
            } else {
                tndVar = new tnd(this, fcxyVar);
            }
        }
        Object objA = tndVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = tndVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            fcyh fcyhVarA = eicg.a(this.i);
            tnc tncVar = new tnc(null, this);
            tndVar.c = 1;
            objA = fdin.a(fcyhVarA, tncVar, tndVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        objA.getClass();
        return objA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(byte[] bArr, byte[] bArr2, fcxy fcxyVar) throws Throwable {
        tnf tnfVar;
        if (fcxyVar instanceof tnf) {
            tnfVar = (tnf) fcxyVar;
            int i = tnfVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                tnfVar.c = i - Integer.MIN_VALUE;
            } else {
                tnfVar = new tnf(this, fcxyVar);
            }
        }
        Object objA = tnfVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = tnfVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            fcyh fcyhVarA = eicg.a(this.i);
            tne tneVar = new tne(null, this, bArr, bArr2);
            tnfVar.c = 1;
            objA = fdin.a(fcyhVarA, tneVar, tnfVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        objA.getClass();
        return objA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:95:0x0025 */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0233, code lost:
    
        if (r1 == r9) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0286, code lost:
    
        if (r1 != r9) goto L88;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01a6 A[Catch: all -> 0x007a, PHI: r0 r1 r2 r3 r4 r7
      0x01a6: PHI (r0v20 epnf) = (r0v17 epnf), (r0v22 epnf) binds: [B:58:0x01a4, B:22:0x0077] A[DONT_GENERATE, DONT_INLINE]
      0x01a6: PHI (r1v25 java.lang.Object) = (r1v23 java.lang.Object), (r1v1 java.lang.Object) binds: [B:58:0x01a4, B:22:0x0077] A[DONT_GENERATE, DONT_INLINE]
      0x01a6: PHI (r2v27 ??) = (r2v44 ??), (r2v45 ??) binds: [B:58:0x01a4, B:22:0x0077] A[DONT_GENERATE, DONT_INLINE]
      0x01a6: PHI (r3v12 epmr) = (r3v10 epmr), (r3v13 epmr) binds: [B:58:0x01a4, B:22:0x0077] A[DONT_GENERATE, DONT_INLINE]
      0x01a6: PHI (r4v19 java.lang.String) = (r4v17 java.lang.String), (r4v22 java.lang.String) binds: [B:58:0x01a4, B:22:0x0077] A[DONT_GENERATE, DONT_INLINE]
      0x01a6: PHI (r7v5 tng) = (r7v4 tng), (r7v6 tng) binds: [B:58:0x01a4, B:22:0x0077] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #0 {all -> 0x007a, blocks: (B:21:0x0074, B:59:0x01a6, B:57:0x0180), top: B:95:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x020d A[Catch: all -> 0x003a, TryCatch #1 {all -> 0x003a, blocks: (B:13:0x0035, B:67:0x01eb, B:69:0x020d, B:71:0x0213), top: B:95:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0213 A[Catch: all -> 0x003a, TRY_LEAVE, TryCatch #1 {all -> 0x003a, blocks: (B:13:0x0035, B:67:0x01eb, B:69:0x020d, B:71:0x0213), top: B:95:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x023d A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0291  */
    /* JADX WARN: Type inference failed for: r14v0, types: [tnp] */
    /* JADX WARN: Type inference failed for: r2v20, types: [feav] */
    /* JADX WARN: Type inference failed for: r2v27, types: [feav] */
    /* JADX WARN: Type inference failed for: r2v3, types: [feav, int] */
    /* JADX WARN: Type inference failed for: r2v4, types: [feav] */
    /* JADX WARN: Type inference failed for: r2v44 */
    /* JADX WARN: Type inference failed for: r2v45 */
    /* JADX WARN: Type inference failed for: r2v46 */
    /* JADX WARN: Type inference failed for: r2v47 */
    /* JADX WARN: Type inference failed for: r2v5, types: [feav] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(String str, long j, epmr epmrVar, epnf epnfVar, ewyb ewybVar, evqs evqsVar, fcxy fcxyVar) throws Throwable {
        tng tngVar;
        String str2;
        epmr epmrVar2;
        ewyb ewybVar2;
        evqs evqsVar2;
        epnh epnhVar;
        exuy exuyVar;
        tng tngVar2;
        String str3;
        evqs evqsVar3;
        epmr epmrVar3;
        feav feavVar;
        epnf epnfVar2;
        epmr epmrVar4;
        feav feavVar2;
        String str4;
        epnf epnfVar3;
        epnf epnfVar4;
        epmr epmrVar5;
        String str5;
        tng tngVar3;
        Optional optional;
        String str6;
        epmr epmrVar6;
        epnf epnfVar5;
        feav feavVar3;
        feav feavVar4;
        cecq cecqVar;
        epnh epnhVarA;
        Object objR;
        epnf epnfVar6 = epnfVar;
        if (fcxyVar instanceof tng) {
            tngVar = (tng) fcxyVar;
            int i = tngVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                tngVar.f = i - Integer.MIN_VALUE;
            } else {
                tngVar = new tng(this, fcxyVar);
            }
        }
        tng tngVar4 = tngVar;
        Object objH = tngVar4.d;
        fcyl fcylVar = fcyl.a;
        ?? r2 = tngVar4.f;
        try {
            try {
                try {
                    switch (r2) {
                        case 0:
                            fctl.b(objH);
                            fcsu fcsuVar = this.b;
                            ceco cecoVar = (ceco) fcsuVar.b();
                            String str7 = epnfVar6.c;
                            str7.getClass();
                            str2 = str;
                            cecoVar.p(str7, str2, ewybVar, epnfVar6.g, epnfVar6.h, 3);
                            if (((ceco) fcsuVar.b()).j(str)) {
                                return Optional.empty();
                            }
                            ceco cecoVar2 = (ceco) fcsuVar.b();
                            tngVar4.a = str2;
                            epmrVar2 = epmrVar;
                            tngVar4.g = epmrVar2;
                            tngVar4.h = epnfVar6;
                            ewybVar2 = ewybVar;
                            tngVar4.b = ewybVar2;
                            evqsVar2 = evqsVar;
                            tngVar4.c = evqsVar2;
                            tngVar4.f = 1;
                            objH = cecoVar2.h(j, epnfVar6, tngVar4);
                            if (objH != fcylVar) {
                                epnhVar = (epnh) objH;
                                if (epnhVar == null) {
                                    ewyb ewybVar3 = ewybVar2;
                                    ceco cecoVar3 = (ceco) this.b.b();
                                    String str8 = epnfVar6.c;
                                    str8.getClass();
                                    return ceco.r(cecoVar3, str8, str2, epnhVar, ewybVar3, 3, 32);
                                }
                                exuyVar = epnfVar6.f;
                                if (exuyVar == null) {
                                    exuyVar = exuy.a;
                                }
                                exuyVar.getClass();
                                int iA = exux.a(exuyVar.c);
                                int i2 = (iA != 0 ? iA : 1) - 1;
                                if (i2 == 2) {
                                    tngVar2 = tngVar4;
                                    feav feavVar5 = cecs.a;
                                    feav feavVar6 = cecs.a;
                                    tngVar2.a = str2;
                                    tngVar2.g = epmrVar2;
                                    tngVar2.h = epnfVar6;
                                    tngVar2.b = evqsVar2;
                                    tngVar2.c = exuyVar;
                                    tngVar2.i = (feaz) feavVar6;
                                    tngVar2.f = 2;
                                    if (feavVar6.b(tngVar2) != fcylVar) {
                                        str3 = str2;
                                        evqsVar3 = evqsVar2;
                                        epmrVar3 = epmrVar2;
                                        feavVar = feavVar6;
                                        epnfVar2 = epnfVar6;
                                        tngVar2.a = feavVar;
                                        tngVar2.g = null;
                                        tngVar2.h = null;
                                        tngVar2.b = null;
                                        tngVar2.c = null;
                                        tngVar2.i = null;
                                        tngVar2.f = 3;
                                        objH = j(epnfVar2, epmrVar3, str3, exuyVar, evqsVar3, tngVar2);
                                        r2 = feavVar;
                                        break;
                                    }
                                } else {
                                    if (i2 != 4) {
                                        ceco cecoVar4 = (ceco) this.b.b();
                                        String str9 = epnfVar6.c;
                                        str9.getClass();
                                        return ceco.r(cecoVar4, str9, str2, epnh.WRONG_UKEY2_MESSAGE_TYPE, ewybVar2, 3, 32);
                                    }
                                    feav feavVar7 = cecs.a;
                                    feav feavVar8 = cecs.a;
                                    tngVar4.a = str2;
                                    tngVar4.g = epmrVar2;
                                    tngVar4.h = epnfVar6;
                                    tngVar4.b = exuyVar;
                                    tngVar4.c = feavVar8;
                                    tngVar4.f = 4;
                                    if (feavVar8.b(tngVar4) != fcylVar) {
                                        epmrVar4 = epmrVar2;
                                        feavVar2 = feavVar8;
                                        str4 = str2;
                                        epnfVar3 = epnfVar6;
                                        tngVar4.a = str4;
                                        tngVar4.g = epmrVar4;
                                        tngVar4.h = epnfVar3;
                                        tngVar4.b = feavVar2;
                                        tngVar4.c = null;
                                        tngVar4.f = 5;
                                        epnf epnfVar7 = epnfVar3;
                                        epmr epmrVar7 = epmrVar4;
                                        String str10 = str4;
                                        objH = i(epnfVar7, epmrVar7, str10, exuyVar, tngVar4);
                                        epnfVar4 = epnfVar7;
                                        epmrVar5 = epmrVar7;
                                        str5 = str10;
                                        tngVar3 = tngVar4;
                                        r2 = feavVar2;
                                        if (objH != fcylVar) {
                                            optional = (Optional) objH;
                                            if (!optional.isPresent()) {
                                                return optional;
                                            }
                                            r2.d();
                                            fcyh fcyhVarA = this.e.a();
                                            tngVar3.a = str5;
                                            tngVar3.g = epmrVar5;
                                            tngVar3.h = epnfVar4;
                                            tngVar3.b = null;
                                            tngVar3.f = 6;
                                            objH = ((fdme) fcyhVarA).hJ(tngVar3);
                                            if (objH != fcylVar) {
                                                str6 = str5;
                                                epmrVar6 = epmrVar5;
                                                epnfVar5 = epnfVar4;
                                                cecq cecqVar2 = (cecq) objH;
                                                feav feavVar9 = cecs.a;
                                                feavVar3 = cecs.a;
                                                tngVar3.a = str6;
                                                tngVar3.g = epmrVar6;
                                                tngVar3.h = epnfVar5;
                                                tngVar3.b = cecqVar2;
                                                tngVar3.c = feavVar3;
                                                tngVar3.f = 7;
                                                if (feavVar3.b(tngVar3) != fcylVar) {
                                                    feavVar4 = feavVar3;
                                                    cecqVar = cecqVar2;
                                                    tngVar3.a = feavVar4;
                                                    tngVar3.g = null;
                                                    tngVar3.h = null;
                                                    tngVar3.b = null;
                                                    tngVar3.c = null;
                                                    tngVar3.f = 8;
                                                    fcsu fcsuVar2 = this.b;
                                                    epnhVarA = ((ceco) fcsuVar2.b()).a(cecqVar);
                                                    ewyb ewybVarL = l(epmrVar6);
                                                    if (epnhVarA != epnh.NONE) {
                                                        objR = h(epnfVar5, str6, ewybVarL, tngVar3);
                                                    } else {
                                                        ceco cecoVar5 = (ceco) fcsuVar2.b();
                                                        String str11 = epnfVar5.c;
                                                        str11.getClass();
                                                        objR = ceco.r(cecoVar5, str11, str6, epnhVarA, ewybVarL, 3, 32);
                                                    }
                                                    objH = objR;
                                                    break;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                            return fcylVar;
                        case 1:
                            evqs evqsVar4 = (evqs) tngVar4.c;
                            ewyb ewybVar4 = (ewyb) tngVar4.b;
                            epnf epnfVar8 = tngVar4.h;
                            epmr epmrVar8 = tngVar4.g;
                            String str12 = (String) tngVar4.a;
                            fctl.b(objH);
                            evqsVar2 = evqsVar4;
                            epnfVar6 = epnfVar8;
                            str2 = str12;
                            ewybVar2 = ewybVar4;
                            epmrVar2 = epmrVar8;
                            epnhVar = (epnh) objH;
                            if (epnhVar == null) {
                            }
                            break;
                        case 2:
                            feaz feazVar = tngVar4.i;
                            exuy exuyVar2 = (exuy) tngVar4.c;
                            evqsVar3 = (evqs) tngVar4.b;
                            epnfVar2 = tngVar4.h;
                            epmrVar3 = tngVar4.g;
                            str3 = (String) tngVar4.a;
                            fctl.b(objH);
                            exuyVar = exuyVar2;
                            tngVar2 = tngVar4;
                            feavVar = feazVar;
                            tngVar2.a = feavVar;
                            tngVar2.g = null;
                            tngVar2.h = null;
                            tngVar2.b = null;
                            tngVar2.c = null;
                            tngVar2.i = null;
                            tngVar2.f = 3;
                            objH = j(epnfVar2, epmrVar3, str3, exuyVar, evqsVar3, tngVar2);
                            r2 = feavVar;
                            break;
                        case 3:
                            feav feavVar10 = (feav) tngVar4.a;
                            fctl.b(objH);
                            r2 = feavVar10;
                            return objH;
                        case 4:
                            feav feavVar11 = (feav) tngVar4.c;
                            exuy exuyVar3 = (exuy) tngVar4.b;
                            epnfVar3 = tngVar4.h;
                            epmrVar4 = tngVar4.g;
                            str4 = (String) tngVar4.a;
                            fctl.b(objH);
                            exuyVar = exuyVar3;
                            feavVar2 = feavVar11;
                            tngVar4.a = str4;
                            tngVar4.g = epmrVar4;
                            tngVar4.h = epnfVar3;
                            tngVar4.b = feavVar2;
                            tngVar4.c = null;
                            tngVar4.f = 5;
                            epnf epnfVar72 = epnfVar3;
                            epmr epmrVar72 = epmrVar4;
                            String str102 = str4;
                            objH = i(epnfVar72, epmrVar72, str102, exuyVar, tngVar4);
                            epnfVar4 = epnfVar72;
                            epmrVar5 = epmrVar72;
                            str5 = str102;
                            tngVar3 = tngVar4;
                            r2 = feavVar2;
                            if (objH != fcylVar) {
                            }
                            return fcylVar;
                        case 5:
                            feav feavVar12 = (feav) tngVar4.b;
                            epnfVar4 = tngVar4.h;
                            epmrVar5 = tngVar4.g;
                            str5 = (String) tngVar4.a;
                            fctl.b(objH);
                            tngVar3 = tngVar4;
                            r2 = feavVar12;
                            optional = (Optional) objH;
                            if (!optional.isPresent()) {
                            }
                            break;
                        case 6:
                            epnfVar4 = tngVar4.h;
                            epmr epmrVar9 = tngVar4.g;
                            String str13 = (String) tngVar4.a;
                            fctl.b(objH);
                            epmrVar6 = epmrVar9;
                            str6 = str13;
                            tngVar3 = tngVar4;
                            epnfVar5 = epnfVar4;
                            cecq cecqVar22 = (cecq) objH;
                            feav feavVar92 = cecs.a;
                            feavVar3 = cecs.a;
                            tngVar3.a = str6;
                            tngVar3.g = epmrVar6;
                            tngVar3.h = epnfVar5;
                            tngVar3.b = cecqVar22;
                            tngVar3.c = feavVar3;
                            tngVar3.f = 7;
                            if (feavVar3.b(tngVar3) != fcylVar) {
                            }
                            return fcylVar;
                        case 7:
                            feav feavVar13 = (feav) tngVar4.c;
                            cecq cecqVar3 = (cecq) tngVar4.b;
                            epnfVar5 = tngVar4.h;
                            epmrVar6 = tngVar4.g;
                            str6 = (String) tngVar4.a;
                            fctl.b(objH);
                            feavVar4 = feavVar13;
                            cecqVar = cecqVar3;
                            tngVar3 = tngVar4;
                            tngVar3.a = feavVar4;
                            tngVar3.g = null;
                            tngVar3.h = null;
                            tngVar3.b = null;
                            tngVar3.c = null;
                            tngVar3.f = 8;
                            fcsu fcsuVar22 = this.b;
                            epnhVarA = ((ceco) fcsuVar22.b()).a(cecqVar);
                            ewyb ewybVarL2 = l(epmrVar6);
                            if (epnhVarA != epnh.NONE) {
                            }
                            objH = objR;
                            break;
                        case 8:
                            feavVar4 = (feav) tngVar4.a;
                            fctl.b(objH);
                            return objH;
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } finally {
                }
            } finally {
            }
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(String str, long j, evqs evqsVar, epmr epmrVar, epnf epnfVar, fcxy fcxyVar) throws Throwable {
        tnh tnhVar;
        ewyb ewybVarL;
        String str2;
        String str3;
        String str4;
        String str5;
        Object obj;
        String str6;
        String str7;
        String str8;
        String str9;
        Object obj2;
        String str10;
        String str11;
        String str12;
        long jLongValue;
        Object objA;
        eiju eijuVarG;
        String str13;
        ewyb ewybVar;
        eiju eijuVarG2;
        String str14;
        ewyb ewybVar2;
        String str15;
        ewyb ewybVar3;
        if (fcxyVar instanceof tnh) {
            tnhVar = (tnh) fcxyVar;
            int i = tnhVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                tnhVar.c = i - Integer.MIN_VALUE;
            } else {
                tnhVar = new tnh(this, fcxyVar);
            }
        }
        tnh tnhVar2 = tnhVar;
        Object objG = tnhVar2.a;
        fcyl fcylVar = fcyl.a;
        int i2 = tnhVar2.c;
        if (i2 == 0) {
            fctl.b(objG);
            String str16 = epnfVar.c;
            str16.getClass();
            ewybVarL = l(epmrVar);
            try {
                try {
                    try {
                        Object objE = bvfd.a.e();
                        objE.getClass();
                        jLongValue = ((Number) objE).longValue();
                        str2 = str16;
                        str3 = "CreatePairingDelegate.kt";
                        obj = "BugleAlphaverse";
                        str6 = str;
                        str4 = "getGaiaPairingResponseWithExceptionHandling";
                        str5 = "com/google/android/apps/messaging/cloudstore/cmsrpc/deviceonboarding/CreatePairingDelegate";
                    } catch (fdmx e) {
                        e = e;
                        str2 = str16;
                        str3 = "CreatePairingDelegate.kt";
                        str4 = "getGaiaPairingResponseWithExceptionHandling";
                        str5 = "com/google/android/apps/messaging/cloudstore/cmsrpc/deviceonboarding/CreatePairingDelegate";
                        obj = "BugleAlphaverse";
                        str6 = str;
                    }
                } catch (fdmx e2) {
                    e = e2;
                    str2 = str16;
                    str7 = "CreatePairingDelegate.kt";
                    str8 = "getGaiaPairingResponseWithExceptionHandling";
                    str9 = "com/google/android/apps/messaging/cloudstore/cmsrpc/deviceonboarding/CreatePairingDelegate";
                    obj2 = "BugleAlphaverse";
                    str6 = str;
                }
            } catch (cect e3) {
                e = e3;
                str2 = str16;
                str6 = str;
            } catch (Exception e4) {
                e = e4;
                str2 = str16;
                str3 = "CreatePairingDelegate.kt";
                str4 = "getGaiaPairingResponseWithExceptionHandling";
                str5 = "com/google/android/apps/messaging/cloudstore/cmsrpc/deviceonboarding/CreatePairingDelegate";
                obj = "BugleAlphaverse";
                str6 = str;
            }
            try {
                tni tniVar = new tni(this, str6, j, epmrVar, epnfVar, ewybVarL, evqsVar, null);
                tnhVar2.d = str6;
                tnhVar2.e = str2;
                tnhVar2.f = ewybVarL;
                tnhVar2.c = 1;
                objA = fdna.a(jLongValue, tniVar, tnhVar2);
            } catch (cect e5) {
                e = e5;
                str12 = str2;
                ceco cecoVar = (ceco) this.b.b();
                tnhVar2.d = str6;
                tnhVar2.e = str12;
                tnhVar2.f = ewybVarL;
                tnhVar2.c = 3;
                objG = cecoVar.g(e, tnhVar2);
                if (objG != fcylVar) {
                }
            } catch (fdmx e6) {
                e = e6;
                str8 = str4;
                str9 = str5;
                obj2 = obj;
                str7 = str3;
                str11 = str2;
                ekrw ekrwVarJ = a.j();
                ekrwVarJ.X(eksq.a, obj2);
                ((ekrd) ((ekrd) ekrwVarJ).g(e).h(str9, str8, 155, str7)).q("CreateGaiaPairingResponse timeout");
                eijuVarG2 = ((bvqv) this.f.b()).g(bvqq.ERROR_TIME_OUT);
                tnhVar2.d = str6;
                tnhVar2.e = str11;
                tnhVar2.f = ewybVarL;
                tnhVar2.c = 2;
                if (fdxs.c(eijuVarG2, tnhVar2) != fcylVar) {
                }
            } catch (Exception e7) {
                e = e7;
                str10 = str2;
                ekrw ekrwVarJ2 = a.j();
                ekrwVarJ2.X(eksq.a, obj);
                ((ekrd) ((ekrd) ekrwVarJ2).g(e).h(str5, str4, 180, str3)).q("UNKNOWN_EXCEPTION");
                eijuVarG = ((bvqv) this.f.b()).g(bvqq.UNKNOWN);
                tnhVar2.d = str6;
                tnhVar2.e = str10;
                tnhVar2.f = ewybVarL;
                tnhVar2.c = 4;
                if (fdxs.c(eijuVarG, tnhVar2) != fcylVar) {
                }
            }
            return objA == fcylVar ? fcylVar : objA;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                ewybVar2 = tnhVar2.f;
                str11 = tnhVar2.e;
                str14 = tnhVar2.d;
                fctl.b(objG);
                this.e.b(cecq.g);
                return ceco.r((ceco) this.b.b(), str11, str14, epnh.VERIFICATION_TIMED_OUT, ewybVar2, 3, 32);
            }
            if (i2 == 3) {
                ewybVar3 = tnhVar2.f;
                str12 = tnhVar2.e;
                str15 = tnhVar2.d;
                fctl.b(objG);
                fcti fctiVar = (fcti) objG;
                return ((ceco) this.b.b()).n(str12, str15, (epnh) fctiVar.a, ewybVar3, 3, (exuy) fctiVar.b);
            }
            if (i2 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ewybVar = tnhVar2.f;
            str10 = tnhVar2.e;
            str13 = tnhVar2.d;
            fctl.b(objG);
            this.e.b(cecq.a);
            return ceco.r((ceco) this.b.b(), str10, str13, epnh.UNKNOWN, ewybVar, 3, 32);
        }
        ewyb ewybVar4 = tnhVar2.f;
        String str17 = tnhVar2.e;
        String str18 = tnhVar2.d;
        try {
            fctl.b(objG);
            return objG;
        } catch (cect e8) {
            e = e8;
            ewybVarL = ewybVar4;
            str6 = str18;
            str12 = str17;
            ceco cecoVar2 = (ceco) this.b.b();
            tnhVar2.d = str6;
            tnhVar2.e = str12;
            tnhVar2.f = ewybVarL;
            tnhVar2.c = 3;
            objG = cecoVar2.g(e, tnhVar2);
            if (objG != fcylVar) {
                str15 = str6;
                ewybVar3 = ewybVarL;
                fcti fctiVar2 = (fcti) objG;
                return ((ceco) this.b.b()).n(str12, str15, (epnh) fctiVar2.a, ewybVar3, 3, (exuy) fctiVar2.b);
            }
        } catch (fdmx e9) {
            e = e9;
            ewybVarL = ewybVar4;
            str6 = str18;
            str11 = str17;
            str7 = "CreatePairingDelegate.kt";
            str8 = "getGaiaPairingResponseWithExceptionHandling";
            str9 = "com/google/android/apps/messaging/cloudstore/cmsrpc/deviceonboarding/CreatePairingDelegate";
            obj2 = "BugleAlphaverse";
            ekrw ekrwVarJ3 = a.j();
            ekrwVarJ3.X(eksq.a, obj2);
            ((ekrd) ((ekrd) ekrwVarJ3).g(e).h(str9, str8, 155, str7)).q("CreateGaiaPairingResponse timeout");
            eijuVarG2 = ((bvqv) this.f.b()).g(bvqq.ERROR_TIME_OUT);
            tnhVar2.d = str6;
            tnhVar2.e = str11;
            tnhVar2.f = ewybVarL;
            tnhVar2.c = 2;
            if (fdxs.c(eijuVarG2, tnhVar2) != fcylVar) {
                str14 = str6;
                ewybVar2 = ewybVarL;
                this.e.b(cecq.g);
                return ceco.r((ceco) this.b.b(), str11, str14, epnh.VERIFICATION_TIMED_OUT, ewybVar2, 3, 32);
            }
        } catch (Exception e10) {
            e = e10;
            ewybVarL = ewybVar4;
            str6 = str18;
            str10 = str17;
            str3 = "CreatePairingDelegate.kt";
            str4 = "getGaiaPairingResponseWithExceptionHandling";
            str5 = "com/google/android/apps/messaging/cloudstore/cmsrpc/deviceonboarding/CreatePairingDelegate";
            obj = "BugleAlphaverse";
            ekrw ekrwVarJ22 = a.j();
            ekrwVarJ22.X(eksq.a, obj);
            ((ekrd) ((ekrd) ekrwVarJ22).g(e).h(str5, str4, 180, str3)).q("UNKNOWN_EXCEPTION");
            eijuVarG = ((bvqv) this.f.b()).g(bvqq.UNKNOWN);
            tnhVar2.d = str6;
            tnhVar2.e = str10;
            tnhVar2.f = ewybVarL;
            tnhVar2.c = 4;
            if (fdxs.c(eijuVarG, tnhVar2) != fcylVar) {
                str13 = str6;
                ewybVar = ewybVarL;
                this.e.b(cecq.a);
                return ceco.r((ceco) this.b.b(), str10, str13, epnh.UNKNOWN, ewybVar, 3, 32);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(evqs evqsVar, fcxy fcxyVar) throws Throwable {
        tnj tnjVar;
        Object obj;
        Object next;
        if (fcxyVar instanceof tnj) {
            tnjVar = (tnj) fcxyVar;
            int i = tnjVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                tnjVar.d = i - Integer.MIN_VALUE;
            } else {
                tnjVar = new tnj(this, fcxyVar);
            }
        }
        Object objC = tnjVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = tnjVar.d;
        try {
            if (i2 == 0) {
                fctl.b(objC);
                eiju eijuVarA = ((ceel) this.g.b()).a();
                tnjVar.a = evqsVar;
                tnjVar.d = 1;
                objC = fdxs.c(eijuVarA, tnjVar);
                obj = evqsVar;
                if (objC == fcylVar) {
                    return fcylVar;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Object obj2 = tnjVar.a;
                fctl.b(objC);
                obj = obj2;
            }
            List list = (List) objC;
            list.getClass();
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                ezpl ezplVar = ((ezlt) next).b;
                if (ezplVar == null) {
                    ezplVar = ezpl.a;
                }
                if (fdbq.f(ezplVar.b, ((evqs) obj).E())) {
                    break;
                }
            }
            ezlt ezltVar = (ezlt) next;
            if (ezltVar == null) {
                ekrw ekrwVarH = a.h();
                ekrwVarH.X(eksq.a, "BugleAlphaverse");
                ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/cloudstore/cmsrpc/deviceonboarding/CreatePairingDelegate", "getLocationInfo", 393, "CreatePairingDelegate.kt")).q("pairingClientInfo is null, skip updating location info");
                return fctx.a;
            }
            bvqv bvqvVar = (bvqv) this.f.b();
            String str = ezltVar.f;
            str.getClass();
            String str2 = ezltVar.d;
            str2.getClass();
            String str3 = ezltVar.e;
            str3.getClass();
            String str4 = ezltVar.c;
            str4.getClass();
            bvqvVar.i(str, str2, str3, str4);
            return fctx.a;
        } catch (Throwable th) {
            ekrw ekrwVarJ = a.j();
            ekrwVarJ.X(eksq.a, "BugleAlphaverse");
            ((ekrd) ((ekrd) ekrwVarJ).g(th).h("com/google/android/apps/messaging/cloudstore/cmsrpc/deviceonboarding/CreatePairingDelegate", "getLocationInfo", 387, "CreatePairingDelegate.kt")).q("Failed to retrieve device name and geo location info");
            return fctx.a;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Type inference failed for r10v24. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r2v5. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0133 A[Catch: cpoa -> 0x0218, cpny -> 0x021d, TryCatch #24 {cpny -> 0x021d, cpoa -> 0x0218, blocks: (B:78:0x01f0, B:57:0x012d, B:59:0x0133, B:62:0x016f, B:71:0x01b8, B:73:0x01c7, B:75:0x01cd, B:79:0x0210, B:80:0x0217, B:56:0x0125), top: B:126:0x0125 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01b8 A[Catch: cpoa -> 0x0218, cpny -> 0x021d, TRY_ENTER, TryCatch #24 {cpny -> 0x021d, cpoa -> 0x0218, blocks: (B:78:0x01f0, B:57:0x012d, B:59:0x0133, B:62:0x016f, B:71:0x01b8, B:73:0x01c7, B:75:0x01cd, B:79:0x0210, B:80:0x0217, B:56:0x0125), top: B:126:0x0125 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r11v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r21v0, types: [tnp] */
    /* JADX WARN: Type inference failed for: r5v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:64:0x0198 -> B:145:0x01a0). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(epnf epnfVar, String str, ewyb ewybVar, fcxy fcxyVar) throws Throwable {
        tnk tnkVar;
        String str2;
        ewyb ewybVar2;
        epnf epnfVar2;
        String str3;
        ewyb ewybVar3;
        ewyb ewybVar4;
        epnf epnfVar3;
        String str4;
        ewyb ewybVar5;
        ewyb ewybVar6;
        Set set;
        String str5;
        Map map;
        byte[] bArr;
        Iterator it;
        ?? r5;
        dggk dggkVar;
        byte[] bArr2;
        Map map2;
        ewyb ewybVar7;
        String str6;
        epnf epnfVar4;
        byte[] bArr3;
        Iterator it2;
        byte[] bArrQ;
        epmv epmvVar;
        evqs byteString;
        ewyb ewybVar8;
        if (fcxyVar instanceof tnk) {
            tnkVar = (tnk) fcxyVar;
            int i = tnkVar.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                tnkVar.g = i - Integer.MIN_VALUE;
            } else {
                tnkVar = new tnk(this, fcxyVar);
            }
        }
        Object objC = tnkVar.e;
        fcyl fcylVar = fcyl.a;
        switch (tnkVar.g) {
            case 0:
                fctl.b(objC);
                try {
                    tnkVar.h = epnfVar;
                    str2 = str;
                } catch (cpny e) {
                    e = e;
                    str2 = str;
                } catch (cpoa e2) {
                    e = e2;
                    str2 = str;
                }
                try {
                    tnkVar.i = str2;
                    ewybVar2 = ewybVar;
                    try {
                        tnkVar.j = ewybVar2;
                        tnkVar.g = 6;
                        objC = c(tnkVar);
                        if (objC != fcylVar) {
                            epnfVar3 = epnfVar;
                            str4 = str2;
                            ewybVar5 = ewybVar2;
                            epmv epmvVar2 = (epmv) epmw.a.createBuilder();
                            epmvVar2.getClass();
                            evqs evqsVarA = evwm.a((byte[]) objC);
                            epmvVar2.copyOnWrite();
                            ((epmw) epmvVar2.instance).b = evqsVarA;
                            evsn evsnVarBuild = epmvVar2.build();
                            evsnVarBuild.getClass();
                            byteString = ((epmw) evsnVarBuild).toByteString();
                            epnfVar2 = epnfVar3;
                            ewybVar8 = ewybVar5;
                            str3 = str4;
                            try {
                                ceco cecoVar = (ceco) this.b.b();
                                String str7 = epnfVar2.c;
                                str7.getClass();
                                cecoVar.q(str7, str3, ewybVar8, null, null, 3);
                                epng epngVar = (epng) epni.a.createBuilder();
                                epngVar.getClass();
                                String str8 = epnfVar2.c;
                                str8.getClass();
                                epnj.f(str8, epngVar);
                                epnj.g(exmt.OK, epngVar);
                                epnj.e(byteString, epngVar);
                                return Optional.of(epnj.a(epngVar));
                            } catch (cpny e3) {
                                e = e3;
                                ewybVar4 = ewybVar8;
                                ekrw ekrwVarJ = a.j();
                                ekrwVarJ.X(eksq.a, "BugleAlphaverse");
                                ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/cloudstore/cmsrpc/deviceonboarding/CreatePairingDelegate", "getSuccessResponseWithBackupKey", 487, "CreatePairingDelegate.kt")).p(e);
                                ceco cecoVar2 = (ceco) this.b.b();
                                String str9 = epnfVar2.c;
                                str9.getClass();
                                return ceco.r(cecoVar2, str9, str3, epnh.CMS_BACKUP_KEY_NOT_FOUND, ewybVar4, 3, 32);
                            } catch (cpoa e4) {
                                e = e4;
                                ewybVar3 = ewybVar8;
                                ekrw ekrwVarJ2 = a.j();
                                ekrwVarJ2.X(eksq.a, "BugleAlphaverse");
                                ((ekrd) ekrwVarJ2.h("com/google/android/apps/messaging/cloudstore/cmsrpc/deviceonboarding/CreatePairingDelegate", "getSuccessResponseWithBackupKey", 498, "CreatePairingDelegate.kt")).p(e);
                                ceco cecoVar3 = (ceco) this.b.b();
                                String str10 = epnfVar2.c;
                                str10.getClass();
                                return ceco.r(cecoVar3, str10, str3, epnh.UNABLE_TO_ENCRYPT_CMS_BACKUP_KEY, ewybVar3, 3, 32);
                            }
                        }
                        return fcylVar;
                    } catch (cpny e5) {
                        e = e5;
                        epnfVar2 = epnfVar;
                        str3 = str2;
                        ewybVar4 = ewybVar2;
                        ekrw ekrwVarJ3 = a.j();
                        ekrwVarJ3.X(eksq.a, "BugleAlphaverse");
                        ((ekrd) ekrwVarJ3.h("com/google/android/apps/messaging/cloudstore/cmsrpc/deviceonboarding/CreatePairingDelegate", "getSuccessResponseWithBackupKey", 487, "CreatePairingDelegate.kt")).p(e);
                        ceco cecoVar22 = (ceco) this.b.b();
                        String str92 = epnfVar2.c;
                        str92.getClass();
                        return ceco.r(cecoVar22, str92, str3, epnh.CMS_BACKUP_KEY_NOT_FOUND, ewybVar4, 3, 32);
                    } catch (cpoa e6) {
                        e = e6;
                        epnfVar2 = epnfVar;
                        str3 = str2;
                        ewybVar3 = ewybVar2;
                        ekrw ekrwVarJ22 = a.j();
                        ekrwVarJ22.X(eksq.a, "BugleAlphaverse");
                        ((ekrd) ekrwVarJ22.h("com/google/android/apps/messaging/cloudstore/cmsrpc/deviceonboarding/CreatePairingDelegate", "getSuccessResponseWithBackupKey", 498, "CreatePairingDelegate.kt")).p(e);
                        ceco cecoVar32 = (ceco) this.b.b();
                        String str102 = epnfVar2.c;
                        str102.getClass();
                        return ceco.r(cecoVar32, str102, str3, epnh.UNABLE_TO_ENCRYPT_CMS_BACKUP_KEY, ewybVar3, 3, 32);
                    }
                } catch (cpny e7) {
                    e = e7;
                    ewybVar2 = ewybVar;
                    epnfVar2 = epnfVar;
                    str3 = str2;
                    ewybVar4 = ewybVar2;
                    ekrw ekrwVarJ32 = a.j();
                    ekrwVarJ32.X(eksq.a, "BugleAlphaverse");
                    ((ekrd) ekrwVarJ32.h("com/google/android/apps/messaging/cloudstore/cmsrpc/deviceonboarding/CreatePairingDelegate", "getSuccessResponseWithBackupKey", 487, "CreatePairingDelegate.kt")).p(e);
                    ceco cecoVar222 = (ceco) this.b.b();
                    String str922 = epnfVar2.c;
                    str922.getClass();
                    return ceco.r(cecoVar222, str922, str3, epnh.CMS_BACKUP_KEY_NOT_FOUND, ewybVar4, 3, 32);
                } catch (cpoa e8) {
                    e = e8;
                    ewybVar2 = ewybVar;
                    epnfVar2 = epnfVar;
                    str3 = str2;
                    ewybVar3 = ewybVar2;
                    ekrw ekrwVarJ222 = a.j();
                    ekrwVarJ222.X(eksq.a, "BugleAlphaverse");
                    ((ekrd) ekrwVarJ222.h("com/google/android/apps/messaging/cloudstore/cmsrpc/deviceonboarding/CreatePairingDelegate", "getSuccessResponseWithBackupKey", 498, "CreatePairingDelegate.kt")).p(e);
                    ceco cecoVar322 = (ceco) this.b.b();
                    String str1022 = epnfVar2.c;
                    str1022.getClass();
                    return ceco.r(cecoVar322, str1022, str3, epnh.UNABLE_TO_ENCRYPT_CMS_BACKUP_KEY, ewybVar3, 3, 32);
                }
            case 1:
                ewybVar6 = tnkVar.j;
                String str11 = tnkVar.i;
                epnf epnfVar5 = tnkVar.h;
                try {
                    fctl.b(objC);
                    Set set2 = (Set) objC;
                    Map linkedHashMap = new LinkedHashMap();
                    ceco cecoVar4 = (ceco) this.b.b();
                    tnkVar.h = epnfVar5;
                    tnkVar.i = str11;
                    tnkVar.j = ewybVar6;
                    tnkVar.a = set2;
                    tnkVar.b = linkedHashMap;
                    tnkVar.g = 2;
                    Object objE = cecoVar4.e(tnkVar);
                    if (objE != fcylVar) {
                        set = set2;
                        objC = objE;
                        epnfVar2 = epnfVar5;
                        str5 = str11;
                        map = linkedHashMap;
                        try {
                            bArr = ((bajj) objC).d;
                            it = set.iterator();
                            if (!it.hasNext()) {
                                dggkVar = (dggk) it.next();
                                eiju eijuVarG = ((cexn) this.j.b()).a(dggkVar.a).g();
                                tnkVar.h = epnfVar2;
                                tnkVar.i = str5;
                                tnkVar.j = ewybVar6;
                                tnkVar.a = map;
                                tnkVar.b = bArr;
                                tnkVar.c = it;
                                tnkVar.d = dggkVar;
                                tnkVar.k = null;
                                tnkVar.g = 3;
                                Object objC2 = fdxs.c(eijuVarG, tnkVar);
                                if (objC2 != fcylVar) {
                                    bArr2 = bArr;
                                    objC = objC2;
                                    Iterator it3 = it;
                                    map2 = map;
                                    r5 = it3;
                                    String str12 = dggkVar.a;
                                    evqs evqsVar = ((cevr) objC).v;
                                    evqsVar.getClass();
                                    byte[] bArrI = evqsVar.I();
                                    bArrI.getClass();
                                    tnkVar.h = epnfVar2;
                                    tnkVar.i = str5;
                                    tnkVar.j = ewybVar6;
                                    tnkVar.a = map2;
                                    tnkVar.b = bArr2;
                                    tnkVar.c = r5;
                                    tnkVar.d = map2;
                                    tnkVar.k = str12;
                                    tnkVar.g = 4;
                                    objC = d(bArrI, bArr2, tnkVar);
                                    if (objC != fcylVar) {
                                        byte[] bArr4 = bArr2;
                                        ewybVar7 = ewybVar6;
                                        str6 = str12;
                                        epnfVar4 = epnfVar2;
                                        bArr3 = bArr4;
                                        str3 = str5;
                                        it2 = r5;
                                        map = map2;
                                        try {
                                            map2.put(str6, evwm.a((byte[]) objC));
                                            it = it2;
                                            bArr = bArr3;
                                            epnfVar2 = epnfVar4;
                                            ewybVar6 = ewybVar7;
                                            str5 = str3;
                                            if (!it.hasNext()) {
                                                bnar bnarVarC = ((cpqk) this.c.b()).c(2);
                                                if (bnarVarC == null || (bArrQ = bnarVarC.q()) == null) {
                                                    throw new cpny("Cms backup key not found");
                                                }
                                                epmv epmvVar3 = (epmv) epmw.a.createBuilder();
                                                tnkVar.h = epnfVar2;
                                                tnkVar.i = str5;
                                                tnkVar.j = ewybVar6;
                                                tnkVar.a = epmvVar3;
                                                tnkVar.b = null;
                                                tnkVar.c = null;
                                                tnkVar.d = null;
                                                tnkVar.k = null;
                                                tnkVar.g = 5;
                                                objC = d(bArrQ, bArr, tnkVar);
                                                if (objC != fcylVar) {
                                                    epmvVar = epmvVar3;
                                                    evqs evqsVarA2 = evwm.a((byte[]) objC);
                                                    epmvVar.copyOnWrite();
                                                    epmw epmwVar = (epmw) epmvVar.instance;
                                                    epmw epmwVar2 = epmw.a;
                                                    epmwVar.b = evqsVarA2;
                                                    byteString = ((epmw) epmvVar.build()).toByteString();
                                                    ewybVar8 = ewybVar6;
                                                    str3 = str5;
                                                    ceco cecoVar5 = (ceco) this.b.b();
                                                    String str72 = epnfVar2.c;
                                                    str72.getClass();
                                                    cecoVar5.q(str72, str3, ewybVar8, null, null, 3);
                                                    epng epngVar2 = (epng) epni.a.createBuilder();
                                                    epngVar2.getClass();
                                                    String str82 = epnfVar2.c;
                                                    str82.getClass();
                                                    epnj.f(str82, epngVar2);
                                                    epnj.g(exmt.OK, epngVar2);
                                                    epnj.e(byteString, epngVar2);
                                                    return Optional.of(epnj.a(epngVar2));
                                                }
                                            }
                                        } catch (cpny e9) {
                                            e = e9;
                                            epnfVar2 = epnfVar4;
                                            ewybVar4 = ewybVar7;
                                            ekrw ekrwVarJ322 = a.j();
                                            ekrwVarJ322.X(eksq.a, "BugleAlphaverse");
                                            ((ekrd) ekrwVarJ322.h("com/google/android/apps/messaging/cloudstore/cmsrpc/deviceonboarding/CreatePairingDelegate", "getSuccessResponseWithBackupKey", 487, "CreatePairingDelegate.kt")).p(e);
                                            ceco cecoVar2222 = (ceco) this.b.b();
                                            String str9222 = epnfVar2.c;
                                            str9222.getClass();
                                            return ceco.r(cecoVar2222, str9222, str3, epnh.CMS_BACKUP_KEY_NOT_FOUND, ewybVar4, 3, 32);
                                        } catch (cpoa e10) {
                                            e = e10;
                                            epnfVar2 = epnfVar4;
                                            ewybVar3 = ewybVar7;
                                            ekrw ekrwVarJ2222 = a.j();
                                            ekrwVarJ2222.X(eksq.a, "BugleAlphaverse");
                                            ((ekrd) ekrwVarJ2222.h("com/google/android/apps/messaging/cloudstore/cmsrpc/deviceonboarding/CreatePairingDelegate", "getSuccessResponseWithBackupKey", 498, "CreatePairingDelegate.kt")).p(e);
                                            ceco cecoVar3222 = (ceco) this.b.b();
                                            String str10222 = epnfVar2.c;
                                            str10222.getClass();
                                            return ceco.r(cecoVar3222, str10222, str3, epnh.UNABLE_TO_ENCRYPT_CMS_BACKUP_KEY, ewybVar3, 3, 32);
                                        }
                                    }
                                }
                            }
                        } catch (cpny e11) {
                            e = e11;
                            ewybVar4 = ewybVar6;
                            str3 = str5;
                            ekrw ekrwVarJ3222 = a.j();
                            ekrwVarJ3222.X(eksq.a, "BugleAlphaverse");
                            ((ekrd) ekrwVarJ3222.h("com/google/android/apps/messaging/cloudstore/cmsrpc/deviceonboarding/CreatePairingDelegate", "getSuccessResponseWithBackupKey", 487, "CreatePairingDelegate.kt")).p(e);
                            ceco cecoVar22222 = (ceco) this.b.b();
                            String str92222 = epnfVar2.c;
                            str92222.getClass();
                            return ceco.r(cecoVar22222, str92222, str3, epnh.CMS_BACKUP_KEY_NOT_FOUND, ewybVar4, 3, 32);
                        } catch (cpoa e12) {
                            e = e12;
                            ewybVar3 = ewybVar6;
                            str3 = str5;
                            ekrw ekrwVarJ22222 = a.j();
                            ekrwVarJ22222.X(eksq.a, "BugleAlphaverse");
                            ((ekrd) ekrwVarJ22222.h("com/google/android/apps/messaging/cloudstore/cmsrpc/deviceonboarding/CreatePairingDelegate", "getSuccessResponseWithBackupKey", 498, "CreatePairingDelegate.kt")).p(e);
                            ceco cecoVar32222 = (ceco) this.b.b();
                            String str102222 = epnfVar2.c;
                            str102222.getClass();
                            return ceco.r(cecoVar32222, str102222, str3, epnh.UNABLE_TO_ENCRYPT_CMS_BACKUP_KEY, ewybVar3, 3, 32);
                        }
                    }
                    return fcylVar;
                } catch (cpny e13) {
                    e = e13;
                    ewybVar4 = ewybVar6;
                    str3 = str11;
                    epnfVar2 = epnfVar5;
                    ekrw ekrwVarJ32222 = a.j();
                    ekrwVarJ32222.X(eksq.a, "BugleAlphaverse");
                    ((ekrd) ekrwVarJ32222.h("com/google/android/apps/messaging/cloudstore/cmsrpc/deviceonboarding/CreatePairingDelegate", "getSuccessResponseWithBackupKey", 487, "CreatePairingDelegate.kt")).p(e);
                    ceco cecoVar222222 = (ceco) this.b.b();
                    String str922222 = epnfVar2.c;
                    str922222.getClass();
                    return ceco.r(cecoVar222222, str922222, str3, epnh.CMS_BACKUP_KEY_NOT_FOUND, ewybVar4, 3, 32);
                } catch (cpoa e14) {
                    e = e14;
                    ewybVar3 = ewybVar6;
                    str3 = str11;
                    epnfVar2 = epnfVar5;
                    ekrw ekrwVarJ222222 = a.j();
                    ekrwVarJ222222.X(eksq.a, "BugleAlphaverse");
                    ((ekrd) ekrwVarJ222222.h("com/google/android/apps/messaging/cloudstore/cmsrpc/deviceonboarding/CreatePairingDelegate", "getSuccessResponseWithBackupKey", 498, "CreatePairingDelegate.kt")).p(e);
                    ceco cecoVar322222 = (ceco) this.b.b();
                    String str1022222 = epnfVar2.c;
                    str1022222.getClass();
                    return ceco.r(cecoVar322222, str1022222, str3, epnh.UNABLE_TO_ENCRYPT_CMS_BACKUP_KEY, ewybVar3, 3, 32);
                }
            case 2:
                Map map3 = (Map) tnkVar.b;
                Set set3 = (Set) tnkVar.a;
                ewyb ewybVar9 = tnkVar.j;
                str5 = tnkVar.i;
                epnfVar2 = tnkVar.h;
                try {
                    fctl.b(objC);
                    map = map3;
                    ewybVar6 = ewybVar9;
                    set = set3;
                    bArr = ((bajj) objC).d;
                    it = set.iterator();
                    if (!it.hasNext()) {
                    }
                    return fcylVar;
                } catch (cpny e15) {
                    e = e15;
                    ewybVar4 = ewybVar9;
                    str3 = str5;
                    ekrw ekrwVarJ322222 = a.j();
                    ekrwVarJ322222.X(eksq.a, "BugleAlphaverse");
                    ((ekrd) ekrwVarJ322222.h("com/google/android/apps/messaging/cloudstore/cmsrpc/deviceonboarding/CreatePairingDelegate", "getSuccessResponseWithBackupKey", 487, "CreatePairingDelegate.kt")).p(e);
                    ceco cecoVar2222222 = (ceco) this.b.b();
                    String str9222222 = epnfVar2.c;
                    str9222222.getClass();
                    return ceco.r(cecoVar2222222, str9222222, str3, epnh.CMS_BACKUP_KEY_NOT_FOUND, ewybVar4, 3, 32);
                } catch (cpoa e16) {
                    e = e16;
                    ewybVar3 = ewybVar9;
                    str3 = str5;
                    ekrw ekrwVarJ2222222 = a.j();
                    ekrwVarJ2222222.X(eksq.a, "BugleAlphaverse");
                    ((ekrd) ekrwVarJ2222222.h("com/google/android/apps/messaging/cloudstore/cmsrpc/deviceonboarding/CreatePairingDelegate", "getSuccessResponseWithBackupKey", 498, "CreatePairingDelegate.kt")).p(e);
                    ceco cecoVar3222222 = (ceco) this.b.b();
                    String str10222222 = epnfVar2.c;
                    str10222222.getClass();
                    return ceco.r(cecoVar3222222, str10222222, str3, epnh.UNABLE_TO_ENCRYPT_CMS_BACKUP_KEY, ewybVar3, 3, 32);
                }
            case 3:
                dggk dggkVar2 = (dggk) tnkVar.d;
                r5 = tnkVar.c;
                byte[] bArr5 = (byte[]) tnkVar.b;
                Map map4 = (Map) tnkVar.a;
                ewyb ewybVar10 = tnkVar.j;
                String str13 = tnkVar.i;
                epnf epnfVar6 = tnkVar.h;
                try {
                    fctl.b(objC);
                    dggkVar = dggkVar2;
                    ewybVar6 = ewybVar10;
                    epnfVar2 = epnfVar6;
                    bArr2 = bArr5;
                    map2 = map4;
                    str5 = str13;
                    String str122 = dggkVar.a;
                    evqs evqsVar2 = ((cevr) objC).v;
                    evqsVar2.getClass();
                    byte[] bArrI2 = evqsVar2.I();
                    bArrI2.getClass();
                    tnkVar.h = epnfVar2;
                    tnkVar.i = str5;
                    tnkVar.j = ewybVar6;
                    tnkVar.a = map2;
                    tnkVar.b = bArr2;
                    tnkVar.c = r5;
                    tnkVar.d = map2;
                    tnkVar.k = str122;
                    tnkVar.g = 4;
                    objC = d(bArrI2, bArr2, tnkVar);
                    if (objC != fcylVar) {
                    }
                    return fcylVar;
                } catch (cpny e17) {
                    e = e17;
                    ewybVar4 = ewybVar10;
                    str3 = str13;
                    epnfVar2 = epnfVar6;
                    ekrw ekrwVarJ3222222 = a.j();
                    ekrwVarJ3222222.X(eksq.a, "BugleAlphaverse");
                    ((ekrd) ekrwVarJ3222222.h("com/google/android/apps/messaging/cloudstore/cmsrpc/deviceonboarding/CreatePairingDelegate", "getSuccessResponseWithBackupKey", 487, "CreatePairingDelegate.kt")).p(e);
                    ceco cecoVar22222222 = (ceco) this.b.b();
                    String str92222222 = epnfVar2.c;
                    str92222222.getClass();
                    return ceco.r(cecoVar22222222, str92222222, str3, epnh.CMS_BACKUP_KEY_NOT_FOUND, ewybVar4, 3, 32);
                } catch (cpoa e18) {
                    e = e18;
                    ewybVar3 = ewybVar10;
                    str3 = str13;
                    epnfVar2 = epnfVar6;
                    ekrw ekrwVarJ22222222 = a.j();
                    ekrwVarJ22222222.X(eksq.a, "BugleAlphaverse");
                    ((ekrd) ekrwVarJ22222222.h("com/google/android/apps/messaging/cloudstore/cmsrpc/deviceonboarding/CreatePairingDelegate", "getSuccessResponseWithBackupKey", 498, "CreatePairingDelegate.kt")).p(e);
                    ceco cecoVar32222222 = (ceco) this.b.b();
                    String str102222222 = epnfVar2.c;
                    str102222222.getClass();
                    return ceco.r(cecoVar32222222, str102222222, str3, epnh.UNABLE_TO_ENCRYPT_CMS_BACKUP_KEY, ewybVar3, 3, 32);
                }
            case 4:
                str6 = tnkVar.k;
                map2 = (Map) tnkVar.d;
                ?? r11 = tnkVar.c;
                bArr3 = (byte[]) tnkVar.b;
                Map map5 = (Map) tnkVar.a;
                ewybVar7 = tnkVar.j;
                str3 = tnkVar.i;
                epnf epnfVar7 = tnkVar.h;
                try {
                    fctl.b(objC);
                    epnfVar4 = epnfVar7;
                    map = map5;
                    it2 = r11;
                    map2.put(str6, evwm.a((byte[]) objC));
                    it = it2;
                    bArr = bArr3;
                    epnfVar2 = epnfVar4;
                    ewybVar6 = ewybVar7;
                    str5 = str3;
                    if (!it.hasNext()) {
                    }
                    return fcylVar;
                } catch (cpny e19) {
                    e = e19;
                    epnfVar2 = epnfVar7;
                    ewybVar4 = ewybVar7;
                    ekrw ekrwVarJ32222222 = a.j();
                    ekrwVarJ32222222.X(eksq.a, "BugleAlphaverse");
                    ((ekrd) ekrwVarJ32222222.h("com/google/android/apps/messaging/cloudstore/cmsrpc/deviceonboarding/CreatePairingDelegate", "getSuccessResponseWithBackupKey", 487, "CreatePairingDelegate.kt")).p(e);
                    ceco cecoVar222222222 = (ceco) this.b.b();
                    String str922222222 = epnfVar2.c;
                    str922222222.getClass();
                    return ceco.r(cecoVar222222222, str922222222, str3, epnh.CMS_BACKUP_KEY_NOT_FOUND, ewybVar4, 3, 32);
                } catch (cpoa e20) {
                    e = e20;
                    epnfVar2 = epnfVar7;
                    ewybVar3 = ewybVar7;
                    ekrw ekrwVarJ222222222 = a.j();
                    ekrwVarJ222222222.X(eksq.a, "BugleAlphaverse");
                    ((ekrd) ekrwVarJ222222222.h("com/google/android/apps/messaging/cloudstore/cmsrpc/deviceonboarding/CreatePairingDelegate", "getSuccessResponseWithBackupKey", 498, "CreatePairingDelegate.kt")).p(e);
                    ceco cecoVar322222222 = (ceco) this.b.b();
                    String str1022222222 = epnfVar2.c;
                    str1022222222.getClass();
                    return ceco.r(cecoVar322222222, str1022222222, str3, epnh.UNABLE_TO_ENCRYPT_CMS_BACKUP_KEY, ewybVar3, 3, 32);
                }
            case 5:
                epmvVar = (epmv) tnkVar.a;
                ewybVar6 = tnkVar.j;
                String str14 = tnkVar.i;
                epnf epnfVar8 = tnkVar.h;
                try {
                    fctl.b(objC);
                    epnfVar2 = epnfVar8;
                    str5 = str14;
                    evqs evqsVarA22 = evwm.a((byte[]) objC);
                    epmvVar.copyOnWrite();
                    epmw epmwVar3 = (epmw) epmvVar.instance;
                    epmw epmwVar22 = epmw.a;
                    epmwVar3.b = evqsVarA22;
                    byteString = ((epmw) epmvVar.build()).toByteString();
                    ewybVar8 = ewybVar6;
                    str3 = str5;
                    ceco cecoVar52 = (ceco) this.b.b();
                    String str722 = epnfVar2.c;
                    str722.getClass();
                    cecoVar52.q(str722, str3, ewybVar8, null, null, 3);
                    epng epngVar22 = (epng) epni.a.createBuilder();
                    epngVar22.getClass();
                    String str822 = epnfVar2.c;
                    str822.getClass();
                    epnj.f(str822, epngVar22);
                    epnj.g(exmt.OK, epngVar22);
                    epnj.e(byteString, epngVar22);
                    return Optional.of(epnj.a(epngVar22));
                } catch (cpny e21) {
                    e = e21;
                    epnfVar2 = epnfVar8;
                    ewybVar4 = ewybVar6;
                    str3 = str14;
                    ekrw ekrwVarJ322222222 = a.j();
                    ekrwVarJ322222222.X(eksq.a, "BugleAlphaverse");
                    ((ekrd) ekrwVarJ322222222.h("com/google/android/apps/messaging/cloudstore/cmsrpc/deviceonboarding/CreatePairingDelegate", "getSuccessResponseWithBackupKey", 487, "CreatePairingDelegate.kt")).p(e);
                    ceco cecoVar2222222222 = (ceco) this.b.b();
                    String str9222222222 = epnfVar2.c;
                    str9222222222.getClass();
                    return ceco.r(cecoVar2222222222, str9222222222, str3, epnh.CMS_BACKUP_KEY_NOT_FOUND, ewybVar4, 3, 32);
                } catch (cpoa e22) {
                    e = e22;
                    epnfVar2 = epnfVar8;
                    ewybVar3 = ewybVar6;
                    str3 = str14;
                    ekrw ekrwVarJ2222222222 = a.j();
                    ekrwVarJ2222222222.X(eksq.a, "BugleAlphaverse");
                    ((ekrd) ekrwVarJ2222222222.h("com/google/android/apps/messaging/cloudstore/cmsrpc/deviceonboarding/CreatePairingDelegate", "getSuccessResponseWithBackupKey", 498, "CreatePairingDelegate.kt")).p(e);
                    ceco cecoVar3222222222 = (ceco) this.b.b();
                    String str10222222222 = epnfVar2.c;
                    str10222222222.getClass();
                    return ceco.r(cecoVar3222222222, str10222222222, str3, epnh.UNABLE_TO_ENCRYPT_CMS_BACKUP_KEY, ewybVar3, 3, 32);
                }
            case 6:
                ewybVar5 = tnkVar.j;
                str4 = tnkVar.i;
                epnfVar3 = tnkVar.h;
                try {
                    fctl.b(objC);
                    epmv epmvVar22 = (epmv) epmw.a.createBuilder();
                    epmvVar22.getClass();
                    evqs evqsVarA3 = evwm.a((byte[]) objC);
                    epmvVar22.copyOnWrite();
                    ((epmw) epmvVar22.instance).b = evqsVarA3;
                    evsn evsnVarBuild2 = epmvVar22.build();
                    evsnVarBuild2.getClass();
                    byteString = ((epmw) evsnVarBuild2).toByteString();
                    epnfVar2 = epnfVar3;
                    ewybVar8 = ewybVar5;
                    str3 = str4;
                    ceco cecoVar522 = (ceco) this.b.b();
                    String str7222 = epnfVar2.c;
                    str7222.getClass();
                    cecoVar522.q(str7222, str3, ewybVar8, null, null, 3);
                    epng epngVar222 = (epng) epni.a.createBuilder();
                    epngVar222.getClass();
                    String str8222 = epnfVar2.c;
                    str8222.getClass();
                    epnj.f(str8222, epngVar222);
                    epnj.g(exmt.OK, epngVar222);
                    epnj.e(byteString, epngVar222);
                    return Optional.of(epnj.a(epngVar222));
                } catch (cpny e23) {
                    e = e23;
                    epnfVar2 = epnfVar3;
                    ewybVar4 = ewybVar5;
                    str3 = str4;
                    ekrw ekrwVarJ3222222222 = a.j();
                    ekrwVarJ3222222222.X(eksq.a, "BugleAlphaverse");
                    ((ekrd) ekrwVarJ3222222222.h("com/google/android/apps/messaging/cloudstore/cmsrpc/deviceonboarding/CreatePairingDelegate", "getSuccessResponseWithBackupKey", 487, "CreatePairingDelegate.kt")).p(e);
                    ceco cecoVar22222222222 = (ceco) this.b.b();
                    String str92222222222 = epnfVar2.c;
                    str92222222222.getClass();
                    return ceco.r(cecoVar22222222222, str92222222222, str3, epnh.CMS_BACKUP_KEY_NOT_FOUND, ewybVar4, 3, 32);
                } catch (cpoa e24) {
                    e = e24;
                    epnfVar2 = epnfVar3;
                    ewybVar3 = ewybVar5;
                    str3 = str4;
                    ekrw ekrwVarJ22222222222 = a.j();
                    ekrwVarJ22222222222.X(eksq.a, "BugleAlphaverse");
                    ((ekrd) ekrwVarJ22222222222.h("com/google/android/apps/messaging/cloudstore/cmsrpc/deviceonboarding/CreatePairingDelegate", "getSuccessResponseWithBackupKey", 498, "CreatePairingDelegate.kt")).p(e);
                    ceco cecoVar32222222222 = (ceco) this.b.b();
                    String str102222222222 = epnfVar2.c;
                    str102222222222.getClass();
                    return ceco.r(cecoVar32222222222, str102222222222, str3, epnh.UNABLE_TO_ENCRYPT_CMS_BACKUP_KEY, ewybVar3, 3, 32);
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00ce, code lost:
    
        if (r0.i(r15, r1) == r2) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(epnf epnfVar, epmr epmrVar, String str, exuy exuyVar, fcxy fcxyVar) throws Throwable {
        tnm tnmVar;
        epmr epmrVar2;
        String str2;
        epnf epnfVar2;
        byte[] bArr;
        if (fcxyVar instanceof tnm) {
            tnmVar = (tnm) fcxyVar;
            int i = tnmVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                tnmVar.c = i - Integer.MIN_VALUE;
            } else {
                tnmVar = new tnm(this, fcxyVar);
            }
        }
        Object objF = tnmVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = tnmVar.c;
        if (i2 == 0) {
            fctl.b(objF);
            fcsu fcsuVar = this.b;
            epnh epnhVarB = ((ceco) fcsuVar.b()).b(epnfVar);
            if (epnhVarB != null) {
                ewyb ewybVarL = l(epmrVar);
                ceco cecoVar = (ceco) fcsuVar.b();
                String str3 = epnfVar.c;
                str3.getClass();
                return ceco.r(cecoVar, str3, str, epnhVarB, ewybVarL, 3, 32);
            }
            byte[] bArrL = ((ceco) fcsuVar.b()).l(exuyVar);
            ceco cecoVar2 = (ceco) fcsuVar.b();
            tnmVar.d = epnfVar;
            tnmVar.e = epmrVar;
            tnmVar.f = str;
            tnmVar.g = bArrL;
            tnmVar.c = 1;
            objF = cecoVar2.f(tnmVar);
            if (objF != fcylVar) {
                epmrVar2 = epmrVar;
                str2 = str;
                epnfVar2 = epnfVar;
                bArr = bArrL;
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objF);
            return Optional.empty();
        }
        bArr = tnmVar.g;
        String str4 = tnmVar.f;
        epmrVar2 = tnmVar.e;
        epnfVar2 = tnmVar.d;
        fctl.b(objF);
        str2 = str4;
        epnh epnhVar = (epnh) objF;
        if (epnhVar != null) {
            ewyb ewybVarL2 = l(epmrVar2);
            ceco cecoVar3 = (ceco) this.b.b();
            String str5 = epnfVar2.c;
            str5.getClass();
            return ceco.r(cecoVar3, str5, str2, epnhVar, ewybVarL2, 3, 32);
        }
        ceco cecoVar4 = (ceco) this.b.b();
        tnmVar.d = null;
        tnmVar.e = null;
        tnmVar.f = null;
        tnmVar.g = null;
        tnmVar.c = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00fe A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(epnf epnfVar, epmr epmrVar, String str, exuy exuyVar, evqs evqsVar, fcxy fcxyVar) throws Throwable {
        tnn tnnVar;
        String str2;
        epnf epnfVar2;
        Object obj;
        epmr epmrVar2;
        exuy exuyVar2;
        int iIntValue;
        int i;
        exuy exuyVar3;
        String str3;
        if (fcxyVar instanceof tnn) {
            tnnVar = (tnn) fcxyVar;
            int i2 = tnnVar.f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                tnnVar.f = i2 - Integer.MIN_VALUE;
            } else {
                tnnVar = new tnn(this, fcxyVar);
            }
        }
        tnn tnnVar2 = tnnVar;
        Object objO = tnnVar2.d;
        Object obj2 = fcyl.a;
        int i3 = tnnVar2.f;
        if (i3 == 0) {
            fctl.b(objO);
            fcsu fcsuVar = this.b;
            epnh epnhVarC = ((ceco) fcsuVar.b()).c(epnfVar);
            if (epnhVarC != null) {
                ewyb ewybVarL = l(epmrVar);
                ceco cecoVar = (ceco) fcsuVar.b();
                String str4 = epnfVar.c;
                str4.getClass();
                return ceco.r(cecoVar, str4, str, epnhVarC, ewybVarL, 3, 32);
            }
            ceco cecoVar2 = (ceco) fcsuVar.b();
            tnnVar2.g = epnfVar;
            tnnVar2.h = epmrVar;
            str2 = str;
            tnnVar2.i = str2;
            tnnVar2.j = exuyVar;
            tnnVar2.a = evqsVar;
            tnnVar2.f = 1;
            objO = cecoVar2.o(epnfVar, 3, tnnVar2);
            if (objO != obj2) {
                epnfVar2 = epnfVar;
                obj = evqsVar;
                epmrVar2 = epmrVar;
                exuyVar2 = exuyVar;
            }
        }
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objO);
                return objO;
            }
            i = tnnVar2.c;
            int i4 = tnnVar2.b;
            exuyVar3 = tnnVar2.j;
            String str5 = tnnVar2.i;
            epmrVar2 = tnnVar2.h;
            epnfVar2 = tnnVar2.g;
            fctl.b(objO);
            iIntValue = i4;
            str3 = str5;
            String str6 = epnfVar2.c;
            str6.getClass();
            tnnVar2.g = null;
            tnnVar2.h = null;
            tnnVar2.i = null;
            tnnVar2.j = null;
            tnnVar2.f = 3;
            Object objB = b(exuyVar3, str6, str3, epmrVar2, iIntValue, i, tnnVar2);
            return objB != obj2 ? obj2 : objB;
        }
        obj = tnnVar2.a;
        exuyVar2 = tnnVar2.j;
        String str7 = tnnVar2.i;
        epmrVar2 = tnnVar2.h;
        epnfVar2 = tnnVar2.g;
        fctl.b(objO);
        str2 = str7;
        fcti fctiVar = (fcti) objO;
        iIntValue = ((Number) fctiVar.a).intValue();
        int iIntValue2 = ((Number) fctiVar.b).intValue();
        tnnVar2.g = epnfVar2;
        tnnVar2.h = epmrVar2;
        tnnVar2.i = str2;
        tnnVar2.j = exuyVar2;
        tnnVar2.a = null;
        tnnVar2.b = iIntValue;
        tnnVar2.c = iIntValue2;
        tnnVar2.f = 2;
        if (g((evqs) obj, tnnVar2) != obj2) {
            i = iIntValue2;
            exuyVar3 = exuyVar2;
            str3 = str2;
            String str62 = epnfVar2.c;
            str62.getClass();
            tnnVar2.g = null;
            tnnVar2.h = null;
            tnnVar2.i = null;
            tnnVar2.j = null;
            tnnVar2.f = 3;
            Object objB2 = b(exuyVar3, str62, str3, epmrVar2, iIntValue, i, tnnVar2);
            if (objB2 != obj2) {
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x008b, code lost:
    
        if (r15 != r0) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00e0, code lost:
    
        if (r15 != r0) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(epms epmsVar, String str, long j, evqs evqsVar, fcxy fcxyVar) throws Throwable {
        tno tnoVar;
        if (fcxyVar instanceof tno) {
            tnoVar = (tno) fcxyVar;
            int i = tnoVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                tnoVar.c = i - Integer.MIN_VALUE;
            } else {
                tnoVar = new tno(this, fcxyVar);
            }
        }
        tno tnoVar2 = tnoVar;
        Object objF = tnoVar2.a;
        Object obj = fcyl.a;
        int i2 = tnoVar2.c;
        if (i2 == 0) {
            fctl.b(objF);
            int iOrdinal = epmr.a(epmsVar.b).ordinal();
            if (iOrdinal == 0) {
                epmr epmrVar = epmr.CLIENT_INIT_REQUEST;
                epnf epnfVar = epmsVar.b == 11 ? (epnf) epmsVar.c : epnf.a;
                epnfVar.getClass();
                tnoVar2.c = 1;
                objF = f(str, j, evqsVar, epmrVar, epnfVar, tnoVar2);
            } else {
                if (iOrdinal != 2) {
                    ekrw ekrwVarJ = a.j();
                    ekrwVarJ.X(eksq.a, "BugleAlphaverse");
                    ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/cloudstore/cmsrpc/deviceonboarding/CreatePairingDelegate", "routeAndGetPairingResponse", 125, "CreatePairingDelegate.kt")).q("DeviceOnboardingMessage payload is neither client init request nor client finished request, skip handling");
                    return Optional.empty();
                }
                epmr epmrVar2 = epmr.CLIENT_FINISHED_REQUEST;
                epnf epnfVar2 = epmsVar.b == 13 ? (epnf) epmsVar.c : epnf.a;
                epnfVar2.getClass();
                tnoVar2.c = 2;
                objF = f(str, j, evqsVar, epmrVar2, epnfVar2, tnoVar2);
            }
            return obj;
        }
        if (i2 == 1) {
            fctl.b(objF);
            Optional optional = (Optional) objF;
            if (optional.isEmpty()) {
                return Optional.empty();
            }
            epmq epmqVar = (epmq) epms.a.createBuilder();
            epmqVar.getClass();
            epni epniVar = (epni) optional.get();
            epmqVar.copyOnWrite();
            epms epmsVar2 = (epms) epmqVar.instance;
            epmsVar2.c = epniVar;
            epmsVar2.b = 12;
            return Optional.of(epmt.a(epmqVar));
        }
        if (i2 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        fctl.b(objF);
        Optional optional2 = (Optional) objF;
        if (optional2.isEmpty()) {
            return Optional.empty();
        }
        epmq epmqVar2 = (epmq) epms.a.createBuilder();
        epmqVar2.getClass();
        epni epniVar2 = (epni) optional2.get();
        epmqVar2.copyOnWrite();
        epms epmsVar3 = (epms) epmqVar2.instance;
        epmsVar3.c = epniVar2;
        epmsVar3.b = 14;
        return Optional.of(epmt.a(epmqVar2));
    }
}
