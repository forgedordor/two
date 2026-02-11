package defpackage;

import android.content.Context;
import android.text.style.ForegroundColorSpan;
import com.google.android.apps.messaging.R;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dpzn {
    public final fctc a;
    private final fctc b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dpzn(final Context context) {
        context.getClass();
        this.b = fctd.a(new fdae() { // from class: dpzl
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return Integer.valueOf(context.getColor(R.color.compose_contrasting_text_highlight));
            }
        });
        this.a = fctd.a(new fdae() { // from class: dpzm
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return Integer.valueOf(context.getColor(R.color.compose_contrasting_text_non_highlight));
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ForegroundColorSpan a() {
        return new ForegroundColorSpan(((Number) this.b.a()).intValue());
    }
}
