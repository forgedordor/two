package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.selfidentity.SelfIdentityId;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ProfilesTable;
import j$.util.Optional;
import j$.util.function.Function$CC;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class aocw implements aofc {
    public final fdjx a;
    public final aoeq b;
    public final fcsu c;
    public final fcsu d;
    public final bsbm e;
    private final eosc f;
    private final fdjx g;
    private final aocg h;
    private final fcsu i;
    private final fcsu j;
    private final Optional k;
    private final bsbt l;
    private final anpj m;
    private final anpj n;
    private final bsbm o;
    private final fctc p;
    private final anpj q;
    private final aofp r;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aocw(eosc eoscVar, fdjx fdjxVar, fdjx fdjxVar2, aoeq aoeqVar, anph anphVar, aocg aocgVar, fcsu fcsuVar, fcsu fcsuVar2, Optional optional, fcsu fcsuVar3, aofp aofpVar, fcsu fcsuVar4) {
        eoscVar.getClass();
        fdjxVar.getClass();
        fdjxVar2.getClass();
        anphVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        optional.getClass();
        fcsuVar3.getClass();
        aofpVar.getClass();
        fcsuVar4.getClass();
        this.f = eoscVar;
        this.a = fdjxVar;
        this.g = fdjxVar2;
        this.b = aoeqVar;
        this.h = aocgVar;
        this.i = fcsuVar;
        this.j = fcsuVar2;
        this.k = optional;
        this.c = fcsuVar3;
        this.r = aofpVar;
        this.d = fcsuVar4;
        String[] strArr = ParticipantsTable.a;
        bsbx bsbxVar = new bsbx();
        bsbxVar.w(-2);
        bsbt bsbtVar = new bsbt(bsbxVar);
        this.l = bsbtVar;
        bsbo bsboVarE = ParticipantsTable.e();
        bsboVarE.A("selfParticipantsQuery");
        bsboVarE.s();
        bsboVarE.k(bsbtVar);
        brzh brzhVar = ParticipantsTable.c;
        bsboVarE.d(new bsbl(brzhVar.m, true), new bsbl(brzhVar.g, true));
        this.e = bsboVarE.b();
        anpg anpgVarA = anphVar.a(((antp) fcsuVar.b()).a(new fdat() { // from class: aocn
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdat
            public final Object a(Object obj, Object obj2) {
                Boolean bool = (Boolean) obj2;
                bool.booleanValue();
                ((Set) obj).getClass();
                return bool;
            }
        }, new aocq(this)));
        anpgVarA.getClass();
        this.m = anpgVarA;
        anpg anpgVarA2 = anphVar.a(((antp) fcsuVar2.b()).a(new fdat() { // from class: aock
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdat
            public final Object a(Object obj, Object obj2) {
                Boolean bool = (Boolean) obj2;
                bool.booleanValue();
                ((Set) obj).getClass();
                return bool;
            }
        }, new aocp(this)));
        anpgVarA2.getClass();
        this.n = anpgVarA2;
        bsbo bsboVarE2 = ParticipantsTable.e();
        bsboVarE2.A("selfParticipantsQueryWithProfiles");
        bsboVarE2.s();
        bsboVarE2.k(bsbtVar);
        bsboVarE2.d(new bsbl(brzhVar.m, true), new bsbl(brzhVar.g, true));
        dqtr dqtrVarI = dqts.i(ProfilesTable.a().b(), ProfilesTable.c.b, brzhVar.a);
        ((dqos) dqtrVarI).e = "profiles_table_join_tag";
        bsboVarE2.H(dqtrVarI.g());
        bsboVarE2.w(brzhVar.a);
        this.o = bsboVarE2.b();
        this.p = fctd.a(new fdae() { // from class: aoch
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return ((aojw) this.a.d.b()).a();
            }
        });
        anpg anpgVarA3 = anphVar.a(new anpl(anpgVarA, new ejvr() { // from class: aoci
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: E */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                aoeq aoeqVar2 = this.a.b;
                axfu axfuVar = aoeqVar2.b;
                axfuVar.n((ekgb) obj);
                ekfw ekfwVar = new ekfw();
                ekgb ekgbVarI = axfuVar.i();
                int i = ((ekoe) ekgbVarI).c;
                axcy axcyVar = null;
                for (int i2 = 0; i2 < i; i2++) {
                    axcy axcyVar2 = (axcy) ekgbVarI.get(i2);
                    if (axcyVar2.e() == -1) {
                        axcyVar = axcyVar2;
                    } else {
                        ekfwVar.h(aoeqVar2.a(axcyVar2));
                    }
                }
                ekgb ekgbVarG = ekfwVar.g();
                cqce cqceVar = aoeq.a;
                cqbd cqbdVarA = cqceVar.a();
                cqbdVarA.L("ActiveSubscriptions", ekgbVarG);
                cqbdVarA.B("defaultActiveSelfSub exists", axcyVar != null);
                cqbdVarA.r();
                if (ekgbVarG.isEmpty() && axcyVar != null) {
                    cqbd cqbdVarE = cqceVar.e();
                    cqbdVarE.I("Found the active dummy sub with subId = -1, but didn't find the actual default sms sub.");
                    cqbdVarE.r();
                    return ekgb.r(aoeqVar2.a(axcyVar));
                }
                cqbd cqbdVarA2 = cqceVar.a();
                cqbdVarA2.I("SelfIdentitiesTracker getActiveSelfIdentities:");
                cqbdVarA2.A("selfIdentityList", ekgbVarG);
                cqbdVarA2.r();
                return ekgbVarG;
            }
        }, eoscVar));
        anpgVarA3.getClass();
        this.q = anpgVarA3;
        anpgVarA3.a(new anpi() { // from class: aocj
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.anpi
            public final eiju a() {
                return eijx.e(null);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aofc
    public final anpj a() {
        return this.q;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aofc
    public final anpj b() {
        return this.r.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aofc
    public final anpj c() {
        return (anpj) this.p.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aofc
    public final anpj d() {
        return this.n;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    @Override // defpackage.aofc
    public final eiju e(SelfIdentityId selfIdentityId) {
        selfIdentityId.getClass();
        eieu eieuVarH = eiiy.h("SelfIdentityRepository#getSelfIdentityById");
        try {
            eiju eijuVarC = auvw.c(this.g, fcyi.a, fdjz.a, new aoct(this, selfIdentityId, null));
            fczl.a(eieuVarH, null);
            return eijuVarC;
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    @Override // defpackage.aofc
    public final eiju f() throws IOException {
        eieu eieuVarH = eiiy.h("SelfIdentityRepository#getSelfIdentityForCreatingNewConversationsOrPreservingLegacyBugsNoOtherReason");
        try {
            eiju eijuVarC = auvw.c(this.a, fcyi.a, fdjz.a, new aocu(this, null));
            fczl.a(eieuVarH, null);
            return eijuVarC;
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    @Override // defpackage.aofc
    public final eiju g(SelfIdentityId selfIdentityId, alqm alqmVar) throws IOException {
        selfIdentityId.getClass();
        alqmVar.getClass();
        eieu eieuVarH = eiiy.h("SelfIdentityRepository#setMsisdn");
        try {
            eiju eijuVarC = auvw.c(this.g, fcyi.a, fdjz.a, new aocv(this, selfIdentityId, alqmVar, null));
            fczl.a(eieuVarH, null);
            return eijuVarC;
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aofc
    public final eiju h(final Optional optional) {
        final fdap fdapVar = new fdap() { // from class: aocl
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                return ((aogn) obj).b(this.a, optional);
            }
        };
        Object objOrElse = this.k.map(new Function() { // from class: aocm
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return fdapVar.invoke(obj);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }).orElse(eijx.e(false));
        objOrElse.getClass();
        return (eiju) objOrElse;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(fcxy fcxyVar) {
        aocr aocrVar;
        if (fcxyVar instanceof aocr) {
            aocrVar = (aocr) fcxyVar;
            int i = aocrVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                aocrVar.c = i - Integer.MIN_VALUE;
            } else {
                aocrVar = new aocr(this, fcxyVar);
            }
        }
        Object objC = aocrVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = aocrVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarB = this.q.b();
            eijuVarB.getClass();
            aocrVar.c = 1;
            objC = fdxs.c(eijuVarB, aocrVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        ekgb ekgbVar = (ekgb) objC;
        ekgbVar.getClass();
        Iterator<E> it = ekgbVar.iterator();
        Object obj = null;
        boolean z = false;
        Object obj2 = null;
        while (true) {
            if (it.hasNext()) {
                Object next = it.next();
                if (((aoer) next).x()) {
                    if (z) {
                        break;
                    }
                    z = true;
                    obj2 = next;
                }
            } else if (z) {
                obj = obj2;
            }
        }
        aoer aoerVar = (aoer) obj;
        return aoerVar != null ? aoerVar : fcva.P(ekgbVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Duplicate block (B:33:0x009a) to fix multi-entry loop: BACK_EDGE: B:33:0x009a -> B:41:0x00d0 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:54:0x00d0 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0062, code lost:
    
        if (r12 != r2) goto L25;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0080 A[Catch: all -> 0x0045, TryCatch #0 {all -> 0x0045, blocks: (B:13:0x0032, B:39:0x00c3, B:41:0x00d0, B:26:0x0079, B:28:0x0080, B:30:0x008c, B:32:0x0096, B:34:0x009c, B:36:0x00a4, B:40:0x00cb, B:42:0x00dd, B:18:0x0041, B:25:0x0064, B:23:0x0051), top: B:50:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00dd A[Catch: all -> 0x0045, TRY_LEAVE, TryCatch #0 {all -> 0x0045, blocks: (B:13:0x0032, B:39:0x00c3, B:41:0x00d0, B:26:0x0079, B:28:0x0080, B:30:0x008c, B:32:0x0096, B:34:0x009c, B:36:0x00a4, B:40:0x00cb, B:42:0x00dd, B:18:0x0041, B:25:0x0064, B:23:0x0051), top: B:50:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v18, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v7, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:38:0x00bf -> B:39:0x00c3). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(fcxy fcxyVar) throws Throwable {
        aocs aocsVar;
        eieu eieuVar;
        Iterator it;
        eieu eieuVar2;
        ArrayList arrayList;
        if (fcxyVar instanceof aocs) {
            aocsVar = (aocs) fcxyVar;
            int i = aocsVar.h;
            if ((i & Integer.MIN_VALUE) != 0) {
                aocsVar.h = i - Integer.MIN_VALUE;
            } else {
                aocsVar = new aocs(this, fcxyVar);
            }
        }
        Object objC = aocsVar.f;
        fcyl fcylVar = fcyl.a;
        int i2 = aocsVar.h;
        try {
            if (i2 == 0) {
                fctl.b(objC);
                eieu eieuVarA = eiiy.a("SelfIdentityRepository#getAllSelfIdentitySupplierWithProfilesAsync");
                eiju eijuVarX = this.o.x();
                eijuVarX.getClass();
                aocsVar.a = eieuVarA;
                aocsVar.h = 1;
                objC = fdxs.c(eijuVarX, aocsVar);
                eieuVar = eieuVarA;
            } else if (i2 == 1) {
                ?? r8 = aocsVar.a;
                fctl.b(objC);
                eieuVar = r8;
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ?? r3 = aocsVar.e;
                ?? r5 = aocsVar.d;
                ?? r6 = aocsVar.c;
                ?? r7 = aocsVar.b;
                ?? r82 = aocsVar.a;
                fctl.b(objC);
                arrayList = r3;
                ParticipantsTable.BindData bindData = r5;
                it = r6;
                eieuVar2 = r82;
                ParticipantsTable.BindData bindData2 = bindData;
                Optional optionalEmpty = Optional.of(objC);
                ParticipantsTable.BindData bindData3 = bindData2;
                arrayList.add(this.h.b(bindData3, optionalEmpty));
                arrayList = r7;
                it = it;
                eieuVar2 = eieuVar2;
                if (it.hasNext()) {
                    bindData3 = (ParticipantsTable.BindData) it.next();
                    ProfilesTable.BindData bindData4 = bindData3.aF("profiles_table_join_tag") ? (ProfilesTable.BindData) bindData3.ax("profiles_table_join_tag", ProfilesTable.BindData.class) : null;
                    if (bindData4 != null) {
                        optionalEmpty = Optional.of(bindData4);
                        r7 = arrayList;
                    } else {
                        Optional optional = this.k;
                        if (optional.isPresent()) {
                            aogn aognVar = (aogn) optional.get();
                            bindData3.getClass();
                            aocsVar.a = eieuVar2;
                            aocsVar.b = arrayList;
                            aocsVar.c = it;
                            aocsVar.d = bindData3;
                            aocsVar.e = arrayList;
                            aocsVar.h = 2;
                            Object objE = aognVar.e(bindData3, aocsVar);
                            if (objE != fcylVar) {
                                bindData = bindData3;
                                objC = objE;
                                r7 = arrayList;
                                arrayList = arrayList;
                                it = it;
                                eieuVar2 = eieuVar2;
                                ParticipantsTable.BindData bindData22 = bindData;
                                Optional optionalEmpty2 = Optional.of(objC);
                                ParticipantsTable.BindData bindData32 = bindData22;
                            }
                            return fcylVar;
                        }
                        optionalEmpty2 = Optional.empty();
                        r7 = arrayList;
                    }
                    arrayList.add(this.h.b(bindData32, optionalEmpty2));
                    arrayList = r7;
                    it = it;
                    eieuVar2 = eieuVar2;
                    if (it.hasNext()) {
                        ekgb ekgbVarA = ekfv.a(arrayList);
                        fczl.a(eieuVar2, null);
                        return ekgbVarA;
                    }
                }
            }
            ekgb ekgbVar = (ekgb) objC;
            ekgbVar.getClass();
            ArrayList arrayList2 = new ArrayList(fcva.p(ekgbVar, 10));
            it = ekgbVar.iterator();
            arrayList = arrayList2;
            eieuVar2 = eieuVar;
            if (it.hasNext()) {
            }
        } finally {
        }
    }
}
