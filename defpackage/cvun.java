package defpackage;

import android.widget.TextView;
import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cvun {
    private final eygg a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cvun(eygg eyggVar) {
        this.a = eyggVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(TextView textView, int i) {
        if (textView != null) {
            eygg eyggVar = this.a;
            if (((Optional) eyggVar.b()).isEmpty()) {
                return;
            }
            textView.setTextSize(0, textView.getContext().getResources().getDimension(i) * ((cvul) ((Optional) eyggVar.b()).get()).g());
        }
    }
}
