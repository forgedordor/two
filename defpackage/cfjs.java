package defpackage;

import android.content.Context;
import j$.util.DesugarCollections;
import j$.util.Optional;
import j$.util.function.Function$CC;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.function.Function;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cfjs implements cfmt {
    public static final eksp a = eksp.c("BugleGDitto");
    public final Optional b;
    public final cecr c;
    public final fcsu d;
    public final fcsu e;
    public final fcsu f;
    private final Context g;
    private final fdjx h;
    private final fdjx i;
    private final bvkr j;
    private final cfis k;
    private final fcsu l;
    private final fcsu m;
    private final Optional n;
    private final fcsu o;
    private final fcsu p;
    private final fcsu q;
    private final fcsu r;
    private final fcsu s;
    private final fcsu t;

    /* compiled from: PG */
    public interface a {
        ceel dp();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cfjs(Context context, fdjx fdjxVar, fdjx fdjxVar2, bvkr bvkrVar, cfis cfisVar, Optional optional, fcsu fcsuVar, cecr cecrVar, fcsu fcsuVar2, Optional optional2, cecp cecpVar, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, fcsu fcsuVar7, fcsu fcsuVar8, fcsu fcsuVar9, fcsu fcsuVar10, fcsu fcsuVar11) {
        context.getClass();
        fdjxVar.getClass();
        fdjxVar2.getClass();
        bvkrVar.getClass();
        cfisVar.getClass();
        cecrVar.getClass();
        fcsuVar2.getClass();
        optional2.getClass();
        cecpVar.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        fcsuVar6.getClass();
        fcsuVar7.getClass();
        fcsuVar8.getClass();
        fcsuVar9.getClass();
        fcsuVar10.getClass();
        fcsuVar11.getClass();
        this.g = context;
        this.h = fdjxVar;
        this.i = fdjxVar2;
        this.j = bvkrVar;
        this.k = cfisVar;
        this.b = optional;
        this.l = fcsuVar;
        this.c = cecrVar;
        this.m = fcsuVar2;
        this.n = optional2;
        this.d = fcsuVar3;
        this.o = fcsuVar4;
        this.p = fcsuVar5;
        this.q = fcsuVar6;
        this.r = fcsuVar7;
        this.e = fcsuVar8;
        this.f = fcsuVar9;
        this.s = fcsuVar10;
        this.t = fcsuVar11;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final ewyb l(epby epbyVar) {
        int iOrdinal = epbyVar.ordinal();
        return iOrdinal != 42 ? iOrdinal != 43 ? ewyb.UNKNOWN_EVENT_TYPE : ewyb.CREATE_GAIA_PAIRING_CLIENT_FINISHED : ewyb.CREATE_GAIA_PAIRING_CLIENT_INIT;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static /* synthetic */ Optional m(cfjs cfjsVar, String str, String str2, epnh epnhVar, exmt exmtVar, epby epbyVar) {
        ((bvio) cfjsVar.m.b()).t(l(epbyVar), 2, str2, str, epnhVar, exmtVar);
        epng epngVar = (epng) epni.a.createBuilder();
        epngVar.getClass();
        epnj.f(str, epngVar);
        epnj.d(epnhVar, epngVar);
        epnj.g(exmtVar, epngVar);
        return Optional.of(epnj.a(epngVar));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cfmz
    public final /* synthetic */ eiju a(cfmy cfmyVar) {
        return cfms.a(this, cfmyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cfmz
    public final /* synthetic */ eiju b(cfmy cfmyVar, evuh evuhVar) {
        return eijx.c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cfmz
    public final /* bridge */ /* synthetic */ evuh c(evqs evqsVar) {
        if (((cdio) this.l.b()).a()) {
            epnf epnfVar = (epnf) evsn.parseFrom(epnf.a, evqsVar, evrr.a());
            epnfVar.getClass();
            return epnfVar;
        }
        eksl ekslVar = (eksl) a.j();
        ekslVar.X(cqnc.S, "CreateGaiaPairingDelegate");
        ekslVar.q("Gaia Pairing is disabled. Skipping parseRequest in delegate.");
        epne epneVar = (epne) epnf.a.createBuilder();
        epneVar.getClass();
        evsn evsnVarBuild = epneVar.build();
        evsnVarBuild.getClass();
        return (epnf) evsnVarBuild;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cfmt
    public final /* bridge */ /* synthetic */ eiju d(cfmy cfmyVar, evuh evuhVar) {
        epnf epnfVar = (epnf) evuhVar;
        epnfVar.getClass();
        if (((aqpb) this.s.b()).a()) {
            auvw.c(this.i, fcyi.a, fdjz.a, new cfjt(this, null));
        }
        if (((cdio) this.l.b()).a()) {
            return auvw.c(this.h, fcyi.a, fdjz.a, new cfkb(cfmyVar, this, epnfVar, null));
        }
        eksl ekslVar = (eksl) a.j();
        ekslVar.X(cqnc.S, "CreateGaiaPairingDelegate");
        ekslVar.q("Gaia Pairing is disabled. Skipping handleRequestInternal in delegate.");
        return auvw.c(this.i, fcyi.a, fdjz.a, new cfjz(null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(exuy exuyVar, String str, String str2, epby epbyVar, int i, int i2, fcxy fcxyVar) throws Throwable {
        cfju cfjuVar;
        byte[] bArrK;
        if (fcxyVar instanceof cfju) {
            cfjuVar = (cfju) fcxyVar;
            int i3 = cfjuVar.e;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                cfjuVar.e = i3 - Integer.MIN_VALUE;
            } else {
                cfjuVar = new cfju(this, fcxyVar);
            }
        }
        Object objF = cfjuVar.c;
        fcyl fcylVar = fcyl.a;
        int i4 = cfjuVar.e;
        if (i4 == 0) {
            fctl.b(objF);
            fcsu fcsuVar = this.d;
            bArrK = ((ceco) fcsuVar.b()).k(exuyVar);
            ceco cecoVar = (ceco) fcsuVar.b();
            cfjuVar.f = str;
            cfjuVar.g = str2;
            cfjuVar.h = epbyVar;
            cfjuVar.i = bArrK;
            cfjuVar.a = i;
            cfjuVar.b = i2;
            cfjuVar.e = 1;
            objF = cecoVar.f(cfjuVar);
            if (objF == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i2 = cfjuVar.b;
            i = cfjuVar.a;
            bArrK = cfjuVar.i;
            epbyVar = cfjuVar.h;
            str2 = cfjuVar.g;
            str = cfjuVar.f;
            fctl.b(objF);
        }
        String str3 = str;
        String str4 = str2;
        epnh epnhVar = (epnh) objF;
        if (epnhVar != null) {
            return ceco.r((ceco) this.d.b(), str3, str4, epnhVar, l(epbyVar), 0, 48);
        }
        ceco.m((ceco) this.d.b(), str3, str4, l(epbyVar), new Integer(i), new Integer(i2), 32);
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

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(byte[] bArr, fcxy fcxyVar) throws Throwable {
        cfjv cfjvVar;
        byte[] bArr2;
        evqs evqsVar;
        epqm epqmVar;
        evwn evwnVar;
        byte[] bArr3;
        epqm epqmVar2;
        epqm epqmVar3;
        evtg evtgVar;
        if (fcxyVar instanceof cfjv) {
            cfjvVar = (cfjv) fcxyVar;
            int i = cfjvVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cfjvVar.d = i - Integer.MIN_VALUE;
            } else {
                cfjvVar = new cfjv(this, fcxyVar);
            }
        }
        Object objC = cfjvVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = cfjvVar.d;
        if (i2 == 0) {
            fctl.b(objC);
            if (bArr == null) {
                ((eksl) a.j()).q("encryptionKey is empty");
                evqs evqsVar2 = evqs.b;
                evqsVar2.getClass();
                return evqsVar2;
            }
            eiju eijuVarB = ((bvkx) this.p.b()).b();
            cfjvVar.e = bArr;
            cfjvVar.d = 1;
            objC = fdxs.c(eijuVarB, cfjvVar);
            if (objC != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 == 1) {
            bArr = cfjvVar.e;
            fctl.b(objC);
        } else {
            if (i2 == 2) {
                evqsVar = (evqs) cfjvVar.a;
                bArr2 = cfjvVar.e;
                fctl.b(objC);
                String str = (String) objC;
                epqk epqkVar = (epqk) epql.a.createBuilder();
                epqkVar.getClass();
                epqmVar = new epqm(epqkVar);
                Object objE = cbpz.c.e();
                objE.getClass();
                boolean zBooleanValue = ((Boolean) objE).booleanValue();
                epqk epqkVar2 = epqmVar.a;
                epqkVar2.copyOnWrite();
                ((epql) epqkVar2.instance).b = zBooleanValue;
                evqsVar.getClass();
                epqkVar2.copyOnWrite();
                ((epql) epqkVar2.instance).c = evqsVar;
                str.getClass();
                epqkVar2.copyOnWrite();
                ((epql) epqkVar2.instance).d = str;
                String strG = ((aika) this.r.b()).g();
                strG.getClass();
                epqkVar2.copyOnWrite();
                ((epql) epqkVar2.instance).e = strG;
                if (((Boolean) cbpz.d.e()).booleanValue()) {
                    List listUnmodifiableList = DesugarCollections.unmodifiableList(((epql) epqkVar2.instance).f);
                    listUnmodifiableList.getClass();
                    evwn evwnVar2 = new evwn(listUnmodifiableList);
                    eiju eijuVarD = ((cehg) this.t.b()).d();
                    eijuVarD.getClass();
                    cfjvVar.e = bArr2;
                    cfjvVar.a = epqmVar;
                    cfjvVar.f = evwnVar2;
                    cfjvVar.g = epqmVar;
                    cfjvVar.d = 3;
                    objC = fdxs.c(eijuVarD, cfjvVar);
                    if (objC != fcylVar) {
                        evwnVar = evwnVar2;
                        bArr3 = bArr2;
                        epqmVar2 = epqmVar;
                        epqmVar3 = epqmVar2;
                        objC.getClass();
                        Iterable iterable = (Iterable) objC;
                        evwnVar.getClass();
                        epqk epqkVar3 = epqmVar2.a;
                        epqkVar3.copyOnWrite();
                        epql epqlVar = (epql) epqkVar3.instance;
                        epql epqlVar2 = epql.a;
                        evtgVar = epqlVar.f;
                        if (!evtgVar.c()) {
                        }
                        evpz.addAll(iterable, epqlVar.f);
                        epqmVar = epqmVar3;
                        bArr2 = bArr3;
                    }
                    return fcylVar;
                }
                evsn evsnVarBuild = epqmVar.a.build();
                evsnVarBuild.getClass();
                byte[] byteArray = ((epql) evsnVarBuild).toByteArray();
                bArr2.getClass();
                eieu eieuVarH = eiiy.h("DittoRcsCipher#encrypt");
                Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                byte[] bArr4 = new byte[12];
                ejwx.a.nextBytes(bArr4);
                cipher.init(1, new SecretKeySpec(bArr2, "AES"), new GCMParameterSpec(128, bArr4));
                byte[] bArrDoFinal = cipher.doFinal(byteArray);
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bArrDoFinal.length + 12);
                byteBufferAllocate.getClass();
                byteBufferAllocate.put(bArr4);
                byteBufferAllocate.put(bArrDoFinal);
                byte[] bArrArray = byteBufferAllocate.array();
                bArrArray.getClass();
                fczl.a(eieuVarH, null);
                return evwm.a(bArrArray);
            }
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            epqmVar2 = cfjvVar.g;
            evwnVar = cfjvVar.f;
            epqmVar3 = (epqm) cfjvVar.a;
            bArr3 = cfjvVar.e;
            fctl.b(objC);
            objC.getClass();
            Iterable iterable2 = (Iterable) objC;
            evwnVar.getClass();
            epqk epqkVar32 = epqmVar2.a;
            epqkVar32.copyOnWrite();
            epql epqlVar3 = (epql) epqkVar32.instance;
            epql epqlVar22 = epql.a;
            evtgVar = epqlVar3.f;
            if (!evtgVar.c()) {
                epqlVar3.f = evsn.mutableCopy(evtgVar);
            }
            evpz.addAll(iterable2, epqlVar3.f);
            epqmVar = epqmVar3;
            bArr2 = bArr3;
            evsn evsnVarBuild2 = epqmVar.a.build();
            evsnVarBuild2.getClass();
            byte[] byteArray2 = ((epql) evsnVarBuild2).toByteArray();
            try {
                bArr2.getClass();
                eieu eieuVarH2 = eiiy.h("DittoRcsCipher#encrypt");
                try {
                    Cipher cipher2 = Cipher.getInstance("AES/GCM/NoPadding");
                    byte[] bArr42 = new byte[12];
                    ejwx.a.nextBytes(bArr42);
                    cipher2.init(1, new SecretKeySpec(bArr2, "AES"), new GCMParameterSpec(128, bArr42));
                    byte[] bArrDoFinal2 = cipher2.doFinal(byteArray2);
                    ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(bArrDoFinal2.length + 12);
                    byteBufferAllocate2.getClass();
                    byteBufferAllocate2.put(bArr42);
                    byteBufferAllocate2.put(bArrDoFinal2);
                    byte[] bArrArray2 = byteBufferAllocate2.array();
                    bArrArray2.getClass();
                    fczl.a(eieuVarH2, null);
                    return evwm.a(bArrArray2);
                } finally {
                }
            } catch (Exception unused) {
                ((eksl) a.j()).q("Unable to encrypt ResponseExtension");
                evqs evqsVar3 = evqs.b;
                evqsVar3.getClass();
                return evqsVar3;
            }
        }
        evqs evqsVar4 = (evqs) objC;
        evqs evqsVar5 = evqs.b;
        if (fdbq.f(evqsVar4, evqsVar5)) {
            ((eksl) a.j()).q("outOfBandCryptoKey is empty");
            evqsVar5.getClass();
            return evqsVar5;
        }
        eiju eijuVarA = ((bvkx) this.p.b()).a();
        cfjvVar.e = bArr;
        cfjvVar.a = evqsVar4;
        cfjvVar.d = 2;
        Object objC2 = fdxs.c(eijuVarA, cfjvVar);
        if (objC2 != fcylVar) {
            bArr2 = bArr;
            evqsVar = evqsVar4;
            objC = objC2;
            String str2 = (String) objC;
            epqk epqkVar4 = (epqk) epql.a.createBuilder();
            epqkVar4.getClass();
            epqmVar = new epqm(epqkVar4);
            Object objE2 = cbpz.c.e();
            objE2.getClass();
            boolean zBooleanValue2 = ((Boolean) objE2).booleanValue();
            epqk epqkVar22 = epqmVar.a;
            epqkVar22.copyOnWrite();
            ((epql) epqkVar22.instance).b = zBooleanValue2;
            evqsVar.getClass();
            epqkVar22.copyOnWrite();
            ((epql) epqkVar22.instance).c = evqsVar;
            str2.getClass();
            epqkVar22.copyOnWrite();
            ((epql) epqkVar22.instance).d = str2;
            String strG2 = ((aika) this.r.b()).g();
            strG2.getClass();
            epqkVar22.copyOnWrite();
            ((epql) epqkVar22.instance).e = strG2;
            if (((Boolean) cbpz.d.e()).booleanValue()) {
            }
            evsn evsnVarBuild22 = epqmVar.a.build();
            evsnVarBuild22.getClass();
            byte[] byteArray22 = ((epql) evsnVarBuild22).toByteArray();
            bArr2.getClass();
            eieu eieuVarH22 = eiiy.h("DittoRcsCipher#encrypt");
            Cipher cipher22 = Cipher.getInstance("AES/GCM/NoPadding");
            byte[] bArr422 = new byte[12];
            ejwx.a.nextBytes(bArr422);
            cipher22.init(1, new SecretKeySpec(bArr2, "AES"), new GCMParameterSpec(128, bArr422));
            byte[] bArrDoFinal22 = cipher22.doFinal(byteArray22);
            ByteBuffer byteBufferAllocate22 = ByteBuffer.allocate(bArrDoFinal22.length + 12);
            byteBufferAllocate22.getClass();
            byteBufferAllocate22.put(bArr422);
            byteBufferAllocate22.put(bArrDoFinal22);
            byte[] bArrArray22 = byteBufferAllocate22.array();
            bArrArray22.getClass();
            fczl.a(eieuVarH22, null);
            return evwm.a(bArrArray22);
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x01fc, code lost:
    
        if (r0.b(r7) != r8) goto L18;
     */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0266  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(cfmy cfmyVar, epnf epnfVar, fcxy fcxyVar) throws Throwable {
        cfjw cfjwVar;
        String str;
        epby epbyVarB;
        epnh epnhVar;
        cfmy cfmyVar2;
        feav feavVar;
        exuy exuyVar;
        epby epbyVar;
        String str2;
        feav feavVar2;
        exuy exuyVar2;
        epby epbyVar2;
        String str3;
        feav feavVar3;
        feav feavVar4;
        Object objJ;
        cfmy cfmyVar3;
        epby epbyVar3;
        epnf epnfVar2;
        Optional optional;
        cfmy cfmyVar4;
        epnf epnfVar3;
        String str4;
        epby epbyVar4;
        cecq cecqVar;
        feav feavVar5;
        feav feavVar6;
        cfmy cfmyVar5 = cfmyVar;
        epnf epnfVar4 = epnfVar;
        if (fcxyVar instanceof cfjw) {
            cfjwVar = (cfjw) fcxyVar;
            int i = cfjwVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                cfjwVar.e = i - Integer.MIN_VALUE;
            } else {
                cfjwVar = new cfjw(this, fcxyVar);
            }
        }
        cfjw cfjwVar2 = cfjwVar;
        Object objH = cfjwVar2.c;
        Object obj = fcyl.a;
        switch (cfjwVar2.e) {
            case 0:
                fctl.b(objH);
                cfjg cfjgVar = (cfjg) cfmyVar5;
                eoxe eoxeVar = cfjgVar.a;
                str = eoxeVar.b;
                str.getClass();
                epbyVarB = epby.b(eoxeVar.c);
                if (epbyVarB == null) {
                    epbyVarB = epby.UNRECOGNIZED;
                }
                epbyVarB.getClass();
                fcsu fcsuVar = this.d;
                ceco cecoVar = (ceco) fcsuVar.b();
                String str5 = epnfVar4.c;
                str5.getClass();
                ewyb ewybVarL = l(epbyVarB);
                int i2 = epnfVar4.g;
                int i3 = epnfVar4.h;
                int i4 = ceco.a;
                cecoVar.p(str5, str, ewybVarL, i2, i3, 2);
                if (((ceco) fcsuVar.b()).j(str)) {
                    return Optional.empty();
                }
                ceco cecoVar2 = (ceco) fcsuVar.b();
                long j = cfjgVar.f.m;
                cfjwVar2.a = cfmyVar5;
                cfjwVar2.f = epnfVar4;
                cfjwVar2.g = str;
                cfjwVar2.h = epbyVarB;
                cfjwVar2.e = 1;
                objH = cecoVar2.h(j, epnfVar4, cfjwVar2);
                if (objH != obj) {
                    epnhVar = (epnh) objH;
                    if (epnhVar == null) {
                        ewyb ewybVarL2 = l(epbyVarB);
                        ceco cecoVar3 = (ceco) this.d.b();
                        String str6 = epnfVar4.c;
                        str6.getClass();
                        return ceco.r(cecoVar3, str6, str, epnhVar, ewybVarL2, 0, 48);
                    }
                    exuy exuyVar3 = epnfVar4.f;
                    if (exuyVar3 == null) {
                        exuyVar3 = exuy.a;
                    }
                    exuyVar3.getClass();
                    int iA = exux.a(exuyVar3.c);
                    int i5 = (iA != 0 ? iA : 1) - 1;
                    if (i5 == 2) {
                        feav feavVar7 = cecs.a;
                        feav feavVar8 = cecs.a;
                        cfjwVar2.a = cfmyVar5;
                        cfjwVar2.f = epnfVar4;
                        cfjwVar2.g = str;
                        cfjwVar2.h = epbyVarB;
                        cfjwVar2.b = exuyVar3;
                        cfjwVar2.i = (feaz) feavVar8;
                        cfjwVar2.e = 2;
                        if (feavVar8.b(cfjwVar2) != obj) {
                            cfmyVar2 = cfmyVar5;
                            feavVar = feavVar8;
                            exuyVar = exuyVar3;
                            epbyVar = epbyVarB;
                            str2 = str;
                            try {
                                cfjwVar2.a = feavVar;
                                cfjwVar2.f = null;
                                cfjwVar2.g = null;
                                cfjwVar2.h = null;
                                cfjwVar2.b = null;
                                cfjwVar2.i = null;
                                cfjwVar2.e = 3;
                                try {
                                    objH = k(epnfVar4, epbyVar, str2, exuyVar, cfmyVar2, cfjwVar2);
                                    if (objH != obj) {
                                        feavVar3 = feavVar;
                                        feavVar3.d();
                                        return objH;
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    feavVar3 = feavVar;
                                    feavVar3.d();
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        }
                    } else {
                        if (i5 != 4) {
                            ewyb ewybVarL3 = l(epbyVarB);
                            ceco cecoVar4 = (ceco) this.d.b();
                            String str7 = epnfVar4.c;
                            str7.getClass();
                            return ceco.r(cecoVar4, str7, str, epnh.WRONG_UKEY2_MESSAGE_TYPE, ewybVarL3, 0, 48);
                        }
                        feav feavVar9 = cecs.a;
                        feav feavVar10 = cecs.a;
                        cfjwVar2.a = cfmyVar5;
                        cfjwVar2.f = epnfVar4;
                        cfjwVar2.g = str;
                        cfjwVar2.h = epbyVarB;
                        cfjwVar2.b = exuyVar3;
                        cfjwVar2.i = (feaz) feavVar10;
                        cfjwVar2.e = 4;
                        if (feavVar10.b(cfjwVar2) != obj) {
                            feavVar2 = feavVar10;
                            exuyVar2 = exuyVar3;
                            epbyVar2 = epbyVarB;
                            str3 = str;
                            try {
                                cfjwVar2.a = cfmyVar5;
                                cfjwVar2.f = epnfVar4;
                                cfjwVar2.g = str3;
                                cfjwVar2.h = epbyVar2;
                                cfjwVar2.b = feavVar2;
                                cfjwVar2.i = null;
                                cfjwVar2.e = 5;
                                objJ = j(epnfVar4, epbyVar2, str3, exuyVar2, cfjwVar2);
                                cfjwVar2 = cfjwVar2;
                                if (objJ != obj) {
                                    cfmyVar3 = cfmyVar5;
                                    epbyVar3 = epbyVar2;
                                    objH = objJ;
                                    epnfVar2 = epnfVar4;
                                    feavVar4 = feavVar2;
                                    optional = (Optional) objH;
                                    if (optional == null) {
                                        feavVar4.d();
                                        return optional;
                                    }
                                    feavVar4.d();
                                    fcyh fcyhVarA = this.c.a();
                                    cfjwVar2.a = cfmyVar3;
                                    cfjwVar2.f = epnfVar2;
                                    cfjwVar2.g = str3;
                                    cfjwVar2.h = epbyVar3;
                                    cfjwVar2.b = null;
                                    cfjwVar2.e = 6;
                                    objH = ((fdme) fcyhVarA).hJ(cfjwVar2);
                                    if (objH != obj) {
                                        cfmyVar4 = cfmyVar3;
                                        epnfVar3 = epnfVar2;
                                        str4 = str3;
                                        epbyVar4 = epbyVar3;
                                        cecqVar = (cecq) objH;
                                        feav feavVar11 = cecs.a;
                                        feavVar5 = cecs.a;
                                        cfjwVar2.a = cfmyVar4;
                                        cfjwVar2.f = epnfVar3;
                                        cfjwVar2.g = str4;
                                        cfjwVar2.h = epbyVar4;
                                        cfjwVar2.b = cecqVar;
                                        cfjwVar2.i = (feaz) feavVar5;
                                        cfjwVar2.e = 7;
                                        break;
                                    }
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                feavVar4 = feavVar2;
                                feavVar4.d();
                                throw th;
                            }
                        }
                    }
                }
                return obj;
            case 1:
                epby epbyVar5 = cfjwVar2.h;
                String str8 = cfjwVar2.g;
                epnf epnfVar5 = cfjwVar2.f;
                cfmy cfmyVar6 = (cfmy) cfjwVar2.a;
                fctl.b(objH);
                str = str8;
                epnfVar4 = epnfVar5;
                epbyVarB = epbyVar5;
                cfmyVar5 = cfmyVar6;
                epnhVar = (epnh) objH;
                if (epnhVar == null) {
                }
                break;
            case 2:
                feaz feazVar = cfjwVar2.i;
                exuy exuyVar4 = (exuy) cfjwVar2.b;
                epby epbyVar6 = cfjwVar2.h;
                String str9 = cfjwVar2.g;
                epnf epnfVar6 = cfjwVar2.f;
                cfmy cfmyVar7 = (cfmy) cfjwVar2.a;
                fctl.b(objH);
                epbyVar = epbyVar6;
                str2 = str9;
                exuyVar = exuyVar4;
                epnfVar4 = epnfVar6;
                cfmyVar2 = cfmyVar7;
                feavVar = feazVar;
                cfjwVar2.a = feavVar;
                cfjwVar2.f = null;
                cfjwVar2.g = null;
                cfjwVar2.h = null;
                cfjwVar2.b = null;
                cfjwVar2.i = null;
                cfjwVar2.e = 3;
                objH = k(epnfVar4, epbyVar, str2, exuyVar, cfmyVar2, cfjwVar2);
                if (objH != obj) {
                }
                return obj;
            case 3:
                feavVar3 = (feav) cfjwVar2.a;
                try {
                    fctl.b(objH);
                    feavVar3.d();
                    return objH;
                } catch (Throwable th4) {
                    th = th4;
                    feavVar3.d();
                    throw th;
                }
            case 4:
                feaz feazVar2 = cfjwVar2.i;
                exuy exuyVar5 = (exuy) cfjwVar2.b;
                epby epbyVar7 = cfjwVar2.h;
                String str10 = cfjwVar2.g;
                epnf epnfVar7 = cfjwVar2.f;
                cfmy cfmyVar8 = (cfmy) cfjwVar2.a;
                fctl.b(objH);
                feavVar2 = feazVar2;
                cfmyVar5 = cfmyVar8;
                epbyVar2 = epbyVar7;
                str3 = str10;
                exuyVar2 = exuyVar5;
                epnfVar4 = epnfVar7;
                cfjwVar2.a = cfmyVar5;
                cfjwVar2.f = epnfVar4;
                cfjwVar2.g = str3;
                cfjwVar2.h = epbyVar2;
                cfjwVar2.b = feavVar2;
                cfjwVar2.i = null;
                cfjwVar2.e = 5;
                objJ = j(epnfVar4, epbyVar2, str3, exuyVar2, cfjwVar2);
                cfjwVar2 = cfjwVar2;
                if (objJ != obj) {
                }
                return obj;
            case 5:
                feavVar4 = (feav) cfjwVar2.b;
                epbyVar3 = cfjwVar2.h;
                str3 = cfjwVar2.g;
                epnfVar2 = cfjwVar2.f;
                cfmyVar3 = (cfmy) cfjwVar2.a;
                try {
                    fctl.b(objH);
                    optional = (Optional) objH;
                    if (optional == null) {
                    }
                } catch (Throwable th5) {
                    th = th5;
                    feavVar4.d();
                    throw th;
                }
                break;
            case 6:
                epbyVar3 = cfjwVar2.h;
                String str11 = cfjwVar2.g;
                epnf epnfVar8 = cfjwVar2.f;
                cfmy cfmyVar9 = (cfmy) cfjwVar2.a;
                fctl.b(objH);
                epnfVar3 = epnfVar8;
                cfmyVar4 = cfmyVar9;
                str4 = str11;
                epbyVar4 = epbyVar3;
                cecqVar = (cecq) objH;
                feav feavVar112 = cecs.a;
                feavVar5 = cecs.a;
                cfjwVar2.a = cfmyVar4;
                cfjwVar2.f = epnfVar3;
                cfjwVar2.g = str4;
                cfjwVar2.h = epbyVar4;
                cfjwVar2.b = cecqVar;
                cfjwVar2.i = (feaz) feavVar5;
                cfjwVar2.e = 7;
                break;
            case 7:
                feavVar5 = cfjwVar2.i;
                cecqVar = (cecq) cfjwVar2.b;
                epbyVar4 = cfjwVar2.h;
                str4 = cfjwVar2.g;
                epnfVar3 = cfjwVar2.f;
                cfmyVar4 = (cfmy) cfjwVar2.a;
                fctl.b(objH);
                String str12 = str4;
                epby epbyVar8 = epbyVar4;
                epnf epnfVar9 = epnfVar3;
                cfmy cfmyVar10 = cfmyVar4;
                feav feavVar12 = feavVar5;
                try {
                    cfjwVar2.a = feavVar12;
                    cfjwVar2.f = null;
                    cfjwVar2.g = null;
                    cfjwVar2.h = null;
                    cfjwVar2.b = null;
                    cfjwVar2.i = null;
                    cfjwVar2.e = 8;
                    objH = i(cecqVar, cfmyVar10, epnfVar9, epbyVar8, str12, cfjwVar2);
                    if (objH != obj) {
                        feavVar6 = feavVar12;
                        feavVar6.d();
                        return objH;
                    }
                    return obj;
                } catch (Throwable th6) {
                    th = th6;
                    feavVar6 = feavVar12;
                    feavVar6.d();
                    throw th;
                }
            case 8:
                feavVar6 = (feav) cfjwVar2.a;
                try {
                    fctl.b(objH);
                    feavVar6.d();
                    return objH;
                } catch (Throwable th7) {
                    th = th7;
                    feavVar6.d();
                    throw th;
                }
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:46:0x001f */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r6v11, types: [j$.util.Optional] */
    /* JADX WARN: Type inference failed for: r6v14, types: [j$.util.Optional] */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v3, types: [j$.util.Optional] */
    /* JADX WARN: Type inference failed for: r6v5, types: [bvqv, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(cfmy cfmyVar, fcxy fcxyVar) throws Throwable {
        cfjx cfjxVar;
        Iterable iterable;
        ?? r6;
        Object next;
        if (fcxyVar instanceof cfjx) {
            cfjxVar = (cfjx) fcxyVar;
            int i = cfjxVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cfjxVar.c = i - Integer.MIN_VALUE;
            } else {
                cfjxVar = new cfjx(this, fcxyVar);
            }
        }
        Object objC = cfjxVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cfjxVar.c;
        try {
        } catch (Throwable th) {
            ((eksl) ((eksl) a.j()).g(th)).q("Failed to retrieve device name and geo location info");
            iterable = fcvo.a;
            r6 = cfmyVar;
        }
        if (i2 == 0) {
            fctl.b(objC);
            ?? r62 = cfmyVar.a().c;
            Optional optional = this.n;
            if (optional.isPresent() && r62.isPresent()) {
                eiju eijuVarA = ((a) ehlh.a(this.g, a.class, (efwo) optional.get())).dp().a();
                cfjxVar.d = r62;
                cfjxVar.c = 1;
                objC = fdxs.c(eijuVarA, cfjxVar);
                cfmyVar = r62;
                if (objC == fcylVar) {
                    return fcylVar;
                }
            }
            return fctx.a;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ?? r63 = cfjxVar.d;
        fctl.b(objC);
        cfmyVar = r63;
        iterable = (List) objC;
        r6 = cfmyVar;
        iterable.getClass();
        Iterator it = iterable.iterator();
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
            if (fdbq.f(ezplVar.b, ((evqs) r6.get()).E())) {
                break;
            }
        }
        ezlt ezltVar = (ezlt) next;
        if (ezltVar == null) {
            ((eksl) a.h()).q("pairingClientInfo is null, skip updating location info");
            return fctx.a;
        }
        ?? r64 = this.b.get();
        String str = ezltVar.f;
        str.getClass();
        String str2 = ezltVar.d;
        str2.getClass();
        String str3 = ezltVar.e;
        str3.getClass();
        String str4 = ezltVar.c;
        str4.getClass();
        r64.i(str, str2, str3, str4);
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r18v0, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:119:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0330  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(cecq cecqVar, cfmy cfmyVar, epnf epnfVar, epby epbyVar, String str, fcxy fcxyVar) throws Throwable {
        cfjy cfjyVar;
        String str2;
        cfmy cfmyVar2;
        epby epbyVar2;
        bajj bajjVar;
        Object obj;
        int i;
        Object objA;
        Object obj2;
        epby epbyVar3;
        String str3;
        evqs evqsVar;
        epnf epnfVar2 = epnfVar;
        if (fcxyVar instanceof cfjy) {
            cfjyVar = (cfjy) fcxyVar;
            int i2 = cfjyVar.g;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cfjyVar.g = i2 - Integer.MIN_VALUE;
            } else {
                cfjyVar = new cfjy(this, fcxyVar);
            }
        }
        Object objE = cfjyVar.e;
        Object obj3 = fcyl.a;
        int i3 = cfjyVar.g;
        if (i3 == 0) {
            fctl.b(objE);
            fcsu fcsuVar = this.d;
            epnh epnhVarA = ((ceco) fcsuVar.b()).a(cecqVar);
            if (epnhVarA != epnh.NONE) {
                ewyb ewybVarL = l(epbyVar);
                ceco cecoVar = (ceco) this.d.b();
                String str4 = epnfVar2.c;
                str4.getClass();
                return ceco.r(cecoVar, str4, str, epnhVarA, ewybVarL, 0, 48);
            }
            ceco cecoVar2 = (ceco) fcsuVar.b();
            cfjyVar.a = cfmyVar;
            cfjyVar.b = epnfVar2;
            cfjyVar.c = epbyVar;
            str2 = str;
            cfjyVar.d = str2;
            cfjyVar.g = 1;
            objE = cecoVar2.e(cfjyVar);
            if (objE == obj3) {
                return obj3;
            }
            cfmyVar2 = cfmyVar;
            epbyVar2 = epbyVar;
        } else {
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    epnfVar2 = (epnf) cfjyVar.a;
                    fctl.b(objE);
                    evqsVar = (evqs) objE;
                    if (evwm.b(evqsVar)) {
                        ((eksl) a.h()).q("Adding extensionData to CreateGaiaPairingResponse");
                        epng epngVar = (epng) epni.a.createBuilder();
                        epngVar.getClass();
                        String str5 = epnfVar2.c;
                        str5.getClass();
                        epnj.f(str5, epngVar);
                        epnj.g(exmt.OK, epngVar);
                        epnj.e(evqsVar, epngVar);
                        return Optional.of(epnj.a(epngVar));
                    }
                    epng epngVar2 = (epng) epni.a.createBuilder();
                    epngVar2.getClass();
                    String str6 = epnfVar2.c;
                    str6.getClass();
                    epnj.f(str6, epngVar2);
                    epnj.g(exmt.OK, epngVar2);
                    return Optional.of(epnj.a(epngVar2));
                }
                bajj bajjVar2 = (bajj) cfjyVar.d;
                String str7 = (String) cfjyVar.c;
                epbyVar3 = (epby) cfjyVar.b;
                epnf epnfVar3 = (epnf) cfjyVar.a;
                fctl.b(objE);
                bajjVar = bajjVar2;
                obj2 = obj3;
                str3 = str7;
                epnfVar2 = epnfVar3;
                ceco cecoVar3 = (ceco) this.d.b();
                String str8 = epnfVar2.c;
                str8.getClass();
                ceco.m(cecoVar3, str8, str3, l(epbyVar3), null, null, 56);
                if (((Boolean) cbpz.c.e()).booleanValue()) {
                    byte[] bArr = bajjVar.d;
                    cfjyVar.a = epnfVar2;
                    cfjyVar.b = null;
                    cfjyVar.c = null;
                    cfjyVar.d = null;
                    cfjyVar.g = 3;
                    objE = f(bArr, cfjyVar);
                    if (objE == obj2) {
                        return obj2;
                    }
                    evqsVar = (evqs) objE;
                    if (evwm.b(evqsVar)) {
                    }
                }
                epng epngVar22 = (epng) epni.a.createBuilder();
                epngVar22.getClass();
                String str62 = epnfVar2.c;
                str62.getClass();
                epnj.f(str62, epngVar22);
                epnj.g(exmt.OK, epngVar22);
                return Optional.of(epnj.a(epngVar22));
            }
            String str9 = (String) cfjyVar.d;
            epbyVar2 = (epby) cfjyVar.c;
            epnf epnfVar4 = (epnf) cfjyVar.b;
            cfmyVar2 = (cfmy) cfjyVar.a;
            fctl.b(objE);
            str2 = str9;
            epnfVar2 = epnfVar4;
        }
        bajjVar = (bajj) objE;
        synchronized (bajj.a) {
            bajj.b = null;
            bajj.c = null;
        }
        ezol ezolVarG = cfmyVar2.g();
        String str10 = epnfVar2.c;
        str10.getClass();
        final bvks bvksVar = new bvks(ezolVarG, str10, Optional.of(cfmyVar2.d()), null);
        ezol ezolVar = bvksVar.d;
        bvkr bvkrVar = this.j;
        if (bvkrVar.x(ezolVar)) {
            byte[] bArrI = cfmyVar2.d().I();
            if (bajjVar.c()) {
                eieu eieuVarK = eiiy.k("DittoDesktops#updateDittoEncryptionKeysAndDestRegistrationId");
                try {
                    String[] strArr = bpab.a;
                    bozy bozyVar = new bozy();
                    bozyVar.ap("updateDittoEncryptionKeysAndDestRegistrationId");
                    bozyVar.f(new Function() { // from class: bvka
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo536andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        public final Object apply(Object obj4) {
                            bpaa bpaaVar = (bpaa) obj4;
                            cqce cqceVar = bvkr.a;
                            bpaaVar.b(bvksVar.b);
                            return bpaaVar;
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    });
                    byte[] bArr2 = bajjVar.e;
                    int iIntValue = bpab.c().intValue();
                    int iIntValue2 = bpab.c().intValue();
                    int i4 = 21030;
                    if (iIntValue2 < 21030) {
                        dqru.x("hmac_key", iIntValue2);
                        i4 = 21030;
                    }
                    if (iIntValue >= i4) {
                        bozyVar.a.put("hmac_key", bArr2);
                    }
                    byte[] bArr3 = bajjVar.d;
                    int iIntValue3 = bpab.c().intValue();
                    int iIntValue4 = bpab.c().intValue();
                    int i5 = 21030;
                    if (iIntValue4 < 21030) {
                        dqru.x("encryption_key", iIntValue4);
                        i5 = 21030;
                    }
                    if (iIntValue3 >= i5) {
                        bozyVar.a.put("encryption_key", bArr3);
                    }
                    int iIntValue5 = bpab.c().intValue();
                    int iIntValue6 = bpab.c().intValue();
                    if (iIntValue6 < 59290) {
                        dqru.x("destination_registration_id", iIntValue6);
                    }
                    if (iIntValue5 >= 59290) {
                        bozyVar.a.put("destination_registration_id", bArrI);
                    }
                    int iE = bozyVar.b().e();
                    ((bxlc) bvkrVar.f.b()).g();
                    eieuVarK.close();
                    if (iE <= 0) {
                    }
                    obj = obj3;
                } finally {
                }
            } else {
                bvkr.a.r("Ditto encryption keys are invalid, skipping update");
            }
            ((eksl) a.j()).q("Failed to update ditto encryption keys");
            obj = obj3;
        } else {
            bvkr bvkrVar2 = this.j;
            String str11 = ezolVar.c;
            epnq epnqVar = epnfVar2.d;
            if (epnqVar == null) {
                epnqVar = epnq.a;
            }
            byte[] bArrI2 = cfmyVar2.d().I();
            bozw bozwVarA = bpab.a();
            bozwVarA.A("clearStaleGaiaPairings_find");
            bpaa bpaaVar = new bpaa();
            bvdu bvduVar = bvdu.GAIA;
            bpaaVar.d(bvduVar);
            obj = obj3;
            bozwVarA.k(new bozz(bpaaVar));
            ekgb ekgbVarZ = bozwVarA.b().z();
            int size = ekgbVarZ.size();
            int i6 = 0;
            while (i6 < size) {
                ekgb ekgbVar = ekgbVarZ;
                final bowp bowpVar = (bowp) ekgbVarZ.get(i6);
                int i7 = size;
                if (Arrays.equals(bowpVar.u(), bArrI2)) {
                    bozp bozpVar = new bozp();
                    i = i6;
                    bozpVar.f("clearStaleGaiaPairings_delete");
                    bozpVar.c(new Function() { // from class: bvjz
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo536andThen(Function function) {
                            return Function$CC.$default$andThen(this, function);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        public final Object apply(Object obj4) {
                            bpaa bpaaVar2 = (bpaa) obj4;
                            cqce cqceVar = bvkr.a;
                            bpaaVar2.ap(new dqty("desktop._id", 1, Long.valueOf(bowpVar.m())));
                            return bpaaVar2;
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function) {
                            return Function$CC.$default$compose(this, function);
                        }
                    });
                    bozpVar.b().b();
                } else {
                    i = i6;
                }
                i6 = i + 1;
                ekgbVarZ = ekgbVar;
                size = i7;
            }
            bows bowsVar = new bows();
            bowsVar.e(str11);
            bowsVar.i(ezolVarG.c);
            bowsVar.g(bArrI2);
            if (epnqVar != null) {
                bowsVar.n(bvduVar);
                bowsVar.c(evqs.A(epnqVar.b).I());
                bowsVar.l(epnqVar.d);
                bowsVar.m(epnqVar.e);
                bowsVar.b(epnqVar.c);
                bowsVar.f(bvkr.e(epnqVar));
                bowsVar.k(bvkr.w(epnqVar));
            }
            bowsVar.d(bvkrVar2.e.f().toEpochMilli());
            byte[] bArr4 = bajjVar.d;
            if (bArr4 != null) {
                bowsVar.h(bArr4);
            }
            byte[] bArr5 = bajjVar.e;
            if (bArr5 != null) {
                bowsVar.j(bArr5);
            }
            bowsVar.a().v();
            ((bxlc) bvkrVar2.f.b()).g();
        }
        this.k.a(ezolVar);
        cfjyVar.a = epnfVar2;
        cfjyVar.b = epbyVar2;
        cfjyVar.c = str2;
        cfjyVar.d = bajjVar;
        cfjyVar.g = 2;
        if (((Boolean) cbpz.c.e()).booleanValue()) {
            Optional optional = this.n;
            if (optional.isPresent()) {
                ((eksl) a.h()).q("Linking account");
                objA = ((cedc) this.o.b()).a((efwo) optional.get(), cfjyVar);
                if (objA != fcyl.a) {
                    objA = fctx.a;
                }
                obj2 = obj;
                if (objA == obj2) {
                    return obj2;
                }
                epbyVar3 = epbyVar2;
                str3 = str2;
                ceco cecoVar32 = (ceco) this.d.b();
                String str82 = epnfVar2.c;
                str82.getClass();
                ceco.m(cecoVar32, str82, str3, l(epbyVar3), null, null, 56);
                if (((Boolean) cbpz.c.e()).booleanValue()) {
                }
            } else {
                ((eksl) a.j()).q("AccountId is not present, cannot link account");
                objA = fctx.a;
                obj2 = obj;
                if (objA == obj2) {
                }
            }
        } else {
            objA = fctx.a;
            obj2 = obj;
            if (objA == obj2) {
            }
        }
        epng epngVar222 = (epng) epni.a.createBuilder();
        epngVar222.getClass();
        String str622 = epnfVar2.c;
        str622.getClass();
        epnj.f(str622, epngVar222);
        epnj.g(exmt.OK, epngVar222);
        return Optional.of(epnj.a(epngVar222));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(epnf epnfVar, epby epbyVar, String str, exuy exuyVar, fcxy fcxyVar) throws Throwable {
        cfkc cfkcVar;
        byte[] bArrL;
        String str2;
        epby epbyVar2;
        epnf epnfVar2 = epnfVar;
        if (fcxyVar instanceof cfkc) {
            cfkcVar = (cfkc) fcxyVar;
            int i = cfkcVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cfkcVar.c = i - Integer.MIN_VALUE;
            } else {
                cfkcVar = new cfkc(this, fcxyVar);
            }
        }
        Object objF = cfkcVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cfkcVar.c;
        if (i2 == 0) {
            fctl.b(objF);
            fcsu fcsuVar = this.d;
            epnh epnhVarB = ((ceco) fcsuVar.b()).b(epnfVar2);
            if (epnhVarB != null) {
                ewyb ewybVarL = l(epbyVar);
                ceco cecoVar = (ceco) fcsuVar.b();
                String str3 = epnfVar2.c;
                str3.getClass();
                return ceco.r(cecoVar, str3, str, epnhVarB, ewybVarL, 0, 48);
            }
            bArrL = ((ceco) fcsuVar.b()).l(exuyVar);
            ceco cecoVar2 = (ceco) fcsuVar.b();
            cfkcVar.d = epnfVar2;
            cfkcVar.e = epbyVar;
            str2 = str;
            cfkcVar.f = str2;
            cfkcVar.g = bArrL;
            cfkcVar.c = 1;
            objF = cecoVar2.f(cfkcVar);
            if (objF != fcylVar) {
                epbyVar2 = epbyVar;
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objF);
            return null;
        }
        byte[] bArr = cfkcVar.g;
        String str4 = cfkcVar.f;
        epbyVar2 = cfkcVar.e;
        epnf epnfVar3 = cfkcVar.d;
        fctl.b(objF);
        str2 = str4;
        bArrL = bArr;
        epnfVar2 = epnfVar3;
        epnh epnhVar = (epnh) objF;
        if (epnhVar != null) {
            ewyb ewybVarL2 = l(epbyVar2);
            ceco cecoVar3 = (ceco) this.d.b();
            String str5 = epnfVar2.c;
            str5.getClass();
            return ceco.r(cecoVar3, str5, str2, epnhVar, ewybVarL2, 0, 48);
        }
        ceco cecoVar4 = (ceco) this.d.b();
        cfkcVar.d = null;
        cfkcVar.e = null;
        cfkcVar.f = null;
        cfkcVar.g = null;
        cfkcVar.c = 2;
        if (cecoVar4.i(bArrL, cfkcVar) == fcylVar) {
            return fcylVar;
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00fe A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(epnf epnfVar, epby epbyVar, String str, exuy exuyVar, cfmy cfmyVar, fcxy fcxyVar) throws Throwable {
        cfkd cfkdVar;
        String str2;
        epnf epnfVar2;
        Object obj;
        epby epbyVar2;
        exuy exuyVar2;
        int iIntValue;
        int i;
        exuy exuyVar3;
        String str3;
        if (fcxyVar instanceof cfkd) {
            cfkdVar = (cfkd) fcxyVar;
            int i2 = cfkdVar.f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cfkdVar.f = i2 - Integer.MIN_VALUE;
            } else {
                cfkdVar = new cfkd(this, fcxyVar);
            }
        }
        cfkd cfkdVar2 = cfkdVar;
        Object objO = cfkdVar2.d;
        Object obj2 = fcyl.a;
        int i3 = cfkdVar2.f;
        if (i3 == 0) {
            fctl.b(objO);
            fcsu fcsuVar = this.d;
            epnh epnhVarC = ((ceco) fcsuVar.b()).c(epnfVar);
            if (epnhVarC != null) {
                ewyb ewybVarL = l(epbyVar);
                ceco cecoVar = (ceco) fcsuVar.b();
                String str4 = epnfVar.c;
                str4.getClass();
                return ceco.r(cecoVar, str4, str, epnhVarC, ewybVarL, 0, 48);
            }
            ceco cecoVar2 = (ceco) fcsuVar.b();
            cfkdVar2.g = epnfVar;
            cfkdVar2.h = epbyVar;
            str2 = str;
            cfkdVar2.i = str2;
            cfkdVar2.j = exuyVar;
            cfkdVar2.a = cfmyVar;
            cfkdVar2.f = 1;
            objO = cecoVar2.o(epnfVar, 2, cfkdVar2);
            if (objO != obj2) {
                epnfVar2 = epnfVar;
                obj = cfmyVar;
                epbyVar2 = epbyVar;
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
            int i4 = cfkdVar2.c;
            int i5 = cfkdVar2.b;
            exuy exuyVar4 = cfkdVar2.j;
            String str5 = cfkdVar2.i;
            epbyVar2 = cfkdVar2.h;
            epnfVar2 = cfkdVar2.g;
            fctl.b(objO);
            i = i4;
            exuyVar3 = exuyVar4;
            iIntValue = i5;
            str3 = str5;
            String str6 = epnfVar2.c;
            str6.getClass();
            cfkdVar2.g = null;
            cfkdVar2.h = null;
            cfkdVar2.i = null;
            cfkdVar2.j = null;
            cfkdVar2.f = 3;
            Object objE = e(exuyVar3, str6, str3, epbyVar2, iIntValue, i, cfkdVar2);
            return objE != obj2 ? obj2 : objE;
        }
        obj = cfkdVar2.a;
        exuyVar2 = cfkdVar2.j;
        String str7 = cfkdVar2.i;
        epbyVar2 = cfkdVar2.h;
        epnfVar2 = cfkdVar2.g;
        fctl.b(objO);
        str2 = str7;
        fcti fctiVar = (fcti) objO;
        iIntValue = ((Number) fctiVar.a).intValue();
        int iIntValue2 = ((Number) fctiVar.b).intValue();
        cfkdVar2.g = epnfVar2;
        cfkdVar2.h = epbyVar2;
        cfkdVar2.i = str2;
        cfkdVar2.j = exuyVar2;
        cfkdVar2.a = null;
        cfkdVar2.b = iIntValue;
        cfkdVar2.c = iIntValue2;
        cfkdVar2.f = 2;
        if (h((cfmy) obj, cfkdVar2) != obj2) {
            i = iIntValue2;
            exuyVar3 = exuyVar2;
            str3 = str2;
            String str62 = epnfVar2.c;
            str62.getClass();
            cfkdVar2.g = null;
            cfkdVar2.h = null;
            cfkdVar2.i = null;
            cfkdVar2.j = null;
            cfkdVar2.f = 3;
            Object objE2 = e(exuyVar3, str62, str3, epbyVar2, iIntValue, i, cfkdVar2);
            if (objE2 != obj2) {
            }
        }
    }
}
