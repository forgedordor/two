package defpackage;

import com.google.android.rcs.client.messaging.data.AutoValue_MessageReceipt;
import com.google.android.rcs.client.messaging.data.MessageReceipt;
import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class ccqf implements cbud {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/e2ee/mls/incoming/MlsIncomingImdnProcessor");
    public final awlc b;
    public final ccaq c;
    public final ccrj d;
    public final arnr e;
    private final ccpm f;
    private final cbun g;
    private final fcyh h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ccqf(ccpm ccpmVar, cbun cbunVar, awlc awlcVar, ccaq ccaqVar, ccer ccerVar, ccrj ccrjVar, arnr arnrVar, fcyh fcyhVar) {
        ccpmVar.getClass();
        cbunVar.getClass();
        awlcVar.getClass();
        ccerVar.getClass();
        ccrjVar.getClass();
        fcyhVar.getClass();
        this.f = ccpmVar;
        this.g = cbunVar;
        this.b = awlcVar;
        this.c = ccaqVar;
        this.d = ccrjVar;
        this.e = arnrVar;
        this.h = fcyhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r3v16, resolved type: V */
    /* JADX DEBUG: Multi-variable search result rejected for r3v18, resolved type: V */
    /* JADX WARN: Multi-variable type inference failed */
    private static final evqs e(atys atysVar) {
        eyga eygaVar = ((atuy) atysVar).a.l;
        if (eygaVar == null) {
            eygaVar = eyga.a;
        }
        eygaVar.getClass();
        String str = civa.MLS_NAMESPACE.q;
        if (!eygaVar.b(str)) {
            return null;
        }
        eyge eygeVar = eyge.a;
        str.getClass();
        evub evubVar = eygaVar.b;
        if (evubVar.containsKey(str)) {
            eygeVar = (eyge) evubVar.get(str);
        }
        if (eygeVar == null || !eygeVar.b("MLS-Derived-Content-Signature")) {
            return null;
        }
        evub evubVar2 = eygeVar.b;
        String str2 = evubVar2.containsKey("MLS-Derived-Content-Signature") ? (String) evubVar2.get("MLS-Derived-Content-Signature") : "";
        if (str2 == null || str2.length() == 0) {
            return null;
        }
        return evqs.x(eldz.e.k(str2));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cbud
    public final Object a(atys atysVar, MessageReceipt messageReceipt, fcxy fcxyVar) {
        String str = ((atuy) atysVar).a.j;
        str.getClass();
        aubx aubxVar = atysVar.e().c;
        if (aubxVar == null) {
            aubxVar = aubx.a;
        }
        aubxVar.getClass();
        ekrg ekrgVar = a;
        ekrw ekrwVarH = ekrgVar.h();
        ekrz ekrzVar = eksq.a;
        ekrwVarH.X(ekrzVar, "BugleE2eeMls");
        ekrd ekrdVar = (ekrd) ekrwVarH;
        ekrz ekrzVar2 = cqnc.e;
        ekrdVar.X(ekrzVar2, str);
        ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/e2ee/mls/incoming/MlsIncomingImdnProcessor", "process", 73, "MlsIncomingImdnProcessor.kt")).t("Processing an incoming MLS IMDN message with content type: %s", aubxVar);
        AutoValue_MessageReceipt autoValue_MessageReceipt = (AutoValue_MessageReceipt) messageReceipt;
        efkk efkkVar = autoValue_MessageReceipt.a;
        efkj efkjVar = efkj.INCORRECT_ERA;
        efki efkiVar = efki.MESSAGE_FROM_NON_MEMBER;
        int iOrdinal = efkkVar.ordinal();
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                return b(messageReceipt, atysVar, str, fcxyVar);
            }
            ekrw ekrwVarJ = ekrgVar.j();
            ekrwVarJ.X(ekrzVar, "BugleE2eeMls");
            ekrd ekrdVar2 = (ekrd) ekrwVarJ;
            ekrdVar2.X(ekrzVar2, str);
            ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/e2ee/mls/incoming/MlsIncomingImdnProcessor", "process", 83, "MlsIncomingImdnProcessor.kt")).t("Processing an incoming MLS IMDN message with unsupported receipt type %s. Drops it.", efkkVar.name());
            if (this.e.a()) {
                ccrj.c(this.d, str, efkkVar, atav.FAIL_NO_RETRY, autoValue_MessageReceipt.b, 0, null, 0, 2, 112);
            }
            return atav.FAIL_NO_RETRY;
        }
        String str2 = autoValue_MessageReceipt.c;
        if (str2.equals("delivered")) {
            return d(messageReceipt, atysVar, str, fcxyVar);
        }
        if (str2.equals("failed")) {
            return c(messageReceipt, atysVar, str, fcxyVar);
        }
        ekrw ekrwVarJ2 = ekrgVar.j();
        ekrwVarJ2.X(ekrzVar, "BugleE2eeMls");
        ekrd ekrdVar3 = (ekrd) ekrwVarJ2;
        ekrdVar3.X(ekrzVar2, str);
        ((ekrd) ekrdVar3.h("com/google/android/apps/messaging/shared/e2ee/mls/incoming/MlsIncomingImdnProcessor", "processImdnDeliveryMessage", 114, "MlsIncomingImdnProcessor.kt")).t("Received an incoming MLS delivery IMDN with an invalid status. Status: %s. Drops it.", str2);
        if (this.e.a()) {
            ccrj.c(this.d, str, efkkVar, atav.FAIL_NO_RETRY, autoValue_MessageReceipt.b, 0, null, 0, 3, 112);
        }
        return atav.FAIL_NO_RETRY;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(MessageReceipt messageReceipt, atys atysVar, String str, fcxy fcxyVar) throws Throwable {
        ccpy ccpyVar;
        Object objE;
        MessageReceipt messageReceipt2;
        String str2;
        atys atysVar2;
        if (fcxyVar instanceof ccpy) {
            ccpyVar = (ccpy) fcxyVar;
            int i = ccpyVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                ccpyVar.d = i - Integer.MIN_VALUE;
            } else {
                ccpyVar = new ccpy(this, fcxyVar);
            }
        }
        ccpy ccpyVar2 = ccpyVar;
        Object objD = ccpyVar2.b;
        fcyl fcylVar = fcyl.a;
        int i2 = ccpyVar2.d;
        if (i2 == 0) {
            fctl.b(objD);
            AutoValue_MessageReceipt autoValue_MessageReceipt = (AutoValue_MessageReceipt) messageReceipt;
            String str3 = autoValue_MessageReceipt.c;
            if (fdbq.f(str3, "displayed")) {
                objE = e(atysVar);
                if (objE != null) {
                    ccpm ccpmVar = this.f;
                    atuy atuyVar = (atuy) atysVar;
                    aufh aufhVar = atuyVar.a;
                    ccpyVar2.g = autoValue_MessageReceipt;
                    ccpyVar2.f = atuyVar;
                    ccpyVar2.e = str;
                    ccpyVar2.a = objE;
                    ccpyVar2.d = 1;
                    objD = ccpmVar.d(aufhVar);
                    if (objD != fcylVar) {
                        messageReceipt2 = messageReceipt;
                        str2 = str;
                        atysVar2 = atysVar;
                    }
                }
                ekrw ekrwVarJ = a.j();
                ekrwVarJ.X(eksq.a, "BugleE2eeMls");
                ekrd ekrdVar = (ekrd) ekrwVarJ;
                ekrdVar.X(cqnc.e, str);
                ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/e2ee/mls/incoming/MlsIncomingImdnProcessor", "processImdnDisplayMessage", 410, "MlsIncomingImdnProcessor.kt")).q("Received an incoming MLS display IMDN with no signature. Drops it.");
                if (this.e.a()) {
                    ccrj.c(this.d, str, autoValue_MessageReceipt.a, atav.FAIL_NO_RETRY, autoValue_MessageReceipt.b, 2, null, 0, 4, 96);
                }
            } else {
                ekrw ekrwVarJ2 = a.j();
                ekrwVarJ2.X(eksq.a, "BugleE2eeMls");
                ekrd ekrdVar2 = (ekrd) ekrwVarJ2;
                ekrdVar2.X(cqnc.e, str);
                ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/e2ee/mls/incoming/MlsIncomingImdnProcessor", "processImdnDisplayMessage", 388, "MlsIncomingImdnProcessor.kt")).t("Received an incoming MLS display IMDN with an invalid status. Status: %s. Drops it.", str3);
                if (this.e.a()) {
                    ccrj.c(this.d, str, autoValue_MessageReceipt.a, atav.FAIL_NO_RETRY, autoValue_MessageReceipt.b, 1, null, 0, 3, 96);
                }
            }
            return atav.FAIL_NO_RETRY;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objD);
            return objD;
        }
        objE = ccpyVar2.a;
        String str4 = ccpyVar2.e;
        atuy atuyVar2 = ccpyVar2.f;
        AutoValue_MessageReceipt autoValue_MessageReceipt2 = ccpyVar2.g;
        fctl.b(objD);
        str2 = str4;
        atysVar2 = atuyVar2;
        messageReceipt2 = autoValue_MessageReceipt2;
        cbum cbumVarA = cbun.a(this.g, (ccpl) objD, false, 6);
        eyga eygaVar = ((atuy) atysVar2).a.l;
        if (eygaVar == null) {
            eygaVar = eyga.a;
        }
        eygaVar.getClass();
        Integer numC = cccz.c(eygaVar);
        if (numC == null) {
            throw new IllegalArgumentException("Era-ID is missing from the MLS message header.");
        }
        fcyh fcyhVarA = eicg.a(this.h);
        ccpx ccpxVar = new ccpx(null, cbumVarA, (evqs) objE, numC, str2, this, messageReceipt2, atysVar2);
        ccpyVar2.g = null;
        ccpyVar2.f = null;
        ccpyVar2.e = null;
        ccpyVar2.a = null;
        ccpyVar2.d = 2;
        Object objA = fdin.a(fcyhVarA, ccpxVar, ccpyVar2);
        return objA == fcylVar ? fcylVar : objA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(MessageReceipt messageReceipt, atys atysVar, String str, fcxy fcxyVar) throws Throwable {
        ccqb ccqbVar;
        Object objE;
        String str2;
        MessageReceipt messageReceipt2;
        atys atysVar2;
        int i;
        int i2;
        if (fcxyVar instanceof ccqb) {
            ccqbVar = (ccqb) fcxyVar;
            int i3 = ccqbVar.d;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                ccqbVar.d = i3 - Integer.MIN_VALUE;
            } else {
                ccqbVar = new ccqb(this, fcxyVar);
            }
        }
        ccqb ccqbVar2 = ccqbVar;
        Object objD = ccqbVar2.b;
        fcyl fcylVar = fcyl.a;
        int i4 = ccqbVar2.d;
        if (i4 == 0) {
            fctl.b(objD);
            objE = e(atysVar);
            ccpm ccpmVar = this.f;
            atuy atuyVar = (atuy) atysVar;
            aufh aufhVar = atuyVar.a;
            ccqbVar2.g = (AutoValue_MessageReceipt) messageReceipt;
            ccqbVar2.f = atuyVar;
            str2 = str;
            ccqbVar2.e = str2;
            ccqbVar2.a = objE;
            ccqbVar2.d = 1;
            objD = ccpmVar.d(aufhVar);
            if (objD != fcylVar) {
                messageReceipt2 = messageReceipt;
                atysVar2 = atysVar;
            }
        }
        if (i4 != 1) {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objD);
            return objD;
        }
        objE = ccqbVar2.a;
        str2 = ccqbVar2.e;
        atysVar2 = ccqbVar2.f;
        AutoValue_MessageReceipt autoValue_MessageReceipt = ccqbVar2.g;
        fctl.b(objD);
        messageReceipt2 = autoValue_MessageReceipt;
        ccpl ccplVar = (ccpl) objD;
        cbum cbumVarA = cbun.a(this.g, ccplVar, false, 6);
        cbwc cbwcVar = (cbwc) cbwd.a.createBuilder();
        cbwcVar.getClass();
        aufh aufhVar2 = ((atuy) atysVar2).a;
        String str3 = aufhVar2.j;
        str3.getClass();
        cbwf.e(str3, cbwcVar);
        cbwf.c(aufhVar2, cbwcVar);
        cbwd cbwdVarA = cbwf.a(cbwcVar);
        ekrw ekrwVarH = a.h();
        ekrwVarH.X(eksq.a, "BugleE2eeMls");
        ekrd ekrdVar = (ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/e2ee/mls/incoming/MlsIncomingImdnProcessor", "processImdnNegativeDeliveryMessage", 270, "MlsIncomingImdnProcessor.kt");
        eyga eygaVar = aufhVar2.l;
        if (eygaVar == null) {
            eygaVar = eyga.a;
        }
        eygaVar.getClass();
        ekrdVar.t("Negative IMDN with era header?: %d", cccz.c(eygaVar));
        eyga eygaVar2 = aufhVar2.l;
        if (eygaVar2 == null) {
            eygaVar2 = eyga.a;
        }
        eygaVar2.getClass();
        Integer numC = cccz.c(eygaVar2);
        int iIntValue = numC != null ? numC.intValue() : 1;
        eprv eprvVar = (eprv) eprw.a.createBuilder();
        eprvVar.copyOnWrite();
        eprw eprwVar = (eprw) eprvVar.instance;
        eprwVar.e = 1;
        eprwVar.b |= 1;
        eprvVar.copyOnWrite();
        eprw eprwVar2 = (eprw) eprvVar.instance;
        eprwVar2.f = eprs.a(4);
        eprwVar2.b |= 2;
        AutoValue_MessageReceipt autoValue_MessageReceipt2 = (AutoValue_MessageReceipt) messageReceipt2;
        evqs evqsVarA = evqs.A(autoValue_MessageReceipt2.b);
        eprvVar.copyOnWrite();
        eprw eprwVar3 = (eprw) eprvVar.instance;
        eprwVar3.b |= 4;
        eprwVar3.g = evqsVarA;
        Optional optional = autoValue_MessageReceipt2.e;
        if (optional.isPresent()) {
            optional.get();
            efkk efkkVar = efkk.UNKNOWN;
            efki efkiVar = efki.MESSAGE_FROM_NON_MEMBER;
            switch ((efkj) r7) {
                case INCORRECT_ERA:
                    i2 = 3;
                    break;
                case INCORRECT_EPOCH:
                    i2 = 4;
                    break;
                case INCORRECT_EPOCH_AUTHENTICATOR:
                    i2 = 5;
                    break;
                case EXPIRED_CREDENTIAL:
                    i2 = 6;
                    break;
                case MISMATCHED_RCS_GROUP_STATE:
                    i2 = 7;
                    break;
                case UNPARSABLE_COMMIT:
                    i2 = 8;
                    break;
                case MISMATCHED_CONFIRMATION_TAG:
                    i2 = 9;
                    break;
                case PENDING_PROPOSAL:
                    i2 = 10;
                    break;
                case TRANSIENT_ERROR:
                    i2 = 11;
                    break;
                case ENCRYPTION_NOT_AVAILABLE:
                    i2 = 12;
                    break;
                case INVALID_COMMIT:
                    i2 = 13;
                    break;
                default:
                    throw new fctg();
            }
            eprvVar.copyOnWrite();
            eprw eprwVar4 = (eprw) eprvVar.instance;
            eprwVar4.d = Integer.valueOf(eptw.a(i2));
            eprwVar4.c = 5;
        } else {
            Optional optional2 = autoValue_MessageReceipt2.f;
            if (optional2.isPresent()) {
                Object obj = optional2.get();
                efkk efkkVar2 = efkk.UNKNOWN;
                efkj efkjVar = efkj.INCORRECT_ERA;
                int iOrdinal = ((efki) obj).ordinal();
                if (iOrdinal == 0) {
                    i = 3;
                } else if (iOrdinal == 1) {
                    i = 4;
                } else if (iOrdinal == 2) {
                    i = 5;
                } else if (iOrdinal == 3) {
                    i = 6;
                } else {
                    if (iOrdinal != 4) {
                        throw new fctg();
                    }
                    i = 7;
                }
                eprvVar.copyOnWrite();
                eprw eprwVar5 = (eprw) eprvVar.instance;
                eprwVar5.d = Integer.valueOf(eptr.a(i));
                eprwVar5.c = 4;
            }
        }
        evsn evsnVarBuild = eprvVar.build();
        evsnVarBuild.getClass();
        fcyh fcyhVarA = eicg.a(this.h);
        ccqa ccqaVar = new ccqa(null, (evqs) objE, str2, this, atysVar2, cbumVarA, cbwdVarA, (eprw) evsnVarBuild, iIntValue, ccplVar, messageReceipt2);
        ccqbVar2.g = null;
        ccqbVar2.f = null;
        ccqbVar2.e = null;
        ccqbVar2.a = null;
        ccqbVar2.d = 2;
        Object objA = fdin.a(fcyhVarA, ccqaVar, ccqbVar2);
        return objA == fcylVar ? fcylVar : objA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(MessageReceipt messageReceipt, atys atysVar, String str, fcxy fcxyVar) throws Throwable {
        ccqd ccqdVar;
        Object objE;
        MessageReceipt messageReceipt2;
        String str2;
        atys atysVar2;
        if (fcxyVar instanceof ccqd) {
            ccqdVar = (ccqd) fcxyVar;
            int i = ccqdVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                ccqdVar.d = i - Integer.MIN_VALUE;
            } else {
                ccqdVar = new ccqd(this, fcxyVar);
            }
        }
        ccqd ccqdVar2 = ccqdVar;
        Object objD = ccqdVar2.b;
        fcyl fcylVar = fcyl.a;
        int i2 = ccqdVar2.d;
        if (i2 == 0) {
            fctl.b(objD);
            objE = e(atysVar);
            if (objE == null) {
                ekrw ekrwVarJ = a.j();
                ekrwVarJ.X(eksq.a, "BugleE2eeMls");
                ekrd ekrdVar = (ekrd) ekrwVarJ;
                ekrdVar.X(cqnc.e, str);
                ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/e2ee/mls/incoming/MlsIncomingImdnProcessor", "processImdnPostiveDeliveryMessage", 141, "MlsIncomingImdnProcessor.kt")).q("Received an incoming MLS delivery IMDN with no signature. Drops it.");
                if (this.e.a()) {
                    AutoValue_MessageReceipt autoValue_MessageReceipt = (AutoValue_MessageReceipt) messageReceipt;
                    ccrj.c(this.d, str, autoValue_MessageReceipt.a, atav.FAIL_NO_RETRY, autoValue_MessageReceipt.b, 2, null, 0, 4, 96);
                }
                return atav.FAIL_NO_RETRY;
            }
            ccpm ccpmVar = this.f;
            atuy atuyVar = (atuy) atysVar;
            aufh aufhVar = atuyVar.a;
            ccqdVar2.g = (AutoValue_MessageReceipt) messageReceipt;
            ccqdVar2.f = atuyVar;
            ccqdVar2.e = str;
            ccqdVar2.a = objE;
            ccqdVar2.d = 1;
            objD = ccpmVar.d(aufhVar);
            if (objD != fcylVar) {
                messageReceipt2 = messageReceipt;
                str2 = str;
                atysVar2 = atysVar;
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objD);
            return objD;
        }
        objE = ccqdVar2.a;
        String str3 = ccqdVar2.e;
        atuy atuyVar2 = ccqdVar2.f;
        AutoValue_MessageReceipt autoValue_MessageReceipt2 = ccqdVar2.g;
        fctl.b(objD);
        str2 = str3;
        atysVar2 = atuyVar2;
        messageReceipt2 = autoValue_MessageReceipt2;
        cbum cbumVarA = cbun.a(this.g, (ccpl) objD, false, 6);
        eyga eygaVar = ((atuy) atysVar2).a.l;
        if (eygaVar == null) {
            eygaVar = eyga.a;
        }
        eygaVar.getClass();
        Integer numC = cccz.c(eygaVar);
        if (numC == null) {
            throw new IllegalArgumentException("Era-ID is missing from the MLS message header.");
        }
        eprv eprvVar = (eprv) eprw.a.createBuilder();
        eprvVar.getClass();
        eprx.d(eprvVar);
        eprx.c(3, eprvVar);
        eprx.b(evqs.A(((AutoValue_MessageReceipt) messageReceipt2).b), eprvVar);
        fcyh fcyhVar = this.h;
        eprw eprwVarA = eprx.a(eprvVar);
        fcyh fcyhVarA = eicg.a(fcyhVar);
        ccqc ccqcVar = new ccqc(null, cbumVarA, (evqs) objE, eprwVarA, numC, str2, this, messageReceipt2, atysVar2);
        ccqdVar2.g = null;
        ccqdVar2.f = null;
        ccqdVar2.e = null;
        ccqdVar2.a = null;
        ccqdVar2.d = 2;
        Object objA = fdin.a(fcyhVarA, ccqcVar, ccqdVar2);
        return objA == fcylVar ? fcylVar : objA;
    }
}
