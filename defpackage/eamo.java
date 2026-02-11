package defpackage;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class eamo extends eamt {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eamo(eava eavaVar, Locale locale, String str, eaww eawwVar) {
        super(eavaVar, locale, str, eawwVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eamt
    protected final String d() {
        return "details/json";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eamt
    public final Map e() {
        eava eavaVar = (eava) this.a;
        HashMap map = new HashMap();
        f(map, "placeid", eavaVar.b());
        f(map, "sessiontoken", null);
        f(map, "fields", eanh.a(eavaVar.c()));
        return map;
    }
}
