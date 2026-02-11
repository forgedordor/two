package defpackage;

import com.sun.jna.Pointer;
import j$.time.Instant;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class epyn implements eqai {
    final /* synthetic */ ccos a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public epyn(ccos ccosVar) {
        this.a = ccosVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eqai
    public eqbn invoke(Pointer pointer) {
        ccos ccosVar = this.a;
        Instant instantA = ((eoth) ((arnl) ccosVar.b).a.b()).a("bugle.use_synchronous_zinnia_time_accessor") ? ccosVar.a.a() : (Instant) fdim.a(fcyi.a, new ccor(ccosVar, null));
        eqbm eqbmVar = eqbl.a;
        return eqbk.b(instantA.toEpochMilli()).b;
    }
}
