package defpackage;

import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class aoiw implements anpj {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/api/messaging/selfidentity/rcs/SubscriptionRcsAvailabilitySupplier");
    public static final eksp b = eksp.c("BugleSelfIdentity");
    public final eosc c;
    public final int d;
    public final dggv e;
    public final fcsu f;
    public final fcsu g;
    private final cqtq h;
    private final AtomicReference i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aoiw(cqtp cqtpVar, eosc eoscVar, fcsu fcsuVar, fcsu fcsuVar2, crof crofVar) {
        final AtomicReference atomicReference = new AtomicReference(enwr.DISABLED_NOT_DEFAULT_SMS_APP);
        this.i = atomicReference;
        final cqtq cqtqVarA = cqtpVar.a(new aoiv(this));
        this.h = cqtqVarA;
        this.c = eoscVar;
        this.f = fcsuVar;
        final int iA = crofVar.a();
        this.d = iA;
        this.g = fcsuVar2;
        this.e = new dggv() { // from class: aoir
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.dggv
            public final void gf(String str, dgid dgidVar) {
                ekrg ekrgVar = aoiw.a;
                AtomicReference atomicReference2 = atomicReference;
                enwr enwrVar = dgidVar.a;
                if (atomicReference2.getAndSet(enwrVar) != enwrVar) {
                    cqtq cqtqVar = cqtqVarA;
                    int i = iA;
                    eksl ekslVar = (eksl) aoiw.b.h();
                    ekslVar.X(cqnc.w, Integer.valueOf(i));
                    ((eksl) ekslVar.h("com/google/android/apps/messaging/shared/api/messaging/selfidentity/rcs/SubscriptionRcsAvailabilitySupplier", "createRcsAvailabilityListener", 156, "SubscriptionRcsAvailabilitySupplier.java")).t("Rcs Availability has been updated to %s.", enwrVar);
                    cqtqVar.c(new Supplier() { // from class: aoit
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Supplier
                        public final Object get() {
                            ekrg ekrgVar2 = aoiw.a;
                            return null;
                        }
                    }, "SubscriptionRcsEnabledSupplier::Notify");
                }
            }
        };
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.anpj
    public final cquc a(final anpi anpiVar) {
        return this.h.a(new cqtk() { // from class: aoiu
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.cqtk
            public final eiju a(Object obj) {
                ekrg ekrgVar = aoiw.a;
                return anpiVar.a();
            }
        }, "SubscriptionRcsEnabledSupplier::register", "SubscriptionRcsEnabledSupplier::callback", "SubscriptionRcsEnabledSupplier::unregister");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.anpj
    public final eiju b() {
        return ((dggw) this.f.b()).d(this.d).h(new ejvr() { // from class: aois
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX WARN: Removed duplicated region for block: B:10:0x0018  */
            @Override // defpackage.ejvr
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object apply(Object obj) {
                aoio aoioVar;
                enwr enwrVar = ((dgid) obj).a;
                int iOrdinal = enwrVar.ordinal();
                if (iOrdinal == 2) {
                    aoioVar = aoio.c;
                } else if (iOrdinal == 7) {
                    aoioVar = aoio.a;
                } else if (iOrdinal != 23) {
                    aoioVar = aoio.b;
                }
                aoiw aoiwVar = this.a;
                eksl ekslVar = (eksl) aoiw.b.h();
                ekslVar.X(cqnc.w, Integer.valueOf(aoiwVar.d));
                ekslVar.X(cqnc.T, enwrVar.toString());
                ((eksl) ekslVar.h("com/google/android/apps/messaging/shared/api/messaging/selfidentity/rcs/SubscriptionRcsAvailabilitySupplier", "convertRcsAvailability", 110, "SubscriptionRcsAvailabilitySupplier.java")).t("Rcs is %s for SelfIdentity.", aoioVar);
                return aoioVar;
            }
        }, this.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.anpj
    public final /* bridge */ /* synthetic */ Object c() {
        throw new UnsupportedOperationException();
    }
}
