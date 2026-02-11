package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dqwi extends dqxn {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dqwi(dqxe dqxeVar) {
        super(dqxeVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqxe
    public final String ai(dqxp dqxpVar) {
        return "(SELECT NOT EXISTS " + this.b.ai(dqxpVar) + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqxe
    public final String aj(dqxp dqxpVar, List list) {
        return "(SELECT NOT EXISTS " + this.b.aj(null, list) + ")";
    }
}
