package defpackage;

import com.google.android.rcs.client.messaging.data.ContentType;
import j$.util.DesugarCollections;
import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class ccay implements ccap {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/e2ee/mls/core/ZinniaMlsRcsMessageEncryptor");
    public final ccpm b;
    private final fcyh c;
    private final fcsu d;
    private final awlc e;
    private final ccbk f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ccay(fcyh fcyhVar, fcsu fcsuVar, ccpm ccpmVar, awlc awlcVar, ccbk ccbkVar) {
        fcyhVar.getClass();
        fcsuVar.getClass();
        ccpmVar.getClass();
        awlcVar.getClass();
        this.c = fcyhVar;
        this.d = fcsuVar;
        this.b = ccpmVar;
        this.e = awlcVar;
        this.f = ccbkVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final ccad e(String str, basd basdVar, asrg asrgVar, evqs evqsVar, eyga eygaVar) {
        aubn aubnVar = (aubn) aubq.a.createBuilder();
        aubnVar.getClass();
        aubr.b(str, aubnVar);
        aubr.c(aubp.PHONE, aubnVar);
        aubq aubqVarA = aubr.a(aubnVar);
        aubs aubsVar = (aubs) aubt.a.createBuilder();
        aubsVar.getClass();
        aubu.c(cche.a, aubsVar);
        aubu.b(evqsVar, aubsVar);
        aubt aubtVarA = aubu.a(aubsVar);
        aufs aufsVar = (aufs) aufx.a.createBuilder();
        aufsVar.getClass();
        aufy.c(aufw.USER, aufsVar);
        aufy.b(aufu.HIGH, aufsVar);
        aufy.d(aufsVar);
        return new ccab(new ccar(aubqVarA, basdVar, aubtVarA, asrgVar, aufy.a(aufsVar), eygaVar));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ccap
    public final Object a(ccep ccepVar, ccpl ccplVar, basd basdVar, basd basdVar2, aubx aubxVar, asrg asrgVar, eyga eygaVar, athh athhVar, fdap fdapVar, fcxy fcxyVar) {
        return fdin.a(eicg.a(this.c), new ccav(null, basdVar2, basdVar, this, ccepVar, ccplVar, aubxVar, asrgVar, eygaVar, athhVar, fdapVar), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(ccep ccepVar, String str, basd basdVar, basd basdVar2, aubx aubxVar, eyga eygaVar, athh athhVar, fdap fdapVar, fcxy fcxyVar) throws Throwable {
        ccau ccauVar;
        ccep ccepVar2;
        basd basdVar3;
        basd basdVar4;
        aubx aubxVar2;
        athh athhVar2;
        Object objInvoke;
        String str2;
        eyga eygaVar2;
        if (fcxyVar instanceof ccau) {
            ccauVar = (ccau) fcxyVar;
            int i = ccauVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ccauVar.c = i - Integer.MIN_VALUE;
            } else {
                ccauVar = new ccau(this, fcxyVar);
            }
        }
        Object obj = ccauVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ccauVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            ccepVar2 = ccepVar;
            ccauVar.d = ccepVar2;
            ccauVar.e = str;
            basdVar3 = basdVar;
            ccauVar.f = basdVar3;
            basdVar4 = basdVar2;
            ccauVar.g = basdVar4;
            aubxVar2 = aubxVar;
            ccauVar.h = aubxVar2;
            ccauVar.i = eygaVar;
            athhVar2 = athhVar;
            ccauVar.j = athhVar2;
            ccauVar.c = 1;
            objInvoke = fdapVar.invoke(ccauVar);
            if (objInvoke == fcylVar) {
                return fcylVar;
            }
            str2 = str;
            eygaVar2 = eygaVar;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            athh athhVar3 = ccauVar.j;
            eygaVar2 = ccauVar.i;
            aubx aubxVar3 = ccauVar.h;
            basdVar4 = ccauVar.g;
            basd basdVar5 = ccauVar.f;
            str2 = ccauVar.e;
            ccep ccepVar3 = ccauVar.d;
            fctl.b(obj);
            objInvoke = obj;
            ccepVar2 = ccepVar3;
            aubxVar2 = aubxVar3;
            basdVar3 = basdVar5;
            athhVar2 = athhVar3;
        }
        evqs evqsVar = (evqs) objInvoke;
        evqsVar.getClass();
        aubxVar2.getClass();
        eygaVar2.getClass();
        efgv efgvVarF = efgw.f();
        Map mapUnmodifiableMap = DesugarCollections.unmodifiableMap(eygaVar2.b);
        mapUnmodifiableMap.getClass();
        int i3 = 1;
        for (Map.Entry entry : mapUnmodifiableMap.entrySet()) {
            String str3 = (String) entry.getKey();
            eyge eygeVar = (eyge) entry.getValue();
            int i4 = i3 + 1;
            String str4 = String.format(Locale.US, "n%d", Arrays.copyOf(new Object[]{Integer.valueOf(i3)}, 1));
            str4.getClass();
            efgvVarF.g(str4, str3);
            Map mapUnmodifiableMap2 = DesugarCollections.unmodifiableMap(eygeVar.b);
            mapUnmodifiableMap2.getClass();
            for (Map.Entry entry2 : mapUnmodifiableMap2.entrySet()) {
                efgvVarF.f(str3, (String) entry2.getKey(), (String) entry2.getValue());
            }
            i3 = i4;
        }
        efil efilVarD = ContentType.d();
        efilVarD.f(aubxVar2.c);
        efilVarD.e(aubxVar2.d);
        Map mapUnmodifiableMap3 = DesugarCollections.unmodifiableMap(aubxVar2.e);
        mapUnmodifiableMap3.getClass();
        efilVarD.h(ekfv.e(mapUnmodifiableMap3));
        String string = efilVarD.g().toString();
        efgy efgyVarD = efgz.d();
        efgyVarD.c(evqsVar);
        efgyVarD.f(ffho.a, string);
        ((efgm) efgvVarF).a = efgyVarD.e();
        efgw efgwVarA = efgvVarF.a();
        evqs evqsVarA = evqs.A(efgwVarA.i().toString());
        efgz efgzVar = ((efgn) efgwVarA).c;
        evqs evqsVarU = evqsVarA.u(evqs.A(efgzVar.f().toString()).u(((efgp) efgzVar).a));
        evqsVarU.getClass();
        ccct ccctVar = new ccct(evqsVarU);
        String[] strArr = cckr.a;
        cciu cciuVar = new cciu();
        cciuVar.k(basdVar3);
        if (basdVar4.k()) {
            cciuVar.i(basdVar4);
        }
        if (athhVar2 != null) {
            cciuVar.e(athhVar2);
        }
        cciuVar.j(ccctVar.a.I());
        cciuVar.l(str2);
        cciuVar.h(ccepVar2.a);
        cciuVar.a().s();
        return ccctVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:38:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(ccep ccepVar, ccpl ccplVar, basd basdVar, basd basdVar2, ccct ccctVar, asrg asrgVar, cbum cbumVar, fcxy fcxyVar) throws Throwable {
        ccaw ccawVar;
        ezol ezolVarA;
        cbwd cbwdVar;
        Object obj;
        final ccep ccepVar2;
        final cbwd cbwdVar2;
        Object obj2;
        String str;
        basd basdVar3;
        basd basdVar4;
        asrg asrgVar2;
        ccpl ccplVar2;
        eqbq eqbqVar;
        asrg asrgVar3;
        basd basdVar5;
        basd basdVar6;
        ccpl ccplVar3;
        ccan ccanVar;
        eyga eygaVarA;
        ccan ccanVar2;
        ccay ccayVar;
        if (fcxyVar instanceof ccaw) {
            ccawVar = (ccaw) fcxyVar;
            int i = ccawVar.h;
            if ((i & Integer.MIN_VALUE) != 0) {
                ccawVar.h = i - Integer.MIN_VALUE;
            } else {
                ccawVar = new ccaw(this, fcxyVar);
            }
        }
        ccaw ccawVar2 = ccawVar;
        Object objE = ccawVar2.f;
        Object obj3 = fcyl.a;
        int i2 = ccawVar2.h;
        if (i2 == 0) {
            fctl.b(objE);
            if (asrgVar.d()) {
                ezok ezokVar = (ezok) ezol.a.createBuilder();
                ezokVar.getClass();
                eymt.d(felm.GROUP_ID, ezokVar);
                eymt.c(ccepVar.a, ezokVar);
                eymt.b("RCS", ezokVar);
                ezolVarA = eymt.a(ezokVar);
            } else {
                ezok ezokVar2 = (ezok) ezol.a.createBuilder();
                ezokVar2.getClass();
                eymt.d(felm.PHONE_NUMBER, ezokVar2);
                String str2 = asrgVar.a().d;
                str2.getClass();
                eymt.c(str2, ezokVar2);
                eymt.b("RCS", ezokVar2);
                ezolVarA = eymt.a(ezokVar2);
            }
            cbwc cbwcVar = (cbwc) cbwd.a.createBuilder();
            cbwcVar.getClass();
            cbwf.e(basdVar.f(), cbwcVar);
            cbuf cbufVar = (cbuf) cbug.a.createBuilder();
            cbufVar.getClass();
            ccpr ccprVar = (ccpr) ccps.a.createBuilder();
            ccprVar.getClass();
            ccpt.b(ccplVar.b(), ccprVar);
            cbuh.c(ccpt.a(ccprVar), cbufVar);
            cbuh.b(ezolVarA, cbufVar);
            cbwf.d(cbuh.a(cbufVar), cbwcVar);
            enba enbaVar = enba.SENDING_MESSAGE;
            cbwf.f(enbaVar, cbwcVar);
            cbwd cbwdVarA = cbwf.a(cbwcVar);
            try {
                ccawVar2.a = ccepVar;
                ccawVar2.b = ccplVar;
                ccawVar2.c = basdVar;
                ccawVar2.d = basdVar2;
                ccawVar2.e = asrgVar;
                ccawVar2.i = cbwdVarA;
                ccawVar2.h = 1;
                obj2 = "BugleE2eeMls";
                str = "ZinniaMlsRcsMessageEncryptor.kt";
                cbwdVar = cbwdVarA;
                try {
                    Object objE2 = cbumVar.e(cbwdVar, ccepVar, basdVar, ccctVar, enbaVar, ccawVar2);
                    if (objE2 != obj3) {
                        basdVar3 = basdVar;
                        basdVar4 = basdVar2;
                        asrgVar2 = asrgVar;
                        ccepVar2 = ccepVar;
                        ccplVar2 = ccplVar;
                        objE = objE2;
                        cbwdVar2 = cbwdVar;
                    }
                    return obj3;
                } catch (eqbs e) {
                    e = e;
                    obj = null;
                    ccepVar2 = ccepVar;
                    cbwdVar2 = cbwdVar;
                    Object objA = e.a();
                    eqbqVar = (eqbq) (true != (objA instanceof fctj) ? obj : objA);
                    if (eqbqVar != null) {
                    }
                    throw e;
                }
            } catch (eqbs e2) {
                e = e2;
                cbwdVar = cbwdVarA;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ccayVar = (ccay) ccawVar2.e;
                    eygaVarA = (eyga) ccawVar2.d;
                    ccanVar2 = (ccan) ccawVar2.c;
                    asrgVar3 = (asrg) ccawVar2.b;
                    basdVar6 = (basd) ccawVar2.a;
                    fctl.b(objE);
                    String str3 = (String) objE;
                    epun epunVar = ((ccae) ccanVar2).a;
                    epuc epucVar = epunVar.c != 4 ? (epuc) epunVar.d : epuc.a;
                    evqs evqsVar = epucVar.c != 1 ? (evqs) epucVar.d : evqs.b;
                    evqsVar.getClass();
                    return ccayVar.e(str3, basdVar6, asrgVar3, evqsVar, eygaVarA);
                }
                asrg asrgVar4 = (asrg) ccawVar2.d;
                basdVar5 = (basd) ccawVar2.c;
                basdVar6 = (basd) ccawVar2.b;
                ccplVar3 = (ccpl) ccawVar2.a;
                fctl.b(objE);
                obj2 = "BugleE2eeMls";
                str = "ZinniaMlsRcsMessageEncryptor.kt";
                asrgVar3 = asrgVar4;
                ccanVar = (ccan) objE;
                if (!(ccanVar instanceof ccae)) {
                    ekrw ekrwVarH = a.h();
                    ekrwVarH.X(eksq.a, obj2);
                    ekrd ekrdVar = (ekrd) ekrwVarH;
                    ekrdVar.X(cqnc.e, basdVar6.f());
                    ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/e2ee/mls/core/ZinniaMlsRcsMessageEncryptor", "encryptInternal", 297, str)).q("Encryption completes.");
                    eygaVarA = cccy.a(((ccae) ccanVar).a, basdVar5);
                    ccawVar2.a = basdVar6;
                    ccawVar2.b = asrgVar3;
                    ccawVar2.c = ccanVar;
                    ccawVar2.d = eygaVarA;
                    ccawVar2.e = this;
                    ccawVar2.h = 3;
                    Object objC = ccplVar3.c();
                    if (objC != obj3) {
                        ccanVar2 = ccanVar;
                        objE = objC;
                        ccayVar = this;
                        String str32 = (String) objE;
                        epun epunVar2 = ((ccae) ccanVar2).a;
                        if (epunVar2.c != 4) {
                        }
                        if (epucVar.c != 1) {
                        }
                        evqsVar.getClass();
                        return ccayVar.e(str32, basdVar6, asrgVar3, evqsVar, eygaVarA);
                    }
                    return obj3;
                }
                if (!(ccanVar instanceof ccag)) {
                    if (!(ccanVar instanceof ccak)) {
                        Class<?> cls = ccanVar.getClass();
                        Objects.toString(cls);
                        throw new IllegalStateException("Invalid encryption result ".concat(String.valueOf(cls)));
                    }
                    ekrw ekrwVarH2 = a.h();
                    ekrwVarH2.X(eksq.a, obj2);
                    ekrd ekrdVar2 = (ekrd) ekrwVarH2;
                    ekrdVar2.X(cqnc.e, basdVar6.f());
                    ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/e2ee/mls/core/ZinniaMlsRcsMessageEncryptor", "encryptInternal", 326, str)).q("Self-heal commit is sent. Now encryption is pending.");
                    return new ccac(ccanVar);
                }
                ccam ccamVar = ((ccag) ccanVar).a;
                if (ccamVar == ccam.b) {
                    ekrw ekrwVarH3 = a.h();
                    ekrwVarH3.X(eksq.a, obj2);
                    ekrd ekrdVar3 = (ekrd) ekrwVarH3;
                    ekrdVar3.X(cqnc.e, basdVar6.f());
                    ((ekrd) ekrdVar3.h("com/google/android/apps/messaging/shared/e2ee/mls/core/ZinniaMlsRcsMessageEncryptor", "encryptInternal", 313, str)).q("Encryption is pending.");
                    return new ccac(ccanVar);
                }
                ekrw ekrwVarH4 = a.h();
                ekrwVarH4.X(eksq.a, obj2);
                ekrd ekrdVar4 = (ekrd) ekrwVarH4;
                ekrdVar4.X(cqnc.e, basdVar6.f());
                ((ekrd) ekrdVar4.h("com/google/android/apps/messaging/shared/e2ee/mls/core/ZinniaMlsRcsMessageEncryptor", "encryptInternal", 319, str)).t("Encryption result is %s.", ccamVar);
                return new ccaa(ccanVar);
            }
            cbwdVar2 = ccawVar2.i;
            asrgVar2 = (asrg) ccawVar2.e;
            basdVar4 = (basd) ccawVar2.d;
            basdVar3 = (basd) ccawVar2.c;
            ccplVar2 = (ccpl) ccawVar2.b;
            ccepVar2 = (ccep) ccawVar2.a;
            try {
                fctl.b(objE);
                obj2 = "BugleE2eeMls";
                str = "ZinniaMlsRcsMessageEncryptor.kt";
            } catch (eqbs e3) {
                e = e3;
                obj = null;
                Object objA2 = e.a();
                eqbqVar = (eqbq) (true != (objA2 instanceof fctj) ? obj : objA2);
                if (eqbqVar != null || eqbqVar.ordinal() != 70) {
                    throw e;
                }
                this.e.d(new Consumer() { // from class: ccas
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Consumer
                    /* renamed from: accept */
                    public final void z(Object obj4) {
                        cbzl cbzlVar = (cbzl) obj4;
                        cbzlVar.getClass();
                        ekrw ekrwVarI = ccay.a.i();
                        ekrwVarI.X(eksq.a, "BugleE2eeMls");
                        ((ekrd) ekrwVarI.h("com/google/android/apps/messaging/shared/e2ee/mls/core/ZinniaMlsRcsMessageEncryptor", "notifyMlsIsNotAvailable$lambda$16", 357, "ZinniaMlsRcsMessageEncryptor.kt")).q("Failed to encrypt MLS message because the conversation has end_mls applied.");
                        cbwd cbwdVar3 = cbwdVar2;
                        ccps ccpsVar = (cbwdVar3.c == 6 ? (cbug) cbwdVar3.d : cbug.a).c;
                        if (ccpsVar == null) {
                            ccpsVar = ccps.a;
                        }
                        ccay ccayVar2 = this;
                        ccep ccepVar3 = ccepVar2;
                        ccpsVar.getClass();
                        cbzlVar.d(ccepVar3, ccayVar2.b.a(ccpsVar), akim.h);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                        return Consumer$CC.$default$andThen(this, consumer);
                    }
                });
                return new ccaa(new ccag(cbwdVar2, ccam.e));
            }
        }
        epuq epuqVar = (epuq) objE;
        ekrw ekrwVarH5 = a.h();
        ekrwVarH5.X(eksq.a, obj2);
        ekrd ekrdVar5 = (ekrd) ekrwVarH5;
        ekrdVar5.X(cqnc.e, basdVar3.f());
        ((ekrd) ekrdVar5.h("com/google/android/apps/messaging/shared/e2ee/mls/core/ZinniaMlsRcsMessageEncryptor", "encryptInternal", 289, str)).r("Zinnia encrypt result count: %d", epuqVar.b.size());
        ccbk ccbkVar = this.f;
        ccawVar2.a = ccplVar2;
        ccawVar2.b = basdVar3;
        ccawVar2.c = basdVar4;
        ccawVar2.d = asrgVar2;
        ccawVar2.e = null;
        ccawVar2.i = null;
        ccawVar2.h = 2;
        objE = ccbkVar.e(ccplVar2, cbwdVar2, epuqVar, ccawVar2);
        if (objE != obj3) {
            asrgVar3 = asrgVar2;
            basdVar5 = basdVar4;
            basdVar6 = basdVar3;
            ccplVar3 = ccplVar2;
            ccanVar = (ccan) objE;
            if (!(ccanVar instanceof ccae)) {
            }
        }
        return obj3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r15v0, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r2v9, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r8v9, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:49:0x021d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x021e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(ccep ccepVar, ccpl ccplVar, final basd basdVar, basd basdVar2, aubx aubxVar, asrg asrgVar, eyga eygaVar, athh athhVar, fdap fdapVar, fcxy fcxyVar) throws Throwable {
        ccax ccaxVar;
        ccpl ccplVar2;
        asrg asrgVar2;
        ccep ccepVar2;
        athh athhVar2;
        basd basdVar3;
        fdap fdapVar2;
        basd basdVar4;
        Object obj;
        eyga eygaVar2;
        aubx aubxVar2;
        ccep ccepVar3;
        basd basdVar5;
        ccpl ccplVar3;
        asrg asrgVar3;
        basd basdVar6;
        ccct ccctVar;
        ccay ccayVar = this;
        if (fcxyVar instanceof ccax) {
            ccaxVar = (ccax) fcxyVar;
            int i = ccaxVar.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                ccaxVar.g = i - Integer.MIN_VALUE;
            } else {
                ccaxVar = new ccax(ccayVar, fcxyVar);
            }
        }
        Object objB = ccaxVar.e;
        fcyl fcylVar = fcyl.a;
        int i2 = ccaxVar.g;
        if (i2 == 0) {
            fctl.b(objB);
            cckl ccklVarA = cckr.a();
            ccklVarA.A("ZinniaMlsRcsMessageEncryptor#maybeFetchCachedMlsMessage");
            ccklVarA.c(new Function() { // from class: ccat
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj2) {
                    cckq cckqVar = (cckq) obj2;
                    cckqVar.b(basdVar);
                    return cckqVar;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            ccklVarA.y(1);
            ekgb ekgbVarZ = ccklVarA.b().z();
            ekgbVarZ.getClass();
            ccir ccirVar = (ccir) fcva.P(ekgbVarZ);
            if (ccirVar != null && ccirVar.q() != null) {
                byte[] bArrQ = ccirVar.q();
                bArrQ.getClass();
                if (bArrQ.length != 0) {
                    epum epumVar = (epum) epun.a.createBuilder();
                    epumVar.getClass();
                    epuc epucVar = epuc.a;
                    epub epubVar = (epub) epucVar.createBuilder();
                    epubVar.getClass();
                    ccirVar.aA(9, "epoch_authenticator");
                    evqs evqsVarX = evqs.x(ccirVar.j);
                    epubVar.copyOnWrite();
                    epuc epucVar2 = (epuc) epubVar.instance;
                    epucVar2.b |= 4;
                    epucVar2.g = evqsVarX;
                    byte[] bArrQ2 = ccirVar.q();
                    bArrQ2.getClass();
                    epud.b(evqs.x(bArrQ2), epubVar);
                    epuo.b(epud.a(epubVar), epumVar);
                    long jK = ccirVar.k();
                    epumVar.copyOnWrite();
                    epun epunVar = (epun) epumVar.instance;
                    epunVar.b |= 4;
                    epunVar.g = jK;
                    ccirVar.aA(8, "mls_era_id");
                    int i3 = (int) ccirVar.i;
                    epumVar.copyOnWrite();
                    epun epunVar2 = (epun) epumVar.instance;
                    epunVar2.b = 8 | epunVar2.b;
                    epunVar2.h = i3;
                    epun epunVarA = epuo.a(epumVar);
                    String strP = ccirVar.p();
                    strP.getClass();
                    basd basdVarN = ccirVar.n();
                    basdVarN.getClass();
                    if (epunVarA.c == 4) {
                        epucVar = (epuc) epunVarA.d;
                    }
                    evqs evqsVar = epucVar.c == 1 ? (evqs) epucVar.d : evqs.b;
                    evqsVar.getClass();
                    return ccayVar.e(strP, basdVarN, asrgVar, evqsVar, cccy.a(epunVarA, basdVar2));
                }
            }
            ccaxVar.h = ccepVar;
            ccplVar2 = ccplVar;
            ccaxVar.a = ccplVar2;
            ccaxVar.i = basdVar;
            ccaxVar.j = basdVar2;
            ccaxVar.b = aubxVar;
            asrgVar2 = asrgVar;
            ccaxVar.k = asrgVar2;
            ccaxVar.l = eygaVar;
            ccaxVar.m = athhVar;
            ccaxVar.c = fdapVar;
            ccaxVar.d = ccirVar;
            ccaxVar.g = 1;
            Object objC = ccplVar2.c();
            if (objC != fcylVar) {
                ccepVar2 = ccepVar;
                athhVar2 = athhVar;
                basdVar3 = basdVar2;
                fdapVar2 = fdapVar;
                basdVar4 = basdVar;
                obj = ccirVar;
                objB = objC;
                eygaVar2 = eygaVar;
                aubxVar2 = aubxVar;
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objB);
                return objB;
            }
            asrgVar3 = (asrg) ccaxVar.b;
            basdVar5 = ccaxVar.j;
            basdVar6 = ccaxVar.i;
            Object obj2 = ccaxVar.a;
            ccepVar3 = ccaxVar.h;
            fctl.b(objB);
            ccplVar3 = obj2;
            ccctVar = (ccct) objB;
            asrgVar2 = asrgVar3;
            basdVar3 = basdVar5;
            basdVar4 = basdVar6;
            ccplVar2 = ccplVar3;
            ccepVar2 = ccepVar3;
            cbum cbumVarA = cbun.a((cbun) ccayVar.d.b(), ccplVar2, false, 6);
            ccaxVar.h = null;
            ccaxVar.a = null;
            ccaxVar.i = null;
            ccaxVar.j = null;
            ccaxVar.b = null;
            ccaxVar.k = null;
            ccaxVar.l = null;
            ccaxVar.m = null;
            ccaxVar.c = null;
            ccaxVar.d = null;
            ccaxVar.g = 3;
            Object objC2 = ccayVar.c(ccepVar2, ccplVar2, basdVar4, basdVar3, ccctVar, asrgVar2, cbumVarA, ccaxVar);
            return objC2 == fcylVar ? fcylVar : objC2;
        }
        obj = ccaxVar.d;
        Object obj3 = ccaxVar.c;
        athh athhVar3 = ccaxVar.m;
        eygaVar2 = ccaxVar.l;
        asrgVar2 = ccaxVar.k;
        aubxVar2 = (aubx) ccaxVar.b;
        basdVar3 = ccaxVar.j;
        basdVar4 = ccaxVar.i;
        Object obj4 = ccaxVar.a;
        ccepVar2 = ccaxVar.h;
        fctl.b(objB);
        athhVar2 = athhVar3;
        ccplVar2 = obj4;
        fdapVar2 = obj3;
        String str = (String) objB;
        if (obj == null) {
            ccaxVar.h = ccepVar2;
            ccaxVar.a = ccplVar2;
            ccaxVar.i = basdVar4;
            ccaxVar.j = basdVar3;
            ccaxVar.b = asrgVar2;
            ccaxVar.k = null;
            ccaxVar.l = null;
            ccaxVar.m = null;
            ccaxVar.c = null;
            ccaxVar.d = null;
            ccaxVar.g = 2;
            ccep ccepVar4 = ccepVar2;
            basd basdVar7 = basdVar3;
            objB = b(ccepVar4, str, basdVar4, basdVar7, aubxVar2, eygaVar2, athhVar2, fdapVar2, ccaxVar);
            ccayVar = this;
            ccepVar3 = ccepVar4;
            basdVar5 = basdVar7;
            if (objB != fcylVar) {
                ccplVar3 = ccplVar2;
                asrgVar3 = asrgVar2;
                basdVar6 = basdVar4;
                ccctVar = (ccct) objB;
                asrgVar2 = asrgVar3;
                basdVar3 = basdVar5;
                basdVar4 = basdVar6;
                ccplVar2 = ccplVar3;
                ccepVar2 = ccepVar3;
                cbum cbumVarA2 = cbun.a((cbun) ccayVar.d.b(), ccplVar2, false, 6);
                ccaxVar.h = null;
                ccaxVar.a = null;
                ccaxVar.i = null;
                ccaxVar.j = null;
                ccaxVar.b = null;
                ccaxVar.k = null;
                ccaxVar.l = null;
                ccaxVar.m = null;
                ccaxVar.c = null;
                ccaxVar.d = null;
                ccaxVar.g = 3;
                Object objC22 = ccayVar.c(ccepVar2, ccplVar2, basdVar4, basdVar3, ccctVar, asrgVar2, cbumVarA2, ccaxVar);
                if (objC22 == fcylVar) {
                }
            }
        }
        ccctVar = new ccct(evqs.x(((ccir) obj).r()));
        ccayVar = this;
        cbum cbumVarA22 = cbun.a((cbun) ccayVar.d.b(), ccplVar2, false, 6);
        ccaxVar.h = null;
        ccaxVar.a = null;
        ccaxVar.i = null;
        ccaxVar.j = null;
        ccaxVar.b = null;
        ccaxVar.k = null;
        ccaxVar.l = null;
        ccaxVar.m = null;
        ccaxVar.c = null;
        ccaxVar.d = null;
        ccaxVar.g = 3;
        Object objC222 = ccayVar.c(ccepVar2, ccplVar2, basdVar4, basdVar3, ccctVar, asrgVar2, cbumVarA22, ccaxVar);
        if (objC222 == fcylVar) {
        }
    }
}
