package defpackage;

import j$.util.Objects;
import java.util.Iterator;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class asyp implements asxy {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/chatapi/capabilities/provider/RcsCapabilitiesProviderPreconditionsLayer");
    private final asxy b;
    private final chsn c;
    private final fcsu d;
    private final eosc e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public asyp(asxy asxyVar, chsn chsnVar, fcsu fcsuVar, eosc eoscVar) {
        this.b = asxyVar;
        this.c = chsnVar;
        this.d = fcsuVar;
        this.e = eoscVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean d(aubq aubqVar) {
        aubqVar.getClass();
        chsn chsnVar = this.c;
        try {
            dggl dgglVar = chsnVar.b;
            String str = aubqVar.d;
            str.getClass();
            return ((dggw) chsnVar.a.b()).u(dgglVar.a(str));
        } catch (IllegalArgumentException unused) {
            return false;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.asxy
    public final eiju a(Iterable iterable) {
        ekgi ekgiVar = new ekgi();
        int i = ekgb.d;
        ekfw ekfwVar = new ekfw();
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            aubq aubqVar = (aubq) it.next();
            if ((aubqVar.b & 2) != 0 && !aubqVar.d.isEmpty()) {
                aubp aubpVarB = aubp.b(aubqVar.c);
                if (aubpVarB == null) {
                    aubpVarB = aubp.UNKNOWN_TYPE;
                }
                if (aubpVarB != aubp.GROUP) {
                    ekfwVar.h(aubqVar);
                }
            }
            ekgiVar.i(aubqVar, asts.d());
        }
        final ekgp ekgpVarC = ekgiVar.c();
        ekgb ekgbVarG = ekfwVar.g();
        ekrw ekrwVarE = a.e();
        ekrwVarE.X(eksq.a, "BugleRcsCapabilities");
        ((ekrd) ((ekrd) ekrwVarE).h("com/google/android/apps/messaging/shared/chatapi/capabilities/provider/RcsCapabilitiesProviderPreconditionsLayer", "getBatchCapabilities", 79, "RcsCapabilitiesProviderPreconditionsLayer.java")).u("RcsCapabilitiesProviderPreconditionsLayer#getBatchCapabilities: Received %s invalid and %s valid ChatEndpoints", ((ekoj) ekgpVarC).d, ((ekoe) ekgbVarG).c);
        return this.b.a(ekgbVarG).h(new ejvr() { // from class: asyo
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj) {
                ekgi ekgiVar2 = new ekgi();
                ekgiVar2.g((Map) obj);
                ekgiVar2.g(ekgpVarC);
                return ekgiVar2.c();
            }
        }, this.e);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004c, code lost:
    
        if (d(r7) != false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0073, code lost:
    
        if (d(r7) == false) goto L33;
     */
    @Override // defpackage.asxy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final eiju b(aubq aubqVar) {
        if (!((aqaq) this.d.b()).a()) {
            aubp aubpVarB = aubp.b(aubqVar.c);
            if (aubpVarB == null) {
                aubpVarB = aubp.UNKNOWN_TYPE;
            }
            if (Objects.equals(aubpVarB, aubp.PHONE)) {
                if ((aubqVar.b & 2) != 0) {
                    if (!aubqVar.d.isEmpty()) {
                    }
                }
            }
            ekrw ekrwVarE = a.e();
            ekrwVarE.X(eksq.a, "BugleRcsCapabilities");
            ((ekrd) ((ekrd) ekrwVarE).h("com/google/android/apps/messaging/shared/chatapi/capabilities/provider/RcsCapabilitiesProviderPreconditionsLayer", "getCapabilities", 52, "RcsCapabilitiesProviderPreconditionsLayer.java")).t("RcsCapabilitiesProviderPreconditionsLayer: return RcsCapabilitiesWithMetadata.empty for chatEndpoint %s", cqcv.b(aubqVar.d));
            return eijx.e(asts.d());
        }
        if ((aubqVar.b & 2) != 0 && !aubqVar.d.isEmpty()) {
            aubp aubpVarB2 = aubp.b(aubqVar.c);
            if (aubpVarB2 == null) {
                aubpVarB2 = aubp.UNKNOWN_TYPE;
            }
            if (!Objects.equals(aubpVarB2, aubp.GROUP)) {
                aubp aubpVarB3 = aubp.b(aubqVar.c);
                if (aubpVarB3 == null) {
                    aubpVarB3 = aubp.UNKNOWN_TYPE;
                }
                if (Objects.equals(aubpVarB3, aubp.PHONE)) {
                }
                ekrw ekrwVarE2 = a.e();
                ekrwVarE2.X(eksq.a, "BugleRcsCapabilities");
                ((ekrd) ((ekrd) ekrwVarE2).h("com/google/android/apps/messaging/shared/chatapi/capabilities/provider/RcsCapabilitiesProviderPreconditionsLayer", "getCapabilities", 58, "RcsCapabilitiesProviderPreconditionsLayer.java")).t("RcsCapabilitiesProviderPreconditionsLayer: return downstreamProvider.getCapabilities for chatEndpoint %s", cqcv.b(aubqVar.d));
                return this.b.b(aubqVar);
            }
        }
        ekrw ekrwVarE3 = a.e();
        ekrwVarE3.X(eksq.a, "BugleRcsCapabilities");
        ((ekrd) ((ekrd) ekrwVarE3).h("com/google/android/apps/messaging/shared/chatapi/capabilities/provider/RcsCapabilitiesProviderPreconditionsLayer", "getCapabilities", 52, "RcsCapabilitiesProviderPreconditionsLayer.java")).t("RcsCapabilitiesProviderPreconditionsLayer: return RcsCapabilitiesWithMetadata.empty for chatEndpoint %s", cqcv.b(aubqVar.d));
        return eijx.e(asts.d());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.asxy
    public final /* synthetic */ Object c(Iterable iterable, fcxy fcxyVar) {
        return asxw.a(this, iterable, fcxyVar);
    }
}
