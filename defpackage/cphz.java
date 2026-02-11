package defpackage;

import android.net.Uri;
import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;
import j$.util.Optional;
import j$.util.function.Predicate$CC;
import java.util.function.Predicate;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cphz {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/util/avatar/AvatarMonogramCreator");
    private final fcsu b;
    private final fcsu c;
    private final fcsu d;
    private final fcsu e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cphz(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4) {
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        this.b = fcsuVar;
        this.c = fcsuVar2;
        this.d = fcsuVar3;
        this.e = fcsuVar4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final dkpf a(Uri uri, boolean z) {
        uri.getClass();
        String queryParameter = uri.getQueryParameter("m");
        if (queryParameter == null) {
            queryParameter = uri.toString();
            queryParameter.getClass();
        }
        fcsu fcsuVar = this.e;
        boolean zA = true;
        if (((arec) fcsuVar.b()).a()) {
            Uri uriO = cpbr.o(uri);
            Uri uri2 = uriO == null ? uri : uriO;
            if (cqmz.v(uri2)) {
                return new dkpf(uri2, true, null, 0, cpbr.n(uri), 12);
            }
        } else if (cqmz.w(queryParameter)) {
            Uri uri3 = Uri.parse(queryParameter);
            uri3.getClass();
            return new dkpf(uri3, true, null, 0, cpbr.n(uri), 12);
        }
        boolean zF = ((ardc) this.c.b()).a() ? fdbq.f(cpbr.t(uri), "g") : !z;
        if (((arec) fcsuVar.b()).a()) {
            zA = cpbr.A(uri);
        } else if (zF) {
            zA = false;
        }
        fcsu fcsuVar2 = this.b;
        Boolean boolValueOf = Boolean.valueOf(zA);
        cphv cphvVar = (cphv) fcsuVar2.b();
        return new dkpf(uri, boolValueOf, cphvVar.a(cphvVar.a.g()), 0, null, 24);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final dkpf b(ajlk ajlkVar, ekgb ekgbVar) {
        ajlkVar.getClass();
        ekgbVar.getClass();
        boolean z = true;
        if (((aquo) this.d.b()).a()) {
            Uri uri = ccwh.a;
            ResolvedRecipient resolvedRecipient = (ResolvedRecipient) fcva.P(ekgbVar);
            if (ccwg.a(resolvedRecipient != null ? resolvedRecipient.g() : null, ajlkVar.a())) {
                return a(ccwh.a, true);
            }
        }
        Uri uriA = ajlkVar.a();
        if (uriA == null) {
            return null;
        }
        if (ajlkVar.c() == ajlj.GROUP && ekgbVar.size() != 1) {
            z = false;
        }
        return a(uriA, z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final dkpf c(ResolvedRecipient resolvedRecipient) {
        if (!((aquo) this.d.b()).a()) {
            Uri uriB = resolvedRecipient.b();
            uriB.getClass();
            return a(uriB, true);
        }
        Uri uri = ccwh.a;
        Uri uriB2 = ccwg.a(resolvedRecipient.g(), resolvedRecipient.b()) ? ccwh.a : resolvedRecipient.b();
        uriB2.getClass();
        return a(uriB2, true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(Optional optional, aoer aoerVar, int i, fcxy fcxyVar) {
        cphy cphyVar;
        Uri uri;
        if (fcxyVar instanceof cphy) {
            cphyVar = (cphy) fcxyVar;
            int i2 = cphyVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cphyVar.c = i2 - Integer.MIN_VALUE;
            } else {
                cphyVar = new cphy(this, fcxyVar);
            }
        }
        Object objC = cphyVar.a;
        fcyl fcylVar = fcyl.a;
        int i3 = cphyVar.c;
        if (i3 == 0) {
            fctl.b(objC);
            eiju eijuVarA = aoerVar.A(i, optional);
            cphyVar.c = 1;
            objC = fdxs.c(eijuVarA, cphyVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        Optional optional2 = (Optional) objC;
        optional2.getClass();
        final fdap fdapVar = new fdap() { // from class: cphw
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                aofd aofdVar = (aofd) obj;
                boolean z = false;
                if (aofdVar.e() && aofdVar.d()) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        };
        if (!optional2.filter(new Predicate() { // from class: cphx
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
                return ((Boolean) fdapVar.invoke(obj)).booleanValue();
            }
        }).isPresent()) {
            ((ekrd) a.h().h("com/google/android/apps/messaging/shared/util/avatar/AvatarMonogramCreator", "createMonogramUiDataForSelf", 57, "AvatarMonogramCreator.kt")).q("No people profile for current gaia");
            return null;
        }
        aofd aofdVar = (aofd) fdct.b(optional2);
        if (aofdVar == null || (uri = (Uri) aofdVar.c().orElse(Uri.EMPTY)) == null) {
            uri = Uri.EMPTY;
        }
        uri.getClass();
        return a(uri, true);
    }
}
