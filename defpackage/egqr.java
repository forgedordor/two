package defpackage;

import android.database.ContentObserver;
import android.net.Uri;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class egqr extends ContentObserver {
    final /* synthetic */ fdat a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public egqr(fdat fdatVar) {
        super(null);
        this.a = fdatVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        this.a.a(Boolean.valueOf(z), null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // android.database.ContentObserver
    public final void onChange(boolean z, Uri uri) {
        this.a.a(Boolean.valueOf(z), uri);
    }
}
