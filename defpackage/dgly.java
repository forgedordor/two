package defpackage;

import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import com.google.android.ims.provisioning.config.Configuration;
import j$.util.Optional;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dgly extends dgmn {
    final /* synthetic */ dgng a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dgly(dgng dgngVar) {
        super(dgngVar);
        this.a = dgngVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void n(final ewpa ewpaVar) {
        dgng dgngVar = this.a;
        dgsy dgsyVar = dgngVar.v;
        Optional optionalOf = Optional.of(dgngVar.h);
        if (dgsyVar.j(dgsyVar.e(optionalOf))) {
            return;
        }
        dgsyVar.r(new dgsx() { // from class: dgsm
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.dgsx
            public final void a(ewox ewoxVar) {
                ekgp ekgpVar = dgsy.a;
                ewoxVar.copyOnWrite();
                ewpg ewpgVar = (ewpg) ewoxVar.instance;
                ewpg ewpgVar2 = ewpg.a;
                ewpgVar.n = ewpaVar.d;
                ewpgVar.b |= 1024;
            }
        }, dgsyVar.e(optionalOf));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dgop, defpackage.dfmy
    public final String a() {
        return "RequestWithMsisdnState";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0445  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0224  */
    @Override // defpackage.dgmn, defpackage.dfmy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b() {
        String str;
        String strM;
        String str2;
        cjtu cjtuVarBuild;
        String strD;
        super.b();
        dgng dgngVar = this.a;
        boolean z = dgngVar.G;
        if (z) {
            if (!dgngVar.ae()) {
                dgngVar.z.d("Request with MSISDN is NOT supported when SIM is ABSENT", new Object[0]);
                p(dgngVar.af, ewrp.RCS_PROVISIONING_DISABLED_STATE);
                return;
            }
        } else if (!dgngVar.r.l(dgngVar.m)) {
            dgng dgngVar2 = this.a;
            dgngVar2.z.d("Request with MSISDN is NOT supported when SIM is ABSENT", new Object[0]);
            p(dgngVar2.af, ewrp.RCS_PROVISIONING_DISABLED_STATE);
            return;
        }
        dgngVar.A(ewps.REQUEST_WITH_MSISDN_STAGE);
        dgsy dgsyVar = dgngVar.v;
        final boolean zAa = dgngVar.aa();
        String str3 = dgngVar.h;
        Optional optionalOf = Optional.of(str3);
        if (!dgsyVar.j(dgsyVar.e(optionalOf))) {
            dgsyVar.r(new dgsx() { // from class: dgsl
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.dgsx
                public final void a(ewox ewoxVar) {
                    ekgp ekgpVar = dgsy.a;
                    ewpd ewpdVar = zAa ? ewpd.TRUE : ewpd.FALSE;
                    ewoxVar.copyOnWrite();
                    ewpg ewpgVar = (ewpg) ewoxVar.instance;
                    ewpg ewpgVar2 = ewpg.a;
                    ewpgVar.l = ewpdVar.d;
                    ewpgVar.b |= 512;
                }
            }, dgsyVar.e(optionalOf));
        }
        if (((Boolean) dgng.a.a()).booleanValue()) {
            final ArrayList arrayList = new ArrayList();
            if (z) {
                cmmh cmmhVar = dgngVar.H;
                cmmhVar.getClass();
                strD = cmmhVar.q;
            } else {
                strD = dgngVar.r.d();
            }
            if (!TextUtils.isEmpty(strD)) {
                arrayList.add(ewpa.SIM);
            }
            if (!TextUtils.isEmpty(dgngVar.u.o(str3))) {
                arrayList.add(ewpa.MANUAL_MSISDN);
            }
            Optional optionalOf2 = Optional.of(str3);
            if (!dgsyVar.j(dgsyVar.e(optionalOf2))) {
                dgsyVar.r(new dgsx() { // from class: dgso
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.dgsx
                    public final void a(ewox ewoxVar) {
                        ekgp ekgpVar = dgsy.a;
                        ewoxVar.copyOnWrite();
                        ewpg ewpgVar = (ewpg) ewoxVar.instance;
                        ewpg ewpgVar2 = ewpg.a;
                        evsx evsxVar = ewpgVar.m;
                        if (!evsxVar.c()) {
                            ewpgVar.m = evsn.mutableCopy(evsxVar);
                        }
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            ewpgVar.m.h(((ewpa) it.next()).d);
                        }
                    }
                }, dgsyVar.e(optionalOf2));
            }
        }
        dgngVar.I();
        if (dgngVar.W() && dgngVar.af()) {
            dgng dgngVar3 = this.a;
            dgngVar3.z.d("Request with MSISDN is NOT supported when SMS connectivity is ABSENT. Transitioning to RetryState.", new Object[0]);
            p(dgngVar3.am, ewrp.RCS_PROVISIONING_RETRY_STATE);
            return;
        }
        if (!dgngVar.aa()) {
            if ((dfpi.z() ? dgngVar.Y.c(str3).w : dfar.a()) && !dhla.d(dgngVar.m)) {
                p(this.a.ay, ewrp.RCS_PROVISIONING_WAITING_FOR_MANUAL_MSISDN_ENTRY_STATE);
                return;
            }
        }
        deyo deyoVar = dgngVar.n;
        Context context = dgngVar.m;
        deyoVar.t(context, dgngVar.l(), 3, String.valueOf(dgngVar.U()), dgngVar.l, new dggp(str3));
        if (dgngVar.U()) {
            deyoVar.a(context, dgngVar.l(), dgngVar.l, new dggp(str3), ewrg.SEAMLESS_AUTHORIZED_PROVISIONING_ALLOWED);
            dgngVar.z.a("Consent not needed, seamless authorized provisioning allowed", new Object[0]);
        } else {
            int iA = dgngVar.a();
            int iB = dgngVar.b();
            deyoVar.t(context, dgngVar.l(), 4, String.valueOf(iA), dgngVar.l, new dggp(str3));
            deyoVar.t(context, dgngVar.l(), 5, String.valueOf(iB), dgngVar.l, new dggp(str3));
            if (iA == 2 || iB == 2) {
                if (!dgngVar.ad()) {
                    dgngVar.z.a("Not allowed to continue without a user consent", new Object[0]);
                }
                str = null;
                if (str == null) {
                    dgng dgngVar4 = this.a;
                    if (dgngVar4.ac()) {
                        if (dgngVar4.G) {
                            cmmh cmmhVar2 = dgngVar4.H;
                            cmmhVar2.getClass();
                            strM = dgngVar4.u.n(cmmhVar2);
                        } else {
                            strM = dgngVar4.u.m();
                        }
                        if (TextUtils.isEmpty(strM)) {
                            dgngVar4.z.a("MSISDN is not available on Fi device. Retrying", new Object[0]);
                            p(dgngVar4.an, ewrp.RCS_PROVISIONING_REPLAY_REQUEST_STATE);
                            return;
                        }
                    }
                    dgngVar4.as(ewrp.RCS_PROVISIONING_REQUEST_WITH_MSISDN_STATE, 7);
                    p(dgngVar4.af, ewrp.RCS_PROVISIONING_DISABLED_STATE);
                    return;
                }
                if (dgngVar.V() && !TextUtils.isEmpty((String) dgngVar.m().orElse(null)) && !dgngVar.Z()) {
                    dgkh dgkhVar = dgngVar.E;
                    ewpa ewpaVar = ewpa.SIM;
                    if (dgkhVar.a(str3, (String) dgngVar.m().get(), dfog.d()) && !dhla.d(context)) {
                        dgng dgngVar5 = this.a;
                        dgngVar5.z.d("Exceeded maximum number of attempts for SIM read phone number. Transitioning to WaitingForManualMsisdnEntryState.", new Object[0]);
                        p(dgngVar5.ay, ewrp.RCS_PROVISIONING_WAITING_FOR_MANUAL_MSISDN_ENTRY_STATE);
                        return;
                    }
                    Object obj = dgngVar.m().get();
                    String str4 = dgngVar.l;
                    if (str4 != null) {
                        dgrs dgrsVar = dgkhVar.b;
                        Optional optionalI = dgrsVar.i(str3, ewpaVar);
                        cjtm cjtmVar = (cjtm) cjtt.a.createBuilder();
                        cjtmVar.copyOnWrite();
                        cjtt cjttVar = (cjtt) cjtmVar.instance;
                        cjttVar.e = cjts.a(3);
                        cjttVar.b |= 4;
                        cjtn cjtnVar = (cjtn) cjto.a.createBuilder();
                        cjtnVar.copyOnWrite();
                        cjto cjtoVar = (cjto) cjtnVar.instance;
                        cjtoVar.b |= 2;
                        cjtoVar.d = str4;
                        evvp evvpVarC = evxc.c(dgkhVar.c.f().toEpochMilli());
                        cjtnVar.copyOnWrite();
                        cjto cjtoVar2 = (cjto) cjtnVar.instance;
                        evvpVarC.getClass();
                        cjtoVar2.c = evvpVarC;
                        cjtoVar2.b |= 1;
                        cjtmVar.copyOnWrite();
                        cjtt cjttVar2 = (cjtt) cjtmVar.instance;
                        cjto cjtoVar3 = (cjto) cjtnVar.build();
                        cjtoVar3.getClass();
                        cjttVar2.c = cjtoVar3;
                        cjttVar2.b |= 1;
                        cjtt cjttVar3 = (cjtt) cjtmVar.build();
                        if (optionalI.isPresent()) {
                            cjtl cjtlVar = (cjtl) ((evsn) optionalI.get()).toBuilder();
                            cjtlVar.b(cjttVar3);
                            cjtuVarBuild = cjtlVar.build();
                        } else {
                            cjtl cjtlVar2 = (cjtl) cjtu.a.createBuilder();
                            cjtlVar2.copyOnWrite();
                            cjtu cjtuVar = (cjtu) cjtlVar2.instance;
                            cjtuVar.b |= 1;
                            cjtuVar.c = (String) obj;
                            cjtlVar2.b(cjttVar3);
                            cjtuVarBuild = cjtlVar2.build();
                        }
                        dgrsVar.u(str3, ewpaVar, cjtuVarBuild);
                    }
                }
                try {
                    ckiz ckizVarI = ckja.i(ewrp.RCS_PROVISIONING_REQUEST_WITH_MSISDN_STATE, Optional.ofNullable(dgngVar.l));
                    int iC = dgngVar.c();
                    String strS = dgngVar.s();
                    dgngVar.D(strS);
                    dgnj dgnjVar = dgngVar.q;
                    dgiq dgiqVarG = dgngVar.g();
                    String str5 = dgngVar.j;
                    dgnjVar.a.e(strS, dgiqVarG, str, "", iC, dgnjVar.a(context, str5, str3), Optional.of(ckizVarI));
                    String str6 = str;
                    List listT = dgngVar.t();
                    dgngVar.at(27);
                    ckizVarI.k("Cookie", dgif.a(listT));
                    dgngVar.v(ckizVarI);
                    String strO = dgngVar.u.o(str3);
                    if (TextUtils.isEmpty(strO)) {
                        if (!dgngVar.Y.c(str3).O) {
                            if (z) {
                                cmmh cmmhVar3 = dgngVar.H;
                                cmmhVar3.getClass();
                                strO = cmmhVar3.q;
                            } else {
                                strO = dgngVar.r.d();
                            }
                        }
                        str2 = !TextUtils.isEmpty(strO) ? "msisdn_source_sim" : "msisdn_source_unknown";
                    } else {
                        str2 = "msisdn_source_manual_entry";
                    }
                    ckizVarI.k("msisdn_source", str2);
                    dgjw dgjwVarI = dgjx.i();
                    dgngVar.u(this, ckizVarI, Optional.of(dgjwVarI));
                    String strC = dgnjVar.c(str5, str3);
                    dgng.an(dgjwVarI, listT);
                    dgjwVarI.c(strC);
                    dgjwVarI.d(str6);
                    ((dgjr) dgjwVarI).e = Optional.ofNullable(dgngVar.l);
                    if (dgngVar.Y.c(str3).N) {
                        dgngVar.F.b(dgjwVarI.a(), ckizVarI);
                    }
                    if (dgngVar.D.d(str3)) {
                        ((eksl) ((eksl) dgjz.a.h()).h("com/google/android/ims/provisioning/engine/ForcePhoneNumberVerificationUtil", "addForceVerificationHeaderIfRequestedByUser", 60, "ForcePhoneNumberVerificationUtil.java")).q("Adding force phone number verification header to request.");
                        ckizVarI.k("user_initiated_verification_request", "?1");
                    }
                    dgngVar.N(dgib.MSG_SEND_CONFIG_REQUEST, ckizVarI.j());
                    return;
                } catch (MalformedURLException e) {
                    dgng dgngVar6 = this.a;
                    dgngVar6.ao(dgib.MSG_EXCEPTION_CAUGHT, dgngVar6.k);
                    ewrp ewrpVar = ewrp.RCS_PROVISIONING_REQUEST_WITH_MSISDN_STATE;
                    dgngVar6.H(ewrpVar);
                    dgngVar6.z.f(e, "Failed to request with msisdn when building query.", new Object[0]);
                    dgngVar6.G(ewrpVar);
                    return;
                }
            }
            deyoVar.a(context, dgngVar.l(), dgngVar.l, new dggp(str3), dgng.k(iA), dgng.k(iB));
            dgngVar.z.a("Consent not needed, IMEI format:%d IMSI format:%d", Integer.valueOf(iA), Integer.valueOf(iB));
        }
        String strO2 = dgngVar.u.o(str3);
        if (TextUtils.isEmpty(strO2)) {
            if (dgngVar.Y.c(str3).O) {
                dgngVar.z.a("Skipping attempt to read MSISDN from SIM because of inhibitReadingMsisdnFromSim", new Object[0]);
            } else {
                strO2 = (String) dgngVar.m().orElse(null);
            }
            if (TextUtils.isEmpty(strO2)) {
                dgngVar.z.a("No MSISDN available, provisioning aborted", new Object[0]);
                str = null;
                if (str == null) {
                }
            } else {
                dgngVar.at(22);
                n(ewpa.SIM);
            }
        } else {
            dgngVar.at(23);
            n(ewpa.MANUAL_MSISDN);
        }
        str = strO2;
        if (str == null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dgmn
    public final dgib f() {
        return dgib.MSG_TRANSITION_TO_REQUEST_WITH_MSISDN;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dgmn
    public final ewrp g() {
        return ewrp.RCS_PROVISIONING_REQUEST_WITH_MSISDN_STATE;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dgmn
    public final boolean h() {
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dgmn
    public final boolean i() {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dgmn
    public final boolean j() {
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dgop
    public final boolean k(Message message, dgib dgibVar) {
        Optional optionalEmpty;
        dgng dgngVar = this.a;
        dgngVar.F("RequestWithMsisdnState", message);
        int iOrdinal = dgng.al(message).ordinal();
        if (iOrdinal == 4) {
            this.a.ax(message.arg1);
            return false;
        }
        if (iOrdinal == 7) {
            dgngVar.z(dgng.al(message), message.arg1, message.arg2, message.obj);
            dhia.i(dgngVar.m);
            return true;
        }
        if (iOrdinal == 22) {
            this.a.at(34);
            return false;
        }
        if (iOrdinal == 24) {
            this.a.at(32);
            return false;
        }
        InputStream inputStream = null;
        if (iOrdinal == 47) {
            dgng dgngVar2 = this.a;
            dgngVar2.p.a((HttpURLConnection) message.obj, null, "RequestWithMsisdnState");
            dgngVar2.aw(ewrp.RCS_PROVISIONING_REQUEST_WITH_MSISDN_STATE, 401);
            if (!dfpi.X()) {
                return false;
            }
            dgngVar2.u.s(null);
            dgngVar2.T(dgngVar2.am);
            return true;
        }
        switch (iOrdinal) {
            case 42:
                HttpURLConnection httpURLConnection = (HttpURLConnection) message.obj;
                int i = message.arg2;
                try {
                    try {
                        try {
                            inputStream = httpURLConnection.getInputStream();
                            dgngVar.y(dgib.MSG_CONFIG_DOC, dgngVar.y.a(inputStream));
                            dgngVar.D.c(dgngVar.h);
                            dgngVar.T(dgngVar.ax);
                        } catch (dgqu e) {
                            dgng dgngVar3 = this.a;
                            dgngVar3.ao(dgib.MSG_EXCEPTION_CAUGHT, i);
                            ewrp ewrpVar = ewrp.RCS_PROVISIONING_REQUEST_WITH_MSISDN_STATE;
                            dgngVar3.as(ewrpVar, 4);
                            dgngVar3.z.f(e, "Failed to parse configuration.", new Object[0]);
                            dgngVar3.G(ewrpVar);
                        }
                    } catch (IOException unused) {
                        dgng dgngVar4 = this.a;
                        dgkn dgknVar = dgngVar4.p;
                        String str = dgngVar4.h;
                        dgknVar.d(str, httpURLConnection);
                        dgngVar4.D.c(str);
                        dgngVar4.T(dgngVar4.ao);
                    }
                    return true;
                } finally {
                    this.a.p.a(httpURLConnection, inputStream, "RequestWithMsisdnState");
                }
            case 43:
                HttpURLConnection httpURLConnection2 = (HttpURLConnection) message.obj;
                InputStream errorStream = httpURLConnection2.getErrorStream();
                Configuration configuration = new Configuration();
                configuration.mType = 2;
                configuration.mValiditySecs = 0;
                configuration.mVersion = 0;
                dgng dgngVar5 = this.a;
                dgngVar5.u.x(dgngVar5.h, configuration);
                dgngVar5.p.a(httpURLConnection2, errorStream, "RequestWithMsisdnState");
                dgngVar5.aw(ewrp.RCS_PROVISIONING_REQUEST_WITH_MSISDN_STATE, 403);
                dgngVar5.T(dgngVar5.af);
                return true;
            case 45:
                dgng dgngVar6 = this.a;
                HttpURLConnection httpURLConnection3 = (HttpURLConnection) message.obj;
                if ("?1".equals(httpURLConnection3.getHeaderField("DEVICE_THROTTLED"))) {
                    String str2 = dgngVar6.h;
                    dgjz dgjzVar = dgngVar6.D;
                    cjtu cjtuVarB = dgjzVar.b.b(str2);
                    Optional optionalB = dgjzVar.b(cjtuVarB);
                    if (optionalB.isPresent() && (((cjtt) optionalB.get()).b & 2) == 0) {
                        String headerField = httpURLConnection3.getHeaderField("Retry-After");
                        ((eksl) ((eksl) dgjz.a.h()).h("com/google/android/ims/provisioning/engine/ForcePhoneNumberVerificationUtil", "getRetryAfterTimestamp", 152, "ForcePhoneNumberVerificationUtil.java")).t("Force verification request otp throttled. Retry-after value: %s", headerField);
                        if (ejwk.c(headerField)) {
                            optionalEmpty = Optional.empty();
                        } else {
                            try {
                                optionalEmpty = Optional.of(evxc.e(Integer.parseInt(headerField)));
                            } catch (NumberFormatException e2) {
                                ((eksl) ((eksl) ((eksl) dgjz.a.i()).g(e2)).h("com/google/android/ims/provisioning/engine/ForcePhoneNumberVerificationUtil", "getRetryAfterTimestamp", 161, "ForcePhoneNumberVerificationUtil.java")).t("Exception parsing Retry-After field: %s", headerField);
                                optionalEmpty = Optional.empty();
                            }
                        }
                        dgjzVar.b.t(str2, dgjzVar.a(cjtuVarB, cjtq.OTP_FORCE_VERIFICATION_THROTTLED, optionalEmpty));
                        ((eksl) ((eksl) dgjz.a.h()).h("com/google/android/ims/provisioning/engine/ForcePhoneNumberVerificationUtil", "handleIfThrottledResponse", 143, "ForcePhoneNumberVerificationUtil.java")).q("Received throttled response for force verification request. Storing record.");
                    }
                }
                dgng dgngVar7 = this.a;
                if (dgngVar7.V()) {
                    dgngVar7.E.b(dgngVar7.h, ewpa.SIM, dgngVar7.l, cjtq.OTP_THROTTLED);
                }
                break;
            case 44:
                return false;
            default:
                return super.q(message, dgibVar);
        }
    }
}
