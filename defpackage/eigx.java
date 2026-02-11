package defpackage;

import android.text.TextUtils;
import java.util.UUID;

/* compiled from: PG */
/* loaded from: classes5.dex */
public abstract class eigx {
    public abstract long a();

    public abstract ekgb b();

    public abstract ekgb c();

    public abstract UUID d();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return TextUtils.join(" -> ", c());
    }
}
