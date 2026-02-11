package defpackage;

import java.util.Map;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class awhh {
    private final ekgp a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public awhh(Map map) {
        this.a = ekgp.j(map);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eiju a(awhi awhiVar, int i, alqm alqmVar) {
        ekgp ekgpVar = this.a;
        ejwl.f(ekgpVar.containsKey(awhiVar), "No mapping for %s CapabilitiesGetter", awhiVar);
        awhg awhgVar = (awhg) ekgpVar.get(awhiVar);
        awhgVar.getClass();
        return awhgVar.a(i, alqmVar);
    }
}
