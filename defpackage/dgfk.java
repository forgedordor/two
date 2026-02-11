package defpackage;

import android.os.Message;
import android.os.SystemClock;
import j$.util.Optional;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dgfk implements dfyw, dfmx {
    final String a;
    String b;
    private final deym c;
    private final int d;
    private long f;
    private ewnf e = ewnf.SIP_REGISTRATION_STATE_UNKNOWN;
    private final AtomicReference g = new AtomicReference();
    private final boolean h = ((Boolean) dfnv.b("use_elapsed_time_in_registration_event_logger").a()).booleanValue();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dgfk(String str, int i, deym deymVar) {
        this.c = deymVar;
        this.a = str;
        this.d = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static ewnb o(int i) {
        switch (i) {
            case 1:
                return ewnb.REGISTRATION_EVENT_MESSAGE_SEND_SIP_MESSAGE;
            case 2:
                return ewnb.REGISTRATION_EVENT_MESSAGE_RECEIVE_SIP_RESPONSE;
            case 3:
                return ewnb.REGISTRATION_EVENT_MESSAGE_SIP_REQUEST_TIMEOUT;
            case 4:
                return ewnb.REGISTRATION_EVENT_MESSAGE_CONNECTIVITY_EVENT;
            case 5:
                return ewnb.REGISTRATION_EVENT_MESSAGE_TRANSPORT_ERROR;
            case 6:
            case 11:
            default:
                return ewnb.REGISTRATION_EVENT_MESSAGE_UNKNOWN;
            case 7:
                return ewnb.REGISTRATION_EVENT_MESSAGE_START_REGISTRATION;
            case 8:
                return ewnb.REGISTRATION_EVENT_MESSAGE_STOP_REGISTRATION;
            case 9:
                return ewnb.REGISTRATION_EVENT_MESSAGE_REREGISTRATION_REQUIRED;
            case 10:
                return ewnb.REGISTRATION_EVENT_MESSAGE_DISCOVER_SIP_SERVER;
            case 12:
                return ewnb.REGISTRATION_EVENT_MESSAGE_CONNECT_TO_SERVER;
            case 13:
                return ewnb.REGISTRATION_EVENT_MESSAGE_CONNECTED_TO_SERVER;
            case 14:
                return ewnb.REGISTRATION_EVENT_MESSAGE_REFRESH_TIMEOUT;
            case 15:
                return ewnb.REGISTRATION_EVENT_MESSAGE_RETRY_TIMEOUT;
            case 16:
                return ewnb.REGISTRATION_EVENT_MESSAGE_SIM_DETECTED;
            case 17:
                return ewnb.REGISTRATION_EVENT_MESSAGE_SIM_REMOVED;
            case 18:
                return ewnb.REGISTRATION_EVENT_MESSAGE_CONNECTION_TIMEOUT;
            case 19:
                return ewnb.REGISTRATION_EVENT_MESSAGE_CONNECT_TO_SERVER_FAILURE;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void p(int i) {
        ewds ewdsVar = (ewds) ewdt.a.createBuilder();
        ewdsVar.copyOnWrite();
        ewdt ewdtVar = (ewdt) ewdsVar.instance;
        ewdtVar.c = i - 1;
        ewdtVar.b |= 16384;
        ((dfyu) this.g.get()).c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00f6  */
    @Override // defpackage.dfmx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(dfmy dfmyVar) {
        ewnf ewnfVar;
        long jLongValue;
        if (dfmyVar.a().equals("ReregisteringState")) {
            this.c.e(ewnd.SIP_REGISTRATION_EVENT_TYPE_REREGISTERING, this.b);
        } else if (dfmyVar.a().equals("DeregisteringState")) {
            this.c.e(ewnd.SIP_REGISTRATION_EVENT_TYPE_UNREGISTERING, this.b);
        } else if (dfmyVar.a().equals("DeregisteredState")) {
            this.c.e(ewnd.SIP_REGISTRATION_EVENT_TYPE_UNREGISTERED, this.b);
        }
        switch (dfmyVar.a()) {
            case "StoppedState":
                ewnfVar = ewnf.SIP_REGISTRATION_STOPPED_STATE;
                break;
            case "ReadyState":
                ewnfVar = ewnf.SIP_REGISTRATION_READY_STATE;
                break;
            case "WaitForNetworkState":
                ewnfVar = ewnf.SIP_REGISTRATION_WAIT_FOR_NETWORK_STATE;
                break;
            case "ConnectingState":
                ewnfVar = ewnf.SIP_REGISTRATION_CONNECTING_STATE;
                break;
            case "RegisteringState":
                ewnfVar = ewnf.SIP_REGISTRATION_REGISTERING_STATE;
                break;
            case "RegisteredState":
                ewnfVar = ewnf.SIP_REGISTRATION_REGISTERED_STATE;
                break;
            case "SubscribingState":
                ewnfVar = ewnf.SIP_REGISTRATION_SUBSCRIBING_STATE;
                break;
            case "SubscribedState":
                ewnfVar = ewnf.SIP_REGISTRATION_SUBSCRIBED_STATE;
                break;
            case "ReregisteringState":
                ewnfVar = ewnf.SIP_REGISTRATION_REREGISTERING_STATE;
                break;
            case "ReregisteredState":
                ewnfVar = ewnf.SIP_REGISTRATION_REREGISTERED_STATE;
                break;
            case "DeregisteringState":
                ewnfVar = ewnf.SIP_REGISTRATION_DEREGISTERING_STATE;
                break;
            case "DeregisteredState":
                ewnfVar = ewnf.SIP_REGISTRATION_DEREGISTERED_STATE;
                break;
            case "ReconfigurationRequiredState":
                ewnfVar = ewnf.SIP_REGISTRATION_RECONFIGURATION_REQUIRED_STATE;
                break;
            case "RetryState":
                ewnfVar = ewnf.SIP_REGISTRATION_RETRY_STATE;
                break;
            case "DisabledState":
                ewnfVar = ewnf.SIP_REGISTRATION_DISABLED_STATE;
                break;
            case "SimRemovedState":
                ewnfVar = ewnf.SIP_REGISTRATION_SIM_REMOVED_STATE;
                break;
            default:
                ewnfVar = ewnf.SIP_REGISTRATION_STATE_UNKNOWN;
                break;
        }
        ewnf ewnfVar2 = ewnfVar;
        if (this.h) {
            Long l = dhko.a.a;
            jLongValue = SystemClock.elapsedRealtime();
            Long.valueOf(jLongValue).getClass();
        } else {
            jLongValue = dhkl.a().longValue();
        }
        long j = jLongValue;
        if (ewnf.SIP_REGISTRATION_STATE_UNKNOWN.equals(this.e)) {
            this.c.f(ewnfVar2, Optional.empty());
        } else {
            this.c.g(ewnfVar2, this.e, j - this.f, Optional.of(Integer.valueOf(this.d)), Optional.empty());
        }
        this.e = ewnfVar2;
        this.f = j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dfmx
    public final void e(dfmy dfmyVar, Message message) {
        dhja.c("[%s] processed Message %s", dfmyVar.a(), message);
        int i = message.what;
        if (i == 101 || i == 4) {
            return;
        }
        Object obj = message.obj;
        if (obj instanceof dezf) {
            this.c.i(this.a, o(message.what), (dezf) obj);
            return;
        }
        if (message.what == 2) {
            if (obj instanceof ebqs) {
                deym deymVar = this.c;
                String str = this.a;
                ewnb ewnbVarO = o(message.what);
                int iY = ((ebqs) obj).y();
                ewmy ewmyVar = (ewmy) ewmz.a.createBuilder();
                ewmyVar.copyOnWrite();
                ewmz ewmzVar = (ewmz) ewmyVar.instance;
                ewmzVar.c = ewnbVarO.C;
                ewmzVar.b |= 1;
                ewmyVar.copyOnWrite();
                ewmz ewmzVar2 = (ewmz) ewmyVar.instance;
                ewmzVar2.b = 4 | ewmzVar2.b;
                ewmzVar2.e = iY;
                ewmz ewmzVar3 = (ewmz) ewmyVar.build();
                ewmx ewmxVar = (ewmx) ewng.a.createBuilder();
                ewmxVar.copyOnWrite();
                ewng ewngVar = (ewng) ewmxVar.instance;
                str.getClass();
                ewngVar.b |= 64;
                ewngVar.g = str;
                ewmxVar.copyOnWrite();
                ewng ewngVar2 = (ewng) ewmxVar.instance;
                ewmzVar3.getClass();
                ewngVar2.f = ewmzVar3;
                ewngVar2.b |= 32;
                ewng ewngVar3 = (ewng) ewmxVar.build();
                dhja.o("Logging SIP registration Processed message, message = %s sipResponseCode = %d", ewnbVarO, Integer.valueOf(iY));
                deymVar.n(ewngVar3);
                return;
            }
            return;
        }
        if (message.what != 7) {
            this.c.h(this.a, o(message.what));
            return;
        }
        deym deymVar2 = this.c;
        String str2 = this.a;
        ewnb ewnbVarO2 = o(message.what);
        int i2 = message.arg1;
        ewmy ewmyVar2 = (ewmy) ewmz.a.createBuilder();
        ewmyVar2.copyOnWrite();
        ewmz ewmzVar4 = (ewmz) ewmyVar2.instance;
        ewmzVar4.c = ewnbVarO2.C;
        ewmzVar4.b |= 1;
        ewmyVar2.copyOnWrite();
        ewmz ewmzVar5 = (ewmz) ewmyVar2.instance;
        ewmzVar5.b |= 8;
        ewmzVar5.f = i2;
        ewmz ewmzVar6 = (ewmz) ewmyVar2.build();
        ewmx ewmxVar2 = (ewmx) ewng.a.createBuilder();
        ewmxVar2.copyOnWrite();
        ewng ewngVar4 = (ewng) ewmxVar2.instance;
        str2.getClass();
        ewngVar4.b |= 64;
        ewngVar4.g = str2;
        ewmxVar2.copyOnWrite();
        ewng ewngVar5 = (ewng) ewmxVar2.instance;
        ewmzVar6.getClass();
        ewngVar5.f = ewmzVar6;
        ewngVar5.b |= 32;
        ewng ewngVar6 = (ewng) ewmxVar2.build();
        dhja.o("Logging SIP registration Processed message, message = %s configVersion = %d", ewnbVarO2, Integer.valueOf(i2));
        deymVar2.n(ewngVar6);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dfyw
    public final void h(dfyu dfyuVar) {
        this.g.set(dfyuVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dfyw
    public final void j(String str) {
        this.b = str;
        this.c.e(ewnd.SIP_REGISTRATION_EVENT_TYPE_REGISTERED, str);
        p(2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dfyw
    public final void k(String str) {
        this.b = str;
        this.c.e(ewnd.SIP_REGISTRATION_EVENT_TYPE_REGISTERING, str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dfyw
    public final void l() {
        p(3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dfyw
    public final void m() {
        p(3);
    }

    @Override // defpackage.dfmx
    public final void a() {
    }

    @Override // defpackage.dfmx
    public final void c() {
    }

    @Override // defpackage.dfmx
    public final void d() {
    }

    @Override // defpackage.dfmx
    public final void f() {
    }

    @Override // defpackage.dfmx
    public final /* synthetic */ void g() {
    }

    @Override // defpackage.dfyw
    public final void i() {
    }

    @Override // defpackage.dfyw
    public final void n() {
    }
}
