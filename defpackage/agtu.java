package defpackage;

import android.util.Log;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import java.util.function.Consumer;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class agtu implements fdpm {
    final /* synthetic */ agua a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public agtu(agua aguaVar) {
        this.a = aguaVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0089  */
    /* JADX WARN: Type inference failed for: r5v8, types: [agrx, java.lang.Object] */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* bridge */ /* synthetic */ Object fO(Object obj, fcxy fcxyVar) {
        Object objA;
        agti agtiVar = (agti) obj;
        final agua aguaVar = this.a;
        fdae fdaeVar = new fdae() { // from class: agtt
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                aguaVar.f.h(agbl.a);
                return fctx.a;
            }
        };
        if (agtiVar != null) {
            if (agtiVar.a) {
                ((agtg) aguaVar.i.b()).b = true;
                auvw.k(aguaVar.a, null, null, new agts(aguaVar, null), 3);
                Log.d("PenpalOnboarding", "PenpalOnboardingHandlerImpl.handleOnboarding - showGaiaPrompt");
                objA = fctx.a;
            } else if (agtiVar.b) {
                final boolean z = agtiVar.e;
                Optional optional = aguaVar.h;
                final fdap fdapVar = new fdap() { // from class: agtm
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj2) {
                        cgsa cgsaVar = (cgsa) obj2;
                        cgsaVar.getClass();
                        String strX = cgsaVar.x();
                        String strW = cgsaVar.w();
                        String strV = cgsaVar.v();
                        final boolean z2 = z;
                        final agua aguaVar2 = aguaVar;
                        aguaVar2.g.c(new djmj(strW, null, null, strX, false, false, new dktq(strV, new fdae() { // from class: agtq
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                if (z2) {
                                    aguaVar2.f.h(agbl.a);
                                }
                                return fctx.a;
                            }
                        }), null, new fdae() { // from class: agtr
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                if (z2) {
                                    aguaVar2.f.h(agbl.a);
                                }
                                return fctx.a;
                            }
                        }, 182), true);
                        return fctx.a;
                    }
                };
                optional.ifPresent(new Consumer() { // from class: agtn
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Consumer
                    /* renamed from: accept */
                    public final void z(Object obj2) {
                        fdapVar.invoke(obj2);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                        return Consumer$CC.$default$andThen(this, consumer);
                    }
                });
                Log.d("PenpalOnboarding", "PenpalOnboardingHandlerImpl.handleOnboarding - showPenpalUnderAgeDialog");
                objA = fctx.a;
            } else if (agtiVar.c) {
                final boolean z2 = agtiVar.e;
                Optional optional2 = aguaVar.h;
                final fdap fdapVar2 = new fdap() { // from class: agtk
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj2) {
                        cgsa cgsaVar = (cgsa) obj2;
                        cgsaVar.getClass();
                        String strO = cgsaVar.o();
                        String strN = cgsaVar.n();
                        final boolean z3 = z2;
                        final agua aguaVar2 = aguaVar;
                        aguaVar2.g.c(new djmj(strO, null, null, null, false, false, new dktq(strN, new fdae() { // from class: agto
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                if (z3) {
                                    aguaVar2.f.h(agbl.a);
                                }
                                return fctx.a;
                            }
                        }), null, new fdae() { // from class: agtp
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                if (z3) {
                                    aguaVar2.f.h(agbl.a);
                                }
                                return fctx.a;
                            }
                        }, 190), true);
                        return fctx.a;
                    }
                };
                optional2.ifPresent(new Consumer() { // from class: agtl
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Consumer
                    /* renamed from: accept */
                    public final void z(Object obj2) {
                        fdapVar2.invoke(obj2);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Consumer andThen(Consumer consumer) {
                        return Consumer$CC.$default$andThen(this, consumer);
                    }
                });
                Log.d("PenpalOnboarding", "PenpalOnboardingHandlerImpl.handleOnboarding - showPenpalDasherDialog");
                objA = fctx.a;
            } else if (agtiVar.d) {
                Log.d("PenpalOnboarding", "PenpalOnboardingHandlerImpl.handleOnboarding - showPenpalTos");
                objA = aguaVar.c.get().a(fdaeVar, new fdae() { // from class: agrw
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        return fctx.a;
                    }
                }, fcxyVar);
                if (objA != fcyl.a) {
                    objA = fctx.a;
                }
            }
        }
        return objA == fcyl.a ? objA : fctx.a;
    }
}
