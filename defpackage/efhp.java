package defpackage;

import com.google.android.rcs.client.messaging.data.AutoValue_GroupEvent;
import com.google.android.rcs.client.messaging.data.GroupEvent;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class efhp extends efja {
    public ekfw a;
    public ekgb b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.efja
    public final GroupEvent a() {
        ekfw ekfwVar = this.a;
        if (ekfwVar != null) {
            this.b = ekfwVar.g();
        } else if (this.b == null) {
            int i = ekgb.d;
            this.b = ekoe.a;
        }
        return new AutoValue_GroupEvent(this.b);
    }
}
