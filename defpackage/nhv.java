package defpackage;

import android.media.Spatializer;
import android.media.Spatializer$OnSpatializerStateChangedListener;

/* compiled from: PG */
/* loaded from: classes.dex */
final class nhv implements Spatializer$OnSpatializerStateChangedListener {
    final /* synthetic */ nid a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public nhv(nid nidVar) {
        this.a = nidVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void onSpatializerAvailableChanged(Spatializer spatializer, boolean z) {
        this.a.g();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void onSpatializerEnabledChanged(Spatializer spatializer, boolean z) {
        this.a.g();
    }
}
