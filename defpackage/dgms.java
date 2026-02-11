package defpackage;

import android.net.Uri;
import android.os.Message;
import android.text.TextUtils;
import androidx.car.app.navigation.model.Maneuver;
import j$.util.Collection;
import j$.util.Optional;
import j$.util.function.Predicate$CC;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.util.List;
import java.util.function.Predicate;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dgms extends dgmn {
    String a;
    final /* synthetic */ dgng b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dgms(dgng dgngVar) {
        super(dgngVar);
        this.b = dgngVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void o(MalformedURLException malformedURLException) {
        dgng dgngVar = this.b;
        dgngVar.ao(dgib.MSG_EXCEPTION_CAUGHT, dgngVar.k);
        ewrp ewrpVar = ewrp.RCS_PROVISIONING_VERIFY_OTP_STATE;
        dgngVar.H(ewrpVar);
        dgngVar.z.e("Failed to verify OTP. When building query %s", dhiz.URI.c(malformedURLException));
        dgngVar.G(ewrpVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void s() {
        dgng dgngVar = this.b;
        dgngVar.u.w(dgngVar.h, cjty.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void t(String str) {
        try {
            ewrp ewrpVar = ewrp.RCS_PROVISIONING_VERIFY_OTP_STATE;
            dgng dgngVar = this.b;
            ckiz ckizVarI = ckja.i(ewrpVar, Optional.ofNullable(dgngVar.l));
            dgngVar.at(27);
            String strS = dgngVar.s();
            dgngVar.D(strS);
            Optional optionalOf = Optional.of(ckizVarI);
            dhja.o("Using OTP authenticated config server query", new Object[0]);
            ckiz ckizVar = (ckiz) optionalOf.orElse(dgtk.a());
            Uri.Builder builderBuildUpon = Uri.parse(strS).buildUpon();
            ewlg ewlgVarB = ckizVar.b();
            ewlgVarB.copyOnWrite();
            ewlp ewlpVar = (ewlp) ewlgVarB.instance;
            ewlp ewlpVar2 = ewlp.a;
            strS.getClass();
            ewlpVar.b |= 2;
            ewlpVar.d = strS;
            String str2 = (String) dhhb.e.d();
            if (!TextUtils.isEmpty(str2)) {
                builderBuildUpon.appendQueryParameter("provision_id", str2);
                ckizVar.l("provision_id", str2);
            }
            builderBuildUpon.appendQueryParameter("OTP", str);
            ckizVar.l("OTP", str);
            ckizVar.f(dgtk.b(builderBuildUpon.build().toString()));
            List listT = dgngVar.t();
            if (listT.isEmpty()) {
                dgngVar.n.b(dgngVar.m, ewrpVar, dgngVar.l, new dggp(dgngVar.h));
                dgngVar.T(dgngVar.am);
                return;
            }
            ckizVarI.k("Cookie", dgif.a(listT));
            if (dgngVar.Y.c(dgngVar.h).N) {
                dgjw dgjwVarI = dgjx.i();
                ((dgjr) dgjwVarI).e = Optional.ofNullable(dgngVar.l);
                dgng.an(dgjwVarI, listT);
                dgngVar.F.b(dgjwVarI.a(), ckizVarI);
            }
            fcsu fcsuVar = dgngVar.Z;
            String str3 = "";
            if (((dflr) fcsuVar.b()).a()) {
                Optional optionalFindFirst = Collection.EL.stream(listT).filter(new Predicate() { // from class: dgko
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Predicate and(Predicate predicate) {
                        return Predicate$CC.$default$and(this, predicate);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Predicate
                    /* renamed from: negate */
                    public final /* synthetic */ Predicate mo538negate() {
                        return Predicate$CC.$default$negate(this);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Predicate or(Predicate predicate) {
                        return Predicate$CC.$default$or(this, predicate);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj) {
                        dfny dfnyVar = dgng.a;
                        return ((dgif) obj).a.equals("JIBE_ACS_COOKIE");
                    }
                }).findFirst();
                if (optionalFindFirst.isPresent()) {
                    str3 = ((dgif) optionalFindFirst.get()).b;
                }
            }
            if (((dflr) fcsuVar.b()).a() && !TextUtils.isEmpty(str3)) {
                auvh.h(dgngVar.i(emey.RCS_MLS_PROVISIONING_START_FROM_OTP, str3, ckizVarI).h(new ejvr() { // from class: dgmr
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejvr
                    public final Object apply(Object obj) {
                        this.a.n((ckiz) obj);
                        return null;
                    }
                }, eoqg.a));
            } else if (!((dflr) fcsuVar.b()).a() || !TextUtils.isEmpty(str3)) {
                dgngVar.N(dgib.MSG_SEND_CONFIG_REQUEST, ckizVarI.j());
            } else {
                dgngVar.ar(2, 3);
                dgngVar.N(dgib.MSG_SEND_CONFIG_REQUEST, ckizVarI.j());
            }
        } catch (MalformedURLException e) {
            dgng dgngVar2 = this.b;
            if (((dflr) dgngVar2.Z.b()).a()) {
                o(e);
                return;
            }
            dgngVar2.ao(dgib.MSG_EXCEPTION_CAUGHT, dgngVar2.k);
            ewrp ewrpVar2 = ewrp.RCS_PROVISIONING_VERIFY_OTP_STATE;
            dgngVar2.H(ewrpVar2);
            dgngVar2.z.e("Failed to verify OTP. When building query %s", dhiz.URI.c(e));
            dgngVar2.G(ewrpVar2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dgop, defpackage.dfmy
    public final String a() {
        return "VerifyOtpState";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dgmn, defpackage.dfmy
    public final void b() {
        dgng dgngVar = this.b;
        dgsz dgszVar = (dgsz) dgngVar.L.b();
        String str = dgngVar.h;
        this.a = dgszVar.l(str);
        super.b();
        dgngVar.A(ewps.VERIFY_OTP_STAGE);
        String str2 = this.a;
        if (str2 == null || !str2.equals("ReadyState")) {
            return;
        }
        cjty cjtyVarC = dgngVar.u.c(str);
        if ((cjtyVarC.b & 1) != 0) {
            t(cjtyVarC.c);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dgmn
    public final dgib f() {
        return dgib.MSG_TRANSITION_TO_VERIFY_OTP;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dgmn
    public final ewrp g() {
        return ewrp.RCS_PROVISIONING_VERIFY_OTP_STATE;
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
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0050  */
    @Override // defpackage.dgop
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean k(Message message, dgib dgibVar) {
        dgng dgngVar = this.b;
        dgngVar.F("VerifyOtpState", message);
        int iOrdinal = dgng.al(message).ordinal();
        if (iOrdinal == 4) {
            dgngVar.ax(message.arg1);
            return false;
        }
        if (iOrdinal == 22) {
            dgngVar.at(34);
        } else if (iOrdinal != 24) {
            if (iOrdinal == 29) {
                t(dgng.q(message));
                return true;
            }
            switch (iOrdinal) {
                case 41:
                case 43:
                case 46:
                case 47:
                case 48:
                case Maneuver.TYPE_FERRY_TRAIN_LEFT /* 49 */:
                case 50:
                case 51:
                case 52:
                    break;
                case 42:
                    s();
                    ((dgsz) dgngVar.L.b()).x(dgngVar.h, null);
                    dgngVar.J((HttpURLConnection) message.obj, message.arg2, this);
                    return true;
                case 44:
                    s();
                    dgngVar.at(34);
                    break;
                case 45:
                    return false;
                default:
                    return super.q(message, dgibVar);
            }
        }
        dgngVar.at(32);
        ((dgsz) dgngVar.L.b()).x(dgngVar.h, null);
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final /* synthetic */ void n(ckiz ckizVar) {
        try {
            this.b.N(dgib.MSG_SEND_CONFIG_REQUEST, ckizVar.j());
        } catch (MalformedURLException e) {
            o(e);
        }
    }
}
