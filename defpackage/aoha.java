package defpackage;

import android.content.Context;
import com.google.android.apps.messaging.shared.api.messaging.selfidentity.SelfIdentityId;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ParticipantsTable;
import com.google.android.apps.messaging.shared.datamodel.databasegen.tabledefinitions.ProfilesTable;
import j$.time.Instant;
import j$.util.Optional;
import j$.util.function.Function$CC;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.function.Function;
import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class aoha implements aogn {
    private static final ekrg d = ekrg.c("com/google/android/apps/messaging/shared/api/messaging/selfidentity/profile/ProfileUpdateExtensionImpl");
    public final fcyh a;
    public final fcsu b;
    public final anur c;
    private final Context e;
    private final fdjx f;
    private final fdjx g;
    private final aoho h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aoha(Context context, anur anurVar, fdjx fdjxVar, fcyh fcyhVar, fdjx fdjxVar2, fcsu fcsuVar, aoho aohoVar) {
        context.getClass();
        anurVar.getClass();
        fdjxVar.getClass();
        fcyhVar.getClass();
        fdjxVar2.getClass();
        fcsuVar.getClass();
        aohoVar.getClass();
        this.e = context;
        this.c = anurVar;
        this.f = fdjxVar;
        this.a = fcyhVar;
        this.g = fdjxVar2;
        this.b = fcsuVar;
        this.h = aohoVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aogn
    public final eiju a(aoer aoerVar, Optional optional) {
        optional.getClass();
        fcyi fcyiVar = fcyi.a;
        fdjz fdjzVar = fdjz.a;
        return auvw.a(fdin.b(this.g, eicg.a(fcyiVar), fdjzVar, new aogx(null, this, aoerVar, optional)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aogn
    public final eiju b(aofc aofcVar, Optional optional) {
        fcyi fcyiVar = fcyi.a;
        fdjz fdjzVar = fdjz.a;
        return auvw.a(fdin.b(this.g, eicg.a(fcyiVar), fdjzVar, new aogz(null, this, aofcVar, optional)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aogn
    public final Optional c(final aoer aoerVar, final Optional optional) {
        final fdap fdapVar = new fdap() { // from class: aogr
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                aohi aohiVar = (aohi) this.a.b.b();
                ProfilesTable.BindData bindData = (ProfilesTable.BindData) optional.get();
                fcsu fcsuVar = aohiVar.a;
                fcsu fcsuVar2 = aohiVar.b;
                fcsu fcsuVar3 = aohiVar.c;
                SelfIdentityId selfIdentityIdH = aoerVar.h();
                cogw cogwVar = (cogw) fcsuVar3.b();
                cogwVar.getClass();
                fdjx fdjxVar = (fdjx) aohiVar.d.b();
                fdjxVar.getClass();
                Optional optionalA = aohc.a(bindData.v());
                Optional optionalA2 = aohc.a(bindData.q());
                boolean z = bindData.q() != null ? !cqmz.v(bindData.q()) : true;
                boolean zD = bindData.D();
                boolean z2 = !fdbq.f(aohc.a(bindData.v()), Optional.empty());
                boolean zF = bindData.F();
                evvp evvpVar = evvp.a;
                evvpVar.getClass();
                return Optional.of(new aohh(optionalA, optionalA2, z, zD, z2, 4, selfIdentityIdH, zF, evvpVar, bindData, fcsuVar, fcsuVar2, cogwVar, fdjxVar));
            }
        };
        Object objOrElseGet = optional.map(new Function() { // from class: aogs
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
        }).orElseGet(new Supplier() { // from class: aogt
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Supplier
            public final Object get() {
                return Optional.empty();
            }
        });
        objOrElseGet.getClass();
        return (Optional) objOrElseGet;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aogn
    public final Optional d(final aoer aoerVar, final Optional optional) {
        final fdap fdapVar = new fdap() { // from class: aogo
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                aohi aohiVar = (aohi) this.a.b.b();
                btzd btzdVar = (btzd) optional.get();
                fcsu fcsuVar = aohiVar.a;
                fcsu fcsuVar2 = aohiVar.b;
                fcsu fcsuVar3 = aohiVar.c;
                SelfIdentityId selfIdentityIdH = aoerVar.h();
                cogw cogwVar = (cogw) fcsuVar3.b();
                cogwVar.getClass();
                fdjx fdjxVar = (fdjx) aohiVar.d.b();
                fdjxVar.getClass();
                Optional optionalA = aohc.a(btzdVar.p());
                Optional optionalA2 = aohc.a(btzdVar.n());
                boolean z = btzdVar.n() != null ? !cqmz.v(btzdVar.n()) : true;
                boolean zQ = btzdVar.q();
                boolean z2 = !fdbq.f(aohc.a(btzdVar.p()), Optional.empty());
                boolean zR = btzdVar.r();
                evvp evvpVar = evvp.a;
                evvpVar.getClass();
                return Optional.of(new aohh(optionalA, optionalA2, z, zQ, z2, 4, selfIdentityIdH, zR, evvpVar, null, fcsuVar, fcsuVar2, cogwVar, fdjxVar));
            }
        };
        Object objOrElseGet = optional.map(new Function() { // from class: aogp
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
        }).orElseGet(new Supplier() { // from class: aogq
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Supplier
            public final Object get() {
                return Optional.empty();
            }
        });
        objOrElseGet.getClass();
        return (Optional) objOrElseGet;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aogn
    public final Object e(ParticipantsTable.BindData bindData, fcxy fcxyVar) {
        fcyi fcyiVar = fcyi.a;
        fdjz fdjzVar = fdjz.a;
        return fdin.b(this.f, eicg.a(fcyiVar), fdjzVar, new aogv(null, this, bindData)).c(fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aogn
    public final Object f(axcm axcmVar, fcxy fcxyVar) {
        return this.h.a(axcmVar, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0056, code lost:
    
        if (r8 != r1) goto L18;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v0, types: [aoha] */
    /* JADX WARN: Type inference failed for: r6v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v8, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x008d -> B:24:0x008e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(aofc aofcVar, Optional optional, fcxy fcxyVar) throws Throwable {
        aogu aoguVar;
        Optional optional2;
        Iterator it;
        ArrayList arrayList;
        if (fcxyVar instanceof aogu) {
            aoguVar = (aogu) fcxyVar;
            int i = aoguVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                aoguVar.f = i - Integer.MIN_VALUE;
            } else {
                aoguVar = new aogu(this, fcxyVar);
            }
        }
        Object objC = aoguVar.d;
        fcyl fcylVar = fcyl.a;
        int i2 = aoguVar.f;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarB = aofcVar.d().b();
            eijuVarB.getClass();
            aoguVar.g = optional;
            aoguVar.f = 1;
            objC = fdxs.c(eijuVarB, aoguVar);
        } else if (i2 == 1) {
            optional = aoguVar.g;
            fctl.b(objC);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ?? r6 = aoguVar.c;
            ?? r7 = aoguVar.b;
            ?? r2 = aoguVar.a;
            optional2 = aoguVar.g;
            fctl.b(objC);
            ArrayList arrayList2 = r6;
            Iterator it2 = r7;
            arrayList2.add((Optional) objC);
            arrayList = r2;
            it = it2;
            if (it.hasNext()) {
                aoer aoerVar = (aoer) it.next();
                aoerVar.getClass();
                aoguVar.g = optional2;
                aoguVar.a = arrayList;
                aoguVar.b = it;
                aoguVar.c = arrayList;
                aoguVar.f = 2;
                objC = h(aoerVar, optional2, aoguVar);
                if (objC != fcylVar) {
                    r2 = arrayList;
                    arrayList2 = arrayList;
                    it2 = it;
                    arrayList2.add((Optional) objC);
                    arrayList = r2;
                    it = it2;
                    if (it.hasNext()) {
                        ArrayList arrayList3 = new ArrayList();
                        Iterator it3 = arrayList.iterator();
                        while (it3.hasNext()) {
                            aofd aofdVar = (aofd) fdct.b((Optional) it3.next());
                            if (aofdVar != null) {
                                arrayList3.add(aofdVar);
                            }
                        }
                        return arrayList3;
                    }
                }
                return fcylVar;
            }
        }
        objC.getClass();
        Iterable iterable = (Iterable) objC;
        ArrayList arrayList4 = new ArrayList(fcva.p(iterable, 10));
        optional2 = optional;
        it = iterable.iterator();
        arrayList = arrayList4;
        if (it.hasNext()) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r11v8, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r2v14, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x011c A[Catch: Exception -> 0x0054, TryCatch #0 {Exception -> 0x0054, blocks: (B:13:0x0038, B:40:0x00cb, B:42:0x011c, B:44:0x012a, B:46:0x0148, B:48:0x0159, B:47:0x0154, B:18:0x004b, B:33:0x00b2, B:35:0x00b6, B:37:0x00bb, B:30:0x008a), top: B:55:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0148 A[Catch: Exception -> 0x0054, TryCatch #0 {Exception -> 0x0054, blocks: (B:13:0x0038, B:40:0x00cb, B:42:0x011c, B:44:0x012a, B:46:0x0148, B:48:0x0159, B:47:0x0154, B:18:0x004b, B:33:0x00b2, B:35:0x00b6, B:37:0x00bb, B:30:0x008a), top: B:55:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0154 A[Catch: Exception -> 0x0054, TryCatch #0 {Exception -> 0x0054, blocks: (B:13:0x0038, B:40:0x00cb, B:42:0x011c, B:44:0x012a, B:46:0x0148, B:48:0x0159, B:47:0x0154, B:18:0x004b, B:33:0x00b2, B:35:0x00b6, B:37:0x00bb, B:30:0x008a), top: B:55:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(aoer aoerVar, Optional optional, fcxy fcxyVar) {
        aogw aogwVar;
        ajmu ajmuVar;
        aoer aoerVar2;
        Object objD;
        aoer aoerVar3;
        antq antqVar;
        evvp evvpVarB;
        if (fcxyVar instanceof aogw) {
            aogwVar = (aogw) fcxyVar;
            int i = aogwVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                aogwVar.e = i - Integer.MIN_VALUE;
            } else {
                aogwVar = new aogw(this, fcxyVar);
            }
        }
        Object obj = aogwVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = aogwVar.e;
        try {
            if (i2 == 0) {
                fctl.b(obj);
                if (optional.isEmpty()) {
                    return Optional.empty();
                }
                fcsu fcsuVar = (fcsu) fdct.b(((anzu) ehlh.a(this.e, anzu.class, (efwo) optional.get())).gr());
                if (fcsuVar == null || (ajmuVar = (ajmu) fcsuVar.b()) == null) {
                    throw new UnsupportedOperationException("ProfileRepository is not supported by this build.");
                }
                ekrw ekrwVarH = d.h();
                ekrwVarH.X(eksq.a, "BugleProfiles");
                ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/api/messaging/selfidentity/profile/ProfileUpdateExtensionImpl", "getSelfPeopleProfileFromPubSubCache", 137, "ProfileUpdateExtensionImpl.kt")).q("getSelfPeopleProfileFromPubSubCache started");
                aoerVar2 = aoerVar;
                aogwVar.a = aoerVar2;
                aogwVar.b = ajmuVar;
                aogwVar.e = 1;
                objD = ajmuVar.d(aogwVar);
                if (objD == fcylVar) {
                }
                return fcylVar;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                antqVar = (antq) aogwVar.b;
                Object obj2 = aogwVar.a;
                fctl.b(obj);
                aoerVar3 = obj2;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                aohi aohiVar = (aohi) this.b.b();
                SelfIdentityId selfIdentityIdH = aoerVar3.h();
                antqVar.getClass();
                fcsu fcsuVar2 = aohiVar.a;
                fcsu fcsuVar3 = aohiVar.b;
                cogw cogwVar = (cogw) aohiVar.c.b();
                cogwVar.getClass();
                fdjx fdjxVar = (fdjx) aohiVar.d.b();
                fdjxVar.getClass();
                Optional optionalA = aohc.a(antqVar.f().e);
                Optional optionalA2 = aohc.a(antqVar.g().a);
                boolean z = antqVar.g().a == null ? !cqmz.v(antqVar.g().a) : true;
                boolean zC = antqVar.c();
                boolean z2 = !fdbq.f(aohc.a(antqVar.f().e), Optional.empty());
                if (antqVar.a() == null) {
                    Instant instantA = antqVar.a();
                    instantA.getClass();
                    evvpVarB = evxd.b(instantA);
                } else {
                    evvpVarB = evvp.a;
                    evvpVarB.getClass();
                }
                return Optional.of(new aohh(optionalA, optionalA2, z, zC, z2, 5, selfIdentityIdH, zBooleanValue, evvpVarB, null, fcsuVar2, fcsuVar3, cogwVar, fdjxVar));
            }
            ajmuVar = (ajmu) aogwVar.b;
            Object obj3 = aogwVar.a;
            fctl.b(obj);
            objD = obj;
            aoerVar2 = obj3;
            antq antqVar2 = (antq) objD;
            if (antqVar2 == null) {
                return Optional.empty();
            }
            aogwVar.a = aoerVar2;
            aogwVar.b = antqVar2;
            aogwVar.e = 2;
            Object objA = ajmuVar.a(aoerVar2, aogwVar);
            if (objA != fcylVar) {
                aoerVar3 = aoerVar2;
                obj = objA;
                antqVar = antqVar2;
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                aohi aohiVar2 = (aohi) this.b.b();
                SelfIdentityId selfIdentityIdH2 = aoerVar3.h();
                antqVar.getClass();
                fcsu fcsuVar22 = aohiVar2.a;
                fcsu fcsuVar32 = aohiVar2.b;
                cogw cogwVar2 = (cogw) aohiVar2.c.b();
                cogwVar2.getClass();
                fdjx fdjxVar2 = (fdjx) aohiVar2.d.b();
                fdjxVar2.getClass();
                Optional optionalA3 = aohc.a(antqVar.f().e);
                Optional optionalA22 = aohc.a(antqVar.g().a);
                if (antqVar.g().a == null) {
                }
                boolean zC2 = antqVar.c();
                boolean z22 = !fdbq.f(aohc.a(antqVar.f().e), Optional.empty());
                if (antqVar.a() == null) {
                }
                return Optional.of(new aohh(optionalA3, optionalA22, z, zC2, z22, 5, selfIdentityIdH2, zBooleanValue2, evvpVarB, null, fcsuVar22, fcsuVar32, cogwVar2, fdjxVar2));
            }
            return fcylVar;
        } catch (Exception e) {
            ekrw ekrwVarJ = d.j();
            ekrwVarJ.X(eksq.a, "BugleProfiles");
            ((ekrd) ((ekrd) ekrwVarJ).g(e).h("com/google/android/apps/messaging/shared/api/messaging/selfidentity/profile/ProfileUpdateExtensionImpl", "getSelfPeopleProfileFromPubSubCache", 155, "ProfileUpdateExtensionImpl.kt")).q("getSelfPeopleProfileFromPubSubCache unknown exception.");
            return Optional.empty();
        }
    }
}
