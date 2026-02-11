package defpackage;

import android.os.Message;
import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dgbx implements dfmx {
    final String a;
    private final deym b;
    private ewnf c = ewnf.SIP_REGISTRATION_STATE_UNKNOWN;
    private long d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dgbx(String str, deym deymVar) {
        this.b = deymVar;
        this.a = "SR-".concat(String.valueOf(str));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static ewnb h(int i) {
        switch (i) {
            case 1:
                return ewnb.REGISTRATION_EVENT_MESSAGE_CONNECTION_CREATED;
            case 2:
                return ewnb.REGISTRATION_EVENT_MESSAGE_CONFIGURED;
            case 3:
                return ewnb.REGISTRATION_EVENT_MESSAGE_START_REGISTRATION;
            case 4:
                return ewnb.REGISTRATION_EVENT_MESSAGE_STOP_REGISTRATION;
            case 5:
                return ewnb.REGISTRATION_EVENT_MESSAGE_ACTIVATE;
            case 6:
                return ewnb.REGISTRATION_EVENT_MESSAGE_DEACTIVATE;
            case 7:
                return ewnb.REGISTRATION_EVENT_MESSAGE_REGISTRATION_FAILED;
            case 8:
                return ewnb.REGISTRATION_EVENT_MESSAGE_CONNECTION_DESTROYED;
            case 9:
                return ewnb.REGISTRATION_EVENT_MESSAGE_PUBLISH_200OK_RESPONSE;
            case 10:
                return ewnb.REGISTRATION_EVENT_MESSAGE_PUBLISH_FAILED_RESPONSE;
            case 11:
            case 12:
            case 13:
            case 14:
            default:
                return ewnb.REGISTRATION_EVENT_MESSAGE_UNKNOWN;
            case 15:
                return ewnb.REGISTRATION_EVENT_MESSAGE_RETRY_TIMEOUT;
            case 16:
                return ewnb.REGISTRATION_EVENT_MESSAGE_REGISTER_TIMEOUT;
            case 17:
                return ewnb.REGISTRATION_EVENT_MESSAGE_PUBLISH_TIMEOUT;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00cf  */
    @Override // defpackage.dfmx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(dfmy dfmyVar) {
        ewnf ewnfVar;
        if (dfmyVar.a().equals("RegisteringState")) {
            this.b.d(ewnd.SIP_REGISTRATION_EVENT_TYPE_REGISTERING);
        } else if (dfmyVar.a().equals("RegisteredState")) {
            this.b.d(ewnd.SIP_REGISTRATION_EVENT_TYPE_REGISTERED);
        } else if (dfmyVar.a().equals("DeregisteringState")) {
            this.b.d(ewnd.SIP_REGISTRATION_EVENT_TYPE_UNREGISTERING);
        } else if (dfmyVar.a().equals("InactiveState") || dfmyVar.a().equals("TerminatedState")) {
            this.b.d(ewnd.SIP_REGISTRATION_EVENT_TYPE_UNREGISTERED);
        }
        switch (dfmyVar.a()) {
            case "InitialState":
                ewnfVar = ewnf.SIP_REGISTRATION_STOPPED_STATE;
                break;
            case "ConnectingState":
                ewnfVar = ewnf.SIP_REGISTRATION_CONNECTING_STATE;
                break;
            case "RegisteringState":
                ewnfVar = ewnf.SIP_REGISTRATION_REGISTERING_STATE;
                break;
            case "ReceiveConfigurationState":
                ewnfVar = ewnf.SIP_REGISTRATION_RECEIVE_CONFIGURATION_STATE;
                break;
            case "ReceiveFeatureTagsState":
                ewnfVar = ewnf.SIP_REGISTRATION_RECEIVE_FEATURE_TAGS_STATE;
                break;
            case "RegisteredState":
                ewnfVar = ewnf.SIP_REGISTRATION_REGISTERED_STATE;
                break;
            case "DeregisteringState":
                ewnfVar = ewnf.SIP_REGISTRATION_DEREGISTERING_STATE;
                break;
            case "InactiveState":
                ewnfVar = ewnf.SIP_REGISTRATION_INACTIVE_STATE;
                break;
            case "TerminatedState":
                ewnfVar = ewnf.SIP_REGISTRATION_TERMINATED_STATE;
                break;
            case "RetryState":
                ewnfVar = ewnf.SIP_REGISTRATION_RETRY_STATE;
                break;
            case "PublishedState":
                ewnfVar = ewnf.SIP_REGISTRATION_PUBLISHED_STATE;
                break;
            default:
                ewnfVar = ewnf.SIP_REGISTRATION_STATE_UNKNOWN;
                break;
        }
        ewnf ewnfVar2 = ewnfVar;
        long jLongValue = dhkl.a().longValue();
        if (ewnf.SIP_REGISTRATION_STATE_UNKNOWN.equals(this.c)) {
            this.b.f(ewnfVar2, Optional.of(this.a));
        } else {
            long j = jLongValue - this.d;
            this.b.g(ewnfVar2, this.c, j, Optional.empty(), Optional.of(this.a));
        }
        this.c = ewnfVar2;
        this.d = jLongValue;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dfmx
    public final void e(dfmy dfmyVar, Message message) {
        dhja.c("[%s] processed Message %s", dfmyVar.a(), message);
        if (message.what == 101) {
            return;
        }
        Object obj = message.obj;
        if (obj instanceof dezf) {
            this.b.i(this.a, h(message.what), (dezf) obj);
        } else {
            this.b.h(this.a, h(message.what));
        }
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
}
