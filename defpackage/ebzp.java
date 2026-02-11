package defpackage;

import android.content.Context;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class ebzp extends ebzt {
    final /* synthetic */ Exception a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ebzp(Exception exc) {
        super("error");
        this.a = exc;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ebzu
    public final String c(Context context, String[] strArr) {
        return String.valueOf(this.a.toString()).concat("\n");
    }
}
