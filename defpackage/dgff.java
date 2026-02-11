package defpackage;

import android.net.NetworkRequest;
import android.os.Message;
import j$.util.Collection;
import j$.util.function.Consumer$CC;
import j$.util.stream.Stream;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Consumer;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dgff extends dgdq {
    final /* synthetic */ dgfg b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dgff(dgfg dgfgVar) {
        super(dgfgVar);
        this.b = dgfgVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dfna, defpackage.dfmy
    public final String a() {
        return "WaitForNetworkState";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0051, code lost:
    
        if (r0.T.a(r0.o) != null) goto L17;
     */
    @Override // defpackage.dgdq, defpackage.dfna, defpackage.dfmy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b() {
        super.b();
        dgfg dgfgVar = this.b;
        dgfgVar.w = null;
        dgfgVar.O();
        dgfgVar.N(dezf.UNKNOWN);
        if (((Boolean) dgfg.f.a()).booleanValue() && !dgfgVar.n.equals((String) dgfgVar.N.a.d.d())) {
            dgfg dgfgVar2 = this.b;
            dhja.r(dgfgVar2.m, "Stale StateMachine. Stopping it.", new Object[0]);
            dgfgVar2.n();
            return;
        }
        if (dfpk.o()) {
        }
        dgfg dgfgVar3 = this.b;
        if (!dgfgVar3.l) {
            this.b.F(new Runnable() { // from class: dgfd
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.g();
                }
            });
            return;
        }
        new NetworkRequest.Builder().addCapability(12).build();
        AtomicReference atomicReference = dgfgVar3.A;
        ScheduledExecutorService scheduledExecutorService = dgfgVar3.R;
        dgfe dgfeVar = new dgfe(this);
        dhkr dhkrVar = dgfgVar3.r;
        dhip dhipVar = dgfgVar3.m;
        atomicReference.set(new dgco(scheduledExecutorService, dgfeVar, dhkrVar, dhipVar));
        try {
            dhja.l(dhipVar, "Register NetworkCallback for Default Network", new Object[0]);
            dgco dgcoVar = (dgco) atomicReference.get();
            if (dgcoVar != null) {
                dhkrVar.g(dgcoVar);
                return;
            }
            return;
        } catch (dhkf | RuntimeException e) {
            dhja.i(e, "Failed to register NetworkCallback.", new Object[0]);
            if (((Boolean) dgfg.k.a()).booleanValue()) {
                this.b.A.set(null);
            }
            this.b.F(new Runnable() { // from class: dgfc
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.lang.Runnable
                public final void run() {
                    dgfg dgfgVar4 = this.a.b;
                    dgfgVar4.w(dgfgVar4.ak);
                }
            });
            return;
        }
        dgfg dgfgVar4 = this.b;
        dhja.r(dgfgVar4.m, "SIM is not found for subId=%d", Integer.valueOf(dgfgVar4.o));
        dgfgVar4.q(17);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dgdq, defpackage.dfna, defpackage.dfmy
    public final boolean e(Message message) {
        int i = message.what;
        if (i == 4) {
            g();
            return true;
        }
        if (i == 8) {
            dgfg dgfgVar = this.b;
            dgfgVar.N(message.obj);
            dgfgVar.w(dgfgVar.W);
            return true;
        }
        if (i == 17) {
            dgfg dgfgVar2 = this.b;
            dgfgVar2.N(dezf.SIM_REMOVED);
            dgfgVar2.w(dgfgVar2.aj);
            return true;
        }
        switch (i) {
            case 20:
                dfzs dfzsVar = (dfzs) message.obj;
                dgfg dgfgVar3 = this.b;
                dgfgVar3.B = dfzsVar;
                dgfgVar3.w(dgfgVar3.Z);
                return true;
            case 21:
                dgfg dgfgVar4 = this.b;
                dhja.r(dgfgVar4.m, "Network is lost.", new Object[0]);
                dgfgVar4.O();
                dgfgVar4.w(dgfgVar4.ak);
                return true;
            case 22:
                dgfg dgfgVar5 = this.b;
                dhja.r(dgfgVar5.m, "Network is not available.", new Object[0]);
                dgfgVar5.A.set(null);
                dgfgVar5.w(dgfgVar5.ak);
                return true;
            default:
                return super.e(message);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void g() {
        final dgfg dgfgVar = this.b;
        if (dgfgVar.l) {
            dhja.r(dgfgVar.m, "Do not use ImsNetworkInterface.", new Object[0]);
            return;
        }
        dhip dhipVar = dgfgVar.m;
        dhja.d(dhipVar, "Selecting Network Interface.", new Object[0]);
        dfzr dfzrVar = dgfgVar.q;
        dfzrVar.c();
        final dfyu dfyuVarA = dfzrVar.a();
        if (dfyuVarA == null) {
            dhja.d(dhipVar, "ImsNetworkInterface is not available.", new Object[0]);
            return;
        }
        dhja.d(dhipVar, "Registering over %s (%s)", dfyuVarA.g(), dfyuVarA);
        dgfgVar.w = dfyuVarA;
        dhja.d(dhipVar, "Notify ImsNetworkInterface selected. selected=%s", dfyuVarA);
        dgfgVar.R.execute(new Runnable() { // from class: dgdc
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                Stream stream = Collection.EL.stream(dgfgVar.P);
                final dfyu dfyuVar = dfyuVarA;
                stream.forEach(new Consumer() { // from class: dgdg
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Consumer
                    public final void accept(Object obj) {
                        dfny dfnyVar = dgfg.d;
                        ((dfyw) obj).h(dfyuVar);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                        return Consumer$CC.$default$andThen(this, consumer);
                    }
                });
            }
        });
        dgfgVar.w(dgfgVar.Z);
    }
}
