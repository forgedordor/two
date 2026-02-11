package defpackage;

import java.util.Set;

/* compiled from: PG */
/* loaded from: classes3.dex */
abstract class dbhp extends dbho implements dbhs {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dbhp(dbhq dbhqVar) {
        super(dbhqVar, "active_sim_ids");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dbho
    public final /* bridge */ /* synthetic */ Object d() {
        Set set = (Set) super.d();
        if (set != null) {
            return ekhx.o(set);
        }
        return null;
    }
}
