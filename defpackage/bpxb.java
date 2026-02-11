package defpackage;

import androidx.car.app.model.Alert;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bpxb implements dqsj {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqsj
    public final String a() {
        return "link_preview";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dqsj
    public final void b(dqsy dqsyVar) {
        dqsyVar.v(bpxj.e(Alert.DURATION_SHOW_INDEFINITELY, "link_preview"));
        for (String str : bpxj.h()) {
            dqsyVar.v(str);
        }
    }
}
