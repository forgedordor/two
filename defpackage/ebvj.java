package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class ebvj {
    public boolean a;
    private final Context b;
    private List c;
    private SharedPreferences d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ebvj(Context context) {
        this.b = context;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final List a() {
        b();
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized void b() {
        if (this.d != null) {
            return;
        }
        SharedPreferences sharedPreferences = this.b.getSharedPreferences("exp_sticker_prefs", 0);
        this.d = sharedPreferences;
        String string = sharedPreferences.getString("favorites", "");
        TextUtils.SimpleStringSplitter simpleStringSplitter = new TextUtils.SimpleStringSplitter(',');
        simpleStringSplitter.setString(string);
        this.c = ekjz.a(simpleStringSplitter);
        this.a = this.d.getBoolean("show_favorites_prompt", false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void c() {
        b();
        this.d.edit().putString("favorites", TextUtils.join(",", this.c)).apply();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void d(boolean z) {
        b();
        if (this.a != z) {
            this.a = z;
            this.d.edit().putBoolean("show_favorites_prompt", this.a).apply();
        }
    }
}
