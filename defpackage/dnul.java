package defpackage;

import android.content.Context;
import android.util.AttributeSet;
import com.google.android.libraries.compose.emoji.ui.views.SingleEmojiView;

/* compiled from: PG */
/* loaded from: classes4.dex */
public abstract class dnul<T> extends dnuk<T> implements eyhy {
    private eyhq j;
    private boolean k;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dnul(Context context) {
        super(context);
        if (isInEditMode()) {
            return;
        }
        i();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eyhx
    public final Object bb() {
        return ba().bb();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: ba()Leyhx; */
    /* JADX DEBUG: Possible override for method dnuk.h()Llok; */
    @Override // defpackage.eyhy
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public final eyhq ba() {
        if (this.j == null) {
            this.j = new eyhq(this, false);
        }
        return this.j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected final void i() {
        if (this.k) {
            return;
        }
        this.k = true;
        ((dnuo) bb()).U((SingleEmojiView) this);
    }

    public dnul(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        if (isInEditMode()) {
            return;
        }
        i();
    }
}
