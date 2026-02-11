package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ecxr {
    public final fcyh a;
    private final ecxx b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ecxr(ecxx ecxxVar, fcyh fcyhVar) {
        this.b = ecxxVar;
        this.a = fcyhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fdat fdatVar, fcxy fcxyVar) throws Throwable {
        ecxq ecxqVar;
        if (fcxyVar instanceof ecxq) {
            ecxqVar = (ecxq) fcxyVar;
            int i = ecxqVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ecxqVar.c = i - Integer.MIN_VALUE;
            } else {
                ecxqVar = new ecxq(this, fcxyVar);
            }
        }
        Object objN = ecxqVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ecxqVar.c;
        if (i2 == 0) {
            fctl.b(objN);
            ecxx ecxxVar = this.b;
            ecxqVar.d = (ecxs) fdatVar;
            ecxqVar.c = 1;
            fcrn fcrnVarN = ((fcrn) ecxxVar.a.invoke(ecxxVar.d.a(ecxxVar.e))).n(esoc.a, ecxxVar.b);
            fbnb fbnbVar = espr.a;
            esop esopVar = new esop();
            esopVar.b(new ekph(ecxxVar.c));
            ekhx ekhxVarR = ekhx.r("incognito", "pseudonymous");
            ejwl.b(!ekhxVarR.isEmpty(), "Must provide at least one fallback account type");
            ejwl.b(!ekhxVarR.contains("google"), "Cannot fall back for google accounts");
            esox esoxVar = ecxxVar.g;
            ejud ejudVar = ejud.a;
            ejwi ejwiVarJ = ejwi.j(esoxVar);
            ejwl.b(true, "Cannot set both API Key and Spatula fallbacks");
            ejwl.b(true, "Cannot attach cert with Spatula header");
            ejwl.b(true, "Cannot set both ExternalAuthContextManager and Spatula header");
            ejwl.b(true, "Cannot set both ExternalAuthContextManager and API Key header");
            ejwl.b(true, "Cannot attach cert with ExternalAuthContextManager");
            ejwl.b(true, "Cannot attach cert without an API Key");
            esot esotVar = new esot(ekhxVarR, ejwiVarJ, ejudVar);
            if (esopVar.a == null) {
                esopVar.a = new ekhv();
            }
            esopVar.a.c(ejwi.j(esotVar));
            objN = fcrnVarN.n(fbnbVar, new esow(esopVar.c())).n(esoi.a, new esoo(ecxxVar.f.name, "google"));
            if (objN != fcylVar) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objN);
            return objN;
        }
        fdatVar = ecxqVar.d;
        fctl.b(objN);
        ecxqVar.d = null;
        ecxqVar.c = 2;
        Object objA = fdatVar.a(objN, ecxqVar);
        return objA == fcylVar ? fcylVar : objA;
    }
}
