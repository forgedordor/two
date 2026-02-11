package defpackage;

import androidx.car.app.hardware.info.EnergyProfile;
import j$.time.Instant;
import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class chgw implements cgxk {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/pipeline/rcs/send/report/SendRcsReportEncryptionInterceptor");
    private final fcsu b;
    private final fcsu c;
    private final fcsu d;
    private final fcsu e;
    private final fcsu f;
    private final arys g;
    private final cgxm h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public chgw(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, arys arysVar) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        this.b = fcsuVar;
        this.c = fcsuVar2;
        this.d = fcsuVar3;
        this.e = fcsuVar4;
        this.f = fcsuVar5;
        this.g = arysVar;
        this.h = new cgxm("SendRcsReportEncryptionInterceptor");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cgxk
    public final cgxm a() {
        return this.h;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0081, code lost:
    
        if (r2 == r4) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x010c, code lost:
    
        if (r2 != r4) goto L43;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(chgt chgtVar, fcxy fcxyVar) throws Throwable {
        chgu chguVar;
        aubq aubqVar;
        cmpo cmpoVar;
        basd basdVar;
        Object objA;
        aubq aubqVar2;
        eyga eygaVar;
        Instant instant;
        chgt chgtVar2 = chgtVar;
        if (fcxyVar instanceof chgu) {
            chguVar = (chgu) fcxyVar;
            int i = chguVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                chguVar.d = i - Integer.MIN_VALUE;
            } else {
                chguVar = new chgu(this, fcxyVar);
            }
        }
        Object objD = chguVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = chguVar.d;
        if (i2 == 0) {
            fctl.b(objD);
            if (!((aryo) this.d.b()).a()) {
                aubqVar = chgtVar2.b;
                if (aubqVar == null) {
                    throw new IllegalStateException("Required value was null.");
                }
                cmpoVar = (cmpo) ((Optional) this.b.b()).get();
                chguVar.a = cmpoVar;
                basdVar = chgtVar2.g;
                chguVar.e = basdVar;
                eyga eygaVar2 = chgtVar2.f;
                chguVar.f = eygaVar2;
                Instant instant2 = chgtVar2.d;
                chguVar.g = instant2;
                chguVar.h = aubqVar;
                chguVar.d = 2;
                chbs chbsVar = chgtVar2.e;
                awpx awpxVar = chbsVar.b;
                objA = awpxVar != null ? ((asro) this.e.b()).a(chbsVar.a, chguVar) : ((asro) this.e.b()).c(chbsVar.a, awpxVar, chguVar);
                if (objA != fcylVar) {
                    aubqVar2 = aubqVar;
                    eygaVar = eygaVar2;
                    instant = instant2;
                    objD = objA;
                    eiju eijuVarB = cmpoVar.b(basdVar, eygaVar, instant, aubqVar2, (asrg) objD);
                    eijuVarB.getClass();
                    chguVar.a = null;
                    chguVar.e = null;
                    chguVar.f = null;
                    chguVar.g = null;
                    chguVar.h = null;
                    chguVar.d = 3;
                    objD = fdxs.c(eijuVarB, chguVar);
                }
                return fcylVar;
            }
            awxu awxuVar = (awxu) this.c.b();
            axcm axcmVar = chgtVar2.c;
            if (axcmVar == null) {
                throw new IllegalStateException("Required value was null.");
            }
            chguVar.a = chgtVar2;
            chguVar.d = 1;
            objD = awxuVar.d(axcmVar, chguVar);
        } else if (i2 == 1) {
            chgtVar2 = (chgt) chguVar.a;
            fctl.b(objD);
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objD);
                objD.getClass();
                return objD;
            }
            aubq aubqVar3 = chguVar.h;
            Instant instant3 = chguVar.g;
            eyga eygaVar3 = chguVar.f;
            basdVar = chguVar.e;
            cmpoVar = (cmpo) chguVar.a;
            fctl.b(objD);
            aubqVar2 = aubqVar3;
            instant = instant3;
            eygaVar = eygaVar3;
            eiju eijuVarB2 = cmpoVar.b(basdVar, eygaVar, instant, aubqVar2, (asrg) objD);
            eijuVarB2.getClass();
            chguVar.a = null;
            chguVar.e = null;
            chguVar.f = null;
            chguVar.g = null;
            chguVar.h = null;
            chguVar.d = 3;
            objD = fdxs.c(eijuVarB2, chguVar);
        }
        if (objD == null) {
            throw new IllegalStateException("Required value was null.");
        }
        aubqVar = (aubq) ((alqm) objD).e().get();
        cmpoVar = (cmpo) ((Optional) this.b.b()).get();
        chguVar.a = cmpoVar;
        basdVar = chgtVar2.g;
        chguVar.e = basdVar;
        eyga eygaVar22 = chgtVar2.f;
        chguVar.f = eygaVar22;
        Instant instant22 = chgtVar2.d;
        chguVar.g = instant22;
        chguVar.h = aubqVar;
        chguVar.d = 2;
        chbs chbsVar2 = chgtVar2.e;
        awpx awpxVar2 = chbsVar2.b;
        if (awpxVar2 != null) {
        }
        if (objA != fcylVar) {
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: c(Ljava/lang/Object;Lfcxy;)Ljava/lang/Object; */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    @Override // defpackage.cgxk
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(chhb chhbVar, fcxy fcxyVar) throws Throwable {
        chgv chgvVar;
        chhb chhbVar2;
        chgt chgtVar;
        chgt chgtVar2;
        if (fcxyVar instanceof chgv) {
            chgvVar = (chgv) fcxyVar;
            int i = chgvVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                chgvVar.c = i - Integer.MIN_VALUE;
            } else {
                chgvVar = new chgv(this, fcxyVar);
            }
        }
        Object objB = chgvVar.a;
        Object obj = fcyl.a;
        int i2 = chgvVar.c;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            chgtVar = chgvVar.d;
            try {
                fctl.b(objB);
                chgtVar2 = chgtVar;
            } catch (cmph e) {
                e = e;
                ekrw ekrwVarJ = a.j();
                ekrwVarJ.X(eksq.a, "BugleSending");
                ((ekrd) ((ekrd) ekrwVarJ).g(e).h("com/google/android/apps/messaging/shared/pipeline/rcs/send/report/SendRcsReportEncryptionInterceptor", "execute", 117, "SendRcsReportEncryptionInterceptor.kt")).t("Sending message failed. Operation should not be retried. MessageType=%s", chgtVar.h);
                return chhc.a(chgtVar, e);
            } catch (fbtf e2) {
                e = e2;
                ekrw ekrwVarJ2 = a.j();
                ekrwVarJ2.X(eksq.a, "BugleSending");
                ((ekrd) ((ekrd) ekrwVarJ2).g(e).h("com/google/android/apps/messaging/shared/pipeline/rcs/send/report/SendRcsReportEncryptionInterceptor", "execute", 126, "SendRcsReportEncryptionInterceptor.kt")).q("Failed to encrypt receipt");
                return chhc.a(chgtVar, e);
            } catch (IllegalStateException e3) {
                e = e3;
                ekrw ekrwVarJ3 = a.j();
                ekrwVarJ3.X(eksq.a, "BugleSending");
                ((ekrd) ((ekrd) ekrwVarJ3).g(e).h("com/google/android/apps/messaging/shared/pipeline/rcs/send/report/SendRcsReportEncryptionInterceptor", "execute", 123, "SendRcsReportEncryptionInterceptor.kt")).q("Failed to encrypt receipt");
                return chhc.a(chgtVar, e);
            }
            try {
                eyga eygaVar = eyga.a;
                eygaVar.getClass();
                return new chgz(chgt.a(chgtVar2, eygaVar, (aubt) objB, null, null, 63455));
            } catch (cmph e4) {
                e = e4;
                chgtVar = chgtVar2;
                ekrw ekrwVarJ4 = a.j();
                ekrwVarJ4.X(eksq.a, "BugleSending");
                ((ekrd) ((ekrd) ekrwVarJ4).g(e).h("com/google/android/apps/messaging/shared/pipeline/rcs/send/report/SendRcsReportEncryptionInterceptor", "execute", 117, "SendRcsReportEncryptionInterceptor.kt")).t("Sending message failed. Operation should not be retried. MessageType=%s", chgtVar.h);
                return chhc.a(chgtVar, e);
            } catch (fbtf e5) {
                e = e5;
                chgtVar = chgtVar2;
                ekrw ekrwVarJ22 = a.j();
                ekrwVarJ22.X(eksq.a, "BugleSending");
                ((ekrd) ((ekrd) ekrwVarJ22).g(e).h("com/google/android/apps/messaging/shared/pipeline/rcs/send/report/SendRcsReportEncryptionInterceptor", "execute", 126, "SendRcsReportEncryptionInterceptor.kt")).q("Failed to encrypt receipt");
                return chhc.a(chgtVar, e);
            } catch (IllegalStateException e6) {
                e = e6;
                chgtVar = chgtVar2;
                ekrw ekrwVarJ32 = a.j();
                ekrwVarJ32.X(eksq.a, "BugleSending");
                ((ekrd) ((ekrd) ekrwVarJ32).g(e).h("com/google/android/apps/messaging/shared/pipeline/rcs/send/report/SendRcsReportEncryptionInterceptor", "execute", 123, "SendRcsReportEncryptionInterceptor.kt")).q("Failed to encrypt receipt");
                return chhc.a(chgtVar, e);
            }
        }
        fctl.b(objB);
        if (chhbVar instanceof chgz) {
            ekrw ekrwVarH = cgxj.a.h();
            ekrwVarH.X(eksq.a, "BuglePipeline");
            ekrd ekrdVar = (ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/pipeline/Interceptor$Companion", "checkSubjectType", EnergyProfile.EVCONNECTOR_TYPE_OTHER, "Interceptor.kt");
            cgxm cgxmVar = this.h;
            int i3 = fdcj.a;
            ekrdVar.D("Running Interceptor %s. Subject is expected type %s", cgxmVar.a, new fdbi(chgz.class).c());
            chhbVar2 = chhbVar;
        } else {
            ekrw ekrwVarH2 = cgxj.a.h();
            ekrwVarH2.X(eksq.a, "BuglePipeline");
            ekrd ekrdVar2 = (ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/pipeline/Interceptor$Companion", "checkSubjectType", 110, "Interceptor.kt");
            cgxm cgxmVar2 = this.h;
            int i4 = fdcj.a;
            ekrdVar2.I("Skipping Interceptor %s. Expected type is %s but received subject of type %s", cgxmVar2.a, new fdbi(chgz.class).c(), new fdbi(chhbVar.getClass()).c());
            chhbVar2 = null;
        }
        chgz chgzVar = (chgz) chhbVar2;
        if (chgzVar == null) {
            return chhbVar;
        }
        if (((Optional) this.b.b()).isEmpty()) {
            ekrw ekrwVarE = a.e();
            ekrwVarE.X(eksq.a, "BugleSending");
            ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/shared/pipeline/rcs/send/report/SendRcsReportEncryptionInterceptor", "execute", 61, "SendRcsReportEncryptionInterceptor.kt")).q("SendRcsReportEncryptionInterceptor skipping because binary does not support etouffee");
            return chgzVar;
        }
        chgt chgtVar3 = chgzVar.a;
        if (chgtVar3.l != null) {
            ekrw ekrwVarE2 = a.e();
            ekrwVarE2.X(eksq.a, "BugleSending");
            ((ekrd) ekrwVarE2.h("com/google/android/apps/messaging/shared/pipeline/rcs/send/report/SendRcsReportEncryptionInterceptor", "execute", 66, "SendRcsReportEncryptionInterceptor.kt")).q("SendRcsReportEncryptionInterceptor skipping because already serialized");
            return chgzVar;
        }
        if (((aryq) this.f.b()).a() && chgtVar3.k.e()) {
            ekrw ekrwVarG = a.g();
            ekrwVarG.X(eksq.a, "BugleSending");
            ((ekrd) ekrwVarG.h("com/google/android/apps/messaging/shared/pipeline/rcs/send/report/SendRcsReportEncryptionInterceptor", "execute", 72, "SendRcsReportEncryptionInterceptor.kt")).q("SendRcsReportEncryptionInterceptor skipping because MLS already signed the headers");
            return chgzVar;
        }
        if (!this.g.a() ? chgtVar3.j : !fdbq.f(chgtVar3.k, cbqz.a)) {
            ekrw ekrwVarG2 = a.g();
            ekrwVarG2.X(eksq.a, "BugleSending");
            ((ekrd) ekrwVarG2.h("com/google/android/apps/messaging/shared/pipeline/rcs/send/report/SendRcsReportEncryptionInterceptor", "execute", 80, "SendRcsReportEncryptionInterceptor.kt")).q("SendRcsReportEncryptionInterceptor skipping because not encrypted");
            return chgzVar;
        }
        if (chgtVar3.h == auhk.DELIVERY) {
            ekrw ekrwVarJ5 = a.j();
            ekrwVarJ5.X(eksq.a, "BugleSending");
            ((ekrd) ekrwVarJ5.h("com/google/android/apps/messaging/shared/pipeline/rcs/send/report/SendRcsReportEncryptionInterceptor", "execute", 91, "SendRcsReportEncryptionInterceptor.kt")).t("Sending IMDN plaintext delivery receipt, since it wasn't pre-encrypted: %s", chgtVar3.g);
            return chgzVar;
        }
        try {
            ekrw ekrwVarE3 = a.e();
            ekrwVarE3.X(eksq.a, "BugleSending");
            ((ekrd) ekrwVarE3.h("com/google/android/apps/messaging/shared/pipeline/rcs/send/report/SendRcsReportEncryptionInterceptor", "execute", 106, "SendRcsReportEncryptionInterceptor.kt")).t("SendRcsReportEncryptionInterceptor encrypting receipt for %s", chgtVar3.g);
            chgvVar.d = chgtVar3;
            chgvVar.c = 1;
            objB = b(chgtVar3, chgvVar);
            if (objB == obj) {
                return obj;
            }
            chgtVar2 = chgtVar3;
            eyga eygaVar2 = eyga.a;
            eygaVar2.getClass();
            return new chgz(chgt.a(chgtVar2, eygaVar2, (aubt) objB, null, null, 63455));
        } catch (cmph e7) {
            e = e7;
            chgtVar = chgtVar3;
            ekrw ekrwVarJ42 = a.j();
            ekrwVarJ42.X(eksq.a, "BugleSending");
            ((ekrd) ((ekrd) ekrwVarJ42).g(e).h("com/google/android/apps/messaging/shared/pipeline/rcs/send/report/SendRcsReportEncryptionInterceptor", "execute", 117, "SendRcsReportEncryptionInterceptor.kt")).t("Sending message failed. Operation should not be retried. MessageType=%s", chgtVar.h);
            return chhc.a(chgtVar, e);
        } catch (fbtf e8) {
            e = e8;
            chgtVar = chgtVar3;
            ekrw ekrwVarJ222 = a.j();
            ekrwVarJ222.X(eksq.a, "BugleSending");
            ((ekrd) ((ekrd) ekrwVarJ222).g(e).h("com/google/android/apps/messaging/shared/pipeline/rcs/send/report/SendRcsReportEncryptionInterceptor", "execute", 126, "SendRcsReportEncryptionInterceptor.kt")).q("Failed to encrypt receipt");
            return chhc.a(chgtVar, e);
        } catch (IllegalStateException e9) {
            e = e9;
            chgtVar = chgtVar3;
            ekrw ekrwVarJ322 = a.j();
            ekrwVarJ322.X(eksq.a, "BugleSending");
            ((ekrd) ((ekrd) ekrwVarJ322).g(e).h("com/google/android/apps/messaging/shared/pipeline/rcs/send/report/SendRcsReportEncryptionInterceptor", "execute", 123, "SendRcsReportEncryptionInterceptor.kt")).q("Failed to encrypt receipt");
            return chhc.a(chgtVar, e);
        }
    }
}
