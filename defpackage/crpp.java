package defpackage;

import android.content.Context;
import android.content.res.Resources;
import com.google.android.apps.messaging.R;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class crpp {
    public final crqv a;
    private final Resources b;
    private String c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public crpp(Context context, crqv crqvVar) {
        this.b = context.getResources();
        this.a = crqvVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String a() {
        return this.a.f(b(), "auto");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String b() {
        if (this.c == null) {
            this.c = this.b.getString(R.string.current_country_pref_key);
        }
        return this.c;
    }
}
