package defpackage;

import android.view.View;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cvjn implements View.OnClickListener {
    private final cogw a;
    private final View.OnClickListener b;
    private long c = -500;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cvjn(cogw cogwVar, View.OnClickListener onClickListener) {
        this.a = cogwVar;
        this.b = onClickListener;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        cogw cogwVar = this.a;
        if (cogwVar.f().toEpochMilli() - this.c >= 500) {
            this.c = cogwVar.f().toEpochMilli();
            this.b.onClick(view);
        }
    }
}
