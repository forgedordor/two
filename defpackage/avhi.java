package defpackage;

import j$.time.Duration;
import j$.time.Instant;
import j$.util.function.Consumer$CC;
import java.util.function.Consumer;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class avhi extends fcyz implements fdat {
    int a;
    final /* synthetic */ avhj b;
    final /* synthetic */ cayy c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public avhi(avhj avhjVar, cayy cayyVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = avhjVar;
        this.c = cayyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((avhi) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x007c, code lost:
    
        if (r7.a(r6) == r0) goto L27;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Exception {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        try {
            try {
                if (i == 0) {
                    fctl.b(obj);
                    cmfo cmfoVar = this.b.b;
                    final fdap fdapVar = new fdap() { // from class: avhf
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj2) {
                            avde avdeVar = (avde) obj2;
                            avda avdaVar = (avda) avdeVar.toBuilder();
                            avdd avddVar = avdeVar.d;
                            if (avddVar == null) {
                                avddVar = avdd.a;
                            }
                            avdb avdbVar = (avdb) avddVar.toBuilder();
                            avdbVar.copyOnWrite();
                            ((avdd) avdbVar.instance).c = avdc.a(5);
                            avdaVar.copyOnWrite();
                            avde avdeVar2 = (avde) avdaVar.instance;
                            avdd avddVar2 = (avdd) avdbVar.build();
                            avddVar2.getClass();
                            avdeVar2.d = avddVar2;
                            avdeVar2.b |= 1;
                            return (avde) avdaVar.build();
                        }
                    };
                    eiju eijuVarJ = cmfoVar.j(new ejvr() { // from class: avhg
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.ejvr
                        public final Object apply(Object obj2) {
                            return fdapVar.invoke(obj2);
                        }
                    });
                    this.a = 1;
                    obj = fdxs.c(eijuVarJ, this);
                    if (obj == fcylVar) {
                    }
                    return fcylVar;
                }
                if (i != 1) {
                    fctl.b(obj);
                    avhj avhjVar = this.b;
                    ((dzuc) avhjVar.e.b()).g(avbv.g, null, null, dzua.SUCCESS);
                    if (!((Boolean) avhjVar.h.b()).booleanValue()) {
                        ((awlc) avhjVar.g.b()).d(new Consumer() { // from class: avhh
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Consumer
                            /* renamed from: accept */
                            public final void z(Object obj2) {
                                ((avhc) obj2).a();
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                return Consumer$CC.$default$andThen(this, consumer);
                            }
                        });
                    }
                    return cbcw.i();
                }
                fctl.b(obj);
                avdd avddVar = ((avde) obj).d;
                if (avddVar == null) {
                    avddVar = avdd.a;
                }
                evvp evvpVar = avddVar.d;
                if (evvpVar == null) {
                    evvpVar = evvp.a;
                }
                Instant instantOfEpochMilli = Instant.ofEpochMilli(evxc.a(evvpVar));
                avhj avhjVar2 = this.b;
                Duration durationBetween = Duration.between(instantOfEpochMilli, avhjVar2.d.f());
                eksp ekspVar = avhj.a;
                ((eksl) ekspVar.h()).t("Completed contacts import in %s", durationBetween);
                ((eksl) ekspVar.e()).q("Observing contacts changes and forcing sync");
                avjf avjfVar = avhjVar2.c;
                avjfVar.b();
                this.a = 2;
            } catch (Exception e) {
                cczi ccziVar = avbs.j;
                if (((Boolean) ccziVar.e()).booleanValue() && (!((Boolean) ccziVar.e()).booleanValue() || !avcb.a(e))) {
                    throw e;
                }
                ((eksl) ((eksl) avhj.a.j()).g(e)).q("Caught exception while force syncing contacts. Marking WorkQueueResult as failedRetry.");
                if (!this.c.c()) {
                    this.b.k();
                }
                Object objB = this.b.f.b();
                objB.getClass();
                avbu.a((ains) objB, 4);
                return cbcw.m();
            }
        } catch (Exception e2) {
            avhj avhjVar3 = this.b;
            avhjVar3.k();
            Object objB2 = avhjVar3.f.b();
            objB2.getClass();
            avbu.a((ains) objB2, 4);
            throw e2;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new avhi(this.b, this.c, fcxyVar);
    }
}
