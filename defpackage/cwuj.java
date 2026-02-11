package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cwuj {
    public final Context a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cwuj(Context context) {
        context.getClass();
        this.a = context;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ cwui a(cwuj cwujVar, String str, String str2, Integer num, int i) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        cpef.e(cwujVar.a, spannableStringBuilder, str2, null);
        if ((i & 4) != 0) {
            num = null;
        }
        return new cwui(spannableStringBuilder, str2, num, (i & 8) != 0);
    }
}
