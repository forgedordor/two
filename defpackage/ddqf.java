package defpackage;

import com.google.android.gms.maps.internal.IOnMarkerClickListener;
import com.google.android.gms.maps.model.internal.IMarkerDelegate;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class ddqf extends IOnMarkerClickListener.Stub {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.gms.maps.internal.IOnMarkerClickListener
    public final boolean onMarkerClick(IMarkerDelegate iMarkerDelegate) {
        new ddrp(iMarkerDelegate);
        return true;
    }
}
