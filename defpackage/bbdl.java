package defpackage;

import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.apps.messaging.shared.api.messaging.selfidentity.SelfIdentityId;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import j$.util.Collection;
import j$.util.Objects;
import j$.util.Optional;
import j$.util.function.Function$CC;
import j$.util.function.Predicate$CC;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;

/* compiled from: PG */
@Deprecated
/* loaded from: classes7.dex */
public final class bbdl {
    private final fcsu a;
    private final fcsu b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bbdl(fcsu fcsuVar, fcsu fcsuVar2) {
        this.a = fcsuVar;
        this.b = fcsuVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public static boolean k(ParticipantsTable.BindData bindData) {
        return bindData.r() != -2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public static boolean l(brvp brvpVar) {
        return brvpVar.d != -2;
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, INVOKE, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x018b A[Catch: Exception -> 0x018f, TRY_LEAVE, TryCatch #0 {Exception -> 0x018f, blocks: (B:30:0x012e, B:48:0x018b, B:46:0x0188, B:45:0x0185, B:42:0x0180, B:32:0x0140, B:34:0x0146, B:38:0x0171, B:37:0x016d), top: B:55:0x012e, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0192 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0140 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v17, types: [alqm, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v11, types: [alqm, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v13, types: [alqm, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v7, types: [alqm, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int a(brvp brvpVar) {
        int i;
        int iD;
        Cursor cursorA;
        awvk awvkVar = (awvk) this.b.b();
        if (!axfu.r(brvpVar)) {
            ekrw ekrwVarE = awvk.a.e();
            ekrwVarE.X(eksq.a, "BugleDataModel");
            ((ekrd) ((ekrd) ekrwVarE).h("com/google/android/apps/messaging/shared/core/myidentity/LegacySelfProfileRefresh", "refreshFromSelfProfile", 41, "LegacySelfProfileRefresh.java")).r("SelfIdentitiesTracker refreshFromSelfProfile aborting because participant with subId=%s is not a self", brvpVar.d);
            return 0;
        }
        axfu axfuVar = (axfu) awvkVar.b.b();
        ejwl.a(axfu.r(brvpVar));
        crof crofVarH = ((crny) axfuVar.c.b()).h(brvpVar.d);
        Optional optionalI = crofVarH.i(true);
        String str = brvpVar.f;
        try {
            if (optionalI.isPresent()) {
                ?? r7 = optionalI.get();
                cczv cczvVar = alvx.a;
                String strP = r7.p(((Boolean) new alvd().get()).booleanValue());
                if (!TextUtils.isEmpty(strP) && !TextUtils.equals(strP, str)) {
                    cqbd cqbdVarC = axfu.b.c();
                    cqbdVarC.I("update phone number for Self, from");
                    cqbdVarC.k(str);
                    cqbdVarC.I("to");
                    cqbdVarC.k(strP);
                    cqbdVarC.r();
                    brvpVar.I(optionalI.get().n());
                    brvpVar.R(optionalI.get().k(((Boolean) new alvd().get()).booleanValue()));
                    brvpVar.q(optionalI.get().G(true).a);
                    i = 1;
                }
                iD = crofVarH.d();
                if (iD == -1) {
                    if (brvpVar.e != iD) {
                        brvpVar.S(iD);
                        i = 1;
                    }
                    if (brvpVar.x != crofVarH.b()) {
                        brvpVar.U(crofVarH.b());
                        i = 1;
                    }
                    String strR = crofVarH.r();
                    if (!Objects.equals(brvpVar.w, strR)) {
                        brvpVar.V(strR);
                        i = 1;
                    }
                } else if (brvpVar.e != -1) {
                    brvpVar.S(-1);
                    brvpVar.U(0);
                    brvpVar.V("");
                    i = 1;
                }
                fcsu fcsuVar = awvkVar.c;
                cursorA = ((cqiz) fcsuVar.b()).f().a();
                if (cursorA != null) {
                    try {
                        if (cursorA.getCount() > 0) {
                            cursorA.moveToNext();
                            long j = cursorA.getLong(0);
                            String string = cursorA.getString(2);
                            brvpVar.l(j);
                            brvpVar.u(cursorA.getString(1));
                            brvpVar.t(((cqiz) fcsuVar.b()).j(j));
                            brvpVar.N(string == null ? null : Uri.parse(string));
                            brvpVar.D(cursorA.getString(3));
                            i = 2;
                        }
                    } finally {
                    }
                }
                if (cursorA != null) {
                    return i;
                }
                cursorA.close();
                return i;
            }
            ((eksl) axfu.a.o().h("com/google/android/apps/messaging/shared/core/myidentity/SubscriptionsTracker", "updateSubscriptionInfoForSelf", 1144, "SubscriptionsTracker.java")).B("SelfIdentitiesTracker updateSubscriptionInfoForSelf participant=%s with subId=%s didn't already have a normalized number", brvpVar.a, brvpVar.d);
            fcsu fcsuVar2 = awvkVar.c;
            cursorA = ((cqiz) fcsuVar2.b()).f().a();
            if (cursorA != null) {
            }
            if (cursorA != null) {
            }
        } catch (Exception e) {
            int i2 = i;
            ekrw ekrwVarI = awvk.a.i();
            ekrwVarI.X(eksq.a, "BugleDataModel");
            ((ekrd) ((ekrd) ((ekrd) ekrwVarI).g(e)).h("com/google/android/apps/messaging/shared/core/myidentity/LegacySelfProfileRefresh", "refreshFromSelfProfile", 'I', "LegacySelfProfileRefresh.java")).q("failed to refresh from self profile");
            return i2;
        }
        i = 0;
        iD = crofVarH.d();
        if (iD == -1) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public final axcy b() {
        axfu axfuVar = (axfu) this.a.b();
        eieu eieuVarK = eiiy.k("getDefaultSubscription");
        try {
            axcy axcyVarD = axfuVar.d(axfuVar.b());
            eieuVarK.close();
            return axcyVarD;
        } catch (Throwable th) {
            try {
                eieuVarK.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final axcy c(SelfIdentityId selfIdentityId) {
        return ((axfu) this.a.b()).c(selfIdentityId);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public final axcy d() {
        return ((axfu) this.a.b()).e();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final axcy e(SelfIdentityId selfIdentityId) {
        return ((axfu) this.a.b()).f(selfIdentityId);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final axcy f(int i) {
        return ((axfu) this.a.b()).g(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ekgb g() {
        return ekgb.n(h());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final List h() {
        return ((axfu) this.a.b()).i();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void i() {
        ((axfu) this.a.b()).o();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean j(final alqm alqmVar) {
        return Collection.EL.stream(g()).map(new Function() { // from class: bbdi
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                return ((axcy) obj).b();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }).filter(new Predicate() { // from class: bbdj
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Predicate and(Predicate predicate) {
                return Predicate$CC.$default$and(this, predicate);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Predicate
            /* renamed from: negate */
            public final /* synthetic */ Predicate mo538negate() {
                return Predicate$CC.$default$negate(this);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Predicate or(Predicate predicate) {
                return Predicate$CC.$default$or(this, predicate);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((Optional) obj).isPresent();
            }
        }).anyMatch(new Predicate() { // from class: bbdk
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Predicate and(Predicate predicate) {
                return Predicate$CC.$default$and(this, predicate);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Predicate
            /* renamed from: negate */
            public final /* synthetic */ Predicate mo538negate() {
                return Predicate$CC.$default$negate(this);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Predicate or(Predicate predicate) {
                return Predicate$CC.$default$or(this, predicate);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                return ((alqm) ((Optional) obj).get()).equals(alqmVar);
            }
        });
    }
}
