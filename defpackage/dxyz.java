package defpackage;

import android.graphics.drawable.Drawable;

/* compiled from: PG */
/* loaded from: classes4.dex */
public abstract class dxyz implements Comparable {
    public abstract Drawable a();

    public abstract dxza b();

    public abstract String c();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        return b().a().compareTo(((dxyz) obj).b().a());
    }
}
