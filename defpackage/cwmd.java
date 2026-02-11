package defpackage;

import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cwmd {
    public final MessageIdType a;
    public final StringBuilder b = new StringBuilder();
    public final SpannableStringBuilder c = new SpannableStringBuilder();
    private final cpga d;
    private final alrj e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cwmd(cpga cpgaVar, alrj alrjVar, MessageIdType messageIdType) {
        this.d = cpgaVar;
        this.e = alrjVar;
        this.a = messageIdType;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(char c) {
        this.b.append(c);
        this.c.append(c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(long j) {
        this.b.append(j);
        this.c.append((CharSequence) String.valueOf(j));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(String str) {
        this.b.append(str);
        if (str == null) {
            str = "null";
        }
        this.c.append((CharSequence) str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(String str) {
        if (str == null) {
            this.b.append((String) null);
            return;
        }
        SpannableString spannableStringA = this.d.a(this.e.n(str));
        this.c.append(spannableStringA, spannableStringA, 0);
        this.b.append((CharSequence) spannableStringA);
    }
}
