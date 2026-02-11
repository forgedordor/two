package defpackage;

import androidx.car.app.model.Alert;
import com.google.android.gms.auth.UserRecoverableAuthException;
import com.google.common.util.concurrent.ListenableFuture;
import defpackage.cafv;
import j$.util.Optional;
import java.util.concurrent.Callable;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class caem extends cayv {
    public static final cqce a = cqce.g("BugleCms", "CmsOptOutWorkHandler");
    static final ejvr b = new cafw();
    public final aukz c;
    public final cogw d;
    public final ains e;
    private final cafd f;
    private final aurx g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public caem(cafd cafdVar, aurx aurxVar, aukz aukzVar, cogw cogwVar, ains ainsVar) {
        this.f = cafdVar;
        this.g = aurxVar;
        this.c = aukzVar;
        this.d = cogwVar;
        this.e = ainsVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String k(caei caeiVar) {
        if (cpyl.a() || ((Boolean) ((cczi) cpyl.Y.get()).e()).booleanValue()) {
            caee caeeVarB = caee.b(caeiVar.h);
            if (caeeVarB == null) {
                caeeVarB = caee.UNSPECIFIED_FLOW;
            }
            if (caeeVarB == caee.BNR_OPT_OUT) {
                return "Backup and Restore";
            }
        }
        if (!cpyl.a()) {
            return "Multi Device";
        }
        caee caeeVarB2 = caee.b(caeiVar.h);
        if (caeeVarB2 == null) {
            caeeVarB2 = caee.UNSPECIFIED_FLOW;
        }
        return caeeVarB2 == caee.BNR_AND_MD_OPT_OUT ? "Backup and Restore with Multi Device" : "Multi Device";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cayv, defpackage.cazg
    public final caya a() {
        caxz caxzVarL = caya.l();
        caxzVarL.c(Alert.DURATION_SHOW_INDEFINITELY);
        caxzVarL.b(caze.WAKELOCK);
        caxzVarL.f(pza.a);
        caxzVarL.e(true);
        return caxzVarL.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazg
    public final eieu b() {
        return eiiy.k("CmsOptOutWorkHandler");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cazg
    public final evuo d() {
        return caei.b.getParserForType();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a8  */
    @Override // defpackage.cayv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final /* bridge */ /* synthetic */ eiju j(cayy cayyVar, evuh evuhVar) {
        ekrz ekrzVar;
        eiju eijuVarH;
        final caei caeiVar = (caei) evuhVar;
        caeg caegVarB = caeg.b(caeiVar.e);
        if (caegVarB == null) {
            caegVarB = caeg.UNSPECIFIED_STEP;
        }
        final caeg caegVar = caegVarB;
        caee caeeVarB = caee.b(caeiVar.h);
        if (caeeVarB == null) {
            caeeVarB = caee.UNSPECIFIED_FLOW;
        }
        int i = caeiVar.d;
        final int i2 = ((caxm) cayyVar.a()).c;
        if (i2 > ((Integer) cafv.c.e()).intValue()) {
            ((eksl) ((eksl) cafv.b.j()).h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/pwq/optout/OptOutStepDelegatorImpl", "processOptOutWork", 145, "OptOutStepDelegatorImpl.java")).t("%s reached max retry", caegVar.name());
            eijuVarH = eijx.d(new cpze(37, cpyz.NO_RETRY));
        } else {
            eksl ekslVar = (eksl) cafv.b.h();
            if (cpyl.a() || ((Boolean) ((cczi) cpyl.Y.get()).e()).booleanValue()) {
                caee caeeVarB2 = caee.b(caeiVar.h);
                if (caeeVarB2 == null) {
                    caeeVarB2 = caee.UNSPECIFIED_FLOW;
                }
                if (caeeVarB2 == caee.BNR_OPT_OUT) {
                    ekrzVar = bzmz.C;
                } else if (cpyl.a()) {
                    caee caeeVarB3 = caee.b(caeiVar.h);
                    if (caeeVarB3 == null) {
                        caeeVarB3 = caee.UNSPECIFIED_FLOW;
                    }
                    if (caeeVarB3 == caee.BNR_AND_MD_OPT_OUT) {
                        ekrzVar = bzmz.D;
                    }
                } else {
                    ekrzVar = bzmz.B;
                }
                cafd cafdVar = this.f;
                ekslVar.X(ekrzVar, caegVar.name());
                ((eksl) ekslVar.h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/pwq/optout/OptOutStepDelegatorImpl", "processOptOutWork", 154, "OptOutStepDelegatorImpl.java")).q("Running opt-out step");
                final cafv cafvVar = (cafv) cafdVar;
                eiju eijuVarB = cafvVar.d.b(i);
                ejvr ejvrVar = new ejvr() { // from class: cafs
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejvr
                    public final Object apply(Object obj) {
                        return (cafv.a) ehlh.a(cafvVar.e, cafv.a.class, (efwo) obj);
                    }
                };
                eosc eoscVar = cafvVar.g;
                final eiju eijuVarH2 = eijuVarB.h(ejvrVar, eoscVar);
                if (caeeVarB.equals(caee.BNR_OPT_OUT) || caeeVarB.equals(caee.BNR_AND_MD_OPT_OUT)) {
                    Callable callable = new Callable() { // from class: cafi
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            eksp ekspVar = cafv.b;
                            caeg caegVarB2 = caeg.b(caeiVar.e);
                            if (caegVarB2 == null) {
                                caegVarB2 = caeg.UNSPECIFIED_STEP;
                            }
                            cpyb cpybVar = (cpyb) cafd.a.get(caegVarB2);
                            if (cpybVar != null) {
                                return cpybVar;
                            }
                            throw new cpze(38, cpyz.NO_RETRY);
                        }
                    };
                    eosc eoscVar2 = cafvVar.h;
                    eiju eijuVarI = eijx.g(callable, eoscVar2).i(new eooz() { // from class: cafj
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.eooz
                        public final ListenableFuture a(Object obj) {
                            int iOrdinal = ((cpyb) obj).ordinal();
                            cafv cafvVar2 = cafvVar;
                            return iOrdinal != 1 ? iOrdinal != 2 ? eijx.d(new cpze(39, cpyz.NO_RETRY)) : cafvVar2.f.f().h(new ejvr() { // from class: cafl
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.ejvr
                                public final Object apply(Object obj2) {
                                    auml aumlVar = (auml) obj2;
                                    eksp ekspVar = cafv.b;
                                    if (aumlVar == auml.DISABLING) {
                                        return null;
                                    }
                                    eksl ekslVar2 = (eksl) cafv.b.j();
                                    ekslVar2.X(bzmz.A, aumlVar.name());
                                    ((eksl) ekslVar2.h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/pwq/optout/OptOutStepDelegatorImpl", "validateCurrentStep", 226, "OptOutStepDelegatorImpl.java")).q("Stop Opt-out process since FeatureEnableStatus is not correct");
                                    throw new cpze(35, cpyz.NO_RETRY);
                                }
                            }, eoqg.a) : cafvVar2.f.r().h(new ejvr() { // from class: cafk
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.ejvr
                                public final Object apply(Object obj2) {
                                    auml aumlVar = (auml) obj2;
                                    eksp ekspVar = cafv.b;
                                    if (aumlVar == auml.DISABLING) {
                                        return null;
                                    }
                                    eksl ekslVar2 = (eksl) cafv.b.j();
                                    ekslVar2.X(bzmz.z, aumlVar.name());
                                    ((eksl) ekslVar2.h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/pwq/optout/OptOutStepDelegatorImpl", "validateCurrentStep", 208, "OptOutStepDelegatorImpl.java")).q("Stop Opt-out process since FeatureEnableStatus is not correct");
                                    throw new cpze(35, cpyz.NO_RETRY);
                                }
                            }, eoqg.a);
                        }
                    }, eoscVar2);
                    eooz eoozVar = new eooz() { // from class: caft
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.eooz
                        public final ListenableFuture a(Object obj) {
                            return cafvVar.a(caegVar, i2, caeiVar, eijuVarH2);
                        }
                    };
                    eoqg eoqgVar = eoqg.a;
                    eijuVarH = eijuVarI.i(eoozVar, eoqgVar).h(new ejvr() { // from class: cafu
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.ejvr
                        public final Object apply(Object obj) {
                            return caej.c((caei) obj);
                        }
                    }, eoqgVar);
                } else {
                    eijuVarH = cafvVar.f.r().h(new ejvr() { // from class: cafh
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.ejvr
                        public final Object apply(Object obj) {
                            auml aumlVar = (auml) obj;
                            eksp ekspVar = cafv.b;
                            if (aumlVar == auml.DISABLING) {
                                return null;
                            }
                            eksl ekslVar2 = (eksl) cafv.b.h();
                            ekslVar2.X(bzmz.z, aumlVar.name());
                            ((eksl) ekslVar2.h("com/google/android/apps/messaging/shared/datamodel/worker/cloudstore/pwq/optout/OptOutStepDelegatorImpl", "checkFeatureEnabledStatus", 254, "OptOutStepDelegatorImpl.java")).q("Stop Opt-out process since FeatureEnableStatus is not correct");
                            throw new cpze(35, cpyz.NO_RETRY);
                        }
                    }, eoscVar).i(new eooz() { // from class: caff
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.eooz
                        public final ListenableFuture a(Object obj) {
                            return cafvVar.a(caegVar, i2, caeiVar, eijuVarH2);
                        }
                    }, eoscVar).h(new ejvr() { // from class: cafg
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.ejvr
                        public final Object apply(Object obj) {
                            eksp ekspVar = cafv.b;
                            return caej.c((caei) obj);
                        }
                    }, eoscVar);
                }
            }
        }
        ejvr ejvrVar2 = new ejvr() { // from class: caek
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                caem caemVar = this.a;
                caei caeiVar2 = caeiVar;
                Optional optional = (Optional) obj;
                caemVar.m(caeiVar2, 2);
                if (optional.isEmpty()) {
                    cqbd cqbdVarC = caem.a.c();
                    cqbdVarC.A("Feature", caem.k(caeiVar2));
                    cqbdVarC.I("opt out process succeeded");
                    cqbdVarC.r();
                    caemVar.c.x(3);
                    return cbcw.i();
                }
                caec caecVar = (caec) ((caei) optional.get()).toBuilder();
                evvp evvpVarC = evxc.c(caemVar.d.f().toEpochMilli());
                caecVar.copyOnWrite();
                caei caeiVar3 = (caei) caecVar.instance;
                evvpVarC.getClass();
                caeiVar3.i = evvpVarC;
                caeiVar3.c |= 16;
                caei caeiVar4 = (caei) caecVar.build();
                cbcv cbcvVarH = cbcw.h();
                caxr caxrVar = new caxr();
                caxrVar.b = caej.d((caei) optional.get());
                ((caxp) cbcvVarH).a = ekgb.r(cbcu.g("cms_multi_device_opt_out", caeiVar4, caxrVar.a()));
                cbcvVarH.b(true);
                cbcvVarH.c(false);
                return cbcvVarH.a();
            }
        };
        eoqg eoqgVar2 = eoqg.a;
        return eijuVarH.h(ejvrVar2, eoqgVar2).e(Throwable.class, new ejvr() { // from class: cael
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                Throwable th = (Throwable) obj;
                boolean z = th instanceof cpze;
                caem caemVar = this.a;
                caei caeiVar2 = caeiVar;
                String strK = caem.k(caeiVar2);
                if (!z) {
                    if ((!cpyl.a() && !((Boolean) ((cczi) cpyl.Y.get()).e()).booleanValue()) || !(th instanceof fbtf) || !(th.getCause() instanceof UserRecoverableAuthException)) {
                        cqbd cqbdVarE = caem.a.e();
                        caeg caegVarB2 = caeg.b(caeiVar2.e);
                        if (caegVarB2 == null) {
                            caegVarB2 = caeg.UNSPECIFIED_STEP;
                        }
                        cqbdVarE.A("Step", caegVarB2.name());
                        cqbdVarE.A("Exception", th.getMessage());
                        cqbdVarE.I("Opt-out failed, will retry");
                        cqbdVarE.s(th);
                        return cbcw.m();
                    }
                    cqbd cqbdVarE2 = caem.a.e();
                    caeg caegVarB3 = caeg.b(caeiVar2.e);
                    if (caegVarB3 == null) {
                        caegVarB3 = caeg.UNSPECIFIED_STEP;
                    }
                    cqbdVarE2.A("Step", caegVarB3.name());
                    cqbdVarE2.A("Feature", strK);
                    cqbdVarE2.A("Exception", th.getMessage());
                    cqbdVarE2.I("Opt-out failed due to UserRecoverableAuthException, terminate opt-out flow");
                    cqbdVarE2.s(th);
                    caemVar.l(caeiVar2);
                    caemVar.m(caeiVar2, 3);
                    caemVar.e.c("Bugle.Cms.OptOut.Failure.UserRecoverableAuthException.Counts");
                    return cbcw.k();
                }
                cqbd cqbdVarE3 = caem.a.e();
                caeg caegVarB4 = caeg.b(caeiVar2.e);
                if (caegVarB4 == null) {
                    caegVarB4 = caeg.UNSPECIFIED_STEP;
                }
                cqbdVarE3.A("Step", caegVarB4.name());
                cqbdVarE3.A("Feature", strK);
                cqbdVarE3.A("Exception", th.getMessage());
                cqbdVarE3.I("Opt-out failed due to fatal error, terminate opt-out flow");
                cqbdVarE3.s(th);
                caemVar.l(caeiVar2);
                aukz aukzVar = caemVar.c;
                apof apofVar = aukzVar.h;
                if (!apofVar.a() || !aukz.u(th)) {
                    emco emcoVar = (emco) emcp.a.createBuilder();
                    emcoVar.copyOnWrite();
                    emcp emcpVar = (emcp) emcoVar.instance;
                    emcpVar.c = 3;
                    emcpVar.b |= 1;
                    emcn emcnVarA = auls.a(th);
                    emcoVar.copyOnWrite();
                    emcp emcpVar2 = (emcp) emcoVar.instance;
                    emcpVar2.e = emcnVarA.bs;
                    emcpVar2.b |= 4;
                    emcoVar.copyOnWrite();
                    emcp emcpVar3 = (emcp) emcoVar.instance;
                    emcpVar3.d = 2;
                    emcpVar3.b = 2 | emcpVar3.b;
                    emcp emcpVar4 = (emcp) emcoVar.build();
                    emce emceVar = (emce) emek.a.createBuilder();
                    emceVar.copyOnWrite();
                    emek emekVar = (emek) emceVar.instance;
                    emcpVar4.getClass();
                    emekVar.f = emcpVar4;
                    emekVar.b |= 8;
                    aukzVar.r((emek) emceVar.build());
                    if (apofVar.a()) {
                        aukz.d(th);
                    }
                }
                caemVar.m(caeiVar2, 3);
                return cbcw.k();
            }
        }, eoqgVar2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void l(caei caeiVar) {
        if (!cpyl.a() && !((Boolean) ((cczi) cpyl.Y.get()).e()).booleanValue()) {
            this.g.ad(auml.DISABLE_FAILED);
            return;
        }
        caee caeeVarB = caee.b(caeiVar.h);
        if (caeeVarB == null) {
            caeeVarB = caee.UNSPECIFIED_FLOW;
        }
        int iOrdinal = caeeVarB.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                this.g.Q(auml.DISABLE_FAILED);
                return;
            }
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    return;
                }
                aurx aurxVar = this.g;
                auml aumlVar = auml.DISABLE_FAILED;
                aurxVar.Q(aumlVar);
                aurxVar.ad(aumlVar);
                return;
            }
        }
        this.g.ad(auml.DISABLE_FAILED);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void m(caei caeiVar, int i) {
        if ((caeiVar.c & 16) != 0) {
            aukz aukzVar = this.c;
            ejvr ejvrVar = b;
            caeg caegVarB = caeg.b(caeiVar.e);
            if (caegVarB == null) {
                caegVarB = caeg.UNSPECIFIED_STEP;
            }
            Object objApply = ejvrVar.apply(caegVarB);
            evvp evvpVar = caeiVar.i;
            if (evvpVar == null) {
                evvpVar = evvp.a;
            }
            aukzVar.v((emdn) objApply, evvpVar, evxc.c(this.d.f().toEpochMilli()), i);
        }
    }
}
