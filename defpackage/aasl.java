package defpackage;

import android.text.SpannableStringBuilder;
import com.google.android.apps.messaging.datadonation.redact.RedactedSpan;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class aasl implements aaso {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aaso
    public final void a(SpannableStringBuilder spannableStringBuilder) {
        RedactedSpan.b(spannableStringBuilder, aasn.EMAIL, "•••@•••.•••");
    }
}
