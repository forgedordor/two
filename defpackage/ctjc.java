package defpackage;

import com.google.android.apps.messaging.startchat.chip.ChipData;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class ctjc {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    public static final ChipData a(ajou ajouVar, alqm alqmVar) {
        ekgb ekgbVarB = ajouVar.b();
        if (!ekgbVarB.isEmpty()) {
            ekqh it = ekgbVarB.iterator();
            while (it.hasNext()) {
                if (((ajpk) it.next()).a.equals(alqmVar)) {
                    return new ChipData(alqmVar, ajouVar.d(), ajouVar.f(), ajouVar.a(), false, 16, null);
                }
            }
        }
        throw new IllegalArgumentException("Failed requirement.");
    }
}
