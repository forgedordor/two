package defpackage;

import android.content.Intent;
import com.android.vcard.VCardConfig;
import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class ywi extends fcyz implements fdat {
    boolean a;
    Object b;
    Object c;
    int d;
    final /* synthetic */ ywm e;
    final /* synthetic */ ajlt f;
    final /* synthetic */ anlb g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ywi(ywm ywmVar, ajlt ajltVar, anlb anlbVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.e = ywmVar;
        this.f = ajltVar;
        this.g = anlbVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ywi) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r3v13, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r4v24, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r4v26, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r4v28, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r6v4, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object objE;
        boolean zBooleanValue;
        fdci fdciVar;
        Object objC;
        fdci fdciVar2;
        Object objC2;
        Object objD;
        fdci fdciVar3;
        String str;
        Object objC3;
        Object objA;
        boolean z;
        String str2;
        final boolean z2;
        final String str3;
        fcyl fcylVar = fcyl.a;
        int i = this.d;
        boolean z3 = true;
        if (i == 0) {
            fctl.b(obj);
            ywm ywmVar = this.e;
            ajlt ajltVar = this.f;
            this.d = 1;
            objE = ywmVar.e(ajltVar, this);
            if (objE == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i != 1) {
                if (i == 2) {
                    zBooleanValue = this.a;
                    fdci fdciVar4 = (fdci) this.c;
                    Object obj2 = this.b;
                    fctl.b(obj);
                    fdciVar = fdciVar4;
                    objC = obj;
                    fdciVar2 = obj2;
                    ekgb ekgbVar = (ekgb) objC;
                    fdciVar.a = ekgbVar == null ? (ResolvedRecipient) fcva.P(ekgbVar) : null;
                    ywm ywmVar2 = this.e;
                    ResolvedRecipient resolvedRecipient = (ResolvedRecipient) fdciVar2.a;
                    this.b = fdciVar2;
                    this.c = null;
                    this.a = zBooleanValue;
                    this.d = 3;
                    objD = ywmVar2.d(resolvedRecipient, this);
                    fdciVar3 = fdciVar2;
                    if (objD == fcylVar) {
                        return fcylVar;
                    }
                    str = (String) objD;
                    fdciVar = fdciVar3;
                    ywm ywmVar3 = this.e;
                    this.b = fdciVar;
                    this.c = str;
                    this.a = zBooleanValue;
                    this.d = 5;
                    objC3 = fdtc.c(ywmVar3.j, this);
                    if (objC3 == fcylVar) {
                    }
                    if (objC3 != null) {
                    }
                    z2 = zBooleanValue;
                    str3 = str;
                    final boolean z4 = z3;
                    final ywm ywmVar4 = this.e;
                    final ajlt ajltVar2 = this.f;
                    final anlb anlbVar = this.g;
                    final fdci fdciVar5 = fdciVar;
                    ywmVar4.d.b(new fdap() { // from class: ywd
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        /* JADX WARN: Removed duplicated region for block: B:20:0x0083  */
                        @Override // defpackage.fdap
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final Object invoke(Object obj3) {
                            final Intent intentAddFlags;
                            ResolvedRecipient resolvedRecipient2;
                            final ahat ahatVar = (ahat) obj3;
                            final ywm ywmVar5 = ywmVar4;
                            boolean zG = ywmVar5.g();
                            boolean z5 = (((cljh) ywmVar5.k.h().c()).c() || ywmVar5.g()) ? false : true;
                            anlb anlbVar2 = anlbVar;
                            final ajlt ajltVar3 = ajltVar2;
                            fdjx fdjxVar = ywmVar5.c;
                            boolean zU = ykm.u(ajltVar3);
                            boolean zW = ykm.w(ajltVar3);
                            final fdlr fdlrVarK = auvw.k(fdjxVar, null, null, new ywh(ywmVar5, ajltVar3, ahatVar, zW, null), 3);
                            if (((aquo) ywmVar5.l.b()).a()) {
                                anla anlaVar = anlbVar2 instanceof anla ? (anla) anlbVar2 : null;
                                if (anlaVar != null && anlaVar.g && (resolvedRecipient2 = (ResolvedRecipient) fdciVar5.a) != null) {
                                    intentAddFlags = ((cpbz) ywmVar5.n.b()).a(resolvedRecipient2.g().j()).addFlags(VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES);
                                }
                            } else {
                                intentAddFlags = null;
                            }
                            final fdae fdaeVar = new fdae() { // from class: ywe
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdae
                                public final Object invoke() {
                                    fdlr fdlrVar = fdlrVarK;
                                    if (fdlrVar != null) {
                                        fdlrVar.t(null);
                                    }
                                    ahatVar.a();
                                    return fctx.a;
                                }
                            };
                            return new zzh(new fdae() { // from class: ywf
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdae
                                public final Object invoke() {
                                    fdlr fdlrVar = fdlrVarK;
                                    if (fdlrVar != null) {
                                        fdlrVar.t(null);
                                    }
                                    return fctx.a;
                                }
                            }, z5 ? new fdae() { // from class: yvu
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdae
                                public final Object invoke() {
                                    ywmVar5.h.h(new aggr());
                                    fdaeVar.invoke();
                                    return fctx.a;
                                }
                            } : null, (ykm.f(anlbVar2) && z4) ? new fdae() { // from class: yvt
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdae
                                public final Object invoke() {
                                    ywmVar5.f(ajltVar3);
                                    fdaeVar.invoke();
                                    return fctx.a;
                                }
                            } : null, (!(((Boolean) ywmVar5.i.b()).booleanValue() && ykm.p(ajltVar3)) && ykm.e(anlbVar2)) ? new fdae() { // from class: yvw
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdae
                                public final Object invoke() {
                                    ywm ywmVar6 = ywmVar5;
                                    auvw.k(ywmVar6.c, ywmVar6.f, null, new ywk(ywmVar6, ajltVar3, null), 2);
                                    fdaeVar.invoke();
                                    return fctx.a;
                                }
                            } : null, ykm.d(anlbVar2) ? new fdae() { // from class: yvv
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdae
                                public final Object invoke() {
                                    ywm ywmVar6 = ywmVar5;
                                    auvw.k(ywmVar6.c, ywmVar6.f, null, new ywj(ywmVar6, ajltVar3, null), 2);
                                    fdaeVar.invoke();
                                    return fctx.a;
                                }
                            } : null, intentAddFlags != null ? new fdae() { // from class: yvx
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdae
                                public final Object invoke() {
                                    ywm ywmVar6 = ywmVar5;
                                    auvw.k(ywmVar6.c, ywmVar6.f, null, new ywc(ywmVar6, intentAddFlags, null), 2);
                                    fdaeVar.invoke();
                                    return fctx.a;
                                }
                            } : null, ykm.s(ajltVar3), ajltVar3.w(), zU, zW, str3, z2, zG);
                        }
                    });
                    return fctx.a;
                }
                if (i == 3) {
                    zBooleanValue = this.a;
                    Object obj3 = this.b;
                    fctl.b(obj);
                    fdciVar3 = obj3;
                    objD = obj;
                    str = (String) objD;
                    fdciVar = fdciVar3;
                    ywm ywmVar32 = this.e;
                    this.b = fdciVar;
                    this.c = str;
                    this.a = zBooleanValue;
                    this.d = 5;
                    objC3 = fdtc.c(ywmVar32.j, this);
                    if (objC3 == fcylVar) {
                    }
                    if (objC3 != null) {
                    }
                    z2 = zBooleanValue;
                    str3 = str;
                    final boolean z42 = z3;
                    final ywm ywmVar42 = this.e;
                    final ajlt ajltVar22 = this.f;
                    final anlb anlbVar2 = this.g;
                    final fdci fdciVar52 = fdciVar;
                    ywmVar42.d.b(new fdap() { // from class: ywd
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        /* JADX WARN: Removed duplicated region for block: B:20:0x0083  */
                        @Override // defpackage.fdap
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final Object invoke(Object obj32) {
                            final Intent intentAddFlags;
                            ResolvedRecipient resolvedRecipient2;
                            final ahat ahatVar = (ahat) obj32;
                            final ywm ywmVar5 = ywmVar42;
                            boolean zG = ywmVar5.g();
                            boolean z5 = (((cljh) ywmVar5.k.h().c()).c() || ywmVar5.g()) ? false : true;
                            anlb anlbVar22 = anlbVar2;
                            final ajlt ajltVar3 = ajltVar22;
                            fdjx fdjxVar = ywmVar5.c;
                            boolean zU = ykm.u(ajltVar3);
                            boolean zW = ykm.w(ajltVar3);
                            final fdlr fdlrVarK = auvw.k(fdjxVar, null, null, new ywh(ywmVar5, ajltVar3, ahatVar, zW, null), 3);
                            if (((aquo) ywmVar5.l.b()).a()) {
                                anla anlaVar = anlbVar22 instanceof anla ? (anla) anlbVar22 : null;
                                if (anlaVar != null && anlaVar.g && (resolvedRecipient2 = (ResolvedRecipient) fdciVar52.a) != null) {
                                    intentAddFlags = ((cpbz) ywmVar5.n.b()).a(resolvedRecipient2.g().j()).addFlags(VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES);
                                }
                            } else {
                                intentAddFlags = null;
                            }
                            final fdae fdaeVar = new fdae() { // from class: ywe
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdae
                                public final Object invoke() {
                                    fdlr fdlrVar = fdlrVarK;
                                    if (fdlrVar != null) {
                                        fdlrVar.t(null);
                                    }
                                    ahatVar.a();
                                    return fctx.a;
                                }
                            };
                            return new zzh(new fdae() { // from class: ywf
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdae
                                public final Object invoke() {
                                    fdlr fdlrVar = fdlrVarK;
                                    if (fdlrVar != null) {
                                        fdlrVar.t(null);
                                    }
                                    return fctx.a;
                                }
                            }, z5 ? new fdae() { // from class: yvu
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdae
                                public final Object invoke() {
                                    ywmVar5.h.h(new aggr());
                                    fdaeVar.invoke();
                                    return fctx.a;
                                }
                            } : null, (ykm.f(anlbVar22) && z42) ? new fdae() { // from class: yvt
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdae
                                public final Object invoke() {
                                    ywmVar5.f(ajltVar3);
                                    fdaeVar.invoke();
                                    return fctx.a;
                                }
                            } : null, (!(((Boolean) ywmVar5.i.b()).booleanValue() && ykm.p(ajltVar3)) && ykm.e(anlbVar22)) ? new fdae() { // from class: yvw
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdae
                                public final Object invoke() {
                                    ywm ywmVar6 = ywmVar5;
                                    auvw.k(ywmVar6.c, ywmVar6.f, null, new ywk(ywmVar6, ajltVar3, null), 2);
                                    fdaeVar.invoke();
                                    return fctx.a;
                                }
                            } : null, ykm.d(anlbVar22) ? new fdae() { // from class: yvv
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdae
                                public final Object invoke() {
                                    ywm ywmVar6 = ywmVar5;
                                    auvw.k(ywmVar6.c, ywmVar6.f, null, new ywj(ywmVar6, ajltVar3, null), 2);
                                    fdaeVar.invoke();
                                    return fctx.a;
                                }
                            } : null, intentAddFlags != null ? new fdae() { // from class: yvx
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdae
                                public final Object invoke() {
                                    ywm ywmVar6 = ywmVar5;
                                    auvw.k(ywmVar6.c, ywmVar6.f, null, new ywc(ywmVar6, intentAddFlags, null), 2);
                                    fdaeVar.invoke();
                                    return fctx.a;
                                }
                            } : null, ykm.s(ajltVar3), ajltVar3.w(), zU, zW, str3, z2, zG);
                        }
                    });
                    return fctx.a;
                }
                if (i == 4) {
                    zBooleanValue = this.a;
                    Object obj4 = this.b;
                    fctl.b(obj);
                    fdciVar = obj4;
                    objC2 = obj;
                    str = (String) objC2;
                    ywm ywmVar322 = this.e;
                    this.b = fdciVar;
                    this.c = str;
                    this.a = zBooleanValue;
                    this.d = 5;
                    objC3 = fdtc.c(ywmVar322.j, this);
                    if (objC3 == fcylVar) {
                        return fcylVar;
                    }
                    if (objC3 != null) {
                    }
                    z2 = zBooleanValue;
                    str3 = str;
                    final boolean z422 = z3;
                    final ywm ywmVar422 = this.e;
                    final ajlt ajltVar222 = this.f;
                    final anlb anlbVar22 = this.g;
                    final fdci fdciVar522 = fdciVar;
                    ywmVar422.d.b(new fdap() { // from class: ywd
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        /* JADX WARN: Removed duplicated region for block: B:20:0x0083  */
                        @Override // defpackage.fdap
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final Object invoke(Object obj32) {
                            final Intent intentAddFlags;
                            ResolvedRecipient resolvedRecipient2;
                            final ahat ahatVar = (ahat) obj32;
                            final ywm ywmVar5 = ywmVar422;
                            boolean zG = ywmVar5.g();
                            boolean z5 = (((cljh) ywmVar5.k.h().c()).c() || ywmVar5.g()) ? false : true;
                            anlb anlbVar222 = anlbVar22;
                            final ajlt ajltVar3 = ajltVar222;
                            fdjx fdjxVar = ywmVar5.c;
                            boolean zU = ykm.u(ajltVar3);
                            boolean zW = ykm.w(ajltVar3);
                            final fdlr fdlrVarK = auvw.k(fdjxVar, null, null, new ywh(ywmVar5, ajltVar3, ahatVar, zW, null), 3);
                            if (((aquo) ywmVar5.l.b()).a()) {
                                anla anlaVar = anlbVar222 instanceof anla ? (anla) anlbVar222 : null;
                                if (anlaVar != null && anlaVar.g && (resolvedRecipient2 = (ResolvedRecipient) fdciVar522.a) != null) {
                                    intentAddFlags = ((cpbz) ywmVar5.n.b()).a(resolvedRecipient2.g().j()).addFlags(VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES);
                                }
                            } else {
                                intentAddFlags = null;
                            }
                            final fdae fdaeVar = new fdae() { // from class: ywe
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdae
                                public final Object invoke() {
                                    fdlr fdlrVar = fdlrVarK;
                                    if (fdlrVar != null) {
                                        fdlrVar.t(null);
                                    }
                                    ahatVar.a();
                                    return fctx.a;
                                }
                            };
                            return new zzh(new fdae() { // from class: ywf
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdae
                                public final Object invoke() {
                                    fdlr fdlrVar = fdlrVarK;
                                    if (fdlrVar != null) {
                                        fdlrVar.t(null);
                                    }
                                    return fctx.a;
                                }
                            }, z5 ? new fdae() { // from class: yvu
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdae
                                public final Object invoke() {
                                    ywmVar5.h.h(new aggr());
                                    fdaeVar.invoke();
                                    return fctx.a;
                                }
                            } : null, (ykm.f(anlbVar222) && z422) ? new fdae() { // from class: yvt
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdae
                                public final Object invoke() {
                                    ywmVar5.f(ajltVar3);
                                    fdaeVar.invoke();
                                    return fctx.a;
                                }
                            } : null, (!(((Boolean) ywmVar5.i.b()).booleanValue() && ykm.p(ajltVar3)) && ykm.e(anlbVar222)) ? new fdae() { // from class: yvw
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdae
                                public final Object invoke() {
                                    ywm ywmVar6 = ywmVar5;
                                    auvw.k(ywmVar6.c, ywmVar6.f, null, new ywk(ywmVar6, ajltVar3, null), 2);
                                    fdaeVar.invoke();
                                    return fctx.a;
                                }
                            } : null, ykm.d(anlbVar222) ? new fdae() { // from class: yvv
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdae
                                public final Object invoke() {
                                    ywm ywmVar6 = ywmVar5;
                                    auvw.k(ywmVar6.c, ywmVar6.f, null, new ywj(ywmVar6, ajltVar3, null), 2);
                                    fdaeVar.invoke();
                                    return fctx.a;
                                }
                            } : null, intentAddFlags != null ? new fdae() { // from class: yvx
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdae
                                public final Object invoke() {
                                    ywm ywmVar6 = ywmVar5;
                                    auvw.k(ywmVar6.c, ywmVar6.f, null, new ywc(ywmVar6, intentAddFlags, null), 2);
                                    fdaeVar.invoke();
                                    return fctx.a;
                                }
                            } : null, ykm.s(ajltVar3), ajltVar3.w(), zU, zW, str3, z2, zG);
                        }
                    });
                    return fctx.a;
                }
                if (i != 5) {
                    z = this.a;
                    str2 = (String) this.c;
                    Object obj5 = this.b;
                    fctl.b(obj);
                    fdciVar = obj5;
                    objA = obj;
                    if (((ajlh) objA).d() == ajli.NONE) {
                        z3 = false;
                        z2 = z;
                        str3 = str2;
                        final boolean z4222 = z3;
                        final ywm ywmVar4222 = this.e;
                        final ajlt ajltVar2222 = this.f;
                        final anlb anlbVar222 = this.g;
                        final fdci fdciVar5222 = fdciVar;
                        ywmVar4222.d.b(new fdap() { // from class: ywd
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            /* JADX WARN: Removed duplicated region for block: B:20:0x0083  */
                            @Override // defpackage.fdap
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                            */
                            public final Object invoke(Object obj32) {
                                final Intent intentAddFlags;
                                ResolvedRecipient resolvedRecipient2;
                                final ahat ahatVar = (ahat) obj32;
                                final ywm ywmVar5 = ywmVar4222;
                                boolean zG = ywmVar5.g();
                                boolean z5 = (((cljh) ywmVar5.k.h().c()).c() || ywmVar5.g()) ? false : true;
                                anlb anlbVar2222 = anlbVar222;
                                final ajlt ajltVar3 = ajltVar2222;
                                fdjx fdjxVar = ywmVar5.c;
                                boolean zU = ykm.u(ajltVar3);
                                boolean zW = ykm.w(ajltVar3);
                                final fdlr fdlrVarK = auvw.k(fdjxVar, null, null, new ywh(ywmVar5, ajltVar3, ahatVar, zW, null), 3);
                                if (((aquo) ywmVar5.l.b()).a()) {
                                    anla anlaVar = anlbVar2222 instanceof anla ? (anla) anlbVar2222 : null;
                                    if (anlaVar != null && anlaVar.g && (resolvedRecipient2 = (ResolvedRecipient) fdciVar5222.a) != null) {
                                        intentAddFlags = ((cpbz) ywmVar5.n.b()).a(resolvedRecipient2.g().j()).addFlags(VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES);
                                    }
                                } else {
                                    intentAddFlags = null;
                                }
                                final fdae fdaeVar = new fdae() { // from class: ywe
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.fdae
                                    public final Object invoke() {
                                        fdlr fdlrVar = fdlrVarK;
                                        if (fdlrVar != null) {
                                            fdlrVar.t(null);
                                        }
                                        ahatVar.a();
                                        return fctx.a;
                                    }
                                };
                                return new zzh(new fdae() { // from class: ywf
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.fdae
                                    public final Object invoke() {
                                        fdlr fdlrVar = fdlrVarK;
                                        if (fdlrVar != null) {
                                            fdlrVar.t(null);
                                        }
                                        return fctx.a;
                                    }
                                }, z5 ? new fdae() { // from class: yvu
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.fdae
                                    public final Object invoke() {
                                        ywmVar5.h.h(new aggr());
                                        fdaeVar.invoke();
                                        return fctx.a;
                                    }
                                } : null, (ykm.f(anlbVar2222) && z4222) ? new fdae() { // from class: yvt
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.fdae
                                    public final Object invoke() {
                                        ywmVar5.f(ajltVar3);
                                        fdaeVar.invoke();
                                        return fctx.a;
                                    }
                                } : null, (!(((Boolean) ywmVar5.i.b()).booleanValue() && ykm.p(ajltVar3)) && ykm.e(anlbVar2222)) ? new fdae() { // from class: yvw
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.fdae
                                    public final Object invoke() {
                                        ywm ywmVar6 = ywmVar5;
                                        auvw.k(ywmVar6.c, ywmVar6.f, null, new ywk(ywmVar6, ajltVar3, null), 2);
                                        fdaeVar.invoke();
                                        return fctx.a;
                                    }
                                } : null, ykm.d(anlbVar2222) ? new fdae() { // from class: yvv
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.fdae
                                    public final Object invoke() {
                                        ywm ywmVar6 = ywmVar5;
                                        auvw.k(ywmVar6.c, ywmVar6.f, null, new ywj(ywmVar6, ajltVar3, null), 2);
                                        fdaeVar.invoke();
                                        return fctx.a;
                                    }
                                } : null, intentAddFlags != null ? new fdae() { // from class: yvx
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.fdae
                                    public final Object invoke() {
                                        ywm ywmVar6 = ywmVar5;
                                        auvw.k(ywmVar6.c, ywmVar6.f, null, new ywc(ywmVar6, intentAddFlags, null), 2);
                                        fdaeVar.invoke();
                                        return fctx.a;
                                    }
                                } : null, ykm.s(ajltVar3), ajltVar3.w(), zU, zW, str3, z2, zG);
                            }
                        });
                        return fctx.a;
                    }
                    str = str2;
                    zBooleanValue = z;
                    z2 = zBooleanValue;
                    str3 = str;
                    final boolean z42222 = z3;
                    final ywm ywmVar42222 = this.e;
                    final ajlt ajltVar22222 = this.f;
                    final anlb anlbVar2222 = this.g;
                    final fdci fdciVar52222 = fdciVar;
                    ywmVar42222.d.b(new fdap() { // from class: ywd
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        /* JADX WARN: Removed duplicated region for block: B:20:0x0083  */
                        @Override // defpackage.fdap
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public final Object invoke(Object obj32) {
                            final Intent intentAddFlags;
                            ResolvedRecipient resolvedRecipient2;
                            final ahat ahatVar = (ahat) obj32;
                            final ywm ywmVar5 = ywmVar42222;
                            boolean zG = ywmVar5.g();
                            boolean z5 = (((cljh) ywmVar5.k.h().c()).c() || ywmVar5.g()) ? false : true;
                            anlb anlbVar22222 = anlbVar2222;
                            final ajlt ajltVar3 = ajltVar22222;
                            fdjx fdjxVar = ywmVar5.c;
                            boolean zU = ykm.u(ajltVar3);
                            boolean zW = ykm.w(ajltVar3);
                            final fdlr fdlrVarK = auvw.k(fdjxVar, null, null, new ywh(ywmVar5, ajltVar3, ahatVar, zW, null), 3);
                            if (((aquo) ywmVar5.l.b()).a()) {
                                anla anlaVar = anlbVar22222 instanceof anla ? (anla) anlbVar22222 : null;
                                if (anlaVar != null && anlaVar.g && (resolvedRecipient2 = (ResolvedRecipient) fdciVar52222.a) != null) {
                                    intentAddFlags = ((cpbz) ywmVar5.n.b()).a(resolvedRecipient2.g().j()).addFlags(VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES);
                                }
                            } else {
                                intentAddFlags = null;
                            }
                            final fdae fdaeVar = new fdae() { // from class: ywe
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdae
                                public final Object invoke() {
                                    fdlr fdlrVar = fdlrVarK;
                                    if (fdlrVar != null) {
                                        fdlrVar.t(null);
                                    }
                                    ahatVar.a();
                                    return fctx.a;
                                }
                            };
                            return new zzh(new fdae() { // from class: ywf
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdae
                                public final Object invoke() {
                                    fdlr fdlrVar = fdlrVarK;
                                    if (fdlrVar != null) {
                                        fdlrVar.t(null);
                                    }
                                    return fctx.a;
                                }
                            }, z5 ? new fdae() { // from class: yvu
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdae
                                public final Object invoke() {
                                    ywmVar5.h.h(new aggr());
                                    fdaeVar.invoke();
                                    return fctx.a;
                                }
                            } : null, (ykm.f(anlbVar22222) && z42222) ? new fdae() { // from class: yvt
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdae
                                public final Object invoke() {
                                    ywmVar5.f(ajltVar3);
                                    fdaeVar.invoke();
                                    return fctx.a;
                                }
                            } : null, (!(((Boolean) ywmVar5.i.b()).booleanValue() && ykm.p(ajltVar3)) && ykm.e(anlbVar22222)) ? new fdae() { // from class: yvw
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdae
                                public final Object invoke() {
                                    ywm ywmVar6 = ywmVar5;
                                    auvw.k(ywmVar6.c, ywmVar6.f, null, new ywk(ywmVar6, ajltVar3, null), 2);
                                    fdaeVar.invoke();
                                    return fctx.a;
                                }
                            } : null, ykm.d(anlbVar22222) ? new fdae() { // from class: yvv
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdae
                                public final Object invoke() {
                                    ywm ywmVar6 = ywmVar5;
                                    auvw.k(ywmVar6.c, ywmVar6.f, null, new ywj(ywmVar6, ajltVar3, null), 2);
                                    fdaeVar.invoke();
                                    return fctx.a;
                                }
                            } : null, intentAddFlags != null ? new fdae() { // from class: yvx
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdae
                                public final Object invoke() {
                                    ywm ywmVar6 = ywmVar5;
                                    auvw.k(ywmVar6.c, ywmVar6.f, null, new ywc(ywmVar6, intentAddFlags, null), 2);
                                    fdaeVar.invoke();
                                    return fctx.a;
                                }
                            } : null, ykm.s(ajltVar3), ajltVar3.w(), zU, zW, str3, z2, zG);
                        }
                    });
                    return fctx.a;
                }
                zBooleanValue = this.a;
                String str4 = (String) this.c;
                Object obj6 = this.b;
                fctl.b(obj);
                fdciVar = obj6;
                str = str4;
                objC3 = obj;
                if (objC3 != null) {
                    ywm ywmVar5 = this.e;
                    this.b = fdciVar;
                    this.c = str;
                    this.a = zBooleanValue;
                    this.d = 6;
                    objA = fdtc.a(ywmVar5.j, this);
                    if (objA == fcylVar) {
                        return fcylVar;
                    }
                    z = zBooleanValue;
                    str2 = str;
                    if (((ajlh) objA).d() == ajli.NONE) {
                    }
                }
                z2 = zBooleanValue;
                str3 = str;
                final boolean z422222 = z3;
                final ywm ywmVar422222 = this.e;
                final ajlt ajltVar222222 = this.f;
                final anlb anlbVar22222 = this.g;
                final fdci fdciVar522222 = fdciVar;
                ywmVar422222.d.b(new fdap() { // from class: ywd
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    /* JADX WARN: Removed duplicated region for block: B:20:0x0083  */
                    @Override // defpackage.fdap
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final Object invoke(Object obj32) {
                        final Intent intentAddFlags;
                        ResolvedRecipient resolvedRecipient2;
                        final ahat ahatVar = (ahat) obj32;
                        final ywm ywmVar52 = ywmVar422222;
                        boolean zG = ywmVar52.g();
                        boolean z5 = (((cljh) ywmVar52.k.h().c()).c() || ywmVar52.g()) ? false : true;
                        anlb anlbVar222222 = anlbVar22222;
                        final ajlt ajltVar3 = ajltVar222222;
                        fdjx fdjxVar = ywmVar52.c;
                        boolean zU = ykm.u(ajltVar3);
                        boolean zW = ykm.w(ajltVar3);
                        final fdlr fdlrVarK = auvw.k(fdjxVar, null, null, new ywh(ywmVar52, ajltVar3, ahatVar, zW, null), 3);
                        if (((aquo) ywmVar52.l.b()).a()) {
                            anla anlaVar = anlbVar222222 instanceof anla ? (anla) anlbVar222222 : null;
                            if (anlaVar != null && anlaVar.g && (resolvedRecipient2 = (ResolvedRecipient) fdciVar522222.a) != null) {
                                intentAddFlags = ((cpbz) ywmVar52.n.b()).a(resolvedRecipient2.g().j()).addFlags(VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES);
                            }
                        } else {
                            intentAddFlags = null;
                        }
                        final fdae fdaeVar = new fdae() { // from class: ywe
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                fdlr fdlrVar = fdlrVarK;
                                if (fdlrVar != null) {
                                    fdlrVar.t(null);
                                }
                                ahatVar.a();
                                return fctx.a;
                            }
                        };
                        return new zzh(new fdae() { // from class: ywf
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                fdlr fdlrVar = fdlrVarK;
                                if (fdlrVar != null) {
                                    fdlrVar.t(null);
                                }
                                return fctx.a;
                            }
                        }, z5 ? new fdae() { // from class: yvu
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                ywmVar52.h.h(new aggr());
                                fdaeVar.invoke();
                                return fctx.a;
                            }
                        } : null, (ykm.f(anlbVar222222) && z422222) ? new fdae() { // from class: yvt
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                ywmVar52.f(ajltVar3);
                                fdaeVar.invoke();
                                return fctx.a;
                            }
                        } : null, (!(((Boolean) ywmVar52.i.b()).booleanValue() && ykm.p(ajltVar3)) && ykm.e(anlbVar222222)) ? new fdae() { // from class: yvw
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                ywm ywmVar6 = ywmVar52;
                                auvw.k(ywmVar6.c, ywmVar6.f, null, new ywk(ywmVar6, ajltVar3, null), 2);
                                fdaeVar.invoke();
                                return fctx.a;
                            }
                        } : null, ykm.d(anlbVar222222) ? new fdae() { // from class: yvv
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                ywm ywmVar6 = ywmVar52;
                                auvw.k(ywmVar6.c, ywmVar6.f, null, new ywj(ywmVar6, ajltVar3, null), 2);
                                fdaeVar.invoke();
                                return fctx.a;
                            }
                        } : null, intentAddFlags != null ? new fdae() { // from class: yvx
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                ywm ywmVar6 = ywmVar52;
                                auvw.k(ywmVar6.c, ywmVar6.f, null, new ywc(ywmVar6, intentAddFlags, null), 2);
                                fdaeVar.invoke();
                                return fctx.a;
                            }
                        } : null, ykm.s(ajltVar3), ajltVar3.w(), zU, zW, str3, z2, zG);
                    }
                });
                return fctx.a;
            }
            fctl.b(obj);
            objE = obj;
        }
        zBooleanValue = ((Boolean) objE).booleanValue();
        fdciVar = new fdci();
        ywm ywmVar6 = this.e;
        if (!((aqur) ywmVar6.m.b()).a() && !((aquo) ywmVar6.l.b()).a()) {
            ajlt ajltVar3 = this.f;
            this.b = fdciVar;
            this.a = zBooleanValue;
            this.d = 4;
            objC2 = ywmVar6.c(ajltVar3, this);
            if (objC2 == fcylVar) {
                return fcylVar;
            }
            str = (String) objC2;
            ywm ywmVar3222 = this.e;
            this.b = fdciVar;
            this.c = str;
            this.a = zBooleanValue;
            this.d = 5;
            objC3 = fdtc.c(ywmVar3222.j, this);
            if (objC3 == fcylVar) {
            }
            if (objC3 != null) {
            }
            z2 = zBooleanValue;
            str3 = str;
            final boolean z4222222 = z3;
            final ywm ywmVar4222222 = this.e;
            final ajlt ajltVar2222222 = this.f;
            final anlb anlbVar222222 = this.g;
            final fdci fdciVar5222222 = fdciVar;
            ywmVar4222222.d.b(new fdap() { // from class: ywd
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                /* JADX WARN: Removed duplicated region for block: B:20:0x0083  */
                @Override // defpackage.fdap
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object invoke(Object obj32) {
                    final Intent intentAddFlags;
                    ResolvedRecipient resolvedRecipient2;
                    final ahat ahatVar = (ahat) obj32;
                    final ywm ywmVar52 = ywmVar4222222;
                    boolean zG = ywmVar52.g();
                    boolean z5 = (((cljh) ywmVar52.k.h().c()).c() || ywmVar52.g()) ? false : true;
                    anlb anlbVar2222222 = anlbVar222222;
                    final ajlt ajltVar32 = ajltVar2222222;
                    fdjx fdjxVar = ywmVar52.c;
                    boolean zU = ykm.u(ajltVar32);
                    boolean zW = ykm.w(ajltVar32);
                    final fdlr fdlrVarK = auvw.k(fdjxVar, null, null, new ywh(ywmVar52, ajltVar32, ahatVar, zW, null), 3);
                    if (((aquo) ywmVar52.l.b()).a()) {
                        anla anlaVar = anlbVar2222222 instanceof anla ? (anla) anlbVar2222222 : null;
                        if (anlaVar != null && anlaVar.g && (resolvedRecipient2 = (ResolvedRecipient) fdciVar5222222.a) != null) {
                            intentAddFlags = ((cpbz) ywmVar52.n.b()).a(resolvedRecipient2.g().j()).addFlags(VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES);
                        }
                    } else {
                        intentAddFlags = null;
                    }
                    final fdae fdaeVar = new fdae() { // from class: ywe
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdae
                        public final Object invoke() {
                            fdlr fdlrVar = fdlrVarK;
                            if (fdlrVar != null) {
                                fdlrVar.t(null);
                            }
                            ahatVar.a();
                            return fctx.a;
                        }
                    };
                    return new zzh(new fdae() { // from class: ywf
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdae
                        public final Object invoke() {
                            fdlr fdlrVar = fdlrVarK;
                            if (fdlrVar != null) {
                                fdlrVar.t(null);
                            }
                            return fctx.a;
                        }
                    }, z5 ? new fdae() { // from class: yvu
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdae
                        public final Object invoke() {
                            ywmVar52.h.h(new aggr());
                            fdaeVar.invoke();
                            return fctx.a;
                        }
                    } : null, (ykm.f(anlbVar2222222) && z4222222) ? new fdae() { // from class: yvt
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdae
                        public final Object invoke() {
                            ywmVar52.f(ajltVar32);
                            fdaeVar.invoke();
                            return fctx.a;
                        }
                    } : null, (!(((Boolean) ywmVar52.i.b()).booleanValue() && ykm.p(ajltVar32)) && ykm.e(anlbVar2222222)) ? new fdae() { // from class: yvw
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdae
                        public final Object invoke() {
                            ywm ywmVar62 = ywmVar52;
                            auvw.k(ywmVar62.c, ywmVar62.f, null, new ywk(ywmVar62, ajltVar32, null), 2);
                            fdaeVar.invoke();
                            return fctx.a;
                        }
                    } : null, ykm.d(anlbVar2222222) ? new fdae() { // from class: yvv
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdae
                        public final Object invoke() {
                            ywm ywmVar62 = ywmVar52;
                            auvw.k(ywmVar62.c, ywmVar62.f, null, new ywj(ywmVar62, ajltVar32, null), 2);
                            fdaeVar.invoke();
                            return fctx.a;
                        }
                    } : null, intentAddFlags != null ? new fdae() { // from class: yvx
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdae
                        public final Object invoke() {
                            ywm ywmVar62 = ywmVar52;
                            auvw.k(ywmVar62.c, ywmVar62.f, null, new ywc(ywmVar62, intentAddFlags, null), 2);
                            fdaeVar.invoke();
                            return fctx.a;
                        }
                    } : null, ykm.s(ajltVar32), ajltVar32.w(), zU, zW, str3, z2, zG);
                }
            });
            return fctx.a;
        }
        fdpl fdplVar = ywmVar6.g;
        this.b = fdciVar;
        this.c = fdciVar;
        this.a = zBooleanValue;
        this.d = 2;
        objC = fdtc.c(fdplVar, this);
        if (objC == fcylVar) {
            return fcylVar;
        }
        fdciVar2 = fdciVar;
        ekgb ekgbVar2 = (ekgb) objC;
        fdciVar.a = ekgbVar2 == null ? (ResolvedRecipient) fcva.P(ekgbVar2) : null;
        ywm ywmVar22 = this.e;
        ResolvedRecipient resolvedRecipient2 = (ResolvedRecipient) fdciVar2.a;
        this.b = fdciVar2;
        this.c = null;
        this.a = zBooleanValue;
        this.d = 3;
        objD = ywmVar22.d(resolvedRecipient2, this);
        fdciVar3 = fdciVar2;
        if (objD == fcylVar) {
        }
        str = (String) objD;
        fdciVar = fdciVar3;
        ywm ywmVar32222 = this.e;
        this.b = fdciVar;
        this.c = str;
        this.a = zBooleanValue;
        this.d = 5;
        objC3 = fdtc.c(ywmVar32222.j, this);
        if (objC3 == fcylVar) {
        }
        if (objC3 != null) {
        }
        z2 = zBooleanValue;
        str3 = str;
        final boolean z42222222 = z3;
        final ywm ywmVar42222222 = this.e;
        final ajlt ajltVar22222222 = this.f;
        final anlb anlbVar2222222 = this.g;
        final fdci fdciVar52222222 = fdciVar;
        ywmVar42222222.d.b(new fdap() { // from class: ywd
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX WARN: Removed duplicated region for block: B:20:0x0083  */
            @Override // defpackage.fdap
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object invoke(Object obj32) {
                final Intent intentAddFlags;
                ResolvedRecipient resolvedRecipient22;
                final ahat ahatVar = (ahat) obj32;
                final ywm ywmVar52 = ywmVar42222222;
                boolean zG = ywmVar52.g();
                boolean z5 = (((cljh) ywmVar52.k.h().c()).c() || ywmVar52.g()) ? false : true;
                anlb anlbVar22222222 = anlbVar2222222;
                final ajlt ajltVar32 = ajltVar22222222;
                fdjx fdjxVar = ywmVar52.c;
                boolean zU = ykm.u(ajltVar32);
                boolean zW = ykm.w(ajltVar32);
                final fdlr fdlrVarK = auvw.k(fdjxVar, null, null, new ywh(ywmVar52, ajltVar32, ahatVar, zW, null), 3);
                if (((aquo) ywmVar52.l.b()).a()) {
                    anla anlaVar = anlbVar22222222 instanceof anla ? (anla) anlbVar22222222 : null;
                    if (anlaVar != null && anlaVar.g && (resolvedRecipient22 = (ResolvedRecipient) fdciVar52222222.a) != null) {
                        intentAddFlags = ((cpbz) ywmVar52.n.b()).a(resolvedRecipient22.g().j()).addFlags(VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES);
                    }
                } else {
                    intentAddFlags = null;
                }
                final fdae fdaeVar = new fdae() { // from class: ywe
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        fdlr fdlrVar = fdlrVarK;
                        if (fdlrVar != null) {
                            fdlrVar.t(null);
                        }
                        ahatVar.a();
                        return fctx.a;
                    }
                };
                return new zzh(new fdae() { // from class: ywf
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        fdlr fdlrVar = fdlrVarK;
                        if (fdlrVar != null) {
                            fdlrVar.t(null);
                        }
                        return fctx.a;
                    }
                }, z5 ? new fdae() { // from class: yvu
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        ywmVar52.h.h(new aggr());
                        fdaeVar.invoke();
                        return fctx.a;
                    }
                } : null, (ykm.f(anlbVar22222222) && z42222222) ? new fdae() { // from class: yvt
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        ywmVar52.f(ajltVar32);
                        fdaeVar.invoke();
                        return fctx.a;
                    }
                } : null, (!(((Boolean) ywmVar52.i.b()).booleanValue() && ykm.p(ajltVar32)) && ykm.e(anlbVar22222222)) ? new fdae() { // from class: yvw
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        ywm ywmVar62 = ywmVar52;
                        auvw.k(ywmVar62.c, ywmVar62.f, null, new ywk(ywmVar62, ajltVar32, null), 2);
                        fdaeVar.invoke();
                        return fctx.a;
                    }
                } : null, ykm.d(anlbVar22222222) ? new fdae() { // from class: yvv
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        ywm ywmVar62 = ywmVar52;
                        auvw.k(ywmVar62.c, ywmVar62.f, null, new ywj(ywmVar62, ajltVar32, null), 2);
                        fdaeVar.invoke();
                        return fctx.a;
                    }
                } : null, intentAddFlags != null ? new fdae() { // from class: yvx
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        ywm ywmVar62 = ywmVar52;
                        auvw.k(ywmVar62.c, ywmVar62.f, null, new ywc(ywmVar62, intentAddFlags, null), 2);
                        fdaeVar.invoke();
                        return fctx.a;
                    }
                } : null, ykm.s(ajltVar32), ajltVar32.w(), zU, zW, str3, z2, zG);
            }
        });
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new ywi(this.e, this.f, this.g, fcxyVar);
    }
}
