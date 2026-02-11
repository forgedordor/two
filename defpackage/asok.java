package defpackage;

import android.os.Bundle;
import com.google.android.apps.messaging.shared.api.messaging.Conversation;
import com.google.android.ims.businessinfo.json.CombinedBusinessInfoAndVerifierInfoJson;
import com.google.common.util.concurrent.ListenableFuture;
import j$.time.Duration;
import j$.util.Optional;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class asok extends fcyz implements fdat {
    boolean a;
    Object b;
    Object c;
    int d;
    int e;
    int f;
    final /* synthetic */ ason g;
    final /* synthetic */ asoq h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public asok(ason asonVar, asoq asoqVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.g = asonVar;
        this.h = asoqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((asok) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Type inference failed for r1v4. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r1v6. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r3v10. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX DEBUG: Type inference failed for r3v12. Raw type applied. Possible types: MessageType extends evsn<MessageType, BuilderType> */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00ca, code lost:
    
        if (r2 != r1) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0146, code lost:
    
        if (r4 != r1) goto L43;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:46:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0188 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0243  */
    /* JADX WARN: Type inference failed for: r1v13, types: [int] */
    /* JADX WARN: Type inference failed for: r2v44, types: [int] */
    /* JADX WARN: Type inference failed for: r2v45, types: [int] */
    /* JADX WARN: Type inference failed for: r3v19, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v21, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v28, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v30, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v21, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12, types: [int] */
    /* JADX WARN: Type inference failed for: r9v14 */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        boolean z;
        Object objC;
        boolean z2;
        Object objC2;
        Integer numG;
        aslx aslxVar;
        Object objB;
        aslx aslxVar2;
        boolean z3;
        aoer aoerVar;
        aoio aoioVar;
        anpj anpjVarF;
        eiju eijuVarB;
        Object objC3;
        boolean zA;
        String str;
        boolean z4;
        String str2;
        boolean z5;
        boolean zBooleanValue;
        Object objD;
        boolean z6;
        fcsu fcsuVar;
        ?? r9;
        String strB;
        Object objA;
        boolean z7;
        aslx aslxVar3;
        boolean z8;
        boolean z9;
        fcyl fcylVar = fcyl.a;
        int i = this.f;
        if (i == 0) {
            fctl.b(obj);
            ason asonVar = this.g;
            cqce cqceVar = cmvy.a;
            final String str3 = asonVar.a;
            z = (alwh.i(str3) || (numG = fdgn.g(str3)) == null || numG.intValue() <= 0) ? false : true;
            if (z) {
                final asnl asnlVar = (asnl) this.h.d.b();
                eiju eijuVarE = asnlVar.e(str3, Optional.of(Duration.ofMillis(((Long) asnlVar.s.b()).longValue())));
                eooz eoozVar = new eooz() { // from class: asmt
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.eooz
                    public final ListenableFuture a(Object obj2) {
                        Bundle bundleA = ((cbcw) obj2).a();
                        if (bundleA == null || bundleA.getString("botId") == null) {
                            throw new IllegalStateException(String.format("Bundle empty: %s for %s", str3, bundleA));
                        }
                        asnl asnlVar2 = asnlVar;
                        final String string = bundleA.getString("botId");
                        string.getClass();
                        ekrw ekrwVarH = asnl.b.h();
                        ekrwVarH.X(eksq.a, "Bugle");
                        ((ekrd) ((ekrd) ekrwVarH).h("com/google/android/apps/messaging/shared/business/RbmBusinessInfoDownloadHelper", "searchBotById", 269, "RbmBusinessInfoDownloadHelper.java")).t("Reading bot %s...", string);
                        return eijx.g(new Callable() { // from class: asmg
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                cqce cqceVar2 = asnl.a;
                                return Optional.ofNullable(bsyn.a(string));
                            }
                        }, asnlVar2.h);
                    }
                };
                eosc eoscVar = asnlVar.g;
                eiju eijuVarE2 = eijuVarE.i(eoozVar, eoscVar).h(new ejvr() { // from class: asmv
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejvr
                    public final Object apply(Object obj2) {
                        Optional optional = (Optional) obj2;
                        cqce cqceVar2 = asnl.a;
                        if (!optional.isEmpty()) {
                            return asnl.b(((bswk) optional.get()).p() != null, ((bswk) optional.get()).m(), ((bswk) optional.get()).n(), ((bswk) optional.get()).o());
                        }
                        String str4 = str3;
                        ekrw ekrwVarH = asnl.b.h();
                        ekrwVarH.X(eksq.a, "Bugle");
                        ((ekrd) ((ekrd) ekrwVarH).h("com/google/android/apps/messaging/shared/business/RbmBusinessInfoDownloadHelper", "retrieveMetadataByShortCodeForDeepLink", 421, "RbmBusinessInfoDownloadHelper.java")).t("Bot not found, id resolved from: %s", str4);
                        return asnl.a();
                    }
                }, eoscVar).e(Exception.class, new ejvr() { // from class: asmw
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejvr
                    public final Object apply(Object obj2) {
                        ekrw ekrwVarJ = asnl.b.j();
                        ekrwVarJ.X(eksq.a, "Bugle");
                        ((ekrd) ((ekrd) ((ekrd) ekrwVarJ).g((Exception) obj2)).h("com/google/android/apps/messaging/shared/business/RbmBusinessInfoDownloadHelper", "retrieveMetadataByShortCodeForDeepLink", 434, "RbmBusinessInfoDownloadHelper.java")).t("Bot info failed for short code: %s", str3);
                        return asnl.a();
                    }
                }, eoscVar);
                this.a = true;
                this.f = 1;
                objC2 = fdxs.c(eijuVarE2, this);
            } else {
                asnl asnlVar2 = (asnl) this.h.d.b();
                eiju eijuVarA = asnlVar2.f.a(str3, false);
                eooz eoozVar2 = new eooz() { // from class: asmh
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.eooz
                    public final ListenableFuture a(Object obj2) {
                        aslx aslxVarA;
                        asnx asnxVar = (asnx) obj2;
                        cqce cqceVar2 = asnl.a;
                        if (asnxVar.a != 200) {
                            return eijx.e(asnl.a());
                        }
                        String str4 = str3;
                        asnl.a.q(asnxVar.a());
                        ekrg ekrgVar = asnl.b;
                        ekrw ekrwVarH = ekrgVar.h();
                        ekrz ekrzVar = eksq.a;
                        ekrwVarH.X(ekrzVar, "Bugle");
                        ((ekrd) ((ekrd) ekrwVarH).h("com/google/android/apps/messaging/shared/business/RbmBusinessInfoDownloadHelper", "getRbmBusinessInfoDeeplinkMetadata", 876, "RbmBusinessInfoDownloadHelper.java")).t("Attempting to parse json for %s", str4);
                        try {
                            CombinedBusinessInfoAndVerifierInfoJson combinedBusinessInfoAndVerifierInfoJson = (CombinedBusinessInfoAndVerifierInfoJson) asnl.c.i(asnxVar.a(), CombinedBusinessInfoAndVerifierInfoJson.class);
                            ekrw ekrwVarH2 = ekrgVar.h();
                            ekrwVarH2.X(ekrzVar, "Bugle");
                            ((ekrd) ((ekrd) ekrwVarH2).h("com/google/android/apps/messaging/shared/business/RbmBusinessInfoDownloadHelper", "getRbmBusinessInfoDeeplinkMetadata", 881, "RbmBusinessInfoDownloadHelper.java")).t("Done parsing json for %s", str4);
                            if (combinedBusinessInfoAndVerifierInfoJson == null) {
                                ekrw ekrwVarI = ekrgVar.i();
                                ekrwVarI.X(ekrzVar, "Bugle");
                                ((ekrd) ((ekrd) ekrwVarI).h("com/google/android/apps/messaging/shared/business/RbmBusinessInfoDownloadHelper", "getRbmBusinessInfoDeeplinkMetadata", 883, "RbmBusinessInfoDownloadHelper.java")).t("Received null json object when parsing info for %s", str4);
                                aslxVarA = asnl.a();
                            } else {
                                aslxVarA = asnl.b(combinedBusinessInfoAndVerifierInfoJson.getVerified(), ejwk.b(combinedBusinessInfoAndVerifierInfoJson.getColour()), ejwk.b(combinedBusinessInfoAndVerifierInfoJson.getName()), ejwk.b(combinedBusinessInfoAndVerifierInfoJson.getBotId()));
                            }
                        } catch (esyr e) {
                            asnl.a.n("Unable to parse business info due to invalid JSON for botId " + str4 + ": " + e.getMessage());
                            aslxVarA = asnl.a();
                        }
                        return eijx.e(aslxVarA);
                    }
                };
                eosc eoscVar2 = asnlVar2.g;
                boolean z10 = z;
                eiju eijuVarE3 = eijuVarA.i(eoozVar2, eoscVar2).j(((Long) asnlVar2.s.b()).longValue(), TimeUnit.MILLISECONDS, asnlVar2.r).e(Exception.class, new ejvr() { // from class: asmi
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejvr
                    public final Object apply(Object obj2) {
                        ekrw ekrwVarJ = asnl.b.j();
                        ekrwVarJ.X(eksq.a, "Bugle");
                        ((ekrd) ((ekrd) ekrwVarJ).h("com/google/android/apps/messaging/shared/business/RbmBusinessInfoDownloadHelper", "retrieveBusinessInfoMetadata", 396, "RbmBusinessInfoDownloadHelper.java")).t("Retrieving business info metadata failed. bot id: %s", str3);
                        return asnl.a();
                    }
                }, eoscVar2);
                this.a = false;
                this.f = 2;
                objC = fdxs.c(eijuVarE3, this);
                if (objC != fcylVar) {
                    z2 = z10;
                    aslxVar = (aslx) objC;
                    z = z2;
                }
            }
            return fcylVar;
        }
        if (i == 1) {
            boolean z11 = this.a;
            fctl.b(obj);
            z = z11;
            objC2 = obj;
            aslxVar = (aslx) objC2;
        } else if (i == 2) {
            boolean z12 = this.a;
            fctl.b(obj);
            z2 = z12;
            objC = obj;
            aslxVar = (aslx) objC;
            z = z2;
        } else {
            if (i != 3) {
                if (i == 4) {
                    z3 = this.a;
                    ?? r4 = this.b;
                    fctl.b(obj);
                    aslxVar2 = r4;
                    objC3 = obj;
                    aoioVar = (aoio) objC3;
                    zA = aoioVar != null ? aoioVar.a() : false;
                    str = z3 ? aslxVar2.f : this.g.a;
                    str.getClass();
                    eksl ekslVar = (eksl) asoq.b.h();
                    ason asonVar2 = this.g;
                    ekslVar.D("Bot: '%s' -> '%s'", cqcv.b(asonVar2.a), str);
                    if (((aqaq) this.h.i.b()).a() || !zA) {
                        z4 = true;
                        boolean z13 = zA;
                        str2 = str;
                        z5 = z13;
                        zBooleanValue = false;
                        ((eksl) asoq.b.h()).I("'%s' is bot: %s/RCS: %s", str2, Boolean.valueOf(zBooleanValue), Boolean.valueOf(z4 == z5));
                        asoq asoqVar = this.h;
                        aslxVar2.getClass();
                        fcsuVar = asoqVar.j;
                        if (!((aqat) fcsuVar.b()).a()) {
                        }
                        if (true != z8) {
                        }
                        if (true == zBooleanValue) {
                        }
                        asor asorVar = (asor) asos.a.createBuilder();
                        asorVar.getClass();
                        aslxVar2.getClass();
                        asorVar.copyOnWrite();
                        asos asosVar = (asos) asorVar.instance;
                        asosVar.c = aslxVar2;
                        asosVar.b |= 1;
                        asorVar.copyOnWrite();
                        ((asos) asorVar.instance).d = z;
                        strB.getClass();
                        asorVar.copyOnWrite();
                        ((asos) asorVar.instance).e = strB;
                        asorVar.copyOnWrite();
                        ((asos) asorVar.instance).f = z;
                        asos asosVarBuild = asorVar.build();
                        asosVarBuild.getClass();
                        asos asosVar2 = asosVarBuild;
                        ((eksl) asoq.b.h()).t("deepLinkingMetadata: %s", asosVar2);
                        asoq asoqVar2 = this.h;
                        asoqVar2.m.put(this.g.a, egyh.a(asosVar2, ((cogw) asoqVar2.e.b()).f()));
                        return null;
                    }
                    this.b = aslxVar2;
                    this.c = str;
                    z4 = true;
                    this.d = 1;
                    this.f = 5;
                    objD = asonVar2.d(str, this);
                    if (objD != fcylVar) {
                        boolean z14 = zA;
                        str2 = str;
                        z6 = z14;
                        zBooleanValue = ((Boolean) objD).booleanValue();
                        z5 = z6;
                        ((eksl) asoq.b.h()).I("'%s' is bot: %s/RCS: %s", str2, Boolean.valueOf(zBooleanValue), Boolean.valueOf(z4 == z5));
                        asoq asoqVar3 = this.h;
                        aslxVar2.getClass();
                        fcsuVar = asoqVar3.j;
                        if (!((aqat) fcsuVar.b()).a()) {
                        }
                        if (true != z8) {
                        }
                        if (true == zBooleanValue) {
                        }
                        asor asorVar2 = (asor) asos.a.createBuilder();
                        asorVar2.getClass();
                        aslxVar2.getClass();
                        asorVar2.copyOnWrite();
                        asos asosVar3 = (asos) asorVar2.instance;
                        asosVar3.c = aslxVar2;
                        asosVar3.b |= 1;
                        asorVar2.copyOnWrite();
                        ((asos) asorVar2.instance).d = z;
                        strB.getClass();
                        asorVar2.copyOnWrite();
                        ((asos) asorVar2.instance).e = strB;
                        asorVar2.copyOnWrite();
                        ((asos) asorVar2.instance).f = z;
                        asos asosVarBuild2 = asorVar2.build();
                        asosVarBuild2.getClass();
                        asos asosVar22 = asosVarBuild2;
                        ((eksl) asoq.b.h()).t("deepLinkingMetadata: %s", asosVar22);
                        asoq asoqVar22 = this.h;
                        asoqVar22.m.put(this.g.a, egyh.a(asosVar22, ((cogw) asoqVar22.e.b()).f()));
                        return null;
                    }
                    return fcylVar;
                }
                if (i != 5) {
                    ?? r1 = this.e;
                    ?? r2 = this.d;
                    ?? r3 = this.b;
                    fctl.b(obj);
                    objA = obj;
                    z7 = r1;
                    z9 = r2;
                    aslxVar3 = r3;
                    strB = ((Conversation) objA).d().b();
                    aslxVar2 = aslxVar3;
                    zBooleanValue = z7;
                    z8 = z9;
                    boolean z15 = true != z8;
                    boolean z16 = true == zBooleanValue;
                    asor asorVar22 = (asor) asos.a.createBuilder();
                    asorVar22.getClass();
                    aslxVar2.getClass();
                    asorVar22.copyOnWrite();
                    asos asosVar32 = (asos) asorVar22.instance;
                    asosVar32.c = aslxVar2;
                    asosVar32.b |= 1;
                    asorVar22.copyOnWrite();
                    ((asos) asorVar22.instance).d = z15;
                    strB.getClass();
                    asorVar22.copyOnWrite();
                    ((asos) asorVar22.instance).e = strB;
                    asorVar22.copyOnWrite();
                    ((asos) asorVar22.instance).f = z16;
                    asos asosVarBuild22 = asorVar22.build();
                    asosVarBuild22.getClass();
                    asos asosVar222 = asosVarBuild22;
                    ((eksl) asoq.b.h()).t("deepLinkingMetadata: %s", asosVar222);
                    asoq asoqVar222 = this.h;
                    asoqVar222.m.put(this.g.a, egyh.a(asosVar222, ((cogw) asoqVar222.e.b()).f()));
                    return null;
                }
                ?? r22 = this.d;
                ?? r32 = this.c;
                ?? r42 = this.b;
                fctl.b(obj);
                aslxVar2 = r42;
                z4 = true;
                str2 = r32;
                objD = obj;
                z6 = r22;
                zBooleanValue = ((Boolean) objD).booleanValue();
                z5 = z6;
                ((eksl) asoq.b.h()).I("'%s' is bot: %s/RCS: %s", str2, Boolean.valueOf(zBooleanValue), Boolean.valueOf(z4 == z5));
                asoq asoqVar32 = this.h;
                aslxVar2.getClass();
                fcsuVar = asoqVar32.j;
                if (!((aqat) fcsuVar.b()).a()) {
                    aslx aslxVar4 = aslxVar2;
                    if (aslxVar4.b && aslxVar4.c) {
                        r9 = zBooleanValue;
                    } else {
                        if (((aqat) fcsuVar.b()).a() && zBooleanValue) {
                            r9 = 1;
                        }
                        strB = "";
                        z8 = z5;
                    }
                    if (z5) {
                        ekgb ekgbVarR = ekgb.r(((anty) asoqVar32.f.b()).h(((alrj) asoqVar32.g.b()).a(str2)));
                        ekgbVarR.getClass();
                        this.b = aslxVar2;
                        this.c = null;
                        this.d = 1;
                        this.e = r9;
                        this.f = 6;
                        objA = asoqVar32.a(ekgbVarR, this);
                        if (objA != fcylVar) {
                            z7 = zBooleanValue;
                            aslxVar3 = aslxVar2;
                            z9 = z5;
                            strB = ((Conversation) objA).d().b();
                            aslxVar2 = aslxVar3;
                            zBooleanValue = z7;
                            z8 = z9;
                        }
                        return fcylVar;
                    }
                    strB = "";
                    z8 = z5;
                }
                if (true != z8) {
                }
                if (true == zBooleanValue) {
                }
                asor asorVar222 = (asor) asos.a.createBuilder();
                asorVar222.getClass();
                aslxVar2.getClass();
                asorVar222.copyOnWrite();
                asos asosVar322 = (asos) asorVar222.instance;
                asosVar322.c = aslxVar2;
                asosVar322.b |= 1;
                asorVar222.copyOnWrite();
                ((asos) asorVar222.instance).d = z15;
                strB.getClass();
                asorVar222.copyOnWrite();
                ((asos) asorVar222.instance).e = strB;
                asorVar222.copyOnWrite();
                ((asos) asorVar222.instance).f = z16;
                asos asosVarBuild222 = asorVar222.build();
                asosVarBuild222.getClass();
                asos asosVar2222 = asosVarBuild222;
                ((eksl) asoq.b.h()).t("deepLinkingMetadata: %s", asosVar2222);
                asoq asoqVar2222 = this.h;
                asoqVar2222.m.put(this.g.a, egyh.a(asosVar2222, ((cogw) asoqVar2222.e.b()).f()));
                return null;
            }
            z3 = this.a;
            ?? r5 = this.b;
            fctl.b(obj);
            aslxVar2 = r5;
            objB = obj;
            aoerVar = (aoer) objB;
            if (aoerVar != null || (anpjVarF = aoerVar.f()) == null || (eijuVarB = anpjVarF.b()) == null) {
                aoioVar = null;
                if (aoioVar != null) {
                }
                if (z3) {
                }
                str.getClass();
                eksl ekslVar2 = (eksl) asoq.b.h();
                ason asonVar22 = this.g;
                ekslVar2.D("Bot: '%s' -> '%s'", cqcv.b(asonVar22.a), str);
                if (((aqaq) this.h.i.b()).a()) {
                }
                z4 = true;
                boolean z132 = zA;
                str2 = str;
                z5 = z132;
                zBooleanValue = false;
                ((eksl) asoq.b.h()).I("'%s' is bot: %s/RCS: %s", str2, Boolean.valueOf(zBooleanValue), Boolean.valueOf(z4 == z5));
                asoq asoqVar322 = this.h;
                aslxVar2.getClass();
                fcsuVar = asoqVar322.j;
                if (!((aqat) fcsuVar.b()).a()) {
                }
                if (true != z8) {
                }
                if (true == zBooleanValue) {
                }
                asor asorVar2222 = (asor) asos.a.createBuilder();
                asorVar2222.getClass();
                aslxVar2.getClass();
                asorVar2222.copyOnWrite();
                asos asosVar3222 = (asos) asorVar2222.instance;
                asosVar3222.c = aslxVar2;
                asosVar3222.b |= 1;
                asorVar2222.copyOnWrite();
                ((asos) asorVar2222.instance).d = z15;
                strB.getClass();
                asorVar2222.copyOnWrite();
                ((asos) asorVar2222.instance).e = strB;
                asorVar2222.copyOnWrite();
                ((asos) asorVar2222.instance).f = z16;
                asos asosVarBuild2222 = asorVar2222.build();
                asosVarBuild2222.getClass();
                asos asosVar22222 = asosVarBuild2222;
                ((eksl) asoq.b.h()).t("deepLinkingMetadata: %s", asosVar22222);
                asoq asoqVar22222 = this.h;
                asoqVar22222.m.put(this.g.a, egyh.a(asosVar22222, ((cogw) asoqVar22222.e.b()).f()));
                return null;
            }
            this.b = aslxVar2;
            this.a = z3;
            this.f = 4;
            objC3 = fdxs.c(eijuVarB, this);
        }
        asoq asoqVar4 = this.h;
        this.b = aslxVar;
        this.a = z;
        this.f = 3;
        objB = asoqVar4.b(this);
        if (objB != fcylVar) {
            aslxVar2 = aslxVar;
            z3 = z;
            aoerVar = (aoer) objB;
            if (aoerVar != null) {
            }
            aoioVar = null;
            if (aoioVar != null) {
            }
            if (z3) {
            }
            str.getClass();
            eksl ekslVar22 = (eksl) asoq.b.h();
            ason asonVar222 = this.g;
            ekslVar22.D("Bot: '%s' -> '%s'", cqcv.b(asonVar222.a), str);
            if (((aqaq) this.h.i.b()).a()) {
            }
            z4 = true;
            boolean z1322 = zA;
            str2 = str;
            z5 = z1322;
            zBooleanValue = false;
            ((eksl) asoq.b.h()).I("'%s' is bot: %s/RCS: %s", str2, Boolean.valueOf(zBooleanValue), Boolean.valueOf(z4 == z5));
            asoq asoqVar3222 = this.h;
            aslxVar2.getClass();
            fcsuVar = asoqVar3222.j;
            if (!((aqat) fcsuVar.b()).a()) {
            }
            if (true != z8) {
            }
            if (true == zBooleanValue) {
            }
            asor asorVar22222 = (asor) asos.a.createBuilder();
            asorVar22222.getClass();
            aslxVar2.getClass();
            asorVar22222.copyOnWrite();
            asos asosVar32222 = (asos) asorVar22222.instance;
            asosVar32222.c = aslxVar2;
            asosVar32222.b |= 1;
            asorVar22222.copyOnWrite();
            ((asos) asorVar22222.instance).d = z15;
            strB.getClass();
            asorVar22222.copyOnWrite();
            ((asos) asorVar22222.instance).e = strB;
            asorVar22222.copyOnWrite();
            ((asos) asorVar22222.instance).f = z16;
            asos asosVarBuild22222 = asorVar22222.build();
            asosVarBuild22222.getClass();
            asos asosVar222222 = asosVarBuild22222;
            ((eksl) asoq.b.h()).t("deepLinkingMetadata: %s", asosVar222222);
            asoq asoqVar222222 = this.h;
            asoqVar222222.m.put(this.g.a, egyh.a(asosVar222222, ((cogw) asoqVar222222.e.b()).f()));
            return null;
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new asok(this.g, this.h, fcxyVar);
    }
}
