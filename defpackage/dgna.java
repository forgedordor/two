package defpackage;

import android.os.Message;
import j$.time.Duration;
import j$.time.Instant;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import java.util.function.Consumer;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dgna extends dgmn {
    final /* synthetic */ dgng a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dgna(dgng dgngVar) {
        super(dgngVar);
        this.a = dgngVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void n() {
        dgng dgngVar = this.a;
        dgngVar.K();
        dgngVar.at(24);
        dgrs dgrsVar = dgngVar.u;
        String str = dgngVar.h;
        try {
            dhhc dhhcVar = dgrsVar.b;
            cjrw cjrwVar = (cjrw) cjsb.a.createBuilder();
            evvp evvpVarC = evxc.c(Instant.now().toEpochMilli());
            cjrwVar.copyOnWrite();
            cjsb cjsbVar = (cjsb) cjrwVar.instance;
            evvpVarC.getClass();
            cjsbVar.e = evvpVarC;
            cjsbVar.b |= 4;
            cjrwVar.copyOnWrite();
            cjsb cjsbVar2 = (cjsb) cjrwVar.instance;
            cjsbVar2.c = cjrz.a(3);
            cjsbVar2.b |= 1;
            cjrwVar.copyOnWrite();
            cjsb cjsbVar3 = (cjsb) cjrwVar.instance;
            cjsbVar3.d = cjrx.a(3);
            cjsbVar3.b |= 2;
            dhhcVar.o(dhhc.g("phone_number_input_ui_event_key_for_sim_", str), cjrwVar.build());
            dhja.l(dgrs.a, "requestPhoneNumberInputUI for sim %s", dhiz.SIM_ID.c(str));
        } catch (dhhd e) {
            dhja.j(e, dgrs.a, "Error while putting PhoneNumberInputUIEvent in bugle storage", new Object[0]);
        }
        if (((Boolean) dgng.b.a()).booleanValue()) {
            dgic.c(this.a.m, 13, null);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean o() {
        dgng dgngVar = this.a;
        if (dgngVar.V() && !dgngVar.Z()) {
            Optional optionalM = dgngVar.m();
            if (optionalM.isPresent()) {
                z = dgngVar.E.a(dgngVar.h, (String) optionalM.get(), dfog.d()) ? false : true;
                dgngVar.z.d(a.r(z, "Should attempt verification using sim number: "), new Object[0]);
            }
        }
        return z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dgop, defpackage.dfmy
    public final String a() {
        return "WaitingForManualMsisdnEntryState";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dgmn, defpackage.dfmy
    public final void b() {
        super.b();
        dgng dgngVar = this.a;
        dgngVar.A(ewps.MANUAL_MSISDN_ENTRY_STAGE);
        if (dgngVar.aj()) {
            if (dgngVar.Z()) {
                dgngVar.z.d("UPI - found manually entered msisdn, go straight to VerifyMsisdnState", new Object[0]);
                dgngVar.T(dgngVar.aj);
                return;
            }
            dgngVar.z.d("UPI - manually entered msisdn not found, requesting phone number input UI", new Object[0]);
            ekrw ekrwVarJ = dgng.e.j();
            ekrwVarJ.X(eksq.a, "BugleRcsProvisioning");
            ((ekrd) ((ekrd) ekrwVarJ).h("com/google/android/ims/provisioning/engine/ProvisioningEngineStateMachine$WaitingForManualMsisdnEntryState", "enter", 4770, "ProvisioningEngineStateMachine.java")).q("UPI - manually entered msisdn not found, requesting phone number input UI");
            n();
            dgngVar.J.ifPresent(new Consumer() { // from class: dgmy
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Consumer
                /* renamed from: accept */
                public final void z(Object obj) {
                    ((dgie) obj).o(5, this.a.a.h);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Consumer andThen(Consumer consumer) {
                    return Consumer$CC.$default$andThen(this, consumer);
                }
            });
            return;
        }
        if (dgngVar.aa() && o()) {
            p(dgngVar.au, ewrp.RCS_PROVISIONING_REQUEST_WITH_MSISDN_STATE);
            return;
        }
        if (!dgngVar.aa()) {
            ekrw ekrwVarJ2 = dgng.e.j();
            ekrwVarJ2.X(eksq.a, "BugleRcsProvisioning");
            ((ekrd) ((ekrd) ekrwVarJ2).h("com/google/android/ims/provisioning/engine/ProvisioningEngineStateMachine$WaitingForManualMsisdnEntryState", "enter", 4783, "ProvisioningEngineStateMachine.java")).q("No msisdn found, requesting phone number input UI");
        }
        if (!o()) {
            ekrw ekrwVarJ3 = dgng.e.j();
            ekrwVarJ3.X(eksq.a, "BugleRcsProvisioning");
            ((ekrd) ((ekrd) ekrwVarJ3).h("com/google/android/ims/provisioning/engine/ProvisioningEngineStateMachine$WaitingForManualMsisdnEntryState", "enter", 4786, "ProvisioningEngineStateMachine.java")).q("Does not have manual entered msisdn or sim msisdn reached max threshold, requesting phone number input UI");
        }
        n();
        dgngVar.J.ifPresent(new Consumer() { // from class: dgmz
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Consumer
            /* renamed from: accept */
            public final void z(Object obj) {
                ((dgie) obj).o(5, this.a.a.h);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dgmn
    public final dgib f() {
        return dgib.MSG_TRANSITION_TO_WAITING_FOR_MANUAL_MSISDN;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dgmn
    public final ewrp g() {
        return ewrp.RCS_PROVISIONING_WAITING_FOR_MANUAL_MSISDN_ENTRY_STATE;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dgmn
    public final boolean h() {
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dgmn
    public final boolean i() {
        dgng dgngVar = this.a;
        if (dgngVar.X() || dgngVar.aj()) {
            return false;
        }
        super.i();
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dgmn
    public final boolean j() {
        return this.a.X();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dgop
    public final boolean k(Message message, dgib dgibVar) {
        dgng dgngVar = this.a;
        dgngVar.F("WaitingForManualMsisdnEntryState", message);
        if (dgng.al(message).ordinal() != 8) {
            return super.q(message, dgibVar);
        }
        if (!dgngVar.X()) {
            return super.q(message, dgibVar);
        }
        dgngVar.at(49);
        dgngVar.aq(11);
        dgngVar.ap();
        dgngVar.T(dgngVar.ae);
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dgmn
    public final Duration l() {
        return this.a.X() ? Duration.ofMillis(dfpi.p()) : super.l();
    }
}
