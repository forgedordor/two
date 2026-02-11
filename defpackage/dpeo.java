package defpackage;

import android.widget.TextView;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dpeo {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final dpen a(fctc fctcVar) {
        return (dpen) fctcVar.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void b(TextView textView, Integer num) {
        if (num != null) {
            textView.setInputType(num.intValue() | textView.getInputType());
        }
    }
}
